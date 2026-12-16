// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import java.util.Set;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.format.TextDecoration;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import java.util.function.Function;
import java.util.ListIterator;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.function.Consumer;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import java.util.List;

abstract class AbstractComponentBuilder<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> implements ComponentBuilder<C, B>
{
    protected List<Component> children;
    private Style style;
    private Style.Builder styleBuilder;
    
    static <C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> C configureAndBuild(final B builder, final Consumer<? super B> consumer) {
        consumer.accept(builder);
        return ((ComponentBuilder<C, B>)builder).build();
    }
    
    protected AbstractComponentBuilder() {
        this.children = AbstractComponent.EMPTY_COMPONENT_LIST;
    }
    
    protected AbstractComponentBuilder(final C component) {
        this.children = AbstractComponent.EMPTY_COMPONENT_LIST;
        final List<Component> children = component.children();
        if (!children.isEmpty()) {
            this.children = new ArrayList<Component>(children);
        }
        if (component.hasStyling()) {
            this.style = component.style();
        }
    }
    
    @Override
    public B append(final Component component) {
        this.prepareChildren();
        this.children.add(component);
        return (B)this;
    }
    
    @Override
    public B append(final Component... components) {
        this.prepareChildren();
        Collections.addAll(this.children, components);
        return (B)this;
    }
    
    @Override
    public B append(final Iterable<? extends Component> components) {
        this.prepareChildren();
        components.forEach(this.children::add);
        return (B)this;
    }
    
    private void prepareChildren() {
        if (this.children == AbstractComponent.EMPTY_COMPONENT_LIST) {
            this.children = new ArrayList<Component>();
        }
    }
    
    @Override
    public B applyDeep(final Consumer<? super ComponentBuilder<?, ?>> consumer) {
        this.apply(consumer);
        if (this.children == AbstractComponent.EMPTY_COMPONENT_LIST) {
            return (B)this;
        }
        final ListIterator<Component> it = this.children.listIterator();
        while (it.hasNext()) {
            final Component child = it.next();
            if (!(child instanceof BuildableComponent)) {
                continue;
            }
            final ComponentBuilder<?, ?> childBuilder = ((BuildableComponent)child).toBuilder();
            childBuilder.applyDeep(consumer);
            it.set((Component)childBuilder.build());
        }
        return (B)this;
    }
    
    @Override
    public B mapChildren(final Function<BuildableComponent<?, ?>, ? extends BuildableComponent<?, ?>> function) {
        if (this.children == AbstractComponent.EMPTY_COMPONENT_LIST) {
            return (B)this;
        }
        final ListIterator<Component> it = this.children.listIterator();
        while (it.hasNext()) {
            final Component child = it.next();
            if (!(child instanceof BuildableComponent)) {
                continue;
            }
            final BuildableComponent<?, ?> mappedChild = (BuildableComponent<?, ?>)function.apply((BuildableComponent)child);
            if (child == mappedChild) {
                continue;
            }
            it.set(mappedChild);
        }
        return (B)this;
    }
    
    @Override
    public B mapChildrenDeep(final Function<BuildableComponent<?, ?>, ? extends BuildableComponent<?, ?>> function) {
        if (this.children == AbstractComponent.EMPTY_COMPONENT_LIST) {
            return (B)this;
        }
        final ListIterator<Component> it = this.children.listIterator();
        while (it.hasNext()) {
            final Component child = it.next();
            if (!(child instanceof BuildableComponent)) {
                continue;
            }
            final BuildableComponent<?, ?> mappedChild = (BuildableComponent<?, ?>)function.apply((BuildableComponent)child);
            if (mappedChild.children().isEmpty()) {
                if (child == mappedChild) {
                    continue;
                }
                it.set(mappedChild);
            }
            else {
                final ComponentBuilder<?, ?> builder = (ComponentBuilder<?, ?>)mappedChild.toBuilder();
                builder.mapChildrenDeep(function);
                it.set((Component)builder.build());
            }
        }
        return (B)this;
    }
    
    @Override
    public B style(final Style style) {
        this.style = style;
        this.styleBuilder = null;
        return (B)this;
    }
    
    @Override
    public B style(final Consumer<Style.Builder> consumer) {
        consumer.accept(this.styleBuilder());
        return (B)this;
    }
    
    @Override
    public B color(final TextColor color) {
        this.styleBuilder().color(color);
        return (B)this;
    }
    
    @Override
    public B colorIfAbsent(final TextColor color) {
        this.styleBuilder().colorIfAbsent(color);
        return (B)this;
    }
    
    @Override
    public B decoration(final TextDecoration decoration, final TextDecoration.State state) {
        this.styleBuilder().decoration(decoration, state);
        return (B)this;
    }
    
    @Override
    public B clickEvent(final ClickEvent event) {
        this.styleBuilder().clickEvent(event);
        return (B)this;
    }
    
    @Override
    public B hoverEvent(final HoverEvent event) {
        this.styleBuilder().hoverEvent(event);
        return (B)this;
    }
    
    @Override
    public B insertion(final String insertion) {
        this.styleBuilder().insertion(insertion);
        return (B)this;
    }
    
    @Override
    public B mergeStyle(final Component that, final Set<Style.Merge> merges) {
        this.styleBuilder().merge(that.style(), merges);
        return (B)this;
    }
    
    @Override
    public B resetStyle() {
        this.style = null;
        this.styleBuilder = null;
        return (B)this;
    }
    
    private Style.Builder styleBuilder() {
        if (this.styleBuilder == null) {
            if (this.style != null) {
                this.styleBuilder = this.style.toBuilder();
                this.style = null;
            }
            else {
                this.styleBuilder = Style.builder();
            }
        }
        return this.styleBuilder;
    }
    
    protected final boolean hasStyle() {
        return this.styleBuilder != null || this.style != null;
    }
    
    protected Style buildStyle() {
        if (this.styleBuilder != null) {
            return this.styleBuilder.build();
        }
        if (this.style != null) {
            return this.style;
        }
        return Style.empty();
    }
}
