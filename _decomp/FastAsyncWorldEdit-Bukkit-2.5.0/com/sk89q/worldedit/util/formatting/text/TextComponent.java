// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import java.util.function.Consumer;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import java.util.Set;
import com.sk89q.worldedit.util.formatting.text.util.ShadyPines;
import com.sk89q.worldedit.util.formatting.text.format.TextDecoration;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import java.util.Iterator;
import java.util.Arrays;

public interface TextComponent extends BuildableComponent<TextComponent, Builder>, ScopedComponent<TextComponent>
{
    default TextComponent empty() {
        return TextComponentImpl.EMPTY;
    }
    
    default TextComponent newline() {
        return TextComponentImpl.NEWLINE;
    }
    
    default TextComponent space() {
        return TextComponentImpl.SPACE;
    }
    
    default TextComponent join(final Component separator, final Component... components) {
        return join(separator, Arrays.asList(components));
    }
    
    default TextComponent join(final Component separator, final Iterable<? extends Component> components) {
        final Iterator<? extends Component> it = components.iterator();
        if (!it.hasNext()) {
            return empty();
        }
        final Builder builder = builder();
        while (it.hasNext()) {
            builder.append((Component)it.next());
            if (it.hasNext()) {
                builder.append(separator);
            }
        }
        return ((ComponentBuilder<TextComponent, B>)builder).build();
    }
    
    default TextComponent of(final String content) {
        if (content.isEmpty()) {
            return empty();
        }
        return ((ComponentBuilder<TextComponent, B>)builder(content)).build();
    }
    
    default TextComponent of(final String content, final TextColor color) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)builder(content)).color(color)).build();
    }
    
    default TextComponent of(final String content, final TextColor color, final TextDecoration... decorations) {
        return of(content, color, ShadyPines.enumSet(TextDecoration.class, decorations));
    }
    
    default TextComponent of(final String content, final TextColor color, final Set<TextDecoration> decorations) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)((ComponentBuilder<C, Builder>)builder(content)).color(color)).decorations(decorations, true)).build();
    }
    
    default TextComponent of(final String content, final Style style) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)builder(content)).style(style)).build();
    }
    
    default TextComponent of(final boolean value) {
        return of(String.valueOf(value));
    }
    
    default TextComponent of(final boolean value, final TextColor color) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)builder(String.valueOf(value))).color(color)).build();
    }
    
    default TextComponent of(final boolean value, final TextColor color, final TextDecoration... decorations) {
        return of(String.valueOf(value), color, ShadyPines.enumSet(TextDecoration.class, decorations));
    }
    
    default TextComponent of(final boolean value, final TextColor color, final Set<TextDecoration> decorations) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)((ComponentBuilder<C, Builder>)builder(String.valueOf(value))).color(color)).decorations(decorations, true)).build();
    }
    
    default TextComponent of(final boolean value, final Style style) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)builder(String.valueOf(value))).style(style)).build();
    }
    
    default TextComponent of(final char value) {
        if (value == '\n') {
            return newline();
        }
        if (value == ' ') {
            return space();
        }
        return of(String.valueOf(value));
    }
    
    default TextComponent of(final char value, final TextColor color) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)builder(String.valueOf(value))).color(color)).build();
    }
    
    default TextComponent of(final char value, final TextColor color, final TextDecoration... decorations) {
        return of(String.valueOf(value), color, ShadyPines.enumSet(TextDecoration.class, decorations));
    }
    
    default TextComponent of(final char value, final TextColor color, final Set<TextDecoration> decorations) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)((ComponentBuilder<C, Builder>)builder(String.valueOf(value))).color(color)).decorations(decorations, true)).build();
    }
    
    default TextComponent of(final char value, final Style style) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)builder(String.valueOf(value))).style(style)).build();
    }
    
    default TextComponent of(final double value) {
        return of(String.valueOf(value));
    }
    
    default TextComponent of(final double value, final TextColor color) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)builder(String.valueOf(value))).color(color)).build();
    }
    
    default TextComponent of(final double value, final TextColor color, final TextDecoration... decorations) {
        return of(String.valueOf(value), color, ShadyPines.enumSet(TextDecoration.class, decorations));
    }
    
    default TextComponent of(final double value, final TextColor color, final Set<TextDecoration> decorations) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)((ComponentBuilder<C, Builder>)builder(String.valueOf(value))).color(color)).decorations(decorations, true)).build();
    }
    
    default TextComponent of(final double value, final Style style) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)builder(String.valueOf(value))).style(style)).build();
    }
    
    default TextComponent of(final float value) {
        return of(String.valueOf(value));
    }
    
    default TextComponent of(final float value, final TextColor color) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)builder(String.valueOf(value))).color(color)).build();
    }
    
    default TextComponent of(final float value, final TextColor color, final TextDecoration... decorations) {
        return of(String.valueOf(value), color, ShadyPines.enumSet(TextDecoration.class, decorations));
    }
    
    default TextComponent of(final float value, final TextColor color, final Set<TextDecoration> decorations) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)((ComponentBuilder<C, Builder>)builder(String.valueOf(value))).color(color)).decorations(decorations, true)).build();
    }
    
    default TextComponent of(final float value, final Style style) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)builder(String.valueOf(value))).style(style)).build();
    }
    
    default TextComponent of(final int value) {
        return of(String.valueOf(value));
    }
    
    default TextComponent of(final int value, final TextColor color) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)builder(String.valueOf(value))).color(color)).build();
    }
    
    default TextComponent of(final int value, final TextColor color, final TextDecoration... decorations) {
        return of(String.valueOf(value), color, ShadyPines.enumSet(TextDecoration.class, decorations));
    }
    
    default TextComponent of(final int value, final TextColor color, final Set<TextDecoration> decorations) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)((ComponentBuilder<C, Builder>)builder(String.valueOf(value))).color(color)).decorations(decorations, true)).build();
    }
    
    default TextComponent of(final int value, final Style style) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)builder(String.valueOf(value))).style(style)).build();
    }
    
    default TextComponent of(final long value) {
        return of(String.valueOf(value));
    }
    
    default TextComponent of(final long value, final TextColor color) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)builder(String.valueOf(value))).color(color)).build();
    }
    
    default TextComponent of(final long value, final TextColor color, final TextDecoration... decorations) {
        return of(String.valueOf(value), color, ShadyPines.enumSet(TextDecoration.class, decorations));
    }
    
    default TextComponent of(final long value, final TextColor color, final Set<TextDecoration> decorations) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)((ComponentBuilder<C, Builder>)builder(String.valueOf(value))).color(color)).decorations(decorations, true)).build();
    }
    
    default TextComponent of(final long value, final Style style) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, Builder>)builder(String.valueOf(value))).style(style)).build();
    }
    
    default Builder builder() {
        return new TextComponentImpl.BuilderImpl();
    }
    
    default Builder builder(final String content) {
        return builder().content(content);
    }
    
    default Builder builder(final String content, final TextColor color) {
        return ((ComponentBuilder<C, Builder>)builder(content)).color(color);
    }
    
    default TextComponent make(final Consumer<? super Builder> consumer) {
        final Builder builder = builder();
        return AbstractComponentBuilder.configureAndBuild(builder, consumer);
    }
    
    default TextComponent make(final String content, final Consumer<? super Builder> consumer) {
        final Builder builder = builder(content);
        return AbstractComponentBuilder.configureAndBuild(builder, consumer);
    }
    
    String content();
    
    TextComponent content(final String content);
    
    boolean isEmpty();
    
    public interface Builder extends ComponentBuilder<TextComponent, Builder>
    {
        Builder content(final String content);
    }
}
