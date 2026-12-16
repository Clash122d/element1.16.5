// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.io;

import java.io.Closeable;
import java.io.IOException;
import java.nio.CharBuffer;
import java.io.Flushable;
import java.io.Writer;

public class AppendableWriter extends Writer
{
    private final Appendable appendable;
    private final boolean flushable;
    private boolean closed;
    
    public AppendableWriter(final Appendable appendable) {
        this.appendable = appendable;
        this.flushable = (appendable instanceof Flushable);
        this.closed = false;
    }
    
    @Override
    public void write(final char[] cbuf, final int off, final int len) throws IOException {
        this.checkNotClosed();
        this.appendable.append(CharBuffer.wrap(cbuf), off, off + len);
    }
    
    @Override
    public void write(final int c) throws IOException {
        this.checkNotClosed();
        this.appendable.append((char)c);
    }
    
    @Override
    public Writer append(final char c) throws IOException {
        this.checkNotClosed();
        this.appendable.append(c);
        return this;
    }
    
    @Override
    public Writer append(final CharSequence csq, final int start, final int end) throws IOException {
        this.checkNotClosed();
        this.appendable.append(csq, start, end);
        return this;
    }
    
    @Override
    public Writer append(final CharSequence csq) throws IOException {
        this.checkNotClosed();
        this.appendable.append(csq);
        return this;
    }
    
    @Override
    public void write(final String str, final int off, final int len) throws IOException {
        this.checkNotClosed();
        this.appendable.append(str, off, off + len);
    }
    
    @Override
    public void write(final String str) throws IOException {
        this.appendable.append(str);
    }
    
    @Override
    public void write(final char[] cbuf) throws IOException {
        this.appendable.append(CharBuffer.wrap(cbuf));
    }
    
    @Override
    public void flush() throws IOException {
        this.checkNotClosed();
        if (this.flushable) {
            ((Flushable)this.appendable).flush();
        }
    }
    
    private void checkNotClosed() throws IOException {
        if (this.closed) {
            throw new IOException("Cannot write to closed writer " + this);
        }
    }
    
    @Override
    public void close() throws IOException {
        if (!this.closed) {
            this.flush();
            if (this.appendable instanceof Closeable) {
                ((Closeable)this.appendable).close();
            }
            this.closed = true;
        }
    }
}
