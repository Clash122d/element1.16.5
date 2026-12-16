// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.util;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.xml.security.utils.UnsyncByteArrayOutputStream;
import java.io.FilterOutputStream;

public class FullyBufferedOutputStream extends FilterOutputStream
{
    private UnsyncByteArrayOutputStream buf;
    
    public FullyBufferedOutputStream(final OutputStream out) {
        super(out);
        this.buf = new UnsyncByteArrayOutputStream();
    }
    
    @Override
    public void write(final int b) throws IOException {
        this.buf.write(b);
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        this.buf.write(b);
    }
    
    @Override
    public void write(final byte[] b, final int off, final int len) throws IOException {
        this.buf.write(b, off, len);
    }
    
    @Override
    public void close() throws IOException {
        this.buf.writeTo(this.out);
        this.out.close();
        this.buf.close();
    }
    
    @Override
    public void flush() throws IOException {
    }
}
