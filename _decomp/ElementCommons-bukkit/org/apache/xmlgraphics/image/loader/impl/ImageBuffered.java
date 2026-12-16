// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import org.apache.xmlgraphics.image.loader.ImageFlavor;
import java.awt.image.RenderedImage;
import java.awt.Color;
import java.awt.image.BufferedImage;
import org.apache.xmlgraphics.image.loader.ImageInfo;

public class ImageBuffered extends ImageRendered
{
    public ImageBuffered(final ImageInfo info, final BufferedImage buffered, final Color transparentColor) {
        super(info, buffered, transparentColor);
    }
    
    @Override
    public ImageFlavor getFlavor() {
        return ImageFlavor.BUFFERED_IMAGE;
    }
    
    public BufferedImage getBufferedImage() {
        return (BufferedImage)this.getRenderedImage();
    }
}
