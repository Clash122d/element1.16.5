// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import net.kyori.adventure.text.event.HoverEventSource;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.format.TextColor;
import java.util.Set;
import java.util.function.Consumer;
import net.kyori.adventure.text.format.Style;
import java.util.List;

public interface ScopedComponent<C extends Component> extends Component
{
    C children(final List<? extends ComponentLike> children);
    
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
        if (component == Component.empty()) {
            return (C)this;
        }
        final List<Component> oldChildren = this.children();
        return this.children(AbstractComponent.addOne((List<? extends ComponentLike>)oldChildren, (ComponentLike)component));
    }
    
    default C append(final ComponentLike component) {
        return (C)super.append(component);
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
    
    default Component decorate(final TextDecoration decoration) {
        return super.decorate(decoration);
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
    
    default C hoverEvent(final HoverEventSource<?> event) {
        return (C)super.hoverEvent(event);
    }
    
    default C insertion(final String insertion) {
        return (C)super.insertion(insertion);
    }
}
