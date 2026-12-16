// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import org.apache.xmlgraphics.image.loader.ImageFlavor;
import java.awt.Graphics2D;
import java.awt.image.WritableRaster;
import org.apache.xmlgraphics.image.loader.ImageSize;
import java.awt.geom.Rectangle2D;
import java.util.Hashtable;
import java.awt.image.ColorModel;
import java.awt.image.SampleModel;
import java.awt.image.Raster;
import java.awt.Point;
import java.awt.image.PixelInterleavedSampleModel;
import java.awt.color.ColorSpace;
import java.awt.image.ComponentColorModel;
import org.apache.xmlgraphics.java2d.color.DeviceCMYKColorSpace;
import java.awt.RenderingHints;
import org.apache.xmlgraphics.util.UnitConv;
import java.awt.image.BufferedImage;
import java.awt.Color;
import org.apache.xmlgraphics.image.loader.ImageProcessingHints;
import java.util.Map;
import org.apache.xmlgraphics.image.loader.Image;

public class ImageConverterG2D2Bitmap extends AbstractImageConverter
{
    @Override
    public Image convert(final Image src, final Map hints) {
        this.checkSourceFlavor(src);
        assert src instanceof ImageGraphics2D;
        final ImageGraphics2D g2dImage = (ImageGraphics2D)src;
        final Object formatIntent = hints.get(ImageProcessingHints.BITMAP_TYPE_INTENT);
        int bitsPerPixel = 24;
        if ("gray".equals(formatIntent)) {
            bitsPerPixel = 8;
        }
        else if ("mono".equals(formatIntent)) {
            bitsPerPixel = 1;
        }
        final Object transparencyIntent = hints.get(ImageProcessingHints.TRANSPARENCY_INTENT);
        boolean withAlpha = true;
        if ("ignore".equals(transparencyIntent)) {
            withAlpha = false;
        }
        int resolution = 300;
        final Number res = hints.get(ImageProcessingHints.TARGET_RESOLUTION);
        if (res != null) {
            resolution = res.intValue();
        }
        final boolean cmyk = Boolean.TRUE.equals(hints.get("CMYK"));
        final BufferedImage bi = this.paintToBufferedImage(g2dImage, bitsPerPixel, withAlpha, resolution, cmyk);
        final ImageBuffered bufImage = new ImageBuffered(src.getInfo(), bi, null);
        return bufImage;
    }
    
    protected BufferedImage paintToBufferedImage(final ImageGraphics2D g2dImage, final int bitsPerPixel, boolean withAlpha, final int resolution, final boolean cmyk) {
        final ImageSize size = g2dImage.getSize();
        RenderingHints additionalHints = null;
        final int bmw = (int)Math.ceil(UnitConv.mpt2px(size.getWidthMpt(), resolution));
        final int bmh = (int)Math.ceil(UnitConv.mpt2px(size.getHeightMpt(), resolution));
        BufferedImage bi = null;
        switch (bitsPerPixel) {
            case 1: {
                bi = new BufferedImage(bmw, bmh, 12);
                withAlpha = false;
                additionalHints = new RenderingHints(null);
                additionalHints.put(RenderingHints.KEY_DITHERING, RenderingHints.VALUE_DITHER_ENABLE);
                break;
            }
            case 8: {
                if (withAlpha) {
                    bi = createGrayBufferedImageWithAlpha(bmw, bmh);
                    break;
                }
                bi = new BufferedImage(bmw, bmh, 10);
                break;
            }
            default: {
                if (withAlpha) {
                    bi = new BufferedImage(bmw, bmh, 2);
                    break;
                }
                if (cmyk) {
                    final ComponentColorModel ccm = new ComponentColorModel(new DeviceCMYKColorSpace(), false, false, 1, 0);
                    final int[] bands = { 0, 1, 2, 3 };
                    final PixelInterleavedSampleModel sm = new PixelInterleavedSampleModel(0, bmw, bmh, 4, bmw * 4, bands);
                    final WritableRaster raster = Raster.createWritableRaster(sm, new Point(0, 0));
                    bi = new BufferedImage(ccm, raster, false, null);
                    break;
                }
                bi = new BufferedImage(bmw, bmh, 1);
                break;
            }
        }
        final Graphics2D g2d = bi.createGraphics();
        try {
            g2d.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
            this.setRenderingHintsForBufferedImage(g2d);
            if (additionalHints != null) {
                g2d.addRenderingHints(additionalHints);
            }
            g2d.setBackground(Color.white);
            g2d.setColor(Color.black);
            if (!withAlpha) {
                g2d.clearRect(0, 0, bmw, bmh);
            }
            final double sx = bmw / (double)size.getWidthMpt();
            final double sy = bmh / (double)size.getHeightMpt();
            g2d.scale(sx, sy);
            final Rectangle2D area = new Rectangle2D.Double(0.0, 0.0, size.getWidthMpt(), size.getHeightMpt());
            g2dImage.getGraphics2DImagePainter().paint(g2d, area);
        }
        finally {
            g2d.dispose();
        }
        return bi;
    }
    
    private static BufferedImage createGrayBufferedImageWithAlpha(final int width, final int height) {
        final boolean alphaPremultiplied = true;
        final int bands = 2;
        final int[] bits = new int[bands];
        for (int i = 0; i < bands; ++i) {
            bits[i] = 8;
        }
        final ColorModel cm = new ComponentColorModel(ColorSpace.getInstance(1003), bits, true, alphaPremultiplied, 3, 0);
        final WritableRaster wr = Raster.createInterleavedRaster(0, width, height, bands, new Point(0, 0));
        final BufferedImage bi = new BufferedImage(cm, wr, alphaPremultiplied, null);
        return bi;
    }
    
    protected void setRenderingHintsForBufferedImage(final Graphics2D g2d) {
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
    }
    
    @Override
    public ImageFlavor getSourceFlavor() {
        return ImageFlavor.GRAPHICS2D;
    }
    
    @Override
    public ImageFlavor getTargetFlavor() {
        return ImageFlavor.BUFFERED_IMAGE;
    }
}
