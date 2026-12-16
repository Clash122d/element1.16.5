// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.colors;

import org.jetbrains.annotations.NotNull;
import net.kyori.adventure.util.RGBLike;
import net.kyori.adventure.text.format.TextColor;
import java.util.List;

public class ColorUtils
{
    private static final List<String> colors;
    
    @NotNull
    public static TextColor lerpManyColors(final int i, final float sectionLen, final TextColor... colors) {
        return TextColor.lerp(i % sectionLen / sectionLen, colors[(int)Math.floor(i / sectionLen)], colors[(int)Math.ceil(i / sectionLen)]);
    }
    
    public static TextColor lerpManyColors(final float lerp, final TextColor... colors) {
        final double sectionLen = 255.0 * (colors.length - 1);
        final int i = (int)(sectionLen * (colors.length - 1) * lerp);
        return TextColor.lerp((float)(i % sectionLen / sectionLen), colors[(int)Math.floor(i / sectionLen)], colors[(int)Math.ceil(i / sectionLen)]);
    }
    
    public static boolean isColor(final String color) {
        return ColorUtils.colors.contains(color);
    }
    
    public static List<String> getColors() {
        return ColorUtils.colors;
    }
    
    static {
        colors = List.of("0123456789abcdef".split(""));
    }
}
