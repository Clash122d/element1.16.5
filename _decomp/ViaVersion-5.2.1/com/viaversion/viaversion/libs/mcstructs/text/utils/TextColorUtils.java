// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.utils;

import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.libs.mcstructs.text.components.StringComponent;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.viaversion.libs.mcstructs.core.TextFormatting;

public class TextColorUtils
{
    public static ATextComponent gradient(final String s, final TextFormatting... colors) {
        if (colors.length == 0) {
            return new StringComponent(s);
        }
        if (colors.length == 1) {
            return new StringComponent(s).setStyle(new Style().setFormatting(colors[0]));
        }
        final ATextComponent out = new StringComponent("");
        final float[] fractions = new float[colors.length];
        for (int i = 0; i < colors.length; ++i) {
            fractions[i] = i / (float)(colors.length - 1);
        }
        final char[] chars = s.toCharArray();
        for (int j = 0; j < chars.length; ++j) {
            final float progress = j / (float)(chars.length - 1);
            int fromI = 0;
            int toI = 0;
            for (int k = 0; k < colors.length - 1; ++k) {
                if (progress >= fractions[k] && progress <= fractions[k + 1]) {
                    fromI = k;
                    toI = k + 1;
                    break;
                }
            }
            final float ratio = (progress - fractions[fromI]) / (fractions[toI] - fractions[fromI]);
            final int rgb = interpolate(colors[fromI], colors[toI], ratio);
            out.append(new StringComponent(String.valueOf(chars[j])).setStyle(new Style().setColor(rgb)));
        }
        return out;
    }
    
    public static ATextComponent rainbow(final String s) {
        return gradient(s, new TextFormatting(16711680), new TextFormatting(16776960), new TextFormatting(65280), new TextFormatting(65535), new TextFormatting(255), new TextFormatting(16711935), new TextFormatting(16711680));
    }
    
    private static int interpolate(final TextFormatting from, final TextFormatting to, final float ratio) {
        final int ar = from.getRgbValue() >> 16 & 0xFF;
        final int ag = from.getRgbValue() >> 8 & 0xFF;
        final int ab = from.getRgbValue() & 0xFF;
        final int br = to.getRgbValue() >> 16 & 0xFF;
        final int bg = to.getRgbValue() >> 8 & 0xFF;
        final int bb = to.getRgbValue() & 0xFF;
        final int r = (int)(ar + (br - ar) * ratio);
        final int g = (int)(ag + (bg - ag) * ratio);
        final int b = (int)(ab + (bb - ab) * ratio);
        return r << 16 | g << 8 | b;
    }
}
