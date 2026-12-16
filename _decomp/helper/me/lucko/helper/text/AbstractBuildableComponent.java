// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text;

import com.google.common.base.Preconditions;
import java.util.ListIterator;
import java.util.function.Consumer;
import com.google.common.collect.Iterables;
import java.util.function.Function;
import java.util.Optional;
import java.util.Collection;
import java.util.ArrayList;
import me.lucko.helper.text.event.HoverEvent;
import me.lucko.helper.text.event.ClickEvent;
import me.lucko.helper.text.format.TextDecoration;
import me.lucko.helper.text.format.TextColor;
import java.util.List;

public abstract class AbstractBuildableComponent<C extends BuildableComponent<C, B>, B extends AbstractBuilder<C, B>> extends AbstractComponent implements BuildableComponent<C, B>
{
    protected AbstractBuildableComponent(final B builder) {
        super(builder.children, builder.color, builder.obfuscated, builder.bold, builder.strikethrough, builder.underlined, builder.italic, builder.clickEvent, builder.hoverEvent, builder.insertion);
    }
    
    protected AbstractBuildableComponent(final List<Component> children, final TextColor color, final TextDecoration.State obfuscated, final TextDecoration.State bold, final TextDecoration.State strikethrough, final TextDecoration.State underlined, final TextDecoration.State italic, final ClickEvent clickEvent, final HoverEvent hoverEvent, final String insertion) {
        super(children, color, obfuscated, bold, strikethrough, underlined, italic, clickEvent, hoverEvent, insertion);
    }
    
    protected abstract static class AbstractBuilder<C extends BuildableComponent<C, B>, B extends AbstractBuilder<C, B>> implements Builder<C, B>
    {
        protected List<Component> children;
        protected TextColor color;
        protected TextDecoration.State obfuscated;
        protected TextDecoration.State bold;
        protected TextDecoration.State strikethrough;
        protected TextDecoration.State underlined;
        protected TextDecoration.State italic;
        protected ClickEvent clickEvent;
        protected HoverEvent hoverEvent;
        protected String insertion;
        
        protected AbstractBuilder() {
            this.children = Component.EMPTY_COMPONENT_LIST;
            this.obfuscated = TextDecoration.State.NOT_SET;
            this.bold = TextDecoration.State.NOT_SET;
            this.strikethrough = TextDecoration.State.NOT_SET;
            this.underlined = TextDecoration.State.NOT_SET;
            this.italic = TextDecoration.State.NOT_SET;
        }
        
        protected AbstractBuilder(final C component) {
            this.children = Component.EMPTY_COMPONENT_LIST;
            this.obfuscated = TextDecoration.State.NOT_SET;
            this.bold = TextDecoration.State.NOT_SET;
            this.strikethrough = TextDecoration.State.NOT_SET;
            this.underlined = TextDecoration.State.NOT_SET;
            this.italic = TextDecoration.State.NOT_SET;
            this.children = new ArrayList<Component>(component.children());
            this.color = component.color();
            this.obfuscated = component.decoration(TextDecoration.OBFUSCATED);
            this.bold = component.decoration(TextDecoration.BOLD);
            this.strikethrough = component.decoration(TextDecoration.STRIKETHROUGH);
            this.underlined = component.decoration(TextDecoration.UNDERLINE);
            this.italic = component.decoration(TextDecoration.ITALIC);
            this.clickEvent = Optional.ofNullable(component.clickEvent()).map((Function<? super ClickEvent, ? extends ClickEvent>)ClickEvent::copy).orElse(null);
            this.hoverEvent = Optional.ofNullable(component.hoverEvent()).map((Function<? super HoverEvent, ? extends HoverEvent>)HoverEvent::copy).orElse(null);
            this.insertion = component.insertion();
        }
        
        @Override
        public B append(final Component component) {
            if (this.children == Component.EMPTY_COMPONENT_LIST) {
                this.children = new ArrayList<Component>();
            }
            this.children.add(component);
            return (B)this;
        }
        
