// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.color;

import java.awt.color.ColorSpace;
import java.awt.image.ComponentColorModel;

public final class Int16ComponentColorModel extends ComponentColorModel
{
    private final ComponentColorModel delegate;
    
    public Int16ComponentColorModel(final ColorSpace colorSpace, final boolean b, final boolean b2) {
        super(colorSpace, b, b2, b ? 3 : 1, 2);
        this.delegate = new ComponentColorModel(colorSpace, b, b2, b ? 3 : 1, 1);
    }
    
    private void remap(final short[] array, final int n) {
        final short n2 = array[n];
        if (n2 < 0) {
            array[n] = (short)(n2 + 32768);
        }
        else {
            array[n] = (short)(n2 - 32768);
        }
    }
    
    @Override
    public int getRed(final Object inData) {
        this.remap((short[])inData, 0);
        return this.delegate.getRed(inData);
    }
    
    @Override
    public int getGreen(final Object inData) {
        this.remap((short[])inData, 1);
        return this.delegate.getGreen(inData);
    }
    
    @Override
    public int getBlue(final Object inData) {
        this.remap((short[])inData, 2);
        return this.delegate.getBlue(inData);
    }
}
