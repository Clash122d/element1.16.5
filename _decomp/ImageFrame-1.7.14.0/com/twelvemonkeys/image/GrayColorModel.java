// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

import java.awt.image.IndexColorModel;

public class GrayColorModel extends IndexColorModel
{
    private static final byte[] sGrays;
    
    public GrayColorModel() {
        super(8, GrayColorModel.sGrays.length, GrayColorModel.sGrays, GrayColorModel.sGrays, GrayColorModel.sGrays);
    }
    
    private static byte[] createGrayScale() {
        final byte[] array = new byte[256];
        for (int i = 0; i < 256; ++i) {
            array[i] = (byte)i;
        }
        return array;
    }
    
    static {
        sGrays = createGrayScale();
    }
}
