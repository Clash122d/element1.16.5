// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.format;

import net.william278.husksync.libraries.annotations.NotNull;
import net.kyori.adventure.text.ComponentBuilder;
import net.william278.husksync.libraries.annotations.Contract;
import net.kyori.adventure.text.ComponentBuilderApplicable;

@FunctionalInterface
public interface StyleBuilderApplicable extends ComponentBuilderApplicable
{
    @Contract(mutates = "param")
    void styleApply(final Style.Builder style);
    
    default void componentBuilderApply(@NotNull final ComponentBuilder<?, ?> component) {
        component.style(this::styleApply);
    }
}
