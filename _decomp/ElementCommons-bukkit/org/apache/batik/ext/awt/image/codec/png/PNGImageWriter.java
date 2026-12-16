// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.ext.awt.image.codec.png;

import java.io.IOException;
import org.apache.batik.ext.awt.image.spi.ImageWriterParams;
import java.io.OutputStream;
import java.awt.image.RenderedImage;
import org.apache.batik.ext.awt.image.spi.ImageWriter;

public class PNGImageWriter implements ImageWriter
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
