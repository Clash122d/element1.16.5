// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.text.component;

import ru.cwcode.cwutils.colors.ColorUtils;
import net.kyori.adventure.util.RGBLike;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;

public class ComponentGradient
{
    public static Component of(final String text, final TextColor... colors) {
        if (colors.length == 0) {
            return Component.text(text);
        }
        if (colors.length == 1) {
            return Component.text(text).color(colors[0]);
        }
        Component component = Component.empty();
        if (colors.length == 2) {
            for (int i = 0; i < text.length(); ++i) {
                component = component.append(Component.text(text.charAt(i)).color(TextColor.lerp((i + 1.0f) / text.length(), colors[0], colors[1])));
            }
            return component;
        }
        final float sectionLen = text.length() / (0.0f + colors.length - 1.0f);
        for (int j = 0; j < text.length(); ++j) {
            component = component.append(Component.text(text.charAt(j)).color(ColorUtils.lerpManyColors(j, sectionLen, colors)));
        }
        return component;
    }
}
