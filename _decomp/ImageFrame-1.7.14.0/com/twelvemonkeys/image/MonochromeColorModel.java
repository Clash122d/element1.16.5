// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

import java.awt.image.IndexColorModel;

public class MonochromeColorModel extends IndexColorModel
{
    private static final int[] MONO_PALETTE;
    private static MonochromeColorModel sInstance;
    
    private MonochromeColorModel() {
        super(1, 2, MonochromeColorModel.MONO_PALETTE, 0, false, -1, 0);
    }
    
    public static IndexColorModel getInstance() {
        return MonochromeColorModel.sInstance;
    }
    
    @Override
    public synchronized Object getDataElements(final int n, final Object o) {
        final int n2 = (222 * (n >> 16 & 0xFF) + 707 * (n >> 8 & 0xFF) + 71 * (n & 0xFF)) / 1000;
        byte[] array;
        if (o != null) {
            array = (byte[])o;
        }
        else {
            array = new byte[] { 0 };
        }
        if (n2 <= 128) {
            array[0] = 0;
        }
        else {
            array[0] = 1;
        }
        return array;
    }
    
    static {
        MONO_PALETTE = new int[] { 0, 16777215 };
        MonochromeColorModel.sInstance = new MonochromeColorModel();
    }
}
