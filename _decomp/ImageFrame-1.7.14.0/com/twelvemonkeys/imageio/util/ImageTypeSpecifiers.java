// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.util;

import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import com.twelvemonkeys.imageio.color.DiscreteAlphaIndexColorModel;
import java.awt.image.SampleModel;
import java.awt.image.MultiPixelPackedSampleModel;
import java.awt.image.IndexColorModel;
import java.awt.image.ColorModel;
import java.awt.image.DirectColorModel;
import com.twelvemonkeys.lang.Validate;
import java.awt.color.ColorSpace;
import javax.imageio.ImageTypeSpecifier;

public final class ImageTypeSpecifiers
{
    private static final ImageTypeSpecifier TYPE_INT_RGB;
    private static final ImageTypeSpecifier TYPE_INT_BGR;
    private static final ImageTypeSpecifier TYPE_USHORT_565_RGB;
    private static final ImageTypeSpecifier TYPE_USHORT_555_RGB;
    
    private ImageTypeSpecifiers() {
    }
    
    public static ImageTypeSpecifier createFromBufferedImageType(final int bufferedImageType) {
        switch (bufferedImageType) {
            case 1: {
                return ImageTypeSpecifiers.TYPE_INT_RGB;
            }
            case 4: {
                return ImageTypeSpecifiers.TYPE_INT_BGR;
            }
            case 8: {
                return ImageTypeSpecifiers.TYPE_USHORT_565_RGB;
            }
            case 9: {
                return ImageTypeSpecifiers.TYPE_USHORT_555_RGB;
            }
            default: {
                return ImageTypeSpecifier.createFromBufferedImageType(bufferedImageType);
            }
        }
    }
    
    public static ImageTypeSpecifier createPacked(final ColorSpace colorSpace, final int redMask, final int greenMask, final int blueMask, final int alphaMask, final int transferType, final boolean isAlphaPremultiplied) {
        final int calculateRequiredBits = calculateRequiredBits(redMask | greenMask | blueMask | alphaMask);
        if (calculateRequiredBits != 32) {
            return createPackedOddBits(colorSpace, calculateRequiredBits, redMask, greenMask, blueMask, alphaMask, transferType, isAlphaPremultiplied);
        }
        return ImageTypeSpecifier.createPacked(colorSpace, redMask, greenMask, blueMask, alphaMask, transferType, isAlphaPremultiplied);
    }
    
    private static int calculateRequiredBits(int n) {
        int n2 = 1;
        while ((n >>>= 1) != 0) {
            ++n2;
        }
        return n2;
    }
    
    static ImageTypeSpecifier createPackedOddBits(final ColorSpace space, final int bits, final int rmask, final int gmask, final int bmask, final int amask, final int transferType, final boolean isAlphaPremultiplied) {
        Validate.notNull(space, "colorSpace");
        Validate.isTrue(space.getType() == 5, space, "ColorSpace must be TYPE_RGB");
        Validate.isTrue(rmask != 0 || gmask != 0 || bmask != 0 || amask != 0, "No mask has at least 1 bit set");
        final DirectColorModel colorModel = new DirectColorModel(space, bits, rmask, gmask, bmask, amask, isAlphaPremultiplied, transferType);
        return new ImageTypeSpecifier(colorModel, colorModel.createCompatibleSampleModel(1, 1));
    }
    
    public static ImageTypeSpecifier createInterleaved(final ColorSpace colorSpace, final int[] bandOffsets, final int dataType, final boolean hasAlpha, final boolean isAlphaPremultiplied) {
        if (dataType == 3) {
            return UInt32ImageTypeSpecifier.createInterleaved(colorSpace, bandOffsets, hasAlpha, isAlphaPremultiplied);
        }
        return ImageTypeSpecifier.createInterleaved(colorSpace, bandOffsets, dataType, hasAlpha, isAlphaPremultiplied);
    }
    
    public static ImageTypeSpecifier createBanded(final ColorSpace colorSpace, final int[] bankIndices, final int[] bandOffsets, final int dataType, final boolean hasAlpha, final boolean isAlphaPremultiplied) {
        if (dataType == 3) {
            return UInt32ImageTypeSpecifier.createBanded(colorSpace, bankIndices, bandOffsets, hasAlpha, isAlphaPremultiplied);
        }
        return ImageTypeSpecifier.createBanded(colorSpace, bankIndices, bandOffsets, dataType, hasAlpha, isAlphaPremultiplied);
    }
    
    public static ImageTypeSpecifier createGrayscale(final int bits, final int n) {
        if (bits == 16 && n == 2) {
            return new Int16ImageTypeSpecifier(ColorSpace.getInstance(1003), new int[] { 0 }, false, false);
        }
        if (bits == 32 && n == 3) {
            return UInt32ImageTypeSpecifier.createInterleaved(ColorSpace.getInstance(1003), new int[] { 0 }, false, false);
        }
        if (n == 4 || n == 5) {
            return ImageTypeSpecifier.createInterleaved(ColorSpace.getInstance(1003), new int[] { 0 }, n, false, false);
        }
        return ImageTypeSpecifier.createGrayscale(bits, n, false);
    }
    
