// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.util;

import java.io.IOException;
import java.io.OutputStream;
import java.io.FilterOutputStream;

public class ReplaceableOuputStream extends FilterOutputStream
{
    public ReplaceableOuputStream(final OutputStream out) {
        super(out);
    }
    
    public void setNewOutputStream(final OutputStream outputStream) {
        this.out = outputStream;
    }
    
    @Override
    public void write(final int b) throws IOException {
        this.out.write(b);
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        this.out.write(b);
    }
    
    @Override
    public void write(final byte[] b, final int off, final int len) throws IOException {
        this.out.write(b, off, len);
    }
}
