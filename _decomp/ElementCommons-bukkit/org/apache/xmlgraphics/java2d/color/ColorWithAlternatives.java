// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d.color;

import java.util.Arrays;
import java.awt.color.ColorSpace;
import java.awt.Color;

public class ColorWithAlternatives extends Color
{
    private static final long serialVersionUID = -6125884937776779150L;
    private Color[] alternativeColors;
    
    public ColorWithAlternatives(final float r, final float g, final float b, final float a, final Color[] alternativeColors) {
        super(r, g, b, a);
        this.initAlternativeColors(alternativeColors);
    }
    
    public ColorWithAlternatives(final float r, final float g, final float b, final Color[] alternativeColors) {
        super(r, g, b);
        this.initAlternativeColors(alternativeColors);
    }
    
    public ColorWithAlternatives(final int rgba, final boolean hasalpha, final Color[] alternativeColors) {
        super(rgba, hasalpha);
        this.initAlternativeColors(alternativeColors);
    }
    
    public ColorWithAlternatives(final int r, final int g, final int b, final int a, final Color[] alternativeColors) {
        super(r, g, b, a);
        this.initAlternativeColors(alternativeColors);
    }
    
    public ColorWithAlternatives(final int r, final int g, final int b, final Color[] alternativeColors) {
        super(r, g, b);
        this.initAlternativeColors(alternativeColors);
    }
    
    public ColorWithAlternatives(final int rgb, final Color[] alternativeColors) {
        super(rgb);
        this.initAlternativeColors(alternativeColors);
    }
    
    public ColorWithAlternatives(final ColorSpace cspace, final float[] components, final float alpha, final Color[] alternativeColors) {
        super(cspace, components, alpha);
        this.initAlternativeColors(alternativeColors);
    }
    
    private void initAlternativeColors(final Color[] colors) {
        if (colors != null) {
            System.arraycopy(colors, 0, this.alternativeColors = new Color[colors.length], 0, colors.length);
        }
    }
    
    public Color[] getAlternativeColors() {
        if (this.alternativeColors != null) {
            final Color[] cols = new Color[this.alternativeColors.length];
            System.arraycopy(this.alternativeColors, 0, cols, 0, this.alternativeColors.length);
            return cols;
        }
        return new Color[0];
    }
    
    public boolean hasAlternativeColors() {
        return this.alternativeColors != null && this.alternativeColors.length > 0;
    }
    
    public boolean hasSameAlternativeColors(final ColorWithAlternatives col) {
        if (!this.hasAlternativeColors()) {
            return !col.hasAlternativeColors();
        }
        if (!col.hasAlternativeColors()) {
            return false;
        }
        final Color[] alt1 = this.getAlternativeColors();
        final Color[] alt2 = col.getAlternativeColors();
        if (alt1.length != alt2.length) {
            return false;
        }
        for (int i = 0, c = alt1.length; i < c; ++i) {
            final Color c2 = alt1[i];
            final Color c3 = alt2[i];
            if (!ColorUtil.isSameColor(c2, c3)) {
                return false;
            }
        }
        return true;
    }
    
    public Color getFirstAlternativeOfType(final int colorSpaceType) {
        if (this.hasAlternativeColors()) {
            for (final Color alternativeColor : this.alternativeColors) {
                if (alternativeColor.getColorSpace().getType() == colorSpaceType) {
                    return alternativeColor;
                }
            }
        }
        return null;
    }
    
    @Override
    public int hashCode() {
        int hash = super.hashCode();
        if (this.alternativeColors != null) {
            hash = 37 * hash + Arrays.hashCode(this.alternativeColors);
        }
        return hash;
    }
}
