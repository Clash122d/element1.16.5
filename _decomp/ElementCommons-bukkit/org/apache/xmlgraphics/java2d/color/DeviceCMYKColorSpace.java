// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d.color;

import java.awt.color.ColorSpace;
import java.awt.Color;

public class DeviceCMYKColorSpace extends AbstractDeviceSpecificColorSpace implements ColorSpaceOrigin
{
    private static final long serialVersionUID = 2925508946083542974L;
    public static final String PSEUDO_PROFILE_NAME = "#CMYK";
    
    public DeviceCMYKColorSpace() {
        super(9, 4);
    }
    
    @Deprecated
    public static DeviceCMYKColorSpace getInstance() {
        return ColorSpaces.getDeviceCMYKColorSpace();
    }
    
    @Override
    public float[] toRGB(final float[] colorvalue) {
        return new float[] { (1.0f - colorvalue[0]) * (1.0f - colorvalue[3]), (1.0f - colorvalue[1]) * (1.0f - colorvalue[3]), (1.0f - colorvalue[2]) * (1.0f - colorvalue[3]) };
    }
    
    @Override
    public float[] fromRGB(final float[] rgbvalue) {
        assert rgbvalue.length == 3;
        final float r = rgbvalue[0];
        final float g = rgbvalue[1];
        final float b = rgbvalue[2];
        if (r == g && r == b) {
            return new float[] { 0.0f, 0.0f, 0.0f, 1.0f - r };
        }
        final float c = 1.0f - r;
        final float m = 1.0f - g;
        final float y = 1.0f - b;
        final float k = Math.min(c, Math.min(m, y));
        return new float[] { c, m, y, k };
    }
    
    @Override
    public float[] toCIEXYZ(final float[] colorvalue) {
        throw new UnsupportedOperationException("NYI");
    }
    
    @Override
    public float[] fromCIEXYZ(final float[] colorvalue) {
        throw new UnsupportedOperationException("NYI");
    }
    
    public static Color createCMYKColor(final float[] cmykComponents) {
        final DeviceCMYKColorSpace cmykCs = ColorSpaces.getDeviceCMYKColorSpace();
        final Color cmykColor = new ColorWithAlternatives(cmykCs, cmykComponents, 1.0f, null);
        return cmykColor;
    }
    
    @Override
    public String getProfileName() {
        return "#CMYK";
    }
    
    @Override
    public String getProfileURI() {
        return null;
    }
}
