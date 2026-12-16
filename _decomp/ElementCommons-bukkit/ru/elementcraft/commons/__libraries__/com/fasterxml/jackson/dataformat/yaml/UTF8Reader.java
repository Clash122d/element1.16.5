// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.dataformat.yaml;

import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.io.Reader;

public final class UTF8Reader extends Reader
{
    private static final int DEFAULT_BUFFER_SIZE = 8000;
    protected static final ThreadLocal<SoftReference<byte[][]>> _bufferRecycler;
    protected final byte[][] _bufferHolder;
    private InputStream _inputSource;
    private final boolean _autoClose;
    protected byte[] _inputBuffer;
    protected int _inputPtr;
    protected int _inputEnd;
    protected int _surrogate;
    int _charCount;
    int _byteCount;
    private char[] _tmpBuffer;
    
    public UTF8Reader(final InputStream in, final boolean autoClose) {
        super((in == null) ? new Object() : in);
        this._surrogate = -1;
        this._charCount = 0;
        this._byteCount = 0;
        this._tmpBuffer = null;
        this._inputSource = in;
        this._bufferHolder = _findBufferHolder();
        byte[] buffer = this._bufferHolder[0];
        if (buffer == null) {
            buffer = new byte[8000];
        }
        else {
            this._bufferHolder[0] = null;
        }
        this._inputBuffer = buffer;
        this._inputPtr = 0;
        this._inputEnd = 0;
        this._autoClose = autoClose;
    }
    
    public UTF8Reader(final byte[] buf, final int ptr, final int len, final boolean autoClose) {
        super(new Object());
        this._surrogate = -1;
        this._charCount = 0;
        this._byteCount = 0;
        this._tmpBuffer = null;
        this._inputSource = null;
        this._inputBuffer = buf;
        this._inputPtr = ptr;
        this._inputEnd = ptr + len;
        this._autoClose = autoClose;
        this._bufferHolder = null;
    }
    
    private static byte[][] _findBufferHolder() {
        byte[][] bufs = null;
        final SoftReference<byte[][]> ref = UTF8Reader._bufferRecycler.get();
        if (ref != null) {
            bufs = ref.get();
        }
        if (bufs == null) {
            bufs = new byte[][] { null };
            UTF8Reader._bufferRecycler.set(new SoftReference<byte[][]>(bufs));
        }
        return bufs;
    }
    
    protected final boolean canModifyBuffer() {
        return this._bufferHolder != null;
    }
    
    @Override
    public void close() throws IOException {
        final InputStream in = this._inputSource;
        if (in != null) {
            this._inputSource = null;
            if (this._autoClose) {
                in.close();
            }
        }
        this.freeBuffers();
    }
    
    @Override
    public int read() throws IOException {
        if (this._tmpBuffer == null) {
            this._tmpBuffer = new char[1];
        }
        if (this.read(this._tmpBuffer, 0, 1) < 1) {
            return -1;
        }
        return this._tmpBuffer[0];
    }
    
    @Override
    public int read(final char[] cbuf) throws IOException {
        return this.read(cbuf, 0, cbuf.length);
    }
    
    @Override
    public int read(final char[] cbuf, final int start, int len) throws IOException {
        if (this._inputBuffer == null) {
            return -1;
        }
        len += start;
        int outPtr = start;
        if (this._surrogate >= 0) {
            cbuf[outPtr++] = (char)this._surrogate;
            this._surrogate = -1;
            if (this._inputPtr >= this._inputEnd) {
                ++this._charCount;
                return 1;
            }
        }
        else {
            final int left = this._inputEnd - this._inputPtr;
            if (left < 4 && (left < 1 || this._inputBuffer[this._inputPtr] < 0) && !this.loadMore(left)) {
                return -1;
            }
        }
        final byte[] buf = this._inputBuffer;
        int inPtr = this._inputPtr;
        final int inBufLen = this._inputEnd;
        while (outPtr < len) {
            int c = buf[inPtr++];
            Label_0231: {
                if (c >= 0) {
                    cbuf[outPtr++] = (char)c;
                    final int outMax = len - outPtr;
                    final int inMax = inBufLen - inPtr;
                    final int inEnd = inPtr + ((inMax < outMax) ? inMax : outMax);
                    while (inPtr < inEnd) {
                        c = buf[inPtr++];
                        if (c < 0) {
                            break Label_0231;
                        }
                        cbuf[outPtr++] = (char)c;
                    }
                    break;
                }
            }
            int needed;
            if ((c & 0xE0) == 0xC0) {
                c &= 0x1F;
                needed = 1;
            }
            else if ((c & 0xF0) == 0xE0) {
                c &= 0xF;
                needed = 2;
            }
            else if ((c & 0xF8) == 0xF0) {
                c &= 0xF;
                needed = 3;
            }
            else {
                this.reportInvalidInitial(c & 0xFF, outPtr - start);
                needed = 1;
            }
            if (inBufLen - inPtr < needed) {
                --inPtr;
                break;
            }
            int d = buf[inPtr++];
            if ((d & 0xC0) != 0x80) {
                this.reportInvalidOther(d & 0xFF, outPtr - start);
            }
            c = (c << 6 | (d & 0x3F));
            if (needed > 1) {
                d = buf[inPtr++];
                if ((d & 0xC0) != 0x80) {
                    this.reportInvalidOther(d & 0xFF, outPtr - start);
                }
                c = (c << 6 | (d & 0x3F));
                if (needed > 2) {
                    d = buf[inPtr++];
                    if ((d & 0xC0) != 0x80) {
                        this.reportInvalidOther(d & 0xFF, outPtr - start);
                    }
                    c = (c << 6 | (d & 0x3F));
                    c -= 65536;
                    cbuf[outPtr++] = (char)(55296 + (c >> 10));
                    c = (0xDC00 | (c & 0x3FF));
                    if (outPtr >= len) {
                        this._surrogate = c;
                        break;
                    }
                }
            }
            cbuf[outPtr++] = (char)c;
            if (inPtr >= inBufLen) {
                break;
            }
        }
        this._inputPtr = inPtr;
        final int actualLen = outPtr - start;
        this._charCount += actualLen;
        return actualLen;
    }
    
