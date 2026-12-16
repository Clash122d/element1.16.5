// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import java.util.Collections;
import com.sk89q.worldedit.util.formatting.text.format.TextDecoration;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import java.util.Set;
import java.util.function.Consumer;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import java.util.Iterator;
import java.util.List;

public interface Component
{
    List<Component> children();
    
    Component children(final List<Component> children);
    
    default boolean contains(final Component that) {
        if (this == that) {
            return true;
        }
        for (final Component child : this.children()) {
            if (child.contains(that)) {
                return true;
            }
        }
        final HoverEvent hoverEvent = this.hoverEvent();
        if (hoverEvent != null) {
            final Component hover = hoverEvent.value();
            if (that == hover) {
                return true;
            }
            for (final Component child2 : hover.children()) {
                if (child2.contains(that)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    default void detectCycle(final Component that) {
        if (that.contains(this)) {
            throw new IllegalStateException("Component cycle detected between " + this + " and " + that);
        }
    }
    
    Component append(final Component component);
    
    default Component append(final ComponentBuilder<?, ?> builder) {
        return this.append((Component)builder.build());
    }
    
    Style style();
    
    Component style(final Style style);
    
    default Component style(final Consumer<Style.Builder> consumer) {
        return this.style(this.style().edit(consumer));
    }
    
    default Component style(final Consumer<Style.Builder> consumer, final Style.Merge.Strategy strategy) {
        return this.style(this.style().edit(consumer, strategy));
    }
    
    default Component style(final Style.Builder style) {
        return this.style(style.build());
    }
    
    default Component mergeStyle(final Component that) {
        return this.mergeStyle(that, Style.Merge.all());
    }
    
    default Component mergeStyle(final Component that, final Style.Merge... merges) {
        return this.mergeStyle(that, Style.Merge.of(merges));
    }
    
    default Component mergeStyle(final Component that, final Set<Style.Merge> merges) {
        return this.style(this.style().merge(that.style(), merges));
    }
    
    default TextColor color() {
        return this.style().color();
    }
    
    default Component color(final TextColor color) {
        return this.style(this.style().color(color));
    }
    
    default Component colorIfAbsent(final TextColor color) {
        if (this.color() == null) {
            return this.color(color);
        }
        return this;
    }
    
    default boolean hasDecoration(final TextDecoration decoration) {
        return this.decoration(decoration) == TextDecoration.State.TRUE;
    }
    
    default TextDecoration.State decoration(final TextDecoration decoration) {
        return this.style().decoration(decoration);
    }
    
    default Component decoration(final TextDecoration decoration, final boolean flag) {
        return this.decoration(decoration, TextDecoration.State.byBoolean(flag));
    }
    
    default Component decoration(final TextDecoration decoration, final TextDecoration.State state) {
        return this.style(this.style().decoration(decoration, state));
    }
    
    default Set<TextDecoration> decorations() {
        return this.decorations(Collections.emptySet());
    }
    
    default Set<TextDecoration> decorations(final Set<TextDecoration> defaultValues) {
        return this.style().decorations(defaultValues);
    }
    
    default ClickEvent clickEvent() {
        return this.style().clickEvent();
    }
    
    default Component clickEvent(final ClickEvent event) {
        return this.style(this.style().clickEvent(event));
    }
    
    default HoverEvent hoverEvent() {
        return this.style().hoverEvent();
    }
    
    default Component hoverEvent(final HoverEvent event) {
        if (event != null) {
            this.detectCycle(event.value());
        }
        return this.style(this.style().hoverEvent(event));
    }
    
    default String insertion() {
        return this.style().insertion();
    }
    
    default Component insertion(final String insertion) {
        return this.style(this.style().insertion(insertion));
    }
    
    @Deprecated
    default Component mergeColor(final Component that) {
        return this.style(this.style().mergeColor(that.style()));
    }
    
    @Deprecated
    default Component mergeDecorations(final Component that) {
        return this.style(this.style().mergeDecorations(that.style()));
    }
    
    @Deprecated
    default Component mergeEvents(final Component that) {
        return this.style(this.style().mergeEvents(that.style()));
    }
    
    default boolean hasStyling() {
        return !this.style().isEmpty();
    }
}
