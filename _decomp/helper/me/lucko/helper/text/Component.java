// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text;

import me.lucko.helper.text.event.HoverEvent;
import me.lucko.helper.text.event.ClickEvent;
import java.util.EnumSet;
import java.util.Collections;
import java.util.Set;
import me.lucko.helper.text.format.TextDecoration;
import me.lucko.helper.text.format.TextColor;
import java.util.Iterator;
import java.util.List;

public interface Component
{
    public static final List<Component> EMPTY_COMPONENT_LIST = Collections.emptyList();
    
    List<Component> children();
    
    default boolean contains(final Component that) {
        if (this == that) {
            return true;
        }
        for (final Component child : this.children()) {
            if (child.contains(that)) {
                return true;
            }
        }
        if (this.hoverEvent() != null) {
            final Component hover = this.hoverEvent().value();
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
    
    Component copy();
    
    TextColor color();
    
    Component color(final TextColor color);
    
    default boolean hasDecoration(final TextDecoration decoration) {
        return this.decoration(decoration) == TextDecoration.State.TRUE;
    }
    
    TextDecoration.State decoration(final TextDecoration decoration);
    
    default Component decoration(final TextDecoration decoration, final boolean flag) {
        return this.decoration(decoration, TextDecoration.State.byBoolean(flag));
    }
    
    Component decoration(final TextDecoration decoration, final TextDecoration.State state);
    
    default Set<TextDecoration> decorations() {
        return this.decorations(Collections.emptySet());
    }
    
    default Set<TextDecoration> decorations(final Set<TextDecoration> defaultValues) {
        final Set<TextDecoration> decorations = EnumSet.noneOf(TextDecoration.class);
        for (final TextDecoration decoration : TextDecoration.values()) {
            final TextDecoration.State value = this.decoration(decoration);
            if (value == TextDecoration.State.TRUE || (value == TextDecoration.State.NOT_SET && defaultValues.contains(decoration))) {
                decorations.add(decoration);
            }
        }
        return decorations;
    }
    
    ClickEvent clickEvent();
    
    Component clickEvent(final ClickEvent event);
    
    HoverEvent hoverEvent();
    
    Component hoverEvent(final HoverEvent event);
    
    String insertion();
    
    Component insertion(final String insertion);
    
    Component mergeStyle(final Component that);
    
    Component mergeColor(final Component that);
    
    Component mergeDecorations(final Component that);
    
    Component mergeEvents(final Component that);
    
    Component resetStyle();
    
    boolean hasStyling();
    
    default Component of(final boolean value) {
        return TextComponent.of(String.valueOf(value));
    }
    
    default Component of(final char value) {
        return TextComponent.of(String.valueOf(value));
    }
    
    default Component of(final double value) {
        return TextComponent.of(String.valueOf(value));
    }
    
    default Component of(final float value) {
        return TextComponent.of(String.valueOf(value));
    }
    
    default Component of(final int value) {
        return TextComponent.of(String.valueOf(value));
    }
    
    default Component of(final long value) {
        return TextComponent.of(String.valueOf(value));
    }
}
