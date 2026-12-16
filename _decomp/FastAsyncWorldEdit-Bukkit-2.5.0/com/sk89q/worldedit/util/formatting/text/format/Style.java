// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.format;

import com.sk89q.worldedit.util.formatting.text.Component;
import java.util.Map;
import com.sk89q.worldedit.util.formatting.text.util.ShadyPines;
import java.util.EnumSet;
import java.util.Collections;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.Iterator;
import java.util.Set;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;

public final class Style
{
    private static final Style EMPTY;
    private static final TextDecoration[] DECORATIONS;
    private final TextColor color;
    private final TextDecoration.State obfuscated;
    private final TextDecoration.State bold;
    private final TextDecoration.State strikethrough;
    private final TextDecoration.State underlined;
    private final TextDecoration.State italic;
    private final ClickEvent clickEvent;
    private final HoverEvent hoverEvent;
    private final String insertion;
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static Style empty() {
        return Style.EMPTY;
    }
    
    public static Style of(final TextColor color) {
        if (color == null) {
            return empty();
        }
        return builder().color(color).build();
    }
    
    public static Style of(final TextDecoration decoration) {
        return builder().decoration(decoration, true).build();
    }
    
    public static Style of(final TextDecoration... decorations) {
        if (decorations.length == 0) {
            return empty();
        }
        final Builder builder = builder();
        decorate(builder, decorations);
        return builder.build();
    }
    
    public static Style of(final TextColor color, final TextDecoration... decorations) {
        final Builder builder = builder();
        builder.color(color);
        decorate(builder, decorations);
        return builder.build();
    }
    
    private static void decorate(final Builder builder, final TextDecoration[] decorations) {
        for (int i = 0, length = decorations.length; i < length; ++i) {
            final TextDecoration decoration = decorations[i];
            builder.decoration(decoration, true);
        }
    }
    
    public static Style of(final TextColor color, final Set<TextDecoration> decorations) {
        final Builder builder = builder();
        builder.color(color);
        if (!decorations.isEmpty()) {
            for (final TextDecoration decoration : decorations) {
                builder.decoration(decoration, true);
            }
        }
        return builder.build();
    }
    
    public static Style make(final Consumer<Builder> consumer) {
        final Builder builder = builder();
        consumer.accept(builder);
        return builder.build();
    }
    
    @Deprecated
    public static Style of(final Consumer<Builder> consumer) {
        return make(consumer);
    }
    
    private Style(final TextColor color, final TextDecoration.State obfuscated, final TextDecoration.State bold, final TextDecoration.State strikethrough, final TextDecoration.State underlined, final TextDecoration.State italic, final ClickEvent clickEvent, final HoverEvent hoverEvent, final String insertion) {
        this.color = color;
        this.obfuscated = obfuscated;
        this.bold = bold;
        this.strikethrough = strikethrough;
        this.underlined = underlined;
        this.italic = italic;
        this.clickEvent = clickEvent;
        this.hoverEvent = hoverEvent;
        this.insertion = insertion;
    }
    
    public Style edit(final Consumer<Builder> consumer) {
        return this.edit(consumer, Merge.Strategy.ALWAYS);
    }
    
    public Style edit(final Consumer<Builder> consumer, final Merge.Strategy strategy) {
        return make(style -> {
            if (strategy == Merge.Strategy.ALWAYS) {
                style.merge(this, strategy);
            }
            consumer.accept(style);
            if (strategy == Merge.Strategy.IF_ABSENT_ON_TARGET) {
                style.merge(this, strategy);
            }
        });
    }
    
    public TextColor color() {
        return this.color;
    }
    
    public Style colorIfAbsent(final TextColor color) {
        if (this.color == null) {
            return this.color(color);
        }
        return this;
    }
    
    public Style color(final TextColor color) {
        if (Objects.equals(this.color, color)) {
            return this;
        }
        return new Style(color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion);
    }
    
    public boolean hasDecoration(final TextDecoration decoration) {
        return this.decoration(decoration) == TextDecoration.State.TRUE;
    }
    
