// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.util;

import java.io.IOException;
import com.twelvemonkeys.lang.Validate;
import javax.imageio.stream.ImageOutputStream;
import java.io.OutputStream;

class IIOOutputStreamAdapter extends OutputStream
{
    private ImageOutputStream output;
    
    public IIOOutputStreamAdapter(final ImageOutputStream output) {
        Validate.notNull(output, "stream == null");
        this.output = output;
    }
    
    @Override
    public void write(final byte[] array) throws IOException {
        this.assertOpen();
        this.output.write(array);
    }
    
    @Override
    public void write(final byte[] array, final int n, final int n2) throws IOException {
        this.assertOpen();
        this.output.write(array, n, n2);
    }
    
    @Override
    public void write(final int n) throws IOException {
        this.assertOpen();
        this.output.write(n);
    }
    
    @Override
    public void flush() throws IOException {
        this.assertOpen();
    }
    
    private void assertOpen() throws IOException {
        if (this.output == null) {
            throw new IOException("stream already closed");
        }
    }
    
    @Override
    public void close() throws IOException {
        this.output = null;
    }
}
