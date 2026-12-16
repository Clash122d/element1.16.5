// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdfparser;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

final class InputStreamSource implements SequentialSource
{
    private final PushbackInputStream input;
    private int position;
    
    InputStreamSource(final InputStream input) {
        this.input = new PushbackInputStream(input, 32767);
        this.position = 0;
    }
    
    @Override
    public int read() throws IOException {
        final int b = this.input.read();
        ++this.position;
        return b;
    }
    
    @Override
    public int read(final byte[] b) throws IOException {
        final int n = this.input.read(b);
        if (n > 0) {
            this.position += n;
            return n;
        }
        return -1;
    }
    
    @Override
    public int read(final byte[] b, final int offset, final int length) throws IOException {
        final int n = this.input.read(b, offset, length);
        if (n > 0) {
            this.position += n;
            return n;
        }
        return -1;
    }
    
    @Override
    public long getPosition() throws IOException {
        return this.position;
    }
    
    @Override
    public int peek() throws IOException {
        final int b = this.input.read();
        if (b != -1) {
            this.input.unread(b);
        }
        return b;
    }
    
    @Override
    public void unread(final int b) throws IOException {
        this.input.unread(b);
        --this.position;
    }
    
    @Override
    public void unread(final byte[] bytes) throws IOException {
        this.input.unread(bytes);
        this.position -= bytes.length;
    }
    
    @Override
    public void unread(final byte[] bytes, final int start, final int len) throws IOException {
        this.input.unread(bytes, start, len);
        this.position -= len;
    }
    
    @Override
    public byte[] readFully(final int length) throws IOException {
        final byte[] bytes = new byte[length];
        int off = 0;
        int n;
        for (int len = length; len > 0; len -= n) {
            n = this.read(bytes, off, len);
            if (n <= 0) {
                break;
            }
            off += n;
        }
        return bytes;
    }
    
    @Override
    public boolean isEOF() throws IOException {
        return this.peek() == -1;
    }
    
    @Override
    public void close() throws IOException {
        this.input.close();
    }
}
