// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.format;

import org.jetbrains.annotations.Contract;
import net.kyori.adventure.util.ShadyPines;
import java.util.Collections;
import net.kyori.adventure.text.event.HoverEventSource;
import java.util.Map;
import java.util.Iterator;
import java.util.Set;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.event.ClickEvent;
import java.util.function.Consumer;
import net.kyori.adventure.key.Key;
import org.jetbrains.annotations.ApiStatus;
import net.kyori.examination.Examinable;
import net.kyori.adventure.util.Buildable;

@ApiStatus.NonExtendable
public interface Style extends Buildable<Style, Builder>, Examinable
{
    public static final Key DEFAULT_FONT = Key.key("default");
    
    default Style empty() {
        return StyleImpl.EMPTY;
    }
    
    default Builder style() {
        return new StyleImpl.BuilderImpl();
    }
    
    default Style style(final Consumer<Builder> consumer) {
        return Buildable.configureAndBuild(style(), consumer);
    }
    
    default Style style(final TextColor color) {
        if (color == null) {
            return empty();
        }
        return new StyleImpl(null, color, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, null, null, null);
    }
    
    default Style style(final TextDecoration decoration) {
        return style().decoration(decoration, true).build();
    }
    
    default Style style(final TextColor color, final TextDecoration... decorations) {
        final Builder builder = style();
        builder.color(color);
        StyleImpl.decorate(builder, decorations);
        return builder.build();
    }
    
    default Style style(final TextColor color, final Set<TextDecoration> decorations) {
        final Builder builder = style();
        builder.color(color);
        if (!decorations.isEmpty()) {
            for (final TextDecoration decoration : decorations) {
                builder.decoration(decoration, true);
            }
        }
        return builder.build();
    }
    
    default Style style(final StyleBuilderApplicable... applicables) {
        if (applicables.length == 0) {
            return empty();
        }
        final Builder builder = style();
        for (int i = 0, length = applicables.length; i < length; ++i) {
            applicables[i].styleApply(builder);
        }
        return builder.build();
    }
    
    default Style style(final Iterable<? extends StyleBuilderApplicable> applicables) {
        final Builder builder = style();
        for (final StyleBuilderApplicable applicable : applicables) {
            applicable.styleApply(builder);
        }
        return builder.build();
    }
    
    default Style edit(final Consumer<Builder> consumer) {
        return this.edit(consumer, Merge.Strategy.ALWAYS);
    }
    
    default Style edit(final Consumer<Builder> consumer, final Merge.Strategy strategy) {
        return style(style -> {
            if (strategy == Merge.Strategy.ALWAYS) {
                style.merge(this, strategy);
            }
            consumer.accept(style);
            if (strategy == Merge.Strategy.IF_ABSENT_ON_TARGET) {
                style.merge(this, strategy);
            }
        });
    }
    
    Key font();
    
    Style font(final Key font);
    
    TextColor color();
    
    Style color(final TextColor color);
    
    Style colorIfAbsent(final TextColor color);
    
    default boolean hasDecoration(final TextDecoration decoration) {
        return this.decoration(decoration) == TextDecoration.State.TRUE;
    }
    
    TextDecoration.State decoration(final TextDecoration decoration);
    
    default Style decorate(final TextDecoration decoration) {
        return this.decoration(decoration, TextDecoration.State.TRUE);
    }
    
    default Style decoration(final TextDecoration decoration, final boolean flag) {
        return this.decoration(decoration, TextDecoration.State.byBoolean(flag));
    }
    
    Style decoration(final TextDecoration decoration, final TextDecoration.State state);
    
    Map<TextDecoration, TextDecoration.State> decorations();
    
    Style decorations(final Map<TextDecoration, TextDecoration.State> decorations);
    
    ClickEvent clickEvent();
    
    Style clickEvent(final ClickEvent event);
    
    HoverEvent<?> hoverEvent();
    
    Style hoverEvent(final HoverEventSource<?> source);
    
