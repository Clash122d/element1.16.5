// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import org.apache.xmlgraphics.image.loader.ImageFlavor;
import java.util.Map;
import org.apache.xmlgraphics.image.loader.Image;

public class ImageConverterBuffered2Rendered extends AbstractImageConverter
{
    @Override
    public Image convert(final Image src, final Map hints) {
        this.checkSourceFlavor(src);
        assert src instanceof ImageBuffered;
        final ImageBuffered buffered = (ImageBuffered)src;
        return new ImageRendered(buffered.getInfo(), buffered.getRenderedImage(), buffered.getTransparentColor());
    }
    
    @Override
    public ImageFlavor getSourceFlavor() {
        return ImageFlavor.BUFFERED_IMAGE;
    }
    
    @Override
    public ImageFlavor getTargetFlavor() {
        return ImageFlavor.RENDERED_IMAGE;
    }
    
    @Override
    public int getConversionPenalty() {
        return 0;
    }
}
