// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.format.TextDecoration;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import java.util.Set;
import java.util.Collection;
import java.util.ArrayList;
import java.util.function.Consumer;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import java.util.List;

public interface ScopedComponent<C extends Component> extends Component
{
    C children(final List<Component> children);
    
    C style(final Style style);
    
    default C style(final Consumer<Style.Builder> style) {
        return (C)super.style(style);
    }
    
    default C style(final Style.Builder style) {
        return (C)super.style(style);
    }
    
    default C mergeStyle(final Component that) {
        return (C)super.mergeStyle(that);
    }
    
    default C mergeStyle(final Component that, final Style.Merge... merges) {
        return (C)super.mergeStyle(that, merges);
    }
    
    default C append(final Component component) {
        this.detectCycle(component);
        final List<Component> oldChildren = this.children();
        final List<Component> newChildren = new ArrayList<Component>(oldChildren.size() + 1);
        newChildren.addAll(oldChildren);
        newChildren.add(component);
        return this.children(newChildren);
    }
    
    default C append(final ComponentBuilder<?, ?> builder) {
        return (C)super.append(builder);
    }
    
    default C mergeStyle(final Component that, final Set<Style.Merge> merges) {
        return (C)super.mergeStyle(that, merges);
    }
    
    default C color(final TextColor color) {
        return (C)super.color(color);
    }
    
    default C colorIfAbsent(final TextColor color) {
        return (C)super.colorIfAbsent(color);
    }
    
    default C decoration(final TextDecoration decoration, final boolean flag) {
        return (C)super.decoration(decoration, flag);
    }
    
    default C decoration(final TextDecoration decoration, final TextDecoration.State state) {
        return (C)super.decoration(decoration, state);
    }
    
    default C clickEvent(final ClickEvent event) {
        return (C)super.clickEvent(event);
    }
    
    default C hoverEvent(final HoverEvent event) {
        return (C)super.hoverEvent(event);
    }
    
    default C insertion(final String insertion) {
        return (C)super.insertion(insertion);
    }
    
    @Deprecated
    default C mergeColor(final Component that) {
        return (C)super.mergeColor(that);
    }
    
    @Deprecated
    default C mergeDecorations(final Component that) {
        return (C)super.mergeDecorations(that);
    }
    
    @Deprecated
    default C mergeEvents(final Component that) {
        return (C)super.mergeEvents(that);
    }
}
