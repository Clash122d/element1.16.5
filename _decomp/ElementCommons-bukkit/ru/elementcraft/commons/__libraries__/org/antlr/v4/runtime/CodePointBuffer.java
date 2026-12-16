// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime;

import java.nio.IntBuffer;
import java.nio.CharBuffer;
import java.nio.ByteBuffer;

public class CodePointBuffer
{
    private final Type type;
    private final ByteBuffer byteBuffer;
    private final CharBuffer charBuffer;
    private final IntBuffer intBuffer;
    
    private CodePointBuffer(final Type type, final ByteBuffer byteBuffer, final CharBuffer charBuffer, final IntBuffer intBuffer) {
        this.type = type;
        this.byteBuffer = byteBuffer;
        this.charBuffer = charBuffer;
        this.intBuffer = intBuffer;
    }
    
    public static CodePointBuffer withBytes(final ByteBuffer byteBuffer) {
        return new CodePointBuffer(Type.BYTE, byteBuffer, null, null);
    }
    
    public static CodePointBuffer withChars(final CharBuffer charBuffer) {
        return new CodePointBuffer(Type.CHAR, null, charBuffer, null);
    }
    
    public static CodePointBuffer withInts(final IntBuffer intBuffer) {
        return new CodePointBuffer(Type.INT, null, null, intBuffer);
    }
    
    public int position() {
        switch (this.type) {
            case BYTE: {
                return this.byteBuffer.position();
            }
            case CHAR: {
                return this.charBuffer.position();
            }
            case INT: {
                return this.intBuffer.position();
            }
            default: {
                throw new UnsupportedOperationException("Not reached");
            }
        }
    }
    
    public void position(final int newPosition) {
        switch (this.type) {
            case BYTE: {
                this.byteBuffer.position();
                break;
            }
            case CHAR: {
                this.charBuffer.position();
                break;
            }
            case INT: {
                this.intBuffer.position();
                break;
            }
        }
    }
    
    public int remaining() {
        switch (this.type) {
            case BYTE: {
                return this.byteBuffer.remaining();
            }
            case CHAR: {
                return this.charBuffer.remaining();
            }
            case INT: {
                return this.intBuffer.remaining();
            }
            default: {
                throw new UnsupportedOperationException("Not reached");
            }
        }
    }
    
    public int get(final int offset) {
        switch (this.type) {
            case BYTE: {
                return this.byteBuffer.get(offset);
            }
            case CHAR: {
                return this.charBuffer.get(offset);
            }
            case INT: {
                return this.intBuffer.get(offset);
            }
            default: {
                throw new UnsupportedOperationException("Not reached");
            }
        }
    }
    
    Type getType() {
        return this.type;
    }
    
    int arrayOffset() {
        switch (this.type) {
            case BYTE: {
                return this.byteBuffer.arrayOffset();
            }
            case CHAR: {
                return this.charBuffer.arrayOffset();
            }
            case INT: {
                return this.intBuffer.arrayOffset();
            }
            default: {
                throw new UnsupportedOperationException("Not reached");
            }
        }
    }
    
    byte[] byteArray() {
        assert this.type == Type.BYTE;
        return this.byteBuffer.array();
    }
    
    char[] charArray() {
        assert this.type == Type.CHAR;
        return this.charBuffer.array();
    }
    
    int[] intArray() {
        assert this.type == Type.INT;
        return this.intBuffer.array();
    }
    
    public static Builder builder(final int initialBufferSize) {
        return new Builder(initialBufferSize);
    }
    
    public enum Type
    {
        BYTE, 
        CHAR, 
        INT;
    }
    
    public static class Builder
    {
        private Type type;
        private ByteBuffer byteBuffer;
        private CharBuffer charBuffer;
        private IntBuffer intBuffer;
        private int prevHighSurrogate;
        
        private Builder(final int initialBufferSize) {
            this.type = Type.BYTE;
            this.byteBuffer = ByteBuffer.allocate(initialBufferSize);
            this.charBuffer = null;
            this.intBuffer = null;
            this.prevHighSurrogate = -1;
        }
        
        Type getType() {
            return this.type;
        }
        
