// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util;

import java.io.IOException;
import java.io.Writer;
import java.io.OutputStream;

public class WriterOutputStream extends OutputStream
{
    private Writer writer;
    private String encoding;
    
    public WriterOutputStream(final Writer writer) {
        this(writer, null);
    }
    
    public WriterOutputStream(final Writer writer, final String encoding) {
        this.writer = writer;
        this.encoding = encoding;
    }
    
    @Override
    public void close() throws IOException {
        this.writer.close();
    }
    
    @Override
    public void flush() throws IOException {
        this.writer.flush();
    }
    
    @Override
    public void write(final byte[] buf, final int offset, final int length) throws IOException {
        if (this.encoding != null) {
            this.writer.write(new String(buf, offset, length, this.encoding));
        }
        else {
            this.writer.write(new String(buf, offset, length, "UTF-8"));
        }
    }
    
    @Override
    public void write(final byte[] buf) throws IOException {
        this.write(buf, 0, buf.length);
    }
    
    @Override
    public void write(final int b) throws IOException {
        this.write(new byte[] { (byte)b });
    }
}