    public TextDecoration.State decoration(final TextDecoration decoration) {
        if (decoration == TextDecoration.BOLD) {
            return this.bold;
        }
        if (decoration == TextDecoration.ITALIC) {
            return this.italic;
        }
        if (decoration == TextDecoration.UNDERLINED) {
            return this.underlined;
        }
        if (decoration == TextDecoration.STRIKETHROUGH) {
            return this.strikethrough;
        }
        if (decoration == TextDecoration.OBFUSCATED) {
            return this.obfuscated;
        }
        throw new IllegalArgumentException(String.format("unknown decoration '%s'", decoration));
    }
    
    public Style decoration(final TextDecoration decoration, final boolean flag) {
        return this.decoration(decoration, TextDecoration.State.byBoolean(flag));
    }
    
    public Style decoration(final TextDecoration decoration, final TextDecoration.State state) {
        Objects.requireNonNull(state, "state");
        if (decoration == TextDecoration.BOLD) {
            return new Style(this.color, this.obfuscated, state, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion);
        }
        if (decoration == TextDecoration.ITALIC) {
            return new Style(this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, state, this.clickEvent, this.hoverEvent, this.insertion);
        }
        if (decoration == TextDecoration.UNDERLINED) {
            return new Style(this.color, this.obfuscated, this.bold, this.strikethrough, state, this.italic, this.clickEvent, this.hoverEvent, this.insertion);
        }
        if (decoration == TextDecoration.STRIKETHROUGH) {
            return new Style(this.color, this.obfuscated, this.bold, state, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion);
        }
        if (decoration == TextDecoration.OBFUSCATED) {
            return new Style(this.color, state, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion);
        }
        throw new IllegalArgumentException(String.format("unknown decoration '%s'", decoration));
    }
    
    public Set<TextDecoration> decorations() {
        return this.decorations(Collections.emptySet());
    }
    
    public Set<TextDecoration> decorations(final Set<TextDecoration> defaultValues) {
        final Set<TextDecoration> decorations = EnumSet.noneOf(TextDecoration.class);
        for (int i = 0, length = Style.DECORATIONS.length; i < length; ++i) {
            final TextDecoration decoration = Style.DECORATIONS[i];
            final TextDecoration.State value = this.decoration(decoration);
            if (value == TextDecoration.State.TRUE || (value == TextDecoration.State.NOT_SET && defaultValues.contains(decoration))) {
                decorations.add(decoration);
            }
        }
        return decorations;
    }
    
    public ClickEvent clickEvent() {
        return this.clickEvent;
    }
    
    public Style clickEvent(final ClickEvent event) {
        return new Style(this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, event, this.hoverEvent, this.insertion);
    }
    
    public HoverEvent hoverEvent() {
        return this.hoverEvent;
    }
    
    public Style hoverEvent(final HoverEvent event) {
        return new Style(this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, event, this.insertion);
    }
    
    public String insertion() {
        return this.insertion;
    }
    
    public Style insertion(final String insertion) {
        if (Objects.equals(this.insertion, insertion)) {
            return this;
        }
        return new Style(this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, insertion);
    }
    
    public Style merge(final Style that) {
        return this.merge(that, Merge.all());
    }
    
    public Style merge(final Style that, final Merge.Strategy strategy) {
        return this.merge(that, strategy, Merge.all());
    }
    
    public Style merge(final Style that, final Merge merge) {
        return this.merge(that, Collections.singleton(merge));
    }
    
    public Style merge(final Style that, final Merge.Strategy strategy, final Merge merge) {
        return this.merge(that, strategy, Collections.singleton(merge));
    }
    
    public Style merge(final Style that, final Merge... merges) {
        return this.merge(that, Merge.of(merges));
    }
    
    public Style merge(final Style that, final Merge.Strategy strategy, final Merge... merges) {
        return this.merge(that, strategy, Merge.of(merges));
    }
    
    public Style merge(final Style that, final Set<Merge> merges) {
        return this.merge(that, Merge.Strategy.ALWAYS, merges);
    }
    
