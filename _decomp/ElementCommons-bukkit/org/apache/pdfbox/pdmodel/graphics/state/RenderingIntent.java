// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.state;

public enum RenderingIntent
{
    ABSOLUTE_COLORIMETRIC("AbsoluteColorimetric"), 
    RELATIVE_COLORIMETRIC("RelativeColorimetric"), 
    SATURATION("Saturation"), 
    PERCEPTUAL("Perceptual");
    
    private final String value;
    
    public static RenderingIntent fromString(final String value) {
        for (final RenderingIntent instance : values()) {
            if (instance.value.equals(value)) {
                return instance;
            }
        }
        return RenderingIntent.RELATIVE_COLORIMETRIC;
    }
    
    private RenderingIntent(final String value) {
        this.value = value;
    }
    
    public String stringValue() {
        return this.value;
    }
}