        ByteBuffer getByteBuffer() {
            return this.byteBuffer;
        }
        
        CharBuffer getCharBuffer() {
            return this.charBuffer;
        }
        
        IntBuffer getIntBuffer() {
            return this.intBuffer;
        }
        
        public CodePointBuffer build() {
            switch (this.type) {
                case BYTE: {
                    this.byteBuffer.flip();
                    break;
                }
                case CHAR: {
                    this.charBuffer.flip();
                    break;
                }
                case INT: {
                    this.intBuffer.flip();
                    break;
                }
            }
            return new CodePointBuffer(this.type, this.byteBuffer, this.charBuffer, this.intBuffer, null);
        }
        
        private static int roundUpToNextPowerOfTwo(final int i) {
            final int nextPowerOfTwo = 32 - Integer.numberOfLeadingZeros(i - 1);
            return (int)Math.pow(2.0, nextPowerOfTwo);
        }
        
        public void ensureRemaining(final int remainingNeeded) {
            switch (this.type) {
                case BYTE: {
                    if (this.byteBuffer.remaining() < remainingNeeded) {
                        final int newCapacity = roundUpToNextPowerOfTwo(this.byteBuffer.capacity() + remainingNeeded);
                        final ByteBuffer newBuffer = ByteBuffer.allocate(newCapacity);
                        this.byteBuffer.flip();
                        newBuffer.put(this.byteBuffer);
                        this.byteBuffer = newBuffer;
                        break;
                    }
                    break;
                }
                case CHAR: {
                    if (this.charBuffer.remaining() < remainingNeeded) {
                        final int newCapacity = roundUpToNextPowerOfTwo(this.charBuffer.capacity() + remainingNeeded);
                        final CharBuffer newBuffer2 = CharBuffer.allocate(newCapacity);
                        this.charBuffer.flip();
                        newBuffer2.put(this.charBuffer);
                        this.charBuffer = newBuffer2;
                        break;
                    }
                    break;
                }
                case INT: {
                    if (this.intBuffer.remaining() < remainingNeeded) {
                        final int newCapacity = roundUpToNextPowerOfTwo(this.intBuffer.capacity() + remainingNeeded);
                        final IntBuffer newBuffer3 = IntBuffer.allocate(newCapacity);
                        this.intBuffer.flip();
                        newBuffer3.put(this.intBuffer);
                        this.intBuffer = newBuffer3;
                        break;
                    }
                    break;
                }
            }
        }
        
        public void append(final CharBuffer utf16In) {
            this.ensureRemaining(utf16In.remaining());
            if (utf16In.hasArray()) {
                this.appendArray(utf16In);
                return;
            }
            throw new UnsupportedOperationException("TODO");
        }
        
        private void appendArray(final CharBuffer utf16In) {
            assert utf16In.hasArray();
            switch (this.type) {
                case BYTE: {
                    this.appendArrayByte(utf16In);
                    break;
                }
                case CHAR: {
                    this.appendArrayChar(utf16In);
                    break;
                }
                case INT: {
                    this.appendArrayInt(utf16In);
                    break;
                }
            }
        }
        
        private void appendArrayByte(final CharBuffer utf16In) {
            assert this.prevHighSurrogate == -1;
            final char[] in = utf16In.array();
            int inOffset = utf16In.arrayOffset() + utf16In.position();
            final int inLimit = utf16In.arrayOffset() + utf16In.limit();
            final byte[] outByte = this.byteBuffer.array();
            int outOffset = this.byteBuffer.arrayOffset() + this.byteBuffer.position();
            while (inOffset < inLimit) {
                final char c = in[inOffset];
                if (c <= '\u00ff') {
                    outByte[outOffset] = (byte)(c & '\u00ff');
                    ++inOffset;
                    ++outOffset;
                }
                else {
                    utf16In.position();
                    this.byteBuffer.position();
                    if (!Character.isHighSurrogate(c)) {
                        this.byteToCharBuffer(utf16In.remaining());
                        this.appendArrayChar(utf16In);
                        return;
                    }
                    this.byteToIntBuffer(utf16In.remaining());
                    this.appendArrayInt(utf16In);
                    return;
                }
            }
            utf16In.position();
            this.byteBuffer.position();
        }
        
