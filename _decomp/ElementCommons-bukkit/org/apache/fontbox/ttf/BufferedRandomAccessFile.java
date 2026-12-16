// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;

public class BufferedRandomAccessFile extends RandomAccessFile
{
    private final byte[] buffer;
    private int bufend;
    private int bufpos;
    private long realpos;
    private final int BUFSIZE;
    
    public BufferedRandomAccessFile(final String filename, final String mode, final int bufsize) throws FileNotFoundException {
        super(filename, mode);
        this.bufend = 0;
        this.bufpos = 0;
        this.realpos = 0L;
        this.BUFSIZE = bufsize;
        this.buffer = new byte[this.BUFSIZE];
    }
    
    public BufferedRandomAccessFile(final File file, final String mode, final int bufsize) throws FileNotFoundException {
        super(file, mode);
        this.bufend = 0;
        this.bufpos = 0;
        this.realpos = 0L;
        this.BUFSIZE = bufsize;
        this.buffer = new byte[this.BUFSIZE];
    }
    
    @Override
    public final int read() throws IOException {
        if (this.bufpos >= this.bufend && this.fillBuffer() < 0) {
            return -1;
        }
        if (this.bufend == 0) {
            return -1;
        }
        return this.buffer[this.bufpos++] + 256 & 0xFF;
    }
    
    private int fillBuffer() throws IOException {
        final int n = super.read(this.buffer, 0, this.BUFSIZE);
        if (n >= 0) {
            this.realpos += n;
            this.bufend = n;
            this.bufpos = 0;
        }
        return n;
    }
    
    private void invalidate() throws IOException {
        this.bufend = 0;
        this.bufpos = 0;
        this.realpos = super.getFilePointer();
    }
    
    @Override
    public int read(final byte[] b, final int off, final int len) throws IOException {
        int curLen = len;
        int curOff = off;
        int totalRead = 0;
        while (true) {
            final int leftover = this.bufend - this.bufpos;
            if (curLen <= leftover) {
                System.arraycopy(this.buffer, this.bufpos, b, curOff, curLen);
                this.bufpos += curLen;
                return totalRead + curLen;
            }
            System.arraycopy(this.buffer, this.bufpos, b, curOff, leftover);
            totalRead += leftover;
            this.bufpos += leftover;
            if (this.fillBuffer() > 0) {
                curOff += leftover;
                curLen -= leftover;
            }
            else {
                if (totalRead == 0) {
                    return -1;
                }
                return totalRead;
            }
        }
    }
    
    @Override
    public long getFilePointer() throws IOException {
        return this.realpos - this.bufend + this.bufpos;
    }
    
    @Override
    public void seek(final long pos) throws IOException {
        final int n = (int)(this.realpos - pos);
        if (n >= 0 && n <= this.bufend) {
            this.bufpos = this.bufend - n;
        }
        else {
            super.seek(pos);
            this.invalidate();
        }
    }
}
