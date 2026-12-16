// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import org.apache.xmlgraphics.image.loader.Image;
import org.apache.xmlgraphics.image.loader.ImageFlavor;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.java2d.Graphics2DImagePainter;

public class ImageGraphics2D extends AbstractImage
{
    private Graphics2DImagePainter painter;
    
    public ImageGraphics2D(final ImageInfo info, final Graphics2DImagePainter painter) {
        super(info);
        this.setGraphics2DImagePainter(painter);
    }
    
    @Override
    public ImageFlavor getFlavor() {
        return ImageFlavor.GRAPHICS2D;
    }
    
    @Override
    public boolean isCacheable() {
        final Image img = this.getInfo().getOriginalImage();
        return img == null || img.isCacheable();
    }
    
    public Graphics2DImagePainter getGraphics2DImagePainter() {
        return this.painter;
    }
    
    public void setGraphics2DImagePainter(final Graphics2DImagePainter painter) {
        this.painter = painter;
    }
}