    public Style merge(final Style that, final Merge.Strategy strategy, final Set<Merge> merges) {
        if (that.isEmpty() || strategy == Merge.Strategy.NEVER || merges.isEmpty()) {
            return this;
        }
        if (this.isEmpty() && Merge.hasAll(merges)) {
            return that;
        }
        final Builder builder = this.toBuilder();
        builder.merge(that, strategy, merges);
        return builder.build();
    }
    
    @Deprecated
    public Style mergeColor(final Style that) {
        return this.merge(that, Merge.COLOR);
    }
    
    @Deprecated
    public Style mergeDecorations(final Style that) {
        return this.merge(that, Merge.DECORATIONS);
    }
    
    @Deprecated
    public Style mergeEvents(final Style that) {
        return this.merge(that, Merge.EVENTS);
    }
    
    public boolean isEmpty() {
        return this == Style.EMPTY;
    }
    
    public Builder toBuilder() {
        return new Builder(this);
    }
    
    @Override
    public String toString() {
        return ShadyPines.toString(this, map -> {
            map.put("color", this.color);
            map.put("obfuscated", this.obfuscated);
            map.put("bold", this.bold);
            map.put("strikethrough", this.strikethrough);
            map.put("underlined", this.underlined);
            map.put("italic", this.italic);
            map.put("clickEvent", this.clickEvent);
            map.put("hoverEvent", this.hoverEvent);
            map.put("insertion", this.insertion);
        });
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Style)) {
            return false;
        }
        final Style that = (Style)other;
        return Objects.equals(this.color, that.color) && this.obfuscated == that.obfuscated && this.bold == that.bold && this.strikethrough == that.strikethrough && this.underlined == that.underlined && this.italic == that.italic && Objects.equals(this.clickEvent, that.clickEvent) && Objects.equals(this.hoverEvent, that.hoverEvent) && Objects.equals(this.insertion, that.insertion);
    }
    
    @Override
    public int hashCode() {
        int result = Objects.hashCode(this.color);
        result = 31 * result + this.obfuscated.hashCode();
        result = 31 * result + this.bold.hashCode();
        result = 31 * result + this.strikethrough.hashCode();
        result = 31 * result + this.underlined.hashCode();
        result = 31 * result + this.italic.hashCode();
        result = 31 * result + Objects.hashCode(this.clickEvent);
        result = 31 * result + Objects.hashCode(this.hoverEvent);
        result = 31 * result + Objects.hashCode(this.insertion);
        return result;
    }
    
    static {
        EMPTY = new Style(null, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, null, null, null);
        DECORATIONS = TextDecoration.values();
    }
    
    public enum Merge
    {
        COLOR, 
        DECORATIONS, 
        EVENTS, 
        INSERTION;
        
        static final Set<Merge> ALL;
        static final Set<Merge> COLOR_AND_DECORATIONS;
        
        public static Set<Merge> all() {
            return Merge.ALL;
        }
        
        public static Set<Merge> colorAndDecorations() {
            return Merge.COLOR_AND_DECORATIONS;
        }
        
        public static Set<Merge> of(final Merge... merges) {
            return ShadyPines.enumSet(Merge.class, merges);
        }
        
        static boolean hasAll(final Set<Merge> merges) {
            return merges.size() == Merge.ALL.size();
        }
        
        static {
            ALL = of(values());
            COLOR_AND_DECORATIONS = of(Merge.COLOR, Merge.DECORATIONS);
        }
        
        public enum Strategy
        {
            ALWAYS {
                @Override
                boolean mergeColor(final Builder target, final TextColor color) {
                    return true;
                }
                
                @Override
                boolean mergeDecoration(final Builder target, final TextDecoration decoration) {
                    return true;
                }
                
                @Override
                boolean mergeClickEvent(final Builder target, final ClickEvent event) {
                    return true;
                }
                
                @Override
                boolean mergeHoverEvent(final Builder target, final HoverEvent event) {
                    return true;
                }
                
                @Override
                boolean mergeInsertion(final Builder target, final String insertion) {
                    return true;
                }
            }, 
            NEVER {
                @Override
                boolean mergeColor(final Builder target, final TextColor color) {
                    return false;
                }
                
                @Override
                boolean mergeDecoration(final Builder target, final TextDecoration decoration) {
                    return false;
                }
                
                @Override
                boolean mergeClickEvent(final Builder target, final ClickEvent event) {
                    return false;
                }
                
                @Override
                boolean mergeHoverEvent(final Builder target, final HoverEvent event) {
                    return false;
                }
                
                @Override
                boolean mergeInsertion(final Builder target, final String insertion) {
                    return false;
                }
            }, 
            IF_ABSENT_ON_TARGET {
                @Override
                boolean mergeColor(final Builder target, final TextColor color) {
                    return target.color == null;
                }
                
                @Override
                boolean mergeDecoration(final Builder target, final TextDecoration decoration) {
                    if (decoration == TextDecoration.OBFUSCATED) {
                        return target.obfuscated == TextDecoration.State.NOT_SET;
                    }
                    if (decoration == TextDecoration.BOLD) {
                        return target.bold == TextDecoration.State.NOT_SET;
                    }
                    if (decoration == TextDecoration.STRIKETHROUGH) {
                        return target.strikethrough == TextDecoration.State.NOT_SET;
                    }
                    if (decoration == TextDecoration.UNDERLINED) {
                        return target.underlined == TextDecoration.State.NOT_SET;
                    }
                    if (decoration == TextDecoration.ITALIC) {
                        return target.italic == TextDecoration.State.NOT_SET;
                    }
                    throw new IllegalArgumentException();
                }
                
                @Override
                boolean mergeClickEvent(final Builder target, final ClickEvent event) {
                    return target.clickEvent == null;
                }
                
                @Override
                boolean mergeHoverEvent(final Builder target, final HoverEvent event) {
                    return target.hoverEvent == null;
                }
                
                @Override
                boolean mergeInsertion(final Builder target, final String insertion) {
                    return target.insertion == null;
                }
            };
            
            abstract boolean mergeColor(final Builder target, final TextColor color);
            
            abstract boolean mergeDecoration(final Builder target, final TextDecoration decoration);
            
            abstract boolean mergeClickEvent(final Builder target, final ClickEvent event);
            
            abstract boolean mergeHoverEvent(final Builder target, final HoverEvent event);
            
            abstract boolean mergeInsertion(final Builder target, final String insertion);
        }
    }
    
    public static class Builder
    {
        private TextColor color;
        private TextDecoration.State obfuscated;
        private TextDecoration.State bold;
        private TextDecoration.State strikethrough;
        private TextDecoration.State underlined;
        private TextDecoration.State italic;
        private ClickEvent clickEvent;
        private HoverEvent hoverEvent;
        private String insertion;
        
        protected Builder() {
            this.obfuscated = TextDecoration.State.NOT_SET;
            this.bold = TextDecoration.State.NOT_SET;
            this.strikethrough = TextDecoration.State.NOT_SET;
            this.underlined = TextDecoration.State.NOT_SET;
            this.italic = TextDecoration.State.NOT_SET;
        }
        
        protected Builder(final Component component) {
            this(component.style());
        }
        
        protected Builder(final Style style) {
            this.obfuscated = TextDecoration.State.NOT_SET;
            this.bold = TextDecoration.State.NOT_SET;
            this.strikethrough = TextDecoration.State.NOT_SET;
            this.underlined = TextDecoration.State.NOT_SET;
            this.italic = TextDecoration.State.NOT_SET;
            this.color = style.color;
            this.obfuscated = style.obfuscated;
            this.bold = style.bold;
            this.strikethrough = style.strikethrough;
            this.underlined = style.underlined;
            this.italic = style.italic;
            this.clickEvent = style.clickEvent;
            this.hoverEvent = style.hoverEvent;
            this.insertion = style.insertion;
        }
        
        public Builder color(final TextColor color) {
            this.color = color;
            return this;
        }
        
        public Builder colorIfAbsent(final TextColor color) {
            if (this.color == null) {
                this.color = color;
            }
            return this;
        }
        
        public Builder decoration(final TextDecoration decoration, final boolean flag) {
            return this.decoration(decoration, TextDecoration.State.byBoolean(flag));
        }
        
        public Builder decoration(final TextDecoration decoration, final TextDecoration.State state) {
            Objects.requireNonNull(state, "state");
            if (decoration == TextDecoration.BOLD) {
                this.bold = state;
                return this;
            }
            if (decoration == TextDecoration.ITALIC) {
                this.italic = state;
                return this;
            }
            if (decoration == TextDecoration.UNDERLINED) {
                this.underlined = state;
                return this;
            }
            if (decoration == TextDecoration.STRIKETHROUGH) {
                this.strikethrough = state;
                return this;
            }
            if (decoration == TextDecoration.OBFUSCATED) {
                this.obfuscated = state;
                return this;
            }
            throw new IllegalArgumentException(String.format("unknown decoration '%s'", decoration));
        }
        
        public Builder clickEvent(final ClickEvent event) {
            this.clickEvent = event;
            return this;
        }
        
        public Builder hoverEvent(final HoverEvent event) {
            this.hoverEvent = event;
            return this;
        }
        
        public Builder insertion(final String insertion) {
            this.insertion = insertion;
            return this;
        }
        
        public Builder merge(final Style that) {
            return this.merge(that, Merge.all());
        }
        
        public Builder merge(final Style that, final Merge.Strategy strategy) {
            return this.merge(that, strategy, Merge.all());
        }
        
        public Builder merge(final Style that, final Merge... merges) {
            if (merges.length == 0) {
                return this;
            }
            return this.merge(that, Merge.of(merges));
        }
        
        public Builder merge(final Style that, final Merge.Strategy strategy, final Merge... merges) {
            if (merges.length == 0) {
                return this;
            }
            return this.merge(that, strategy, Merge.of(merges));
        }
        
        public Builder merge(final Style that, final Set<Merge> merges) {
            return this.merge(that, Merge.Strategy.ALWAYS, merges);
        }
        
        public Builder merge(final Style that, final Merge.Strategy strategy, final Set<Merge> merges) {
            if (that.isEmpty() || strategy == Merge.Strategy.NEVER || merges.isEmpty()) {
                return this;
            }
            if (merges.contains(Merge.COLOR)) {
                final TextColor color = that.color();
                if (color != null && strategy.mergeColor(this, color)) {
                    this.color(color);
                }
            }
            if (merges.contains(Merge.DECORATIONS)) {
                for (int i = 0, length = Style.DECORATIONS.length; i < length; ++i) {
                    final TextDecoration decoration = Style.DECORATIONS[i];
                    final TextDecoration.State state = that.decoration(decoration);
                    if (state != TextDecoration.State.NOT_SET && strategy.mergeDecoration(this, decoration)) {
                        this.decoration(decoration, state);
                    }
                }
            }
            if (merges.contains(Merge.EVENTS)) {
                final ClickEvent clickEvent = that.clickEvent();
                if (clickEvent != null && strategy.mergeClickEvent(this, clickEvent)) {
                    this.clickEvent(clickEvent);
                }
                final HoverEvent hoverEvent = that.hoverEvent();
                if (hoverEvent != null && strategy.mergeHoverEvent(this, hoverEvent)) {
                    this.hoverEvent(hoverEvent);
                }
            }
            if (merges.contains(Merge.INSERTION)) {
                final String insertion = that.insertion();
                if (insertion != null && strategy.mergeInsertion(this, insertion)) {
                    this.insertion(insertion);
                }
            }
            return this;
        }
        
        public Style build() {
            if (this.isEmpty()) {
                return Style.EMPTY;
            }
            return new Style(this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, null);
        }
        
        private boolean isEmpty() {
            return this.color == null && this.obfuscated == TextDecoration.State.NOT_SET && this.bold == TextDecoration.State.NOT_SET && this.strikethrough == TextDecoration.State.NOT_SET && this.underlined == TextDecoration.State.NOT_SET && this.italic == TextDecoration.State.NOT_SET && this.clickEvent == null && this.hoverEvent == null && this.insertion == null;
        }
    }
}
