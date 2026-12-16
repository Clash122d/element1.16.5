// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d.color;

import java.awt.color.ICC_Profile;
import java.awt.color.ColorSpace;
import java.awt.color.ICC_ColorSpace;

public class ICCColorSpaceWithIntent extends ICC_ColorSpace implements ColorSpaceOrigin
{
    private static final long serialVersionUID = -3338065900662625221L;
    static final ColorSpace SRGB;
    private RenderingIntent intent;
    private String profileName;
    private String profileURI;
    
    public ICCColorSpaceWithIntent(final ICC_Profile p, final RenderingIntent intent, final String profileName, final String profileURI) {
        super(p);
        this.intent = intent;
        if (intent != RenderingIntent.AUTO) {
            final byte[] hdr = p.getData(1751474532);
            hdr[64] = (byte)intent.getIntegerValue();
        }
        this.profileName = profileName;
        this.profileURI = profileURI;
    }
    
    public float[] intendedToRGB(final float[] values) {
        switch (this.intent) {
            case ABSOLUTE_COLORIMETRIC: {
                return this.absoluteColorimetricToRGB(values);
            }
            case PERCEPTUAL:
            case AUTO: {
                return this.perceptualToRGB(values);
            }
            case RELATIVE_COLORIMETRIC: {
                return this.relativeColorimetricToRGB(values);
            }
            case SATURATION: {
                return this.saturationToRGB(values);
            }
            default: {
                throw new RuntimeException("invalid intent:" + this.intent);
            }
        }
    }
    
    private float[] perceptualToRGB(final float[] values) {
        return this.toRGB(values);
    }
    
    private float[] relativeColorimetricToRGB(final float[] values) {
        final float[] ciexyz = this.toCIEXYZ(values);
        return ICCColorSpaceWithIntent.SRGB.fromCIEXYZ(ciexyz);
    }
    
    private float[] absoluteColorimetricToRGB(final float[] values) {
        return this.perceptualToRGB(values);
    }
    
    private float[] saturationToRGB(final float[] values) {
        return this.perceptualToRGB(values);
    }
    
    @Override
    public String getProfileName() {
        return this.profileName;
    }
    
    @Override
    public String getProfileURI() {
        return this.profileURI;
    }
    
    static {
        SRGB = ColorSpace.getInstance(1000);
    }
}
