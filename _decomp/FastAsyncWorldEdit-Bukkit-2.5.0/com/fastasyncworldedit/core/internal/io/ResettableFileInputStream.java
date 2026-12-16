// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.internal.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.FileInputStream;
import java.nio.channels.FileChannel;
import java.io.FilterInputStream;

public class ResettableFileInputStream extends FilterInputStream
{
    private final FileChannel myFileChannel;
    private long mark;
    
    public ResettableFileInputStream(final FileInputStream fis) {
        super(fis);
        this.mark = 0L;
        this.myFileChannel = fis.getChannel();
    }
    
    @Override
    public boolean markSupported() {
        return true;
    }
    
    @Override
    public synchronized void mark(final int readlimit) {
        try {
            this.mark = this.myFileChannel.position();
        }
        catch (final IOException ex) {
            ex.printStackTrace();
            this.mark = -1L;
        }
    }
    
    @Override
    public synchronized void reset() throws IOException {
        if (this.mark == -1L) {
            throw new IOException("not marked");
        }
        this.myFileChannel.position(this.mark);
    }
}
