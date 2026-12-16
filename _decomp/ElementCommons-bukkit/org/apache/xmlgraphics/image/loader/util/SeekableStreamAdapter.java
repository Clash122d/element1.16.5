// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.util;

import java.io.IOException;
import javax.imageio.stream.ImageInputStream;
import org.apache.xmlgraphics.image.codec.util.SeekableStream;

public class SeekableStreamAdapter extends SeekableStream
{
    private ImageInputStream iin;
    
    public SeekableStreamAdapter(final ImageInputStream iin) {
        this.iin = iin;
    }
    
    @Override
    public long getFilePointer() throws IOException {
        return this.iin.getStreamPosition();
    }
    
    @Override
    public int read() throws IOException {
        return this.iin.read();
    }
    
    @Override
    public int read(final byte[] b, final int off, final int len) throws IOException {
        return this.iin.read(b, off, len);
    }
    
    @Override
    public void seek(final long pos) throws IOException {
        this.iin.seek(pos);
    }
    
    @Override
    public boolean canSeekBackwards() {
        return true;
    }
    
    @Override
    public int skipBytes(final int n) throws IOException {
        return this.iin.skipBytes(n);
    }
}
