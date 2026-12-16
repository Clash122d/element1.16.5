// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.state;

public enum RenderingMode
{
    FILL(0), 
    STROKE(1), 
    FILL_STROKE(2), 
    NEITHER(3), 
    FILL_CLIP(4), 
    STROKE_CLIP(5), 
    FILL_STROKE_CLIP(6), 
    NEITHER_CLIP(7);
    
    private static final RenderingMode[] VALUES;
    private final int value;
    
    public static RenderingMode fromInt(final int value) {
        return RenderingMode.VALUES[value];
    }
    
    private RenderingMode(final int value) {
        this.value = value;
    }
    
    public int intValue() {
        return this.value;
    }
    
    public boolean isFill() {
        return this == RenderingMode.FILL || this == RenderingMode.FILL_STROKE || this == RenderingMode.FILL_CLIP || this == RenderingMode.FILL_STROKE_CLIP;
    }
    
    public boolean isStroke() {
        return this == RenderingMode.STROKE || this == RenderingMode.FILL_STROKE || this == RenderingMode.STROKE_CLIP || this == RenderingMode.FILL_STROKE_CLIP;
    }
    
    public boolean isClip() {
        return this == RenderingMode.FILL_CLIP || this == RenderingMode.STROKE_CLIP || this == RenderingMode.FILL_STROKE_CLIP || this == RenderingMode.NEITHER_CLIP;
    }
    
    static {
        VALUES = values();
    }
}
