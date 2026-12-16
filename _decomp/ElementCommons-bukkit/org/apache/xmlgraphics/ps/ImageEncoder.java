// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps;

import java.io.IOException;
import java.io.OutputStream;

public interface ImageEncoder
{
    void writeTo(final OutputStream p0) throws IOException;
    
    String getImplicitFilter();
}
