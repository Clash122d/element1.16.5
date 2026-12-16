// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.configuration;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Objects;
import java.util.Arrays;
import java.util.Collections;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import com.sk89q.worldedit.util.formatting.text.serializer.legacy.LegacyComponentSerializer;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.WorldEditText;
import java.util.Locale;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.util.formatting.text.Component;
import java.util.regex.Pattern;

public class Caption
{
    private static final Pattern colorCodes;
    
    public static String toString(final Component component) {
        return toString(component, WorldEdit.getInstance().getTranslationManager().getDefaultLocale());
    }
    
    public static String toString(final Component component, final Locale locale) {
        return WorldEditText.reduceToText(color(component), locale);
    }
    
    public static Component color(final Component component, final Locale locale) {
        return color(WorldEditText.format(component, locale));
    }
    
    private static Component color(TextComponent text) {
        final String content = text.content();
        if (Caption.colorCodes.matcher(content).find()) {
            final TextComponent legacy = LegacyComponentSerializer.legacy().deserialize(content, '&');
            legacy.style().merge(text.style(), Style.Merge.Strategy.IF_ABSENT_ON_TARGET);
            if (!text.children().isEmpty()) {
                text = ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder()).append(legacy)).append(text.children())).build();
            }
            else {
                text = legacy;
            }
        }
        return text;
    }
    
    private static List<Component> color(final Component input, List<Component> components) {
        TextColor lastColor = input.color();
        if (!components.isEmpty()) {
            for (int i = 0; i < components.size(); ++i) {
                Component child;
                final Component original = child = components.get(i);
                if (child.color() == null && lastColor != null) {
                    child = child.color(lastColor);
                }
                child = color(child);
                if (original != child) {
                    if (!(components instanceof ArrayList)) {
                        components = new ArrayList<Component>(components);
                    }
                    components.set(i, child);
                }
                if (child.color() != null) {
                    lastColor = child.color();
                }
            }
        }
        return components;
    }
    
    public static Component color(Component parent) {
        if (parent instanceof final TextComponent textComponent) {
            parent = color(textComponent);
        }
        TextColor lastColor = parent.color();
        List<Component> children = parent.children();
        if (children != (children = color(parent, children))) {
            parent = parent.children(children);
        }
        if (parent instanceof final TranslatableComponent tc) {
            List<Component> args = tc.args();
            if (args != (args = color(parent, args))) {
                parent = tc.args(args);
            }
        }
        if (parent.color() == null) {
            if (!children.isEmpty()) {
                lastColor = children.get(children.size() - 1).color();
            }
            if (lastColor != null) {
                parent = parent.color(lastColor);
            }
        }
        return parent;
    }
    
    public static TranslatableComponent of(@Nonnull final String key, @Nullable final TextColor color, @Nonnull final List<? extends Component> args) {
        return TranslatableComponent.of(key, color, Collections.emptySet(), args);
    }
    
    @Nonnull
    public static TranslatableComponent of(@Nonnull final String key, final Object... args) {
        final List<Component> components = Arrays.stream(args).map(arg -> (arg instanceof Component) ? arg : TextComponent.of(Objects.toString(arg))).collect((Collector<? super Object, ?, List<Component>>)Collectors.toList());
        return TranslatableComponent.of(key, components);
    }
    
    static {
        colorCodes = Pattern.compile("&([0-9a-o])");
    }
}
