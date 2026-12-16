// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp;

import java.io.EOFException;
import java.io.IOException;
import com.twelvemonkeys.lang.Validate;
import javax.imageio.stream.ImageInputStream;

public final class LSBBitReader
{
    private final ImageInputStream imageInput;
    private int bitOffset;
    private long streamPosition;
    private long buffer;
    
    public LSBBitReader(final ImageInputStream imageInputStream) {
        this.bitOffset = 64;
        this.streamPosition = -1L;
        this.imageInput = Validate.notNull(imageInputStream);
    }
    
    public long readBits(final int n) throws IOException {
        return this.readBits(n, false);
    }
    
    public long peekBits(final int n) throws IOException {
        if (n > 56) {
            throw new IllegalArgumentException("Tried peeking over 56");
        }
        return this.readBits(n, true);
    }
    
    private long readBits(final int n, final boolean b) throws IOException {
        if (n <= 56) {
            if (this.streamPosition != this.imageInput.getStreamPosition()) {
                this.resetBuffer();
            }
            final long n2 = this.buffer >>> this.bitOffset & (1L << n) - 1L;
            if (!b) {
                this.bitOffset += n;
                if (this.bitOffset >= 8) {
                    this.refillBuffer();
                }
            }
            return n2;
        }
        return this.readBits(n - 56) << 56 | this.readBits(56);
    }
    
    private void refillBuffer() throws IOException {
        this.imageInput.readLong();
        while (this.bitOffset >= 8) {
            try {
                this.buffer = ((long)this.imageInput.readByte() << 56 | this.buffer >>> 8);
                ++this.streamPosition;
            }
            catch (final EOFException ex) {
                this.imageInput.seek(this.streamPosition);
                return;
            }
            this.bitOffset -= 8;
        }
        this.imageInput.seek(this.streamPosition);
    }
    
    private void resetBuffer() throws IOException {
        final long streamPosition = this.imageInput.getStreamPosition();
        try {
            this.buffer = this.imageInput.readLong();
            this.bitOffset = 0;
            this.streamPosition = streamPosition;
            this.imageInput.seek(streamPosition);
        }
        catch (final EOFException ex) {
            this.streamPosition = streamPosition - 8L;
            this.bitOffset = 64;
            this.refillBuffer();
        }
    }
    
    public int readBit() throws IOException {
        return (int)this.readBits(1);
    }
}
