// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.io;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import java.io.InputStream;

public class RandomAccessInputStream extends InputStream
{
    private static final Log LOG;
    private final RandomAccessRead input;
    private long position;
    
    public RandomAccessInputStream(final RandomAccessRead randomAccessRead) {
        this.input = randomAccessRead;
        this.position = 0L;
    }
    
    void restorePosition() throws IOException {
        this.input.seek(this.position);
    }
    
    @Override
    public int available() throws IOException {
        this.restorePosition();
        final long available = this.input.length() - this.input.getPosition();
        if (available > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int)available;
    }
    
    @Override
    public int read() throws IOException {
        this.restorePosition();
        if (this.input.isEOF()) {
            return -1;
        }
        final int b = this.input.read();
        if (b != -1) {
            ++this.position;
        }
        else {
            RandomAccessInputStream.LOG.error("read() returns -1, assumed position: " + this.position + ", actual position: " + this.input.getPosition());
        }
        return b;
    }
    
    @Override
    public int read(final byte[] b, final int off, final int len) throws IOException {
        this.restorePosition();
        if (this.input.isEOF()) {
            return -1;
        }
        final int n = this.input.read(b, off, len);
        if (n != -1) {
            this.position += n;
        }
        else {
            RandomAccessInputStream.LOG.error("read() returns -1, assumed position: " + this.position + ", actual position: " + this.input.getPosition());
        }
        return n;
    }
    
    @Override
    public long skip(final long n) throws IOException {
        this.restorePosition();
        this.input.seek(this.position + n);
        this.position += n;
        return n;
    }
    
    static {
        LOG = LogFactory.getLog(RandomAccessInputStream.class);
    }
}
