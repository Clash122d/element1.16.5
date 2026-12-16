// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store;

import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.tools.CompressTool;
import java.io.InputStream;

public class FileStoreInputStream extends InputStream
{
    private FileStore store;
    private final Data page;
    private int remainingInBuffer;
    private final CompressTool compress;
    private boolean endOfFile;
    private final boolean alwaysClose;
    
    public FileStoreInputStream(final FileStore store, final boolean b, final boolean alwaysClose) {
        this.store = store;
        this.alwaysClose = alwaysClose;
        if (b) {
            this.compress = CompressTool.getInstance();
        }
        else {
            this.compress = null;
        }
        this.page = Data.create(16);
        try {
            if (store.length() <= 48L) {
                this.close();
            }
            else {
                this.fillBuffer();
            }
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, store.name);
        }
    }
    
    @Override
    public int available() {
        return (this.remainingInBuffer <= 0) ? 0 : this.remainingInBuffer;
    }
    
    @Override
    public int read(final byte[] array) throws IOException {
        return this.read(array, 0, array.length);
    }
    
    @Override
    public int read(final byte[] array, int n, int i) throws IOException {
        if (i == 0) {
            return 0;
        }
        int n2 = 0;
        while (i > 0) {
            final int block = this.readBlock(array, n, i);
            if (block < 0) {
                break;
            }
            n2 += block;
            n += block;
            i -= block;
        }
        return (n2 == 0) ? -1 : n2;
    }
    
    private int readBlock(final byte[] array, final int n, final int b) throws IOException {
        this.fillBuffer();
        if (this.endOfFile) {
            return -1;
        }
        final int min = Math.min(this.remainingInBuffer, b);
        this.page.read(array, n, min);
        this.remainingInBuffer -= min;
        return min;
    }
    
    private void fillBuffer() throws IOException {
        if (this.remainingInBuffer > 0 || this.endOfFile) {
            return;
        }
        this.page.reset();
        this.store.openFile();
        if (this.store.length() == this.store.getFilePointer()) {
            this.close();
            return;
        }
        this.store.readFully(this.page.getBytes(), 0, 16);
        this.page.reset();
        this.remainingInBuffer = this.page.readInt();
        if (this.remainingInBuffer < 0) {
            this.close();
            return;
        }
        this.page.checkCapacity(this.remainingInBuffer);
        if (this.compress != null) {
            this.page.checkCapacity(4);
            this.page.readInt();
        }
        this.page.setPos(this.page.length() + this.remainingInBuffer);
        this.page.fillAligned();
        final int n = this.page.length() - 16;
        this.page.reset();
        this.page.readInt();
        this.store.readFully(this.page.getBytes(), 16, n);
        this.page.reset();
        this.page.readInt();
        if (this.compress != null) {
            final int int1 = this.page.readInt();
            final byte[] bytes = Utils.newBytes(this.remainingInBuffer);
            this.page.read(bytes, 0, this.remainingInBuffer);
            this.page.reset();
            this.page.checkCapacity(int1);
            CompressTool.expand(bytes, this.page.getBytes(), 0);
            this.remainingInBuffer = int1;
        }
        if (this.alwaysClose) {
            this.store.closeFile();
        }
    }
    
    @Override
    public void close() {
        if (this.store != null) {
            try {
                this.store.close();
                this.endOfFile = true;
            }
            finally {
                this.store = null;
            }
        }
    }
    
    @Override
    protected void finalize() {
        this.close();
    }
    
    @Override
    public int read() throws IOException {
        this.fillBuffer();
        if (this.endOfFile) {
            return -1;
        }
        final int n = this.page.readByte() & 0xFF;
        --this.remainingInBuffer;
        return n;
    }
}
