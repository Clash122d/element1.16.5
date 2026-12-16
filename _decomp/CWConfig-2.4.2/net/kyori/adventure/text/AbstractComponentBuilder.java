// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import java.util.Set;
import net.kyori.adventure.text.event.HoverEventSource;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.key.Key;
import java.util.function.Function;
import java.util.ListIterator;
import java.util.function.Consumer;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import net.kyori.adventure.text.format.Style;
import java.util.List;

abstract class AbstractComponentBuilder<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> implements ComponentBuilder<C, B>
{
    protected List<Component> children;
    private Style style;
    private Style.Builder styleBuilder;
    
    protected AbstractComponentBuilder() {
        this.children = Collections.emptyList();
    }
    
    protected AbstractComponentBuilder(final C component) {
        this.children = Collections.emptyList();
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
        if (component == Component.empty()) {
            return (B)this;
        }
        this.prepareChildren();
        this.children.add(component);
        return (B)this;
    }
    
    @Override
    public B append(final Component... components) {
        boolean prepared = false;
        for (int i = 0, length = components.length; i < length; ++i) {
            final Component component = components[i];
            if (component != Component.empty()) {
                if (!prepared) {
                    this.prepareChildren();
                    prepared = true;
                }
                this.children.add(component);
            }
        }
        return (B)this;
    }
    
    @Override
    public B append(final ComponentLike... components) {
        boolean prepared = false;
        for (int i = 0, length = components.length; i < length; ++i) {
            final Component component = components[i].asComponent();
            if (component != Component.empty()) {
                if (!prepared) {
                    this.prepareChildren();
                    prepared = true;
                }
                this.children.add(component);
            }
        }
        return (B)this;
    }
    
    @Override
    public B append(final Iterable<? extends ComponentLike> components) {
        boolean prepared = false;
        for (final ComponentLike like : components) {
            final Component component = like.asComponent();
            if (component != Component.empty()) {
                if (!prepared) {
                    this.prepareChildren();
                    prepared = true;
                }
                this.children.add(component);
            }
        }
        return (B)this;
    }
    
    private void prepareChildren() {
        if (this.children == Collections.emptyList()) {
            this.children = new ArrayList<Component>();
        }
    }
    
    @Override
    public B applyDeep(final Consumer<? super ComponentBuilder<?, ?>> consumer) {
        this.apply(consumer);
        if (this.children == Collections.emptyList()) {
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
        if (this.children == Collections.emptyList()) {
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
        if (this.children == Collections.emptyList()) {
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
    public List<Component> children() {
        return Collections.unmodifiableList((List<? extends Component>)this.children);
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
    public B font(final Key font) {
        this.styleBuilder().font(font);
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
    public B hoverEvent(final HoverEventSource<?> source) {
        this.styleBuilder().hoverEvent(source);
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
                this.styleBuilder = Style.style();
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
