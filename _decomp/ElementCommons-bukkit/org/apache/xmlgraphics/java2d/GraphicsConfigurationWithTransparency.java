// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d;

import java.awt.GraphicsConfiguration;
import java.awt.GraphicsDevice;
import java.awt.geom.AffineTransform;
import java.awt.image.ColorModel;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class GraphicsConfigurationWithTransparency extends AbstractGraphicsConfiguration
{
    private static final BufferedImage BI_WITH_ALPHA;
    private static final BufferedImage BI_WITHOUT_ALPHA;
    
    @Override
    public BufferedImage createCompatibleImage(final int width, final int height, final int transparency) {
        if (transparency == 1) {
            return new BufferedImage(width, height, 1);
        }
        return new BufferedImage(width, height, 2);
    }
    
    @Override
    public BufferedImage createCompatibleImage(final int width, final int height) {
        return new BufferedImage(width, height, 2);
    }
    
    @Override
    public Rectangle getBounds() {
        return new Rectangle();
    }
    
    @Override
    public ColorModel getColorModel() {
        return GraphicsConfigurationWithTransparency.BI_WITH_ALPHA.getColorModel();
    }
    
    @Override
    public ColorModel getColorModel(final int transparency) {
        if (transparency == 1) {
            return GraphicsConfigurationWithTransparency.BI_WITHOUT_ALPHA.getColorModel();
        }
        return GraphicsConfigurationWithTransparency.BI_WITH_ALPHA.getColorModel();
    }
    
    @Override
    public AffineTransform getDefaultTransform() {
        return new AffineTransform();
    }
    
    @Override
    public AffineTransform getNormalizingTransform() {
        return new AffineTransform(2.0f, 0.0f, 0.0f, 2.0f, 0.0f, 0.0f);
    }
    
    @Override
    public GraphicsDevice getDevice() {
        return new GenericGraphicsDevice(this);
    }
    
    static {
        BI_WITH_ALPHA = new BufferedImage(1, 1, 2);
        BI_WITHOUT_ALPHA = new BufferedImage(1, 1, 1);
    }
}
