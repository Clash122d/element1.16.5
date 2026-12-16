// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import java.util.Collections;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import java.util.Set;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import java.util.function.Function;
import java.util.function.Consumer;
import com.sk89q.worldedit.util.formatting.text.format.TextDecoration;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;

public interface ComponentBuilder<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>>
{
    default B append(final String content) {
        return this.append(TextComponent.of(content));
    }
    
    default B append(final String content, final TextColor color) {
        return this.append(TextComponent.of(content, color));
    }
    
    default B append(final String content, final TextColor color, final TextDecoration... decorations) {
        return this.append(TextComponent.of(content, color, decorations));
    }
    
    default B append(final String content, final Consumer<? super TextComponent.Builder> builder) {
        return this.append(TextComponent.make(content, builder));
    }
    
    B append(final Component component);
    
    default B append(final ComponentBuilder<?, ?> builder) {
        return this.append((Component)builder.build());
    }
    
    B append(final Component... components);
    
    B append(final Iterable<? extends Component> components);
    
    default B apply(final Consumer<? super ComponentBuilder<?, ?>> consumer) {
        consumer.accept(this);
        return (B)this;
    }
    
    B applyDeep(final Consumer<? super ComponentBuilder<?, ?>> action);
    
    B mapChildren(final Function<BuildableComponent<?, ?>, ? extends BuildableComponent<?, ?>> function);
    
    B mapChildrenDeep(final Function<BuildableComponent<?, ?>, ? extends BuildableComponent<?, ?>> function);
    
    B style(final Style style);
    
    B style(final Consumer<Style.Builder> consumer);
    
    B color(final TextColor color);
    
    B colorIfAbsent(final TextColor color);
    
    default B decorations(final Set<TextDecoration> decorations, final boolean flag) {
        final TextDecoration.State state = TextDecoration.State.byBoolean(flag);
        decorations.forEach(decoration -> this.decoration(decoration, state));
        return (B)this;
    }
    
    default B decoration(final TextDecoration decoration, final boolean flag) {
        return this.decoration(decoration, TextDecoration.State.byBoolean(flag));
    }
    
    B decoration(final TextDecoration decoration, final TextDecoration.State state);
    
    B clickEvent(final ClickEvent event);
    
    B hoverEvent(final HoverEvent event);
    
    B insertion(final String insertion);
    
    default B mergeStyle(final Component that) {
        return this.mergeStyle(that, Style.Merge.all());
    }
    
    default B mergeStyle(final Component that, final Style.Merge... merges) {
        return this.mergeStyle(that, Style.Merge.of(merges));
    }
    
    B mergeStyle(final Component that, final Set<Style.Merge> merges);
    
    @Deprecated
    default B mergeColor(final Component that) {
        return this.mergeStyle(that, Collections.singleton(Style.Merge.COLOR));
    }
    
    @Deprecated
    default B mergeDecorations(final Component that) {
        return this.mergeStyle(that, Collections.singleton(Style.Merge.DECORATIONS));
    }
    
    @Deprecated
    default B mergeEvents(final Component that) {
        return this.mergeStyle(that, Collections.singleton(Style.Merge.EVENTS));
    }
    
    B resetStyle();
    
    C build();
}
