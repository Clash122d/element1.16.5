// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.io;

import java.io.OutputStream;
import java.io.IOException;
import java.net.URI;

public interface ResourceResolver
{
    Resource getResource(final URI p0) throws IOException;
    
    OutputStream getOutputStream(final URI p0) throws IOException;
}
