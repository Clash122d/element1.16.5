// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.text.component;

import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import java.util.List;
import net.kyori.adventure.text.Component;

public class LegacyComponentUtil
{
    public static Component[] parse(final String[] text) {
        final Component[] components = new Component[text.length];
        for (int i = 0; i < text.length; ++i) {
            components[i] = parse(text[i]);
        }
        return components;
    }
    
    public static Component[] parse(final List<String> text) {
        final Component[] components = new Component[text.size()];
        for (int i = 0; i < text.size(); ++i) {
            components[i] = parse(text.get(i));
        }
        return components;
    }
    
    public static Component parse(final String text) {
        return LegacyComponentSerializer.builder().character('&').hexCharacter('#').build().deserialize(text);
    }
}
