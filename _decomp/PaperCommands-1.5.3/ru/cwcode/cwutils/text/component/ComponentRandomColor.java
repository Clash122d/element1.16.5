// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.text.component;

import ru.cwcode.cwutils.collections.CollectionUtils;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;

public class ComponentRandomColor
{
    public static Component of(final String text, final TextColor... colors) {
        Component component = Component.empty();
        if (colors.length == 0) {
            for (int i = 0; i < text.length(); ++i) {
                component = component.append(Component.text(text.charAt(i)).color(TextColor.color((int)(Math.random() * 255.0), (int)(Math.random() * 255.0), (int)(Math.random() * 255.0))));
            }
            return component;
        }
        for (int i = 0; i < text.length(); ++i) {
            component = component.append(Component.text(text.charAt(i)).color((TextColor)CollectionUtils.getRandomArrayEntry(colors)));
        }
        return component;
    }
}
