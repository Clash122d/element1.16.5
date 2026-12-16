// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.io;

import java.io.OutputStream;
import java.io.IOException;

public interface TempResourceResolver
{
    Resource getResource(final String p0) throws IOException;
    
    OutputStream getOutputStream(final String p0) throws IOException;
}
