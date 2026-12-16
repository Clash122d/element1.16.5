// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.http.response;

import java.io.IOException;
import java.io.OutputStream;
import java.io.FilterOutputStream;

public class ChunkedOutputStream extends FilterOutputStream
{
    public ChunkedOutputStream(final OutputStream out) {
        super(out);
    }
    
    @Override
    public void write(final int b) throws IOException {
        final byte[] data = { (byte)b };
        this.write(data, 0, 1);
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        this.write(b, 0, b.length);
    }
    
    @Override
    public void write(final byte[] b, final int off, final int len) throws IOException {
        if (len == 0) {
            return;
        }
        this.out.write(String.format("%x\r\n", len).getBytes());
        this.out.write(b, off, len);
        this.out.write("\r\n".getBytes());
    }
    
    public void finish() throws IOException {
        this.out.write("0\r\n\r\n".getBytes());
    }
}
