// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.codec.tiff;

import java.awt.color.ColorSpace;
import org.apache.xmlgraphics.image.codec.util.PropertyUtil;

enum ImageType
{
    UNSUPPORTED(-1), 
    BILEVEL_WHITE_IS_ZERO(0), 
    BILEVEL_BLACK_IS_ZERO(1), 
    GRAY(1), 
    PALETTE(3), 
    RGB(2), 
    CMYK(5), 
    YCBCR(6), 
    CIELAB(8), 
    GENERIC(1);
    
    private final int photometricInterpretation;
    
    private ImageType(final int photometricInterpretation) {
        this.photometricInterpretation = photometricInterpretation;
    }
    
    int getPhotometricInterpretation() {
        return this.photometricInterpretation;
    }
    
    static ImageType getTypeFromRGB(final int mapSize, final byte[] r, final byte[] g, final byte[] b, final int dataTypeSize, final int numBands) {
        if (numBands == 1) {
            if (dataTypeSize == 1) {
                if (mapSize != 2) {
                    throw new IllegalArgumentException(PropertyUtil.getString("TIFFImageEncoder7"));
                }
                if (isBlackZero(r, g, b)) {
                    return ImageType.BILEVEL_BLACK_IS_ZERO;
                }
                if (isWhiteZero(r, g, b)) {
                    return ImageType.BILEVEL_WHITE_IS_ZERO;
                }
            }
            return ImageType.PALETTE;
        }
        return ImageType.UNSUPPORTED;
    }
    
    private static boolean rgbIsValueAt(final byte[] r, final byte[] g, final byte[] b, final byte value, final int i) {
        return r[i] == value && g[i] == value && b[i] == value;
    }
    
    private static boolean bilevelColorValue(final byte[] r, final byte[] g, final byte[] b, final int blackValue, final int whiteValue) {
        return rgbIsValueAt(r, g, b, (byte)blackValue, 0) && rgbIsValueAt(r, g, b, (byte)whiteValue, 1);
    }
    
    private static boolean isBlackZero(final byte[] r, final byte[] g, final byte[] b) {
        return bilevelColorValue(r, g, b, 0, 255);
    }
    
    private static boolean isWhiteZero(final byte[] r, final byte[] g, final byte[] b) {
        return bilevelColorValue(r, g, b, 255, 0);
    }
    
    static ImageType getTypeFromColorSpace(final ColorSpace colorSpace, final TIFFEncodeParam params) {
        switch (colorSpace.getType()) {
            case 9: {
                return ImageType.CMYK;
            }
            case 6: {
                return ImageType.GRAY;
            }
            case 1: {
                return ImageType.CIELAB;
            }
            case 5: {
                if (params.getJPEGCompressRGBToYCbCr()) {
                    return ImageType.YCBCR;
                }
                return ImageType.RGB;
            }
            case 3: {
                return ImageType.YCBCR;
            }
            default: {
                return ImageType.GENERIC;
            }
        }
    }
}
