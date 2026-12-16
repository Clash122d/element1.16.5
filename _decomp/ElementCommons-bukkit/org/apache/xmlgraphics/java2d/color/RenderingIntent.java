// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d.color;

public enum RenderingIntent
{
    PERCEPTUAL(0), 
    RELATIVE_COLORIMETRIC(1), 
    ABSOLUTE_COLORIMETRIC(3), 
    SATURATION(2), 
    AUTO(4);
    
    private int intValue;
    
    private RenderingIntent(final int value) {
        this.intValue = value;
    }
    
    public int getIntegerValue() {
        return this.intValue;
    }
    
    public static RenderingIntent fromICCValue(final int value) {
        switch (value) {
            case 0: {
                return RenderingIntent.PERCEPTUAL;
            }
            case 1: {
                return RenderingIntent.RELATIVE_COLORIMETRIC;
            }
            case 3: {
                return RenderingIntent.ABSOLUTE_COLORIMETRIC;
            }
            case 2: {
                return RenderingIntent.SATURATION;
            }
            default: {
                throw new IllegalArgumentException("Invalid value for rendering intent: " + value);
            }
        }
    }
}
