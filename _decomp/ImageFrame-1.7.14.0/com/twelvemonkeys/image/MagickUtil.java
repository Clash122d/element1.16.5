// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

import java.awt.color.ColorSpace;
import java.awt.image.ComponentColorModel;
import java.awt.color.ICC_ColorSpace;
import java.awt.color.ICC_Profile;
import magick.PixelPacket;
import java.awt.Graphics2D;
import java.awt.Composite;
import java.awt.AlphaComposite;
import java.awt.Dimension;
import java.util.Hashtable;
import java.awt.image.DataBuffer;
import java.awt.Image;
import java.awt.image.Raster;
import java.awt.image.DataBufferByte;
import java.awt.Rectangle;
import magick.MagickException;
import java.awt.image.BufferedImage;
import magick.MagickImage;
import java.awt.Point;
import java.awt.image.ColorModel;
import java.awt.image.IndexColorModel;

public final class MagickUtil
{
    private static final IndexColorModel CM_MONOCHROME;
    private static final ColorModel CM_COLOR_ALPHA;
    private static final ColorModel CM_COLOR_OPAQUE;
    private static final ColorModel CM_GRAY_ALPHA;
    private static final ColorModel CM_GRAY_OPAQUE;
    private static final int[] BAND_OFF_TRANS;
    private static final int[] BAND_OFF_OPAQUE;
    private static final Point LOCATION_UPPER_LEFT;
    private static final boolean DEBUG;
    
    private MagickUtil() {
    }
    
    public static BufferedImage toBuffered(final MagickImage magickImage) throws MagickException {
        if (magickImage == null) {
            throw new IllegalArgumentException("image == null");
        }
        long currentTimeMillis = 0L;
        if (MagickUtil.DEBUG) {
            currentTimeMillis = System.currentTimeMillis();
        }
        Object obj = null;
        try {
            switch (magickImage.getImageType()) {
                case 1: {
                    obj = bilevelToBuffered(magickImage);
                    break;
                }
                case 2: {
                    obj = grayToBuffered(magickImage, false);
                    break;
                }
                case 3: {
                    obj = grayToBuffered(magickImage, true);
                    break;
                }
                case 4: {
                    obj = paletteToBuffered(magickImage, false);
                    break;
                }
                case 5: {
                    obj = paletteToBuffered(magickImage, true);
                    break;
                }
                case 6: {
                    obj = rgbToBuffered(magickImage, false);
                    break;
                }
                case 7: {
                    obj = rgbToBuffered(magickImage, true);
                    break;
                }
                case 8: {
                    obj = cmykToBuffered(magickImage, false);
                    break;
                }
                case 9: {
                    obj = cmykToBuffered(magickImage, true);
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Unknown JMagick image type: " + magickImage.getImageType());
                }
            }
        }
        finally {
            if (MagickUtil.DEBUG) {
                final long lng = System.currentTimeMillis() - currentTimeMillis;
                System.out.println("Converted JMagick image type: " + magickImage.getImageType() + " to BufferedImage: " + obj);
                System.out.println("Conversion to BufferedImage: " + lng + " ms");
            }
        }
        return (BufferedImage)obj;
    }
    
