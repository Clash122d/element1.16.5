// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.extra.builder.list;

import java.util.function.BiConsumer;
import net.kyori.adventure.text.Component;
import java.util.function.BiFunction;
import ru.cwcode.commands.api.Sender;

public class ListField<E, S extends Sender>
{
    String name;
    BiFunction<E, S, Component> text;
    BiFunction<E, S, Component> hover;
    BiConsumer<E, S> onClick;
    BiFunction<E, S, Boolean> shouldShow;
    
    public ListField() {
        this.text = (BiFunction<E, S, Component>)((e, s) -> Component.empty());
        this.hover = null;
        this.onClick = null;
        this.shouldShow = (BiFunction<E, S, Boolean>)((e, s) -> true);
    }
    
    public ListField<E, S> setName(final String name) {
        this.name = name;
        return this;
    }
    
    public ListField<E, S> setText(final BiFunction<E, S, Component> text) {
        this.text = text;
        return this;
    }
    
    public ListField<E, S> setHover(final BiFunction<E, S, Component> hover) {
        this.hover = hover;
        return this;
    }
    
    public ListField<E, S> setOnClick(final BiConsumer<E, S> onClick) {
        this.onClick = onClick;
        return this;
    }
    
    public ListField<E, S> setShouldShow(final BiFunction<E, S, Boolean> shouldShow) {
        this.shouldShow = shouldShow;
        return this;
    }
}
