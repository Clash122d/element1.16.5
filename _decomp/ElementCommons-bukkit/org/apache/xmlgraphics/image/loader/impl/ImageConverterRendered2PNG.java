// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import org.apache.xmlgraphics.image.loader.ImageFlavor;
import java.io.IOException;
import org.apache.xmlgraphics.image.writer.ImageWriter;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import org.apache.xmlgraphics.image.writer.ImageWriterParams;
import ru.elementcraft.commons.__libraries__.org.apache.commons.io.output.ByteArrayOutputStream;
import org.apache.xmlgraphics.image.loader.ImageException;
import org.apache.xmlgraphics.image.writer.ImageWriterRegistry;
import java.util.Map;
import org.apache.xmlgraphics.image.loader.Image;

public class ImageConverterRendered2PNG extends AbstractImageConverter
{
    @Override
    public Image convert(final Image src, final Map hints) throws ImageException, IOException {
        this.checkSourceFlavor(src);
        assert src instanceof ImageRendered;
        final ImageRendered rendered = (ImageRendered)src;
        final ImageWriter writer = ImageWriterRegistry.getInstance().getWriterFor("image/png");
        if (writer == null) {
            throw new ImageException("Cannot convert image to PNG. No suitable ImageWriter found.");
        }
        final ByteArrayOutputStream baout = new ByteArrayOutputStream();
        final ImageWriterParams params = new ImageWriterParams();
        params.setResolution((int)Math.round(src.getSize().getDpiHorizontal()));
        writer.writeImage(rendered.getRenderedImage(), baout, params);
        return new ImageRawStream(src.getInfo(), this.getTargetFlavor(), new ByteArrayInputStream(baout.toByteArray()));
    }
    
    @Override
    public ImageFlavor getSourceFlavor() {
        return ImageFlavor.RENDERED_IMAGE;
    }
    
    @Override
    public ImageFlavor getTargetFlavor() {
        return ImageFlavor.RAW_PNG;
    }
}
