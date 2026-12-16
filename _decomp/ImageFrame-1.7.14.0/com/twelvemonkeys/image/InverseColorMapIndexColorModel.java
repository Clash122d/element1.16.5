// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

import com.twelvemonkeys.lang.StringUtil;
import java.awt.Image;
import com.twelvemonkeys.lang.Validate;
import java.awt.image.IndexColorModel;

public class InverseColorMapIndexColorModel extends IndexColorModel
{
    protected int[] rgbs;
    protected int mapSize;
    protected InverseColorMap inverseMap;
    private static final int ALPHA_THRESHOLD = 128;
    private int whiteIndex;
    private static final int WHITE = 16777215;
    private static final int RGB_MASK = 16777215;
    
    public InverseColorMapIndexColorModel(final IndexColorModel indexColorModel) {
        this(Validate.notNull(indexColorModel, "color model"), getRGBs(indexColorModel));
    }
    
    private InverseColorMapIndexColorModel(final IndexColorModel indexColorModel, final int[] array) {
        super(indexColorModel.getComponentSize()[0], indexColorModel.getMapSize(), array, 0, indexColorModel.getTransferType(), indexColorModel.getValidPixels());
        this.inverseMap = null;
        this.whiteIndex = -1;
        this.rgbs = array;
        this.mapSize = this.rgbs.length;
        this.inverseMap = new InverseColorMap(this.rgbs);
        this.whiteIndex = this.getWhiteIndex();
    }
    
    private static int[] getRGBs(final IndexColorModel indexColorModel) {
        final int[] rgb = new int[indexColorModel.getMapSize()];
        indexColorModel.getRGBs(rgb);
        return rgb;
    }
    
    public InverseColorMapIndexColorModel(final int bits, final int size, final int[] cmap, final int start, final boolean hasalpha, final int trans, final int transferType) {
        super(bits, size, cmap, start, hasalpha, trans, transferType);
        this.inverseMap = null;
        this.whiteIndex = -1;
        this.rgbs = getRGBs(this);
        this.mapSize = this.rgbs.length;
        this.inverseMap = new InverseColorMap(this.rgbs, trans);
        this.whiteIndex = this.getWhiteIndex();
    }
    
    public InverseColorMapIndexColorModel(final int bits, final int size, final byte[] r, final byte[] g, final byte[] b, final int trans) {
        super(bits, size, r, g, b, trans);
        this.inverseMap = null;
        this.whiteIndex = -1;
        this.rgbs = getRGBs(this);
        this.mapSize = this.rgbs.length;
        this.inverseMap = new InverseColorMap(this.rgbs, trans);
        this.whiteIndex = this.getWhiteIndex();
    }
    
    public InverseColorMapIndexColorModel(final int bits, final int size, final byte[] r, final byte[] g, final byte[] b) {
        super(bits, size, r, g, b);
        this.inverseMap = null;
        this.whiteIndex = -1;
        this.rgbs = getRGBs(this);
        this.mapSize = this.rgbs.length;
        this.inverseMap = new InverseColorMap(this.rgbs);
        this.whiteIndex = this.getWhiteIndex();
    }
    
    private int getWhiteIndex() {
        for (int i = 0; i < this.rgbs.length; ++i) {
            if ((this.rgbs[i] & 0xFFFFFF) == 0xFFFFFF) {
                return i;
            }
        }
        return -1;
    }
    
    public static IndexColorModel create(final Image image, final int n, final int n2) {
        final IndexColorModel indexColorModel = IndexImage.getIndexColorModel(image, n, n2);
        InverseColorMapIndexColorModel inverseColorMapIndexColorModel;
        if (indexColorModel instanceof InverseColorMapIndexColorModel) {
            inverseColorMapIndexColorModel = (InverseColorMapIndexColorModel)indexColorModel;
        }
        else {
            inverseColorMapIndexColorModel = new InverseColorMapIndexColorModel(indexColorModel);
        }
        return inverseColorMapIndexColorModel;
    }
    
    @Override
    public Object getDataElements(final int n, final Object o) {
        int n2;
        if (n >>> 24 < 128 && this.getTransparentPixel() != -1) {
            n2 = this.getTransparentPixel();
        }
        else {
            final int n3 = n & 0xFFFFFF;
            if (n3 == 16777215 && this.whiteIndex != -1) {
                n2 = this.whiteIndex;
            }
            else {
                n2 = this.inverseMap.getIndexNearest(n3);
            }
        }
        return this.installpixel(o, n2);
    }
    
    private Object installpixel(Object o, final int n) {
        switch (this.transferType) {
            case 3: {
                int[] array;
                if (o == null) {
                    array = (int[])(o = new int[] { 0 });
                }
                else {
                    array = (int[])o;
                }
                array[0] = n;
                break;
            }
            case 0: {
                byte[] array2;
                if (o == null) {
                    array2 = (byte[])(o = new byte[] { 0 });
                }
                else {
                    array2 = (byte[])o;
                }
                array2[0] = (byte)n;
                break;
            }
            case 1: {
                short[] array3;
                if (o == null) {
                    array3 = (short[])(o = new short[] { 0 });
                }
                else {
                    array3 = (short[])o;
                }
                array3[0] = (short)n;
                break;
            }
            default: {
                throw new UnsupportedOperationException("This method has not been implemented for transferType " + this.transferType);
            }
        }
        return o;
    }
    
    @Override
    public String toString() {
        return StringUtil.replace(super.toString(), "IndexColorModel: ", this.getClass().getName() + ": ");
    }
}
