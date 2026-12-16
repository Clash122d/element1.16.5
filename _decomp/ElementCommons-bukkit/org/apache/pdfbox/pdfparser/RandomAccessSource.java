// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdfparser;

import java.io.IOException;
import org.apache.pdfbox.io.RandomAccessRead;

final class RandomAccessSource implements SequentialSource
{
    private final RandomAccessRead reader;
    
    RandomAccessSource(final RandomAccessRead reader) {
        this.reader = reader;
    }
    
    @Override
    public int read() throws IOException {
        return this.reader.read();
    }
    
    @Override
    public int read(final byte[] b) throws IOException {
        return this.reader.read(b);
    }
    
    @Override
    public int read(final byte[] b, final int offset, final int length) throws IOException {
        return this.reader.read(b, offset, length);
    }
    
    @Override
    public long getPosition() throws IOException {
        return this.reader.getPosition();
    }
    
    @Override
    public int peek() throws IOException {
        return this.reader.peek();
    }
    
    @Override
    public void unread(final int b) throws IOException {
        this.reader.rewind(1);
    }
    
    @Override
    public void unread(final byte[] bytes) throws IOException {
        this.reader.rewind(bytes.length);
    }
    
    @Override
    public void unread(final byte[] bytes, final int start, final int len) throws IOException {
        this.reader.rewind(len);
    }
    
    @Override
    public byte[] readFully(final int length) throws IOException {
        return this.reader.readFully(length);
    }
    
    @Override
    public boolean isEOF() throws IOException {
        return this.reader.isEOF();
    }
    
    @Override
    public void close() throws IOException {
        this.reader.close();
    }
}