    public static ImageTypeSpecifier createGrayscale(final int bits, final int n, final boolean b) {
        if (bits == 16 && n == 2) {
            return new Int16ImageTypeSpecifier(ColorSpace.getInstance(1003), new int[] { 0, 1 }, true, b);
        }
        if (bits == 32 && n == 3) {
            return UInt32ImageTypeSpecifier.createInterleaved(ColorSpace.getInstance(1003), new int[] { 0, 1 }, true, b);
        }
        if (n == 4 || n == 5) {
            return ImageTypeSpecifier.createInterleaved(ColorSpace.getInstance(1003), new int[] { 0, 1 }, n, true, b);
        }
        return ImageTypeSpecifier.createGrayscale(bits, n, false, b);
    }
    
    public static ImageTypeSpecifier createPackedGrayscale(final ColorSpace obj, final int n, final int n2) {
        Validate.notNull(obj, "colorSpace");
        Validate.isTrue(obj.getType() == 6, obj, "ColorSpace must be TYPE_GRAY");
        Validate.isTrue(n == 1 || n == 2 || n == 4, n, "bits must be 1, 2, or 4: %s");
        Validate.isTrue(n2 == 0, n2, "dataType must be TYPE_BYTE: %s");
        final int n3 = 1 << n;
        IndexColorModel colorModel;
        if (ColorSpace.getInstance(1003).equals(obj)) {
            final byte[] array = new byte[n3];
            for (int i = 0; i < n3; ++i) {
                array[i] = (byte)(i * 255 / (n3 - 1));
            }
            colorModel = new IndexColorModel(n, n3, array, array, array);
        }
        else {
            final byte[] r = new byte[n3];
            final byte[] g = new byte[n3];
            final byte[] b = new byte[n3];
            for (int j = 0; j < n3; ++j) {
                final float[] rgb = obj.toRGB(new float[] { j / (float)(n3 - 1) });
                r[j] = (byte)Math.round(rgb[0] * 255.0f);
                g[j] = (byte)Math.round(rgb[1] * 255.0f);
                b[j] = (byte)Math.round(rgb[2] * 255.0f);
            }
            colorModel = new IndexColorModel(n, n3, r, g, b);
        }
        return new ImageTypeSpecifier(colorModel, new MultiPixelPackedSampleModel(n2, 1, 1, n));
    }
    
    public static ImageTypeSpecifier createIndexed(final byte[] redLUT, final byte[] greenLUT, final byte[] blueLUT, final byte[] alphaLUT, final int bits, final int dataType) {
        return ImageTypeSpecifier.createIndexed(redLUT, greenLUT, blueLUT, alphaLUT, bits, dataType);
    }
    
    public static ImageTypeSpecifier createIndexed(final int[] cmap, final boolean hasalpha, final int trans, final int bits, final int transferType) {
        return createFromIndexColorModel(new IndexColorModel(bits, cmap.length, cmap, 0, hasalpha, trans, transferType));
    }
    
    public static ImageTypeSpecifier createFromIndexColorModel(final IndexColorModel indexColorModel) {
        return new IndexedImageTypeSpecifier(indexColorModel);
    }
    
    public static ImageTypeSpecifier createDiscreteAlphaIndexedFromIndexColorModel(final IndexColorModel indexColorModel) {
        final DiscreteAlphaIndexColorModel colorModel = new DiscreteAlphaIndexColorModel(indexColorModel);
        return new ImageTypeSpecifier(colorModel, colorModel.createCompatibleSampleModel(1, 1));
    }
    
    public static ImageTypeSpecifier createDiscreteExtraSamplesIndexedFromIndexColorModel(final IndexColorModel indexColorModel, final int n, final boolean b) {
        final DiscreteAlphaIndexColorModel colorModel = new DiscreteAlphaIndexColorModel(indexColorModel, n, b);
        return new ImageTypeSpecifier(colorModel, colorModel.createCompatibleSampleModel(1, 1));
    }
    
    public static ImageTypeSpecifier createFromRenderedImage(final RenderedImage image) {
        if (image == null) {
            throw new IllegalArgumentException("image == null!");
        }
        if (image instanceof BufferedImage) {
            final int type = ((BufferedImage)image).getType();
            if (type != 0 && type != 12 && type != 13) {
                return createFromBufferedImageType(type);
            }
        }
        return new ImageTypeSpecifier(image);
    }
    
    static {
        TYPE_INT_RGB = createPackedOddBits(ColorSpace.getInstance(1000), 24, 16711680, 65280, 255, 0, 3, false);
        TYPE_INT_BGR = createPackedOddBits(ColorSpace.getInstance(1000), 24, 255, 65280, 16711680, 0, 3, false);
        TYPE_USHORT_565_RGB = createPackedOddBits(ColorSpace.getInstance(1000), 16, 63488, 2016, 31, 0, 1, false);
        TYPE_USHORT_555_RGB = createPackedOddBits(ColorSpace.getInstance(1000), 15, 31744, 992, 31, 0, 1, false);
    }
}
