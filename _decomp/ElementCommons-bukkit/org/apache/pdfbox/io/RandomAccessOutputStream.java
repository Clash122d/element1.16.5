// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.io;

import java.io.IOException;
import java.io.OutputStream;

public class RandomAccessOutputStream extends OutputStream
{
    private final RandomAccessWrite writer;
    
    public RandomAccessOutputStream(final RandomAccessWrite writer) {
        this.writer = writer;
    }
    
    @Override
    public void write(final byte[] b, final int offset, final int length) throws IOException {
        this.writer.write(b, offset, length);
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        this.writer.write(b);
    }
    
    @Override
    public void write(final int b) throws IOException {
        this.writer.write(b);
    }
}
