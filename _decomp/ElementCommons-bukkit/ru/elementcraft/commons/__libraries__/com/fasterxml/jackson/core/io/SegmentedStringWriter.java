// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.TextBuffer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.BufferRecycler;
import java.io.Writer;

public final class SegmentedStringWriter extends Writer implements BufferRecycler.Gettable
{
    private final TextBuffer _buffer;
    
    public SegmentedStringWriter(final BufferRecycler br) {
        this._buffer = new TextBuffer(br);
    }
    
    @Override
    public BufferRecycler bufferRecycler() {
        return this._buffer.bufferRecycler();
    }
    
    @Override
    public Writer append(final char c) throws IOException {
        this.write(c);
        return this;
    }
    
    @Override
    public Writer append(final CharSequence csq) throws IOException {
        final String str = csq.toString();
        this._buffer.append(str, 0, str.length());
        return this;
    }
    
    @Override
    public Writer append(final CharSequence csq, final int start, final int end) throws IOException {
        final String str = csq.subSequence(start, end).toString();
        this._buffer.append(str, 0, str.length());
        return this;
    }
    
    @Override
    public void close() {
    }
    
    @Override
    public void flush() {
    }
    
    @Override
    public void write(final char[] cbuf) throws IOException {
        this._buffer.append(cbuf, 0, cbuf.length);
    }
    
    @Override
    public void write(final char[] cbuf, final int off, final int len) throws IOException {
        this._buffer.append(cbuf, off, len);
    }
    
    @Override
    public void write(final int c) throws IOException {
        this._buffer.append((char)c);
    }
    
    @Override
    public void write(final String str) throws IOException {
        this._buffer.append(str, 0, str.length());
    }
    
    @Override
    public void write(final String str, final int off, final int len) throws IOException {
        this._buffer.append(str, off, len);
    }
    
    public String getAndClear() throws IOException {
        final String result = this._buffer.contentsAsString();
        this._buffer.releaseBuffers();
        return result;
    }
}
