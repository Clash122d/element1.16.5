// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.util.io;

import java.io.IOException;

public interface CharDecoder
{
    public static final int END_OF_STREAM = -1;
    
    int readChar() throws IOException;
    
    void dispose() throws IOException;
}
