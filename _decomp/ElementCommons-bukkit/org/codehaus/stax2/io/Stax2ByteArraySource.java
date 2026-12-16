// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.io;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

public class Stax2ByteArraySource extends Stax2BlockSource
{
    private static final String DEFAULT_ENCODING = "UTF-8";
    final byte[] mBuffer;
    final int mStart;
    final int mLength;
    
    public Stax2ByteArraySource(final byte[] buf, final int start, final int len) {
        this.mBuffer = buf;
        this.mStart = start;
        this.mLength = len;
    }
    
    @Override
    public Reader constructReader() throws IOException {
        String enc = this.getEncoding();
        final InputStream in = this.constructInputStream();
        if (enc == null || enc.length() == 0) {
            enc = "UTF-8";
        }
        return new InputStreamReader(in, enc);
    }
    
    @Override
    public InputStream constructInputStream() throws IOException {
        return new ByteArrayInputStream(this.mBuffer, this.mStart, this.mLength);
    }
    
    public byte[] getBuffer() {
        return this.mBuffer;
    }
    
    public int getBufferStart() {
        return this.mStart;
    }
    
    public int getBufferLength() {
        return this.mLength;
    }
    
    public int getBufferEnd() {
        int end = this.mStart;
        if (this.mLength > 0) {
            end += this.mLength;
        }
        return end;
    }
}
