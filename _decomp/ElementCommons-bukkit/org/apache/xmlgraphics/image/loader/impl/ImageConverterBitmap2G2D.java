// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import java.awt.image.RenderedImage;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.Graphics2D;
import java.awt.Dimension;
import org.apache.xmlgraphics.image.loader.ImageFlavor;
import org.apache.xmlgraphics.java2d.Graphics2DImagePainter;
import java.util.Map;
import org.apache.xmlgraphics.image.loader.Image;

public class ImageConverterBitmap2G2D extends AbstractImageConverter
{
    @Override
    public Image convert(final Image src, final Map hints) {
        this.checkSourceFlavor(src);
        assert src instanceof ImageRendered;
        final ImageRendered rendImage = (ImageRendered)src;
        final Graphics2DImagePainterImpl painter = new Graphics2DImagePainterImpl(rendImage);
        final ImageGraphics2D g2dImage = new ImageGraphics2D(src.getInfo(), painter);
        return g2dImage;
    }
    
    @Override
    public ImageFlavor getSourceFlavor() {
        return ImageFlavor.RENDERED_IMAGE;
    }
    
    @Override
    public ImageFlavor getTargetFlavor() {
        return ImageFlavor.GRAPHICS2D;
    }
    
    static class Graphics2DImagePainterImpl implements Graphics2DImagePainter
    {
        ImageRendered rendImage;
        
        public Graphics2DImagePainterImpl(final ImageRendered rendImage) {
            this.rendImage = rendImage;
        }
        
        @Override
        public Dimension getImageSize() {
            return this.rendImage.getSize().getDimensionMpt();
        }
        
        @Override
        public void paint(final Graphics2D g2d, final Rectangle2D area) {
            final RenderedImage ri = this.rendImage.getRenderedImage();
            final double w = area.getWidth();
            final double h = area.getHeight();
            final AffineTransform at = new AffineTransform();
            at.translate(area.getX(), area.getY());
            final double sx = w / ri.getWidth();
            final double sy = h / ri.getHeight();
            if (sx != 1.0 || sy != 1.0) {
                at.scale(sx, sy);
            }
            g2d.drawRenderedImage(ri, at);
        }
    }
}
