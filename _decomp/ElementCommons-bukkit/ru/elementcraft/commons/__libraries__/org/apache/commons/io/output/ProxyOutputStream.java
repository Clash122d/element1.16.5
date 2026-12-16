// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.io.output;

import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.io.IOUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.io.FilterOutputStream;

public class ProxyOutputStream extends FilterOutputStream
{
    public ProxyOutputStream(final OutputStream proxy) {
        super(proxy);
    }
    
    @Override
    public void write(final int idx) throws IOException {
        try {
            this.beforeWrite(1);
            this.out.write(idx);
            this.afterWrite(1);
        }
        catch (final IOException e) {
            this.handleIOException(e);
        }
    }
    
    @Override
    public void write(final byte[] bts) throws IOException {
        try {
            final int len = IOUtils.length(bts);
            this.beforeWrite(len);
            this.out.write(bts);
            this.afterWrite(len);
        }
        catch (final IOException e) {
            this.handleIOException(e);
        }
    }
    
    @Override
    public void write(final byte[] bts, final int st, final int end) throws IOException {
        try {
            this.beforeWrite(end);
            this.out.write(bts, st, end);
            this.afterWrite(end);
        }
        catch (final IOException e) {
            this.handleIOException(e);
        }
    }
    
    @Override
    public void flush() throws IOException {
        try {
            this.out.flush();
        }
        catch (final IOException e) {
            this.handleIOException(e);
        }
    }
    
    @Override
    public void close() throws IOException {
        IOUtils.close(this.out, this::handleIOException);
    }
    
    protected void beforeWrite(final int n) throws IOException {
    }
    
    protected void afterWrite(final int n) throws IOException {
    }
    
    protected void handleIOException(final IOException e) throws IOException {
        throw e;
    }
}
