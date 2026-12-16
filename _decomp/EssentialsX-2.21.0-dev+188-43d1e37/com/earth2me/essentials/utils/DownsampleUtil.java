// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.utils;

import com.earth2me.essentials.libs.kyori.adventure.util.HSVLike;

public final class DownsampleUtil
{
    private static final NamedTextColor[] VALUES;
    
    private DownsampleUtil() {
    }
    
    public static String nearestTo(final int rgb) {
        final HSVLike any = HSVLike.fromRGB(rgb >> 16 & 0xFF, rgb >> 8 & 0xFF, rgb & 0xFF);
        float matchedDistance = Float.MAX_VALUE;
        NamedTextColor match = DownsampleUtil.VALUES[0];
        for (final NamedTextColor potential : DownsampleUtil.VALUES) {
            final float distance = distance(any, potential.hsv);
            if (distance < matchedDistance) {
                match = potential;
                matchedDistance = distance;
            }
            if (distance == 0.0f) {
                break;
            }
        }
        return match.code;
    }
    
    private static float distance(final HSVLike self, final HSVLike other) {
        final float hueDistance = 3.0f * Math.abs(self.h() - other.h());
        final float saturationDiff = self.s() - other.s();
        final float valueDiff = self.v() - other.v();
        return hueDistance * hueDistance + saturationDiff * saturationDiff + valueDiff * valueDiff;
    }
    
    static {
        VALUES = new NamedTextColor[] { new NamedTextColor("0", 0), new NamedTextColor("1", 170), new NamedTextColor("2", 43520), new NamedTextColor("3", 43690), new NamedTextColor("4", 11141120), new NamedTextColor("5", 11141290), new NamedTextColor("6", 16755200), new NamedTextColor("7", 11184810), new NamedTextColor("8", 5592405), new NamedTextColor("9", 5592575), new NamedTextColor("a", 5635925), new NamedTextColor("b", 5636095), new NamedTextColor("c", 16733525), new NamedTextColor("d", 16733695), new NamedTextColor("e", 16777045), new NamedTextColor("f", 16777215) };
    }
    
    private static final class NamedTextColor
    {
        private final String code;
        private final int value;
        private final HSVLike hsv;
        
        private NamedTextColor(final String code, final int value) {
            this.code = code;
            this.value = value;
            this.hsv = HSVLike.fromRGB(this.red(), this.green(), this.blue());
        }
        
        private int red() {
            return this.value >> 16 & 0xFF;
        }
        
        private int green() {
            return this.value >> 8 & 0xFF;
        }
        
        private int blue() {
            return this.value & 0xFF;
        }
    }
}
