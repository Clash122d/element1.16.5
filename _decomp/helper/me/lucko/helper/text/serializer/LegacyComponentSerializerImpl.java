// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text.serializer;

import me.lucko.helper.text.AbstractBuildableComponent;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Set;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.google.common.collect.ObjectArrays;
import java.util.stream.Stream;
import java.util.Arrays;
import me.lucko.helper.text.format.TextColor;
import java.util.List;
import java.util.Collections;
import me.lucko.helper.text.Component;
import java.util.ArrayList;
import me.lucko.helper.text.TextComponent;
import me.lucko.helper.text.format.TextFormat;
import me.lucko.helper.text.format.TextDecoration;

@Deprecated
class LegacyComponentSerializerImpl implements LegacyComponentSerializer
{
    private static final TextDecoration[] DECORATIONS;
    private static final TextFormat[] FORMATS;
    private static final String FORMAT_LOOKUP;
    
    @Override
    public TextComponent deserialize(final String input, final char character) {
        int next = input.lastIndexOf(character, input.length() - 2);
        if (next == -1) {
            return TextComponent.of(input);
        }
        final List<TextComponent> parts = new ArrayList<TextComponent>();
        TextComponent.Builder current = null;
        boolean reset = false;
        int pos = input.length();
        do {
            final TextFormat format = find(input.charAt(next + 1));
            if (format != null) {
                final int from = next + 2;
                if (from != pos) {
                    if (current != null) {
                        if (reset) {
                            parts.add(current.build());
                            reset = false;
                            current = TextComponent.builder("");
                        }
                        else {
                            current = ((AbstractBuildableComponent.AbstractBuilder<C, TextComponent.Builder>)TextComponent.builder("")).append((Component)current.build());
                        }
                    }
                    else {
                        current = TextComponent.builder("");
                    }
                    current.content(input.substring(from, pos));
                }
                else if (current == null) {
                    current = TextComponent.builder("");
                }
                reset |= applyFormat(current, format);
                pos = next;
            }
            next = input.lastIndexOf(character, next - 1);
        } while (next != -1);
        if (current != null) {
            parts.add(current.build());
        }
        Collections.reverse(parts);
        return ((AbstractBuildableComponent.AbstractBuilder<C, TextComponent.Builder>)TextComponent.builder((pos > 0) ? input.substring(0, pos) : "")).append((Iterable<? extends Component>)parts).build();
    }
    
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
            builder.colorIfAbsent((TextColor)null);
            for (final TextDecoration decoration : LegacyComponentSerializerImpl.DECORATIONS) {
                builder.decoration(decoration, TextDecoration.State.NOT_SET);
            }
            return true;
        }
        throw new IllegalArgumentException(String.format("unknown format '%s'", format.getClass()));
    }
    
    private static TextFormat find(final char legacy) {
        final int pos = LegacyComponentSerializerImpl.FORMAT_LOOKUP.indexOf(legacy);
        return (pos == -1) ? null : LegacyComponentSerializerImpl.FORMATS[pos];
    }
    
    static {
        DECORATIONS = TextDecoration.values();
        FORMATS = (TextFormat[])ObjectArrays.concat((Object[])Stream.concat((Stream<?>)Arrays.stream(TextColor.values()), (Stream<?>)Arrays.stream(LegacyComponentSerializerImpl.DECORATIONS)).toArray(TextFormat[]::new), (Object)Reset.INSTANCE);
        FORMAT_LOOKUP = Arrays.stream(LegacyComponentSerializerImpl.FORMATS).map(format -> String.valueOf(format.legacy())).collect((Collector<? super Object, ?, String>)Collectors.joining());
    }
    
    @Deprecated
    private enum Reset implements TextFormat
    {
        INSTANCE;
        
        @Deprecated
        @Override
        public char legacy() {
            return 'r';
        }
    }
    
    @Deprecated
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
                for (final Component child : component.children()) {
                    this.append(child, childrenStyle);
                    childrenStyle.set(style);
                }
            }
        }
        
        private void append(final TextFormat format) {
            this.sb.append(this.character).append(format.legacy());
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
                if (component.color() != null) {
                    this.color = component.color();
                }
                for (final TextDecoration decoration : LegacyComponentSerializerImpl.DECORATIONS) {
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
