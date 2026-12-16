// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import net.kyori.adventure.text.event.HoverEventSource;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.TextDecoration;
import java.util.Set;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.format.Style;
import java.util.List;
import java.util.function.Function;
import java.util.function.Consumer;
import org.jetbrains.annotations.Contract;
import net.kyori.adventure.util.Buildable;

public interface ComponentBuilder<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> extends Buildable.Builder<C>, ComponentBuilderApplicable, ComponentLike
{
    @Contract("_ -> this")
    B append(final Component component);
    
    @Contract("_ -> this")
    default B append(final ComponentLike component) {
        return this.append(component.asComponent());
    }
    
    @Contract("_ -> this")
    default B append(final ComponentBuilder<?, ?> builder) {
        return this.append((Component)builder.build());
    }
    
    @Contract("_ -> this")
    B append(final Component... components);
    
    @Contract("_ -> this")
    B append(final ComponentLike... components);
    
    @Contract("_ -> this")
    B append(final Iterable<? extends ComponentLike> components);
    
    @Contract("_ -> this")
    default B apply(final Consumer<? super ComponentBuilder<?, ?>> consumer) {
        consumer.accept(this);
        return (B)this;
    }
    
    @Contract("_ -> this")
    B applyDeep(final Consumer<? super ComponentBuilder<?, ?>> action);
    
    @Contract("_ -> this")
    B mapChildren(final Function<BuildableComponent<?, ?>, ? extends BuildableComponent<?, ?>> function);
    
    @Contract("_ -> this")
    B mapChildrenDeep(final Function<BuildableComponent<?, ?>, ? extends BuildableComponent<?, ?>> function);
    
    List<Component> children();
    
    @Contract("_ -> this")
    B style(final Style style);
    
    @Contract("_ -> this")
    B style(final Consumer<Style.Builder> consumer);
    
    @Contract("_ -> this")
    B font(final Key font);
    
    @Contract("_ -> this")
    B color(final TextColor color);
    
    @Contract("_ -> this")
    B colorIfAbsent(final TextColor color);
    
    @Contract("_ -> this")
    default B decorations(final Set<TextDecoration> decorations, final boolean flag) {
        final TextDecoration.State state = TextDecoration.State.byBoolean(flag);
        decorations.forEach(decoration -> this.decoration(decoration, state));
        return (B)this;
    }
    
    @Contract("_ -> this")
    default B decorate(final TextDecoration decoration) {
        return this.decoration(decoration, TextDecoration.State.TRUE);
    }
    
    @Contract("_ -> this")
    default B decorate(final TextDecoration... decorations) {
        for (int i = 0, length = decorations.length; i < length; ++i) {
            this.decorate(decorations[i]);
        }
        return (B)this;
    }
    
    @Contract("_, _ -> this")
    default B decoration(final TextDecoration decoration, final boolean flag) {
        return this.decoration(decoration, TextDecoration.State.byBoolean(flag));
    }
    
    @Contract("_, _ -> this")
    B decoration(final TextDecoration decoration, final TextDecoration.State state);
    
    @Contract("_ -> this")
    B clickEvent(final ClickEvent event);
    
    @Contract("_ -> this")
    B hoverEvent(final HoverEventSource<?> source);
    
    @Contract("_ -> this")
    B insertion(final String insertion);
    
    @Contract("_ -> this")
    default B mergeStyle(final Component that) {
        return this.mergeStyle(that, Style.Merge.all());
    }
    
    @Contract("_, _ -> this")
    default B mergeStyle(final Component that, final Style.Merge... merges) {
        return this.mergeStyle(that, Style.Merge.of(merges));
    }
    
    @Contract("_, _ -> this")
    B mergeStyle(final Component that, final Set<Style.Merge> merges);
    
    @Contract("-> this")
    B resetStyle();
    
    C build();
    
    @Contract("_ -> this")
    default B applicableApply(final ComponentBuilderApplicable applicable) {
        applicable.componentBuilderApply(this);
        return (B)this;
    }
    
    default void componentBuilderApply(final ComponentBuilder<?, ?> component) {
        component.append(this);
    }
    
    default Component asComponent() {
        return this.build();
    }
}
