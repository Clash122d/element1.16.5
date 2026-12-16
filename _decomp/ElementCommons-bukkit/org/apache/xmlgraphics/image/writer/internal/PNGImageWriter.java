// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.writer.internal;

import org.apache.xmlgraphics.image.codec.png.PNGEncodeParam;
import org.apache.xmlgraphics.image.codec.png.PNGImageEncoder;
import java.io.IOException;
import org.apache.xmlgraphics.image.writer.ImageWriterParams;
import java.io.OutputStream;
import java.awt.image.RenderedImage;
import org.apache.xmlgraphics.image.writer.AbstractImageWriter;

public class PNGImageWriter extends AbstractImageWriter
{
    @Override
    public void writeImage(final RenderedImage image, final OutputStream out) throws IOException {
        this.writeImage(image, out, null);
    }
    
    @Override
    public void writeImage(final RenderedImage image, final OutputStream out, final ImageWriterParams params) throws IOException {
        final PNGImageEncoder encoder = new PNGImageEncoder(out, null);
        encoder.encode(image);
    }
    
    @Override
    public String getMIMEType() {
        return "image/png";
    }
}
