// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.stream;

import java.io.IOException;
import com.twelvemonkeys.lang.Validate;
import javax.imageio.stream.ImageInputStream;
import javax.imageio.stream.ImageInputStreamImpl;

public final class SubImageInputStream extends ImageInputStreamImpl
{
    private final ImageInputStream stream;
    private final long startPos;
    private final long length;
    
    public SubImageInputStream(final ImageInputStream stream, final long n) throws IOException {
        Validate.notNull(stream, "stream");
        Validate.isTrue(n >= 0L, n, "length < 0: %d");
        this.stream = stream;
        this.startPos = stream.getStreamPosition();
        this.length = n;
    }
    
    @Override
    public int read() throws IOException {
        if (this.streamPos >= this.length) {
            return -1;
        }
        final int read = this.stream.read();
        if (read >= 0) {
            ++this.streamPos;
        }
        return read;
    }
    
    @Override
    public int read(final byte[] array, final int n, final int n2) throws IOException {
        if (this.streamPos >= this.length) {
            return -1;
        }
        final int read = this.stream.read(array, n, (int)Math.min(n2, this.length - this.streamPos));
        if (read >= 0) {
            this.streamPos += read;
        }
        return read;
    }
    
    @Override
    public long length() {
        try {
            final long length = this.stream.length();
            return (length < 0L) ? -1L : Math.min(length - this.startPos, this.length);
        }
        catch (final IOException ex) {
            return -1L;
        }
    }
    
    @Override
    public void seek(final long streamPos) throws IOException {
        if (streamPos < this.getFlushedPosition()) {
            throw new IndexOutOfBoundsException("pos < flushedPosition");
        }
        this.stream.seek(this.startPos + streamPos);
        this.streamPos = streamPos;
    }
    
    @Override
    protected void finalize() {
    }
}
