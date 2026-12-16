// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d.color;

import java.awt.Color;

public final class GrayScaleColorConverter implements ColorConverter
{
    private static final int RED_WEIGHT = 77;
    private static final int GREEN_WEIGTH = 150;
    private static final int BLUE_WEIGHT = 28;
    private static final GrayScaleColorConverter SINGLETON;
    
    private GrayScaleColorConverter() {
    }
    
    public static GrayScaleColorConverter getInstance() {
        return GrayScaleColorConverter.SINGLETON;
    }
    
    @Override
    public Color convert(final Color color) {
        final float kValue = (77 * color.getRed() + 150 * color.getGreen() + 28 * color.getBlue()) / 255.0f / 255.0f;
        return ColorUtil.toCMYKGrayColor(kValue);
    }
    
    static {
        SINGLETON = new GrayScaleColorConverter();
    }
}
