// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.io;

import java.io.IOException;
import java.io.Closeable;

public interface RandomAccessRead extends Closeable
{
    int read() throws IOException;
    
    int read(final byte[] p0) throws IOException;
    
    int read(final byte[] p0, final int p1, final int p2) throws IOException;
    
    long getPosition() throws IOException;
    
    void seek(final long p0) throws IOException;
    
    long length() throws IOException;
    
    boolean isClosed();
    
    int peek() throws IOException;
    
    void rewind(final int p0) throws IOException;
    
    byte[] readFully(final int p0) throws IOException;
    
    boolean isEOF() throws IOException;
    
    int available() throws IOException;
}
