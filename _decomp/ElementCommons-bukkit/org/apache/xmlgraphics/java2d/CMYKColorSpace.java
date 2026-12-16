// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d;

import java.awt.color.ColorSpace;

public class CMYKColorSpace extends ColorSpace
{
    private static final long serialVersionUID = 2925508946083542974L;
    private static CMYKColorSpace instance;
    
    protected CMYKColorSpace(final int type, final int numcomponents) {
        super(type, numcomponents);
    }
    
    public static CMYKColorSpace getInstance() {
        if (CMYKColorSpace.instance == null) {
            CMYKColorSpace.instance = new CMYKColorSpace(9, 4);
        }
        return CMYKColorSpace.instance;
    }
    
    @Override
    public float[] toRGB(final float[] colorvalue) {
        return new float[] { (1.0f - colorvalue[0]) * (1.0f - colorvalue[3]), (1.0f - colorvalue[1]) * (1.0f - colorvalue[3]), (1.0f - colorvalue[2]) * (1.0f - colorvalue[3]) };
    }
    
    @Override
    public float[] fromRGB(final float[] rgbvalue) {
        throw new UnsupportedOperationException("NYI");
    }
    
    @Override
    public float[] toCIEXYZ(final float[] colorvalue) {
        throw new UnsupportedOperationException("NYI");
    }
    
    @Override
    public float[] fromCIEXYZ(final float[] colorvalue) {
        throw new UnsupportedOperationException("NYI");
    }
}
