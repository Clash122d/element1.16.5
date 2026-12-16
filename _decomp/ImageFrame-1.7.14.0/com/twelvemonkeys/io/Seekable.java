// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.IOException;

public interface Seekable
{
    long getStreamPosition() throws IOException;
    
    void seek(final long p0) throws IOException;
    
    void mark();
    
    void reset() throws IOException;
    
    void flushBefore(final long p0) throws IOException;
    
    void flush() throws IOException;
    
    long getFlushedPosition() throws IOException;
    
    boolean isCached();
    
    boolean isCachedMemory();
    
    boolean isCachedFile();
    
    void close() throws IOException;
}