    String insertion();
    
    Style insertion(final String insertion);
    
    default Style merge(final Style that) {
        return this.merge(that, Merge.all());
    }
    
    default Style merge(final Style that, final Merge.Strategy strategy) {
        return this.merge(that, strategy, Merge.all());
    }
    
    default Style merge(final Style that, final Merge merge) {
        return this.merge(that, Collections.singleton(merge));
    }
    
    default Style merge(final Style that, final Merge.Strategy strategy, final Merge merge) {
        return this.merge(that, strategy, Collections.singleton(merge));
    }
    
    default Style merge(final Style that, final Merge... merges) {
        return this.merge(that, Merge.of(merges));
    }
    
    default Style merge(final Style that, final Merge.Strategy strategy, final Merge... merges) {
        return this.merge(that, strategy, Merge.of(merges));
    }
    
    default Style merge(final Style that, final Set<Merge> merges) {
        return this.merge(that, Merge.Strategy.ALWAYS, merges);
    }
    
    Style merge(final Style that, final Merge.Strategy strategy, final Set<Merge> merges);
    
    boolean isEmpty();
    
    Builder toBuilder();
    
    public enum Merge
    {
        COLOR, 
        DECORATIONS, 
        EVENTS, 
        INSERTION, 
        FONT;
        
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
            ALWAYS, 
            NEVER, 
            IF_ABSENT_ON_TARGET;
        }
    }
    
    public interface Builder extends Buildable.Builder<Style>
    {
        @Contract("_ -> this")
        Builder font(final Key font);
        
        @Contract("_ -> this")
        Builder color(final TextColor color);
        
        @Contract("_ -> this")
        Builder colorIfAbsent(final TextColor color);
        
        @Contract("_ -> this")
        default Builder decorate(final TextDecoration decoration) {
            return this.decoration(decoration, TextDecoration.State.TRUE);
        }
        
        @Contract("_ -> this")
        default Builder decorate(final TextDecoration... decorations) {
            for (int i = 0, length = decorations.length; i < length; ++i) {
                this.decorate(decorations[i]);
            }
            return this;
        }
        
        @Contract("_, _ -> this")
        default Builder decoration(final TextDecoration decoration, final boolean flag) {
            return this.decoration(decoration, TextDecoration.State.byBoolean(flag));
        }
        
        @Contract("_, _ -> this")
        Builder decoration(final TextDecoration decoration, final TextDecoration.State state);
        
        @Contract("_ -> this")
        Builder clickEvent(final ClickEvent event);
        
        @Contract("_ -> this")
        Builder hoverEvent(final HoverEventSource<?> source);
        
        @Contract("_ -> this")
        Builder insertion(final String insertion);
        
        @Contract("_ -> this")
        default Builder merge(final Style that) {
            return this.merge(that, Merge.all());
        }
        
        @Contract("_, _ -> this")
        default Builder merge(final Style that, final Merge.Strategy strategy) {
            return this.merge(that, strategy, Merge.all());
        }
        
        @Contract("_, _ -> this")
        default Builder merge(final Style that, final Merge... merges) {
            if (merges.length == 0) {
                return this;
            }
            return this.merge(that, Merge.of(merges));
        }
        
        @Contract("_, _, _ -> this")
        default Builder merge(final Style that, final Merge.Strategy strategy, final Merge... merges) {
            if (merges.length == 0) {
                return this;
            }
            return this.merge(that, strategy, Merge.of(merges));
        }
        
        @Contract("_, _ -> this")
        default Builder merge(final Style that, final Set<Merge> merges) {
            return this.merge(that, Merge.Strategy.ALWAYS, merges);
        }
        
        @Contract("_, _, _ -> this")
        Builder merge(final Style that, final Merge.Strategy strategy, final Set<Merge> merges);
        
        @Contract("_ -> this")
        default Builder apply(final StyleBuilderApplicable applicable) {
            applicable.styleApply(this);
            return this;
        }
        
        Style build();
    }
}
