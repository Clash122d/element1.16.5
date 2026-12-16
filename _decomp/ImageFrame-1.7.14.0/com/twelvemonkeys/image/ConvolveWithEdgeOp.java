// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.WritableRaster;
import java.awt.image.Raster;
import java.awt.Graphics2D;
import java.awt.image.ColorModel;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.Composite;
import java.awt.AlphaComposite;
import java.util.Hashtable;
import java.awt.GraphicsConfiguration;
import java.awt.image.BufferedImage;
import java.awt.RenderingHints;
import java.awt.image.ConvolveOp;
import java.awt.image.Kernel;
import java.awt.image.RasterOp;
import java.awt.image.BufferedImageOp;

public class ConvolveWithEdgeOp implements BufferedImageOp, RasterOp
{
    public static final int EDGE_ZERO_FILL = 0;
    public static final int EDGE_NO_OP = 1;
    public static final int EDGE_REFLECT = 2;
    public static final int EDGE_WRAP = 3;
    private final Kernel kernel;
    private final int edgeCondition;
    private final ConvolveOp convolve;
    
    public ConvolveWithEdgeOp(final Kernel kernel, final int edgeCondition, final RenderingHints hints) {
        int edgeCondition2 = 0;
        switch (edgeCondition) {
            case 2:
            case 3: {
                edgeCondition2 = 1;
                break;
            }
            default: {
                edgeCondition2 = edgeCondition;
                break;
            }
        }
        this.kernel = kernel;
        this.edgeCondition = edgeCondition;
        this.convolve = new ConvolveOp(kernel, edgeCondition2, hints);
    }
    
    public ConvolveWithEdgeOp(final Kernel kernel) {
        this(kernel, 0, null);
    }
    
    @Override
    public BufferedImage filter(final BufferedImage bufferedImage, final BufferedImage bufferedImage2) {
        if (bufferedImage == null) {
            throw new NullPointerException("source image is null");
        }
        if (bufferedImage == bufferedImage2) {
            throw new IllegalArgumentException("source image cannot be the same as the destination image");
        }
        final int x = this.kernel.getWidth() / 2;
        final int y = this.kernel.getHeight() / 2;
        final BufferedImage addBorder = this.addBorder(bufferedImage, x, y);
        BufferedImage buffered = bufferedImage2;
        if (addBorder.getType() == 5) {
            buffered = ImageUtil.createBuffered(bufferedImage.getWidth(), bufferedImage.getHeight(), bufferedImage.getType(), bufferedImage.getColorModel().getTransparency(), null);
        }
        BufferedImage bufferedImage3 = this.convolve.filter(addBorder, buffered);
        if (bufferedImage != addBorder) {
            bufferedImage3 = bufferedImage3.getSubimage(x, y, bufferedImage.getWidth(), bufferedImage.getHeight());
        }
        return bufferedImage3;
    }
    
    private BufferedImage addBorder(final BufferedImage bufferedImage, final int n, final int n2) {
        if ((this.edgeCondition & 0x2) == 0x0) {
            return bufferedImage;
        }
        final int width = bufferedImage.getWidth();
        final int height = bufferedImage.getHeight();
        final ColorModel colorModel = bufferedImage.getColorModel();
        final BufferedImage bufferedImage2 = new BufferedImage(colorModel, colorModel.createCompatibleWritableRaster(width + 2 * n, height + 2 * n2), colorModel.isAlphaPremultiplied(), null);
        final Graphics2D graphics = bufferedImage2.createGraphics();
        try {
            graphics.setComposite(AlphaComposite.Src);
            graphics.setRenderingHint(RenderingHints.KEY_DITHERING, RenderingHints.VALUE_DITHER_DISABLE);
            graphics.drawImage(bufferedImage, n, n2, null);
            switch (this.edgeCondition) {
                case 2: {
                    graphics.drawImage(bufferedImage, n, 0, n + width, n2, 0, 0, width, 1, null);
                    graphics.drawImage(bufferedImage, -width + n, n2, n, height + n2, 0, 0, 1, height, null);
                    graphics.drawImage(bufferedImage, width + n, n2, 2 * n + width, height + n2, width - 1, 0, width, height, null);
                    graphics.drawImage(bufferedImage, n, n2 + height, n + width, 2 * n2 + height, 0, height - 1, width, height, null);
                    break;
                }
                case 3: {
                    graphics.drawImage(bufferedImage, -width + n, -height + n2, null);
                    graphics.drawImage(bufferedImage, n, -height + n2, null);
                    graphics.drawImage(bufferedImage, width + n, -height + n2, null);
                    graphics.drawImage(bufferedImage, -width + n, n2, null);
                    graphics.drawImage(bufferedImage, width + n, n2, null);
                    graphics.drawImage(bufferedImage, -width + n, height + n2, null);
                    graphics.drawImage(bufferedImage, n, height + n2, null);
                    graphics.drawImage(bufferedImage, width + n, height + n2, null);
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Illegal edge operation " + this.edgeCondition);
                }
            }
        }
        finally {
            graphics.dispose();
        }
        return bufferedImage2;
    }
    
    public int getEdgeCondition() {
        return this.edgeCondition;
    }
    
    @Override
    public WritableRaster filter(final Raster src, final WritableRaster dst) {
        return this.convolve.filter(src, dst);
    }
    
    @Override
    public BufferedImage createCompatibleDestImage(final BufferedImage src, final ColorModel destCM) {
        return this.convolve.createCompatibleDestImage(src, destCM);
    }
    
    @Override
    public WritableRaster createCompatibleDestRaster(final Raster src) {
        return this.convolve.createCompatibleDestRaster(src);
    }
    
    @Override
    public Rectangle2D getBounds2D(final BufferedImage src) {
        return this.convolve.getBounds2D(src);
    }
    
    @Override
    public Rectangle2D getBounds2D(final Raster src) {
        return this.convolve.getBounds2D(src);
    }
    
    @Override
    public Point2D getPoint2D(final Point2D srcPt, final Point2D dstPt) {
        return this.convolve.getPoint2D(srcPt, dstPt);
    }
    
    @Override
    public RenderingHints getRenderingHints() {
        return this.convolve.getRenderingHints();
    }
    
    public Kernel getKernel() {
        return this.convolve.getKernel();
    }
}
