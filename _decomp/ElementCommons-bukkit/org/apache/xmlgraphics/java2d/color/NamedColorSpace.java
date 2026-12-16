// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d.color;

import java.awt.Color;
import java.awt.color.ColorSpace;

public class NamedColorSpace extends ColorSpace implements ColorSpaceOrigin
{
    private static final long serialVersionUID = -8957543225908514658L;
    private final String name;
    private final float[] xyz;
    private final String profileName;
    private final String profileURI;
    
    public NamedColorSpace(final String name, final float[] xyz) {
        this(name, xyz, null, null);
    }
    
    public NamedColorSpace(final String name, final float[] xyz, final String profileName, final String profileURI) {
        super(6, 1);
        this.checkNumComponents(xyz, 3);
        if (name == null || name.trim().length() == 0) {
            throw new IllegalArgumentException("No name provided for named color space");
        }
        this.name = name.trim();
        System.arraycopy(xyz, 0, this.xyz = new float[3], 0, 3);
        this.profileName = profileName;
        this.profileURI = profileURI;
    }
    
    public NamedColorSpace(final String name, final Color color, final String profileName, final String profileURI) {
        this(name, color.getColorSpace().toCIEXYZ(color.getColorComponents(null)), profileName, profileURI);
    }
    
    public NamedColorSpace(final String name, final Color color) {
        this(name, color.getColorSpace().toCIEXYZ(color.getColorComponents(null)), null, null);
    }
    
    private void checkNumComponents(final float[] colorvalue, final int expected) {
        if (colorvalue == null) {
            throw new NullPointerException("color value may not be null");
        }
        if (colorvalue.length != expected) {
            throw new IllegalArgumentException("Expected " + expected + " components, but got " + colorvalue.length);
        }
    }
    
    public String getColorName() {
        return this.name;
    }
    
    @Override
    public String getProfileName() {
        return this.profileName;
    }
    
    @Override
    public String getProfileURI() {
        return this.profileURI;
    }
    
    public float[] getXYZ() {
        final float[] result = new float[this.xyz.length];
        System.arraycopy(this.xyz, 0, result, 0, this.xyz.length);
        return result;
    }
    
    public Color getRGBColor() {
        final float[] comps = this.toRGB(this.xyz);
        return new Color(comps[0], comps[1], comps[2]);
    }
    
    @Override
    public float getMinValue(final int component) {
        return this.getMaxValue(component);
    }
    
    @Override
    public float getMaxValue(final int component) {
        switch (component) {
            case 0: {
                return 1.0f;
            }
            default: {
                throw new IllegalArgumentException("A named color space only has 1 component!");
            }
        }
    }
    
    @Override
    public String getName(final int component) {
        switch (component) {
            case 0: {
                return "Tint";
            }
            default: {
                throw new IllegalArgumentException("A named color space only has 1 component!");
            }
        }
    }
    
    @Override
    public float[] fromCIEXYZ(final float[] colorvalue) {
        return new float[] { 1.0f };
    }
    
    @Override
    public float[] fromRGB(final float[] rgbvalue) {
        return new float[] { 1.0f };
    }
    
    @Override
    public float[] toCIEXYZ(final float[] colorvalue) {
        final float[] ret = new float[3];
        System.arraycopy(this.xyz, 0, ret, 0, this.xyz.length);
        return ret;
    }
    
    @Override
    public float[] toRGB(final float[] colorvalue) {
        final ColorSpace sRGB = ColorSpace.getInstance(1000);
        return sRGB.fromCIEXYZ(this.xyz);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof NamedColorSpace)) {
            return false;
        }
        final NamedColorSpace other = (NamedColorSpace)obj;
        if (!this.name.equals(other.name)) {
            return false;
        }
        for (int i = 0, c = this.xyz.length; i < c; ++i) {
            if (this.xyz[i] != other.xyz[i]) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int hashCode() {
        return (this.profileName + this.name).hashCode();
    }
    
    @Override
    public String toString() {
        return "Named Color Space: " + this.getColorName();
    }
}
