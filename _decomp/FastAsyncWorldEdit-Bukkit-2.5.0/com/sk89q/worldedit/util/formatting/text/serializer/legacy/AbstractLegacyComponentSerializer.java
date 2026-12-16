// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.serializer.legacy;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import java.util.EnumSet;
import java.util.Set;
import java.util.Iterator;
import java.util.Collection;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.text.Component;
import java.util.Collections;
import java.util.ArrayList;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.format.TextFormat;
import java.util.List;
import com.sk89q.worldedit.util.formatting.text.format.TextDecoration;

abstract class AbstractLegacyComponentSerializer implements LegacyComponentSerializer
{
    private static final TextDecoration[] DECORATIONS;
    private static final String LEGACY_CHARS = "0123456789abcdefklmnor";
    private static final List<TextFormat> FORMATS;
    
    private static TextFormat formatByLegacyChar(final char legacy) {
        final int index = "0123456789abcdefklmnor".indexOf(legacy);
        return (index == -1) ? null : AbstractLegacyComponentSerializer.FORMATS.get(index);
    }
    
    private static char getLegacyChar(final TextFormat legacy) {
        final int index = AbstractLegacyComponentSerializer.FORMATS.indexOf(legacy);
        return "0123456789abcdefklmnor".charAt(index);
    }
    
    @Override
    public TextComponent deserialize(final String input, final char character) {
        int next = input.lastIndexOf(character, input.length() - 2);
        if (next == -1) {
            return this.finish(TextComponent.of(input));
        }
        final List<TextComponent> parts = new ArrayList<TextComponent>();
        TextComponent.Builder current = null;
        boolean reset = false;
        int pos = input.length();
        do {
            final TextFormat format = formatByLegacyChar(input.charAt(next + 1));
            if (format != null) {
                final int from = next + 2;
                if (from != pos) {
                    if (current != null) {
                        if (reset) {
                            parts.add(((ComponentBuilder<TextComponent, B>)current).build());
                            reset = false;
                            current = TextComponent.builder();
                        }
                        else {
                            current = ((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder()).append(((ComponentBuilder<Component, B>)current).build());
                        }
                    }
                    else {
                        current = TextComponent.builder();
                    }
                    current.content(input.substring(from, pos));
                }
                else if (current == null) {
                    current = TextComponent.builder();
                }
                reset |= applyFormat(current, format);
                pos = next;
            }
            next = input.lastIndexOf(character, next - 1);
        } while (next != -1);
        if (current != null) {
            parts.add(((ComponentBuilder<TextComponent, B>)current).build());
        }
        Collections.reverse(parts);
        return this.finish(((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder((pos > 0) ? input.substring(0, pos) : "")).append(parts)).build());
    }
    
    protected abstract TextComponent finish(final TextComponent component);
    
    @Override
    public String serialize(final Component component, final char character) {
        final Cereal state = new Cereal(character);
        state.append(component);
        return state.toString();
    }
    
    private static boolean applyFormat(final TextComponent.Builder builder, final TextFormat format) {
        if (format instanceof TextColor) {
            builder.colorIfAbsent((TextColor)format);
            return true;
        }
        if (format instanceof TextDecoration) {
            builder.decoration((TextDecoration)format, TextDecoration.State.TRUE);
            return false;
        }
        if (format instanceof Reset) {
            builder.colorIfAbsent(null);
            for (int i = 0, length = AbstractLegacyComponentSerializer.DECORATIONS.length; i < length; ++i) {
                final TextDecoration decoration = AbstractLegacyComponentSerializer.DECORATIONS[i];
                builder.decoration(decoration, TextDecoration.State.NOT_SET);
            }
            return true;
        }
        throw new IllegalArgumentException(String.format("unknown format '%s'", format.getClass()));
    }
    
    static {
        DECORATIONS = TextDecoration.values();
        final List<TextFormat> formats = new ArrayList<TextFormat>();
        Collections.addAll(formats, TextColor.values());
        Collections.addAll(formats, AbstractLegacyComponentSerializer.DECORATIONS);
        formats.add(Reset.INSTANCE);
        FORMATS = Collections.unmodifiableList((List<? extends TextFormat>)formats);
        if (AbstractLegacyComponentSerializer.FORMATS.size() != "0123456789abcdefklmnor".length()) {
            throw new IllegalStateException("FORMATS length differs from LEGACY_CHARS length");
        }
    }
    
    private enum Reset implements TextFormat
    {
        INSTANCE;
    }
    
    private static final class Cereal
    {
        private final StringBuilder sb;
        private final Style style;
        private final char character;
        
        Cereal(final char character) {
            this.sb = new StringBuilder();
            this.style = new Style();
            this.character = character;
        }
        
        void append(final Component component) {
            this.append(component, new Style());
        }
        
        private void append(final Component component, final Style style) {
            style.apply(component);
            if (component instanceof TextComponent) {
                final String content = ((TextComponent)component).content();
                if (!content.isEmpty()) {
                    style.applyFormat();
                    this.sb.append(content);
                }
            }
            final List<Component> children = component.children();
            if (!children.isEmpty()) {
                final Style childrenStyle = new Style(style);
                for (final Component child : children) {
                    this.append(child, childrenStyle);
                    childrenStyle.set(style);
                }
            }
        }
        
        private void append(final TextFormat format) {
            this.sb.append(this.character).append(getLegacyChar(format));
        }
        
        @Override
        public String toString() {
            return this.sb.toString();
        }
        
        private final class Style
        {
            private TextColor color;
            private final Set<TextDecoration> decorations;
            
            Style() {
                this.decorations = EnumSet.noneOf(TextDecoration.class);
            }
            
            Style(final Style that) {
                this.color = that.color;
                this.decorations = EnumSet.copyOf(that.decorations);
            }
            
            void set(final Style that) {
                this.color = that.color;
                this.decorations.clear();
                this.decorations.addAll(that.decorations);
            }
            
            void apply(final Component component) {
                final TextColor color = component.color();
                if (color != null) {
                    this.color = color;
                }
                for (int i = 0, length = AbstractLegacyComponentSerializer.DECORATIONS.length; i < length; ++i) {
                    final TextDecoration decoration = AbstractLegacyComponentSerializer.DECORATIONS[i];
                    switch (component.decoration(decoration)) {
                        case TRUE: {
                            this.decorations.add(decoration);
                            break;
                        }
                        case FALSE: {
                            this.decorations.remove(decoration);
                            break;
                        }
                    }
                }
            }
            
            void applyFormat() {
                if (this.color != Cereal.this.style.color) {
                    this.applyFullFormat();
                    return;
                }
                if (!this.decorations.containsAll(Cereal.this.style.decorations)) {
                    this.applyFullFormat();
                    return;
                }
                for (final TextDecoration decoration : this.decorations) {
                    if (Cereal.this.style.decorations.add(decoration)) {
                        Cereal.this.append(decoration);
                    }
                }
            }
            
            private void applyFullFormat() {
                if (this.color != null) {
                    Cereal.this.append(this.color);
                }
                else {
                    Cereal.this.append(Reset.INSTANCE);
                }
                Cereal.this.style.color = this.color;
                for (final TextDecoration decoration : this.decorations) {
                    Cereal.this.append(decoration);
                }
                Cereal.this.style.decorations.clear();
                Cereal.this.style.decorations.addAll(this.decorations);
            }
        }
    }
}
