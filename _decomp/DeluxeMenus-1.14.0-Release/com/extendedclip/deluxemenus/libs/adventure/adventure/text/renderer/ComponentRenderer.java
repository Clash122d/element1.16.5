// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.renderer;

import java.util.function.Function;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.Component;

public interface ComponentRenderer<C>
{
    @NotNull
    Component render(@NotNull final Component component, @NotNull final C context);
    
    default <T> ComponentRenderer<T> mapContext(final Function<T, C> transformer) {
        return (component, ctx) -> this.render(component, transformer.apply(ctx));
    }
}