    protected final InputStream getStream() {
        return this._inputSource;
    }
    
    protected final int readBytes() throws IOException {
        this._inputPtr = 0;
        this._inputEnd = 0;
        if (this._inputSource != null) {
            final int count = this._inputSource.read(this._inputBuffer, 0, this._inputBuffer.length);
            if (count > 0) {
                this._inputEnd = count;
            }
            return count;
        }
        return -1;
    }
    
    protected final int readBytesAt(final int offset) throws IOException {
        if (this._inputSource != null) {
            final int count = this._inputSource.read(this._inputBuffer, offset, this._inputBuffer.length - offset);
            if (count > 0) {
                this._inputEnd += count;
            }
            return count;
        }
        return -1;
    }
    
    public final void freeBuffers() {
        if (this._bufferHolder != null) {
            final byte[] buf = this._inputBuffer;
            if (buf != null) {
                this._inputBuffer = null;
                this._bufferHolder[0] = buf;
            }
        }
    }
    
    private void reportInvalidInitial(final int mask, final int offset) throws IOException {
        final int bytePos = this._byteCount + this._inputPtr - 1;
        final int charPos = this._charCount + offset + 1;
        throw new CharConversionException("Invalid UTF-8 start byte 0x" + Integer.toHexString(mask) + " (at char #" + charPos + ", byte #" + bytePos + ")");
    }
    
    private void reportInvalidOther(final int mask, final int offset) throws IOException {
        final int bytePos = this._byteCount + this._inputPtr - 1;
        final int charPos = this._charCount + offset;
        throw new CharConversionException("Invalid UTF-8 middle byte 0x" + Integer.toHexString(mask) + " (at char #" + charPos + ", byte #" + bytePos + ")");
    }
    
    private void reportUnexpectedEOF(final int gotBytes, final int needed) throws IOException {
        final int bytePos = this._byteCount + gotBytes;
        final int charPos = this._charCount;
        throw new CharConversionException("Unexpected EOF in the middle of a multi-byte char: got " + gotBytes + ", needed " + needed + ", at char #" + charPos + ", byte #" + bytePos + ")");
    }
    
    private boolean loadMore(final int available) throws IOException {
        this._byteCount += this._inputEnd - available;
        if (available > 0) {
            if (this._inputPtr > 0) {
                if (!this.canModifyBuffer() && this._inputSource == null) {
                    throw new IOException(String.format("End-of-input after first %d byte(s) of a UTF-8 character: needed at least one more", available));
                }
                for (int i = 0; i < available; ++i) {
                    this._inputBuffer[i] = this._inputBuffer[this._inputPtr + i];
                }
                this._inputPtr = 0;
                this._inputEnd = available;
            }
        }
        else {
            final int count = this.readBytes();
            if (count < 1) {
                this.freeBuffers();
                if (count < 0) {
                    return false;
                }
                this.reportStrangeStream();
            }
        }
        final int c = this._inputBuffer[this._inputPtr];
        if (c >= 0) {
            return true;
        }
        int needed;
        if ((c & 0xE0) == 0xC0) {
            needed = 2;
        }
        else if ((c & 0xF0) == 0xE0) {
            needed = 3;
        }
        else {
            if ((c & 0xF8) != 0xF0) {
                return true;
            }
            needed = 4;
        }
        while (this._inputPtr + needed > this._inputEnd) {
            final int count2 = this.readBytesAt(this._inputEnd);
            if (count2 < 1) {
                if (count2 < 0) {
                    this.freeBuffers();
                    this.reportUnexpectedEOF(this._inputEnd, needed);
                }
                this.reportStrangeStream();
            }
        }
        return true;
    }
    
    protected void reportBounds(final char[] cbuf, final int start, final int len) throws IOException {
        throw new ArrayIndexOutOfBoundsException("read(buf," + start + "," + len + "), cbuf[" + cbuf.length + "]");
    }
    
    protected void reportStrangeStream() throws IOException {
        throw new IOException("Strange I/O stream, returned 0 bytes on read");
    }
    
    static {
        _bufferRecycler = new ThreadLocal<SoftReference<byte[][]>>();
    }
}
