// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text;

import me.lucko.helper.text.event.HoverEvent;
import me.lucko.helper.text.event.ClickEvent;
import me.lucko.helper.text.format.TextDecoration;
import java.util.Set;
import me.lucko.helper.text.format.TextColor;
import java.util.function.Function;
import java.util.function.Consumer;

public interface BuildableComponent<C extends BuildableComponent<C, B>, B extends Builder<C, B>> extends Component
{
    B toBuilder();
    
    public interface Builder<C extends BuildableComponent, B extends Builder<C, B>>
    {
        B append(final Component component);
        
        B append(final Iterable<? extends Component> components);
        
        default B apply(final Consumer<Builder<?, ?>> consumer) {
            consumer.accept(this);
            return (B)this;
        }
        
        B applyDeep(final Consumer<Builder<?, ?>> action);
        
        B mapChildren(final Function<BuildableComponent<?, ?>, BuildableComponent<?, ?>> function);
        
        B mapChildrenDeep(final Function<BuildableComponent<?, ?>, BuildableComponent<?, ?>> function);
        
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
            this.mergeColor(that);
            this.mergeDecorations(that);
            this.mergeEvents(that);
            return (B)this;
        }
        
        default B mergeColor(final Component that) {
            if (that.color() != null) {
                this.color(that.color());
            }
            return (B)this;
        }
        
        default B mergeDecorations(final Component that) {
            for (final TextDecoration decoration : TextDecoration.values()) {
                final TextDecoration.State state = that.decoration(decoration);
                if (state != TextDecoration.State.NOT_SET) {
                    this.decoration(decoration, state);
                }
            }
            return (B)this;
        }
        
        default B mergeEvents(final Component that) {
            if (that.clickEvent() != null) {
                this.clickEvent(that.clickEvent());
            }
            if (that.hoverEvent() != null) {
                this.hoverEvent(that.hoverEvent().copy());
            }
            return (B)this;
        }
        
        default B resetStyle() {
            this.color(null);
            for (final TextDecoration decoration : TextDecoration.values()) {
                this.decoration(decoration, TextDecoration.State.NOT_SET);
            }
            this.clickEvent(null);
            this.hoverEvent(null);
            return (B)this;
        }
        
        C build();
    }
}
