// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentBuilder;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentLike;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TextReplacementConfig;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.translation.GlobalTranslator;
import java.util.Locale;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TextComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextColor;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import java.util.regex.Pattern;

final class ComponentHelper
{
    public static final Pattern SPECIAL_CHARACTERS_PATTERN;
    
    private ComponentHelper() {
    }
    
    public static Component highlight(final Component component, final TextColor highlightColor) {
        return component.replaceText(config -> {
            config.match(ComponentHelper.SPECIAL_CHARACTERS_PATTERN);
            config.replacement(match -> match.color(highlightColor));
        });
    }
    
    public static Component repeat(final Component component, final int repetitions) {
        final TextComponent.Builder builder = Component.text();
        for (int i = 0; i < repetitions; ++i) {
            builder.append(component);
        }
        return ((ComponentBuilder<Component, B>)builder).build();
    }
    
    public static int length(final Component component) {
        int length = 0;
        if (component instanceof TextComponent) {
            length += ((TextComponent)component).content().length();
        }
        final Component translated = GlobalTranslator.render(component, Locale.getDefault());
        for (final Component child : translated.children()) {
            length += length(child);
        }
        return length;
    }
    
    static {
        SPECIAL_CHARACTERS_PATTERN = Pattern.compile("[^\\s\\w\\-]");
    }
}
