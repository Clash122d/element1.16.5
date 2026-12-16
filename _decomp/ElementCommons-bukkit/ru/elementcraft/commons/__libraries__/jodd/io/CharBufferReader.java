// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.io;

import java.nio.CharBuffer;
import java.io.Reader;

public class CharBufferReader extends Reader
{
    private final CharBuffer charBuffer;
    
    public CharBufferReader(final CharBuffer charBuffer) {
        this.charBuffer = charBuffer.duplicate();
    }
    
    @Override
    public int read(final char[] chars, final int offset, final int length) {
        final int read = Math.min(this.charBuffer.remaining(), length);
        this.charBuffer.get(chars, offset, read);
        return read;
    }
    
    @Override
    public int read() {
        return (this.charBuffer.position() < this.charBuffer.limit()) ? this.charBuffer.get() : -1;
    }
    
    @Override
    public void close() {
    }
}