    public static MagickImage toMagick(final BufferedImage obj) throws MagickException {
        if (obj == null) {
            throw new IllegalArgumentException("image == null");
        }
        long currentTimeMillis = 0L;
        if (MagickUtil.DEBUG) {
            currentTimeMillis = System.currentTimeMillis();
        }
        try {
            final ColorModel colorModel = obj.getColorModel();
            if (colorModel instanceof IndexColorModel) {
                return indexedToMagick(obj, (IndexColorModel)colorModel, colorModel.hasAlpha());
            }
            switch (colorModel.getColorSpace().getType()) {
                case 6: {
                    return grayToMagick(obj, colorModel.hasAlpha());
                }
                case 5: {
                    return rgbToMagic(obj, colorModel.hasAlpha());
                }
                default: {
                    throw new IllegalArgumentException("Unknown buffered image type: " + obj);
                }
            }
        }
        finally {
            if (MagickUtil.DEBUG) {
                System.out.println("Conversion to MagickImage: " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
            }
        }
    }
    
    private static MagickImage rgbToMagic(final BufferedImage bufferedImage, final boolean b) throws MagickException {
        final MagickImage magickImage = new MagickImage();
        final BufferedImage buffered = ImageUtil.toBuffered(bufferedImage, b ? 6 : 5);
        Raster raster;
        if (buffered.getRaster().getParent() != null) {
            raster = buffered.getData(new Rectangle(buffered.getWidth(), buffered.getHeight()));
        }
        else {
            raster = buffered.getRaster();
        }
        magickImage.constituteImage(buffered.getWidth(), buffered.getHeight(), b ? "ABGR" : "BGR", ((DataBufferByte)raster.getDataBuffer()).getData());
        return magickImage;
    }
    
    private static MagickImage grayToMagick(final BufferedImage bufferedImage, final boolean b) throws MagickException {
        final MagickImage magickImage = new MagickImage();
        final BufferedImage buffered = ImageUtil.toBuffered(bufferedImage, b ? 6 : 10);
        Raster raster;
        if (buffered.getRaster().getParent() != null) {
            raster = buffered.getData(new Rectangle(buffered.getWidth(), buffered.getHeight()));
        }
        else {
            raster = buffered.getRaster();
        }
        magickImage.constituteImage(buffered.getWidth(), buffered.getHeight(), b ? "ABGR" : "I", ((DataBufferByte)raster.getDataBuffer()).getData());
        return magickImage;
    }
    
    private static MagickImage indexedToMagick(final BufferedImage bufferedImage, final IndexColorModel indexColorModel, final boolean b) throws MagickException {
        final MagickImage rgbToMagic = rgbToMagic(bufferedImage, b);
        rgbToMagic.setNumberColors(indexColorModel.getMapSize());
        return rgbToMagic;
    }
    
    private static BufferedImage bilevelToBuffered(final MagickImage magickImage) throws MagickException {
        final BufferedImage grayToBuffered = grayToBuffered(magickImage, false);
        final BufferedImage bufferedImage = new BufferedImage(grayToBuffered.getWidth(), grayToBuffered.getHeight(), 12, MagickUtil.CM_MONOCHROME);
        ImageUtil.drawOnto(bufferedImage, grayToBuffered);
        return bufferedImage;
    }
    
    private static BufferedImage grayToBuffered(final MagickImage magickImage, final boolean isRasterPremultiplied) throws MagickException {
        final Dimension dimension = magickImage.getDimension();
        final int n = dimension.width * dimension.height;
        final int pixelStride = isRasterPremultiplied ? 2 : 1;
        final byte[] dataArray = new byte[n * pixelStride];
        magickImage.dispatchImage(0, 0, dimension.width, dimension.height, isRasterPremultiplied ? "AI" : "I", dataArray);
        return new BufferedImage(isRasterPremultiplied ? MagickUtil.CM_GRAY_ALPHA : MagickUtil.CM_GRAY_OPAQUE, Raster.createInterleavedRaster(new DataBufferByte(dataArray, dataArray.length), dimension.width, dimension.height, dimension.width * pixelStride, pixelStride, isRasterPremultiplied ? new int[] { 1, 0 } : new int[] { 0 }, MagickUtil.LOCATION_UPPER_LEFT), isRasterPremultiplied, null);
    }
    
    private static BufferedImage paletteToBuffered(final MagickImage magickImage, final boolean b) throws MagickException {
        IndexColorModel indexColorModel;
        try {
            indexColorModel = createIndexColorModel(magickImage.getColormap(), b);
        }
        catch (final MagickException ex) {
            return rgbToBuffered(magickImage, b);
        }
        final BufferedImage rgbToBuffered = rgbToBuffered(magickImage, b);
        BufferedImage bufferedImage;
        if (indexColorModel.getMapSize() <= 16) {
            bufferedImage = new BufferedImage(rgbToBuffered.getWidth(), rgbToBuffered.getHeight(), 12, indexColorModel);
        }
        else {
            bufferedImage = new BufferedImage(rgbToBuffered.getWidth(), rgbToBuffered.getHeight(), 13, indexColorModel);
        }
        if (b) {
            final Graphics2D graphics = bufferedImage.createGraphics();
            try {
                graphics.setComposite(AlphaComposite.Clear);
                graphics.fillRect(0, 0, rgbToBuffered.getWidth(), rgbToBuffered.getHeight());
            }
            finally {
                graphics.dispose();
            }
        }
        new CopyDither(indexColorModel).filter(rgbToBuffered, bufferedImage);
        return bufferedImage;
    }
    
    public static IndexColorModel createIndexColorModel(final PixelPacket[] array, final boolean b) {
        final int[] array2 = new int[array.length];
        final int n = b ? (array2.length - 1) : -1;
        for (int i = array.length - 1; i != 0; --i) {
            final PixelPacket pixelPacket = array[i];
            if (b) {
                array2[i] = (255 - (pixelPacket.getOpacity() & 0xFF) << 24 | (pixelPacket.getRed() & 0xFF) << 16 | (pixelPacket.getGreen() & 0xFF) << 8 | (pixelPacket.getBlue() & 0xFF));
            }
            else {
                array2[i] = ((pixelPacket.getRed() & 0xFF) << 16 | (pixelPacket.getGreen() & 0xFF) << 8 | (pixelPacket.getBlue() & 0xFF));
            }
        }
        return new InverseColorMapIndexColorModel(8, array2.length, array2, 0, b, n, 0);
    }
    
    private static BufferedImage rgbToBuffered(final MagickImage magickImage, final boolean isRasterPremultiplied) throws MagickException {
        final Dimension dimension = magickImage.getDimension();
        final int n = dimension.width * dimension.height;
        final int pixelStride = isRasterPremultiplied ? 4 : 3;
        final byte[] dataArray = new byte[n * pixelStride];
        magickImage.dispatchImage(0, 0, dimension.width, dimension.height, isRasterPremultiplied ? "ABGR" : "BGR", dataArray);
        return new BufferedImage(isRasterPremultiplied ? MagickUtil.CM_COLOR_ALPHA : MagickUtil.CM_COLOR_OPAQUE, Raster.createInterleavedRaster(new DataBufferByte(dataArray, dataArray.length), dimension.width, dimension.height, dimension.width * pixelStride, pixelStride, isRasterPremultiplied ? MagickUtil.BAND_OFF_TRANS : MagickUtil.BAND_OFF_OPAQUE, MagickUtil.LOCATION_UPPER_LEFT), isRasterPremultiplied, null);
    }
    
    private static BufferedImage cmykToBuffered(final MagickImage magickImage, final boolean isRasterPremultiplied) throws MagickException {
        final Dimension dimension = magickImage.getDimension();
        final int n = dimension.width * dimension.height;
        final ICC_ColorSpace icc_ColorSpace = new ICC_ColorSpace(ICC_Profile.getInstance(magickImage.getColorProfile().getInfo()));
        final int pixelStride = icc_ColorSpace.getNumComponents() + (isRasterPremultiplied ? 1 : 0);
        final int[] array = new int[pixelStride];
        for (int i = 0; i < pixelStride; ++i) {
            array[i] = 8;
        }
        final ComponentColorModel cm = isRasterPremultiplied ? new ComponentColorModel(icc_ColorSpace, array, true, true, 3, 0) : new ComponentColorModel(icc_ColorSpace, array, false, false, 1, 0);
        final byte[] dataArray = new byte[n * pixelStride];
        magickImage.dispatchImage(0, 0, dimension.width, dimension.height, isRasterPremultiplied ? "ACMYK" : "CMYK", dataArray);
        return new BufferedImage(cm, Raster.createInterleavedRaster(new DataBufferByte(dataArray, dataArray.length), dimension.width, dimension.height, dimension.width * pixelStride, pixelStride, isRasterPremultiplied ? new int[] { 0, 1, 2, 3, 4 } : new int[] { 0, 1, 2, 3 }, MagickUtil.LOCATION_UPPER_LEFT), isRasterPremultiplied, null);
    }
    
    static {
        CM_MONOCHROME = MonochromeColorModel.getInstance();
        CM_COLOR_ALPHA = new ComponentColorModel(ColorSpace.getInstance(1000), new int[] { 8, 8, 8, 8 }, true, true, 3, 0);
        CM_COLOR_OPAQUE = new ComponentColorModel(ColorSpace.getInstance(1000), new int[] { 8, 8, 8 }, false, false, 1, 0);
        CM_GRAY_ALPHA = new ComponentColorModel(ColorSpace.getInstance(1003), true, true, 3, 0);
        CM_GRAY_OPAQUE = new ComponentColorModel(ColorSpace.getInstance(1003), false, false, 1, 0);
        BAND_OFF_TRANS = new int[] { 3, 2, 1, 0 };
        BAND_OFF_OPAQUE = new int[] { 2, 1, 0 };
        LOCATION_UPPER_LEFT = new Point(0, 0);
        DEBUG = Magick.DEBUG;
    }
}
