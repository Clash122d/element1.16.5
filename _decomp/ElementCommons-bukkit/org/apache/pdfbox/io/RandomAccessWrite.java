// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.io;

import java.io.IOException;
import java.io.Closeable;

public interface RandomAccessWrite extends Closeable
{
    void write(final int p0) throws IOException;
    
    void write(final byte[] p0) throws IOException;
    
    void write(final byte[] p0, final int p1, final int p2) throws IOException;
    
    void clear() throws IOException;
}