        private void appendArrayChar(final CharBuffer utf16In) {
            assert this.prevHighSurrogate == -1;
            final char[] in = utf16In.array();
            int inOffset = utf16In.arrayOffset() + utf16In.position();
            final int inLimit = utf16In.arrayOffset() + utf16In.limit();
            final char[] outChar = this.charBuffer.array();
            for (int outOffset = this.charBuffer.arrayOffset() + this.charBuffer.position(); inOffset < inLimit; ++inOffset, ++outOffset) {
                final char c = in[inOffset];
                if (Character.isHighSurrogate(c)) {
                    utf16In.position();
                    this.charBuffer.position();
                    this.charToIntBuffer(utf16In.remaining());
                    this.appendArrayInt(utf16In);
                    return;
                }
                outChar[outOffset] = c;
            }
            utf16In.position();
            this.charBuffer.position();
        }
        
        private void appendArrayInt(final CharBuffer utf16In) {
            final char[] in = utf16In.array();
            int inOffset = utf16In.arrayOffset() + utf16In.position();
            final int inLimit = utf16In.arrayOffset() + utf16In.limit();
            final int[] outInt = this.intBuffer.array();
            int outOffset = this.intBuffer.arrayOffset() + this.intBuffer.position();
            while (inOffset < inLimit) {
                final char c = in[inOffset];
                ++inOffset;
                if (this.prevHighSurrogate != -1) {
                    if (Character.isLowSurrogate(c)) {
                        outInt[outOffset] = Character.toCodePoint((char)this.prevHighSurrogate, c);
                        ++outOffset;
                        this.prevHighSurrogate = -1;
                    }
                    else {
                        outInt[outOffset] = this.prevHighSurrogate;
                        ++outOffset;
                        if (Character.isHighSurrogate(c)) {
                            this.prevHighSurrogate = (c & '\uffff');
                        }
                        else {
                            outInt[outOffset] = (c & '\uffff');
                            ++outOffset;
                            this.prevHighSurrogate = -1;
                        }
                    }
                }
                else if (Character.isHighSurrogate(c)) {
                    this.prevHighSurrogate = (c & '\uffff');
                }
                else {
                    outInt[outOffset] = (c & '\uffff');
                    ++outOffset;
                }
            }
            if (this.prevHighSurrogate != -1) {
                outInt[outOffset] = (this.prevHighSurrogate & 0xFFFF);
                ++outOffset;
            }
            utf16In.position();
            this.intBuffer.position();
        }
        
        private void byteToCharBuffer(final int toAppend) {
            this.byteBuffer.flip();
            final CharBuffer newBuffer = CharBuffer.allocate(Math.max(this.byteBuffer.remaining() + toAppend, this.byteBuffer.capacity() / 2));
            while (this.byteBuffer.hasRemaining()) {
                newBuffer.put((char)(this.byteBuffer.get() & 0xFF));
            }
            this.type = Type.CHAR;
            this.byteBuffer = null;
            this.charBuffer = newBuffer;
        }
        
        private void byteToIntBuffer(final int toAppend) {
            this.byteBuffer.flip();
            final IntBuffer newBuffer = IntBuffer.allocate(Math.max(this.byteBuffer.remaining() + toAppend, this.byteBuffer.capacity() / 4));
            while (this.byteBuffer.hasRemaining()) {
                newBuffer.put(this.byteBuffer.get() & 0xFF);
            }
            this.type = Type.INT;
            this.byteBuffer = null;
            this.intBuffer = newBuffer;
        }
        
        private void charToIntBuffer(final int toAppend) {
            this.charBuffer.flip();
            final IntBuffer newBuffer = IntBuffer.allocate(Math.max(this.charBuffer.remaining() + toAppend, this.charBuffer.capacity() / 2));
            while (this.charBuffer.hasRemaining()) {
                newBuffer.put(this.charBuffer.get() & '\uffff');
            }
            this.type = Type.INT;
            this.charBuffer = null;
            this.intBuffer = newBuffer;
        }
    }
}
