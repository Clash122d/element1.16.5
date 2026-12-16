// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.writer;

import java.io.IOException;
import java.io.OutputStream;
import java.awt.image.RenderedImage;

public interface ImageWriter
{
    void writeImage(final RenderedImage p0, final OutputStream p1) throws IOException;
    
    void writeImage(final RenderedImage p0, final OutputStream p1, final ImageWriterParams p2) throws IOException;
    
    String getMIMEType();
    
    boolean isFunctional();
    
    boolean supportsMultiImageWriter();
    
    MultiImageWriter createMultiImageWriter(final OutputStream p0) throws IOException;
}
