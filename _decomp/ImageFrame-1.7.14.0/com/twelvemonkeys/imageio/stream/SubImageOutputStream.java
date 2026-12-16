// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.stream;

import java.io.IOException;
import com.twelvemonkeys.lang.Validate;
import javax.imageio.stream.ImageOutputStream;
import javax.imageio.stream.ImageOutputStreamImpl;

public class SubImageOutputStream extends ImageOutputStreamImpl
{
    private final ImageOutputStream stream;
    private final long startPos;
    
    public SubImageOutputStream(final ImageOutputStream imageOutputStream) throws IOException {
        this.stream = Validate.notNull(imageOutputStream, "stream");
        this.startPos = imageOutputStream.getStreamPosition();
    }
    
    @Override
    public void seek(final long pos) throws IOException {
        super.seek(pos);
        this.stream.seek(this.startPos + pos);
    }
    
    @Override
    public void write(final int n) throws IOException {
        this.flushBits();
        this.stream.write(n);
        ++this.streamPos;
    }
    
    @Override
    public void write(final byte[] array, final int n, final int n2) throws IOException {
        this.flushBits();
        this.stream.write(array, n, n2);
        this.streamPos += n2;
    }
    
    @Override
    public int read() throws IOException {
        this.bitOffset = 0;
        ++this.streamPos;
        return this.stream.read();
    }
    
    @Override
    public int read(final byte[] array, final int n, final int n2) throws IOException {
        this.bitOffset = 0;
        final int read = this.stream.read(array, n, n2);
        this.streamPos += read;
        return read;
    }
    
    @Override
    public boolean isCached() {
        return this.stream.isCached();
    }
    
    @Override
    public boolean isCachedMemory() {
        return this.stream.isCachedMemory();
    }
    
    @Override
    public boolean isCachedFile() {
        return this.stream.isCachedFile();
    }
}
