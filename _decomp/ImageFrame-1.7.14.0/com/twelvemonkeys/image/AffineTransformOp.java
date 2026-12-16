// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

import java.awt.geom.Point2D;
import java.awt.image.WritableRaster;
import java.awt.image.Raster;
import java.awt.image.ColorModel;
import java.awt.geom.Rectangle2D;
import java.awt.Graphics2D;
import java.awt.image.ImagingOpException;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.util.Map;
import java.awt.image.BufferedImage;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.RasterOp;
import java.awt.image.BufferedImageOp;

public class AffineTransformOp implements BufferedImageOp, RasterOp
{
    final java.awt.image.AffineTransformOp delegate;
    public static final int TYPE_NEAREST_NEIGHBOR = 1;
    public static final int TYPE_BILINEAR = 2;
    public static final int TYPE_BICUBIC = 3;
    
    public AffineTransformOp(final AffineTransform xform, final RenderingHints hints) {
        this.delegate = new java.awt.image.AffineTransformOp(xform, hints);
    }
    
    public AffineTransformOp(final AffineTransform xform, final int interpolationType) {
        this.delegate = new java.awt.image.AffineTransformOp(xform, interpolationType);
    }
    
    @Override
    public BufferedImage filter(final BufferedImage src, BufferedImage compatibleDestImage) {
        try {
            return this.delegate.filter(src, compatibleDestImage);
        }
        catch (final ImagingOpException ex) {
            if (compatibleDestImage == null) {
                compatibleDestImage = this.createCompatibleDestImage(src, src.getColorModel());
            }
            final Graphics2D graphics = compatibleDestImage.createGraphics();
            try {
                final int interpolationType = this.delegate.getInterpolationType();
                if (interpolationType > 0) {
                    Object o = RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR;
                    switch (interpolationType) {
                        case 2: {
                            o = RenderingHints.VALUE_INTERPOLATION_BILINEAR;
                            break;
                        }
                        case 3: {
                            o = RenderingHints.VALUE_INTERPOLATION_BICUBIC;
                            break;
                        }
                    }
                    graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, o);
                }
                else if (this.getRenderingHints() != null) {
                    graphics.setRenderingHints(this.getRenderingHints());
                }
                graphics.drawImage(src, this.delegate.getTransform(), null);
                return compatibleDestImage;
            }
            finally {
                graphics.dispose();
            }
        }
    }
    
    @Override
    public Rectangle2D getBounds2D(final BufferedImage src) {
        return this.delegate.getBounds2D(src);
    }
    
    @Override
    public BufferedImage createCompatibleDestImage(final BufferedImage src, final ColorModel destCM) {
        return this.delegate.createCompatibleDestImage(src, destCM);
    }
    
    @Override
    public WritableRaster filter(final Raster src, final WritableRaster dst) {
        return this.delegate.filter(src, dst);
    }
    
    @Override
    public Rectangle2D getBounds2D(final Raster src) {
        return this.delegate.getBounds2D(src);
    }
    
    @Override
    public WritableRaster createCompatibleDestRaster(final Raster src) {
        return this.delegate.createCompatibleDestRaster(src);
    }
    
    @Override
    public Point2D getPoint2D(final Point2D srcPt, final Point2D dstPt) {
        return this.delegate.getPoint2D(srcPt, dstPt);
    }
    
    @Override
    public RenderingHints getRenderingHints() {
        return this.delegate.getRenderingHints();
    }
}