        @Override
        public B append(final Iterable<? extends Component> components) {
            if (this.children == Component.EMPTY_COMPONENT_LIST) {
                this.children = new ArrayList<Component>();
            }
            Iterables.addAll((Collection)this.children, (Iterable)components);
            return (B)this;
        }
        
        @Override
        public B applyDeep(final Consumer<Builder<?, ?>> consumer) {
            this.apply(consumer);
            if (this.children == Component.EMPTY_COMPONENT_LIST) {
                return (B)this;
            }
            final ListIterator<Component> it = this.children.listIterator();
            while (it.hasNext()) {
                final Component child = it.next();
                if (!(child instanceof BuildableComponent)) {
                    continue;
                }
                final Builder<?, ?> childBuilder = ((BuildableComponent)child).toBuilder();
                childBuilder.applyDeep(consumer);
                it.set((Component)childBuilder.build());
            }
            return (B)this;
        }
        
        @Override
        public B mapChildren(final Function<BuildableComponent<?, ?>, BuildableComponent<?, ?>> function) {
            if (this.children == Component.EMPTY_COMPONENT_LIST) {
                return (B)this;
            }
            final ListIterator<Component> it = this.children.listIterator();
            while (it.hasNext()) {
                final Component child = it.next();
                if (!(child instanceof BuildableComponent)) {
                    continue;
                }
                final BuildableComponent mappedChild = function.apply((BuildableComponent)child);
                if (child == mappedChild) {
                    continue;
                }
                it.set(mappedChild);
            }
            return (B)this;
        }
        
        @Override
        public B mapChildrenDeep(final Function<BuildableComponent<?, ?>, BuildableComponent<?, ?>> function) {
            if (this.children == Component.EMPTY_COMPONENT_LIST) {
                return (B)this;
            }
            final ListIterator<Component> it = this.children.listIterator();
            while (it.hasNext()) {
                final Component child = it.next();
                if (!(child instanceof BuildableComponent)) {
                    continue;
                }
                final BuildableComponent mappedChild = function.apply((BuildableComponent)child);
                if (mappedChild.children().isEmpty()) {
                    if (child == mappedChild) {
                        continue;
                    }
                    it.set(mappedChild);
                }
                else {
                    final Builder<?, ?> builder = mappedChild.toBuilder();
                    builder.mapChildrenDeep(function);
                    it.set((Component)builder.build());
                }
            }
            return (B)this;
        }
        
        @Override
        public B color(final TextColor color) {
            this.color = color;
            return (B)this;
        }
        
        @Override
        public B colorIfAbsent(final TextColor color) {
            if (this.color == null) {
                this.color = color;
            }
            return (B)this;
        }
        
        @Override
        public B decoration(final TextDecoration decoration, final TextDecoration.State state) {
            switch (decoration) {
                case BOLD: {
                    this.bold = (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag");
                    return (B)this;
                }
                case ITALIC: {
                    this.italic = (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag");
                    return (B)this;
                }
                case UNDERLINE: {
                    this.underlined = (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag");
                    return (B)this;
                }
                case STRIKETHROUGH: {
                    this.strikethrough = (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag");
                    return (B)this;
                }
                case OBFUSCATED: {
                    this.obfuscated = (TextDecoration.State)Preconditions.checkNotNull((Object)state, (Object)"flag");
                    return (B)this;
                }
                default: {
                    throw new IllegalArgumentException(String.format("unknown decoration '%s'", decoration));
                }
            }
        }
        
        @Override
        public B clickEvent(final ClickEvent event) {
            this.clickEvent = event;
            return (B)this;
        }
        
        @Override
        public B hoverEvent(final HoverEvent event) {
            this.hoverEvent = event;
            return (B)this;
        }
        
        @Override
        public B insertion(final String insertion) {
            this.insertion = insertion;
            return (B)this;
        }
    }
}
