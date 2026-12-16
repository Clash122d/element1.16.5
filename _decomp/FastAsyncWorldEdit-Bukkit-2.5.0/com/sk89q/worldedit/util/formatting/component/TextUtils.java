// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.component;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import java.util.Locale;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import java.util.List;

public class TextUtils
{
    private TextUtils() {
    }
    
    public static Component join(final List<Component> components, final Component joiner) {
        final TextComponent.Builder builder = TextComponent.builder();
        for (int i = 0; i < components.size(); ++i) {
            builder.append(components.get(i));
            if (i < components.size() - 1) {
                builder.append(joiner);
            }
        }
        return ((ComponentBuilder<Component, B>)builder).build();
    }
    
    public static Locale getLocaleByMinecraftTag(final String locale) {
        return Locale.forLanguageTag(locale.replace('_', '-'));
    }
}
