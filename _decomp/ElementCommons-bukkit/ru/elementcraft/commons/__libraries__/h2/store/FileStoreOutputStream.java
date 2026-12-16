// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.tools.CompressTool;
import java.io.OutputStream;

public class FileStoreOutputStream extends OutputStream
{
    private FileStore store;
    private final Data page;
    private final String compressionAlgorithm;
    private final CompressTool compress;
    private final byte[] buffer;
    
    public FileStoreOutputStream(final FileStore store, final String compressionAlgorithm) {
        this.buffer = new byte[] { 0 };
        this.store = store;
        if (compressionAlgorithm != null) {
            this.compress = CompressTool.getInstance();
            this.compressionAlgorithm = compressionAlgorithm;
        }
        else {
            this.compress = null;
            this.compressionAlgorithm = null;
        }
        this.page = Data.create(16);
    }
    
    @Override
    public void write(final int n) {
        this.buffer[0] = (byte)n;
        this.write(this.buffer);
    }
    
    @Override
    public void write(final byte[] array) {
        this.write(array, 0, array.length);
    }
    
    @Override
    public void write(byte[] original, int from, int length) {
        if (length > 0) {
            this.page.reset();
            if (this.compress != null) {
                if (from != 0 || length != original.length) {
                    original = Arrays.copyOfRange(original, from, from + length);
                    from = 0;
                }
                final int n = length;
                original = this.compress.compress(original, this.compressionAlgorithm);
                length = original.length;
                this.page.checkCapacity(8 + length);
                this.page.writeInt(length);
                this.page.writeInt(n);
                this.page.write(original, from, length);
            }
            else {
                this.page.checkCapacity(4 + length);
                this.page.writeInt(length);
                this.page.write(original, from, length);
            }
            this.page.fillAligned();
            this.store.write(this.page.getBytes(), 0, this.page.length());
        }
    }
    
    @Override
    public void close() {
        if (this.store != null) {
            try {
                this.store.close();
            }
            finally {
                this.store = null;
            }
        }
    }
}
