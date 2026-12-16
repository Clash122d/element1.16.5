// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdfparser;

import java.io.IOException;
import java.io.Closeable;

interface SequentialSource extends Closeable
{
    int read() throws IOException;
    
    int read(final byte[] p0) throws IOException;
    
    int read(final byte[] p0, final int p1, final int p2) throws IOException;
    
    long getPosition() throws IOException;
    
    int peek() throws IOException;
    
    void unread(final int p0) throws IOException;
    
    void unread(final byte[] p0) throws IOException;
    
    void unread(final byte[] p0, final int p1, final int p2) throws IOException;
    
    byte[] readFully(final int p0) throws IOException;
    
    boolean isEOF() throws IOException;
}
