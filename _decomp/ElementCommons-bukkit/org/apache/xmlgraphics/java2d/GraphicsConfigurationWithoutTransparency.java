// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.image.ColorModel;
import java.awt.GraphicsConfiguration;
import java.awt.GraphicsDevice;
import java.awt.image.BufferedImage;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class GraphicsConfigurationWithoutTransparency extends AbstractGraphicsConfiguration
{
    private static final Log LOG;
    private static final BufferedImage BI_WITHOUT_ALPHA;
    private final GraphicsConfigurationWithTransparency defaultDelegate;
    
    public GraphicsConfigurationWithoutTransparency() {
        this.defaultDelegate = new GraphicsConfigurationWithTransparency();
    }
    
    @Override
    public GraphicsDevice getDevice() {
        return new GenericGraphicsDevice(this);
    }
    
    @Override
    public BufferedImage createCompatibleImage(final int width, final int height) {
        return this.defaultDelegate.createCompatibleImage(width, height, 1);
    }
    
    @Override
    public BufferedImage createCompatibleImage(final int width, final int height, final int transparency) {
        if (transparency != 1) {
            GraphicsConfigurationWithoutTransparency.LOG.warn("Does not support transparencies (alpha channels) in images");
        }
        return this.defaultDelegate.createCompatibleImage(width, height, 1);
    }
    
    @Override
    public ColorModel getColorModel() {
        return GraphicsConfigurationWithoutTransparency.BI_WITHOUT_ALPHA.getColorModel();
    }
    
    @Override
    public ColorModel getColorModel(final int transparency) {
        if (transparency == 1) {
            GraphicsConfigurationWithoutTransparency.LOG.warn("Does not support transparencies (alpha channels) in images");
        }
        return this.getColorModel();
    }
    
    @Override
    public AffineTransform getDefaultTransform() {
        return this.defaultDelegate.getDefaultTransform();
    }
    
    @Override
    public AffineTransform getNormalizingTransform() {
        return this.defaultDelegate.getNormalizingTransform();
    }
    
    @Override
    public Rectangle getBounds() {
        return new Rectangle();
    }
    
    static {
        LOG = LogFactory.getLog(GraphicsConfigurationWithoutTransparency.class);
        BI_WITHOUT_ALPHA = new BufferedImage(1, 1, 1);
    }
}
