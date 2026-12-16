// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.writer;

import java.io.IOException;
import java.awt.image.RenderedImage;

public interface MultiImageWriter
{
    void writeImage(final RenderedImage p0, final ImageWriterParams p1) throws IOException;
    
    void close() throws IOException;
}
