// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text.format;

import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.net.kyori.adventure.text.ComponentBuilder;
import lonelibs.org.jetbrains.annotations.Contract;
import lonelibs.net.kyori.adventure.text.ComponentBuilderApplicable;

@FunctionalInterface
public interface StyleBuilderApplicable extends ComponentBuilderApplicable
{
    @Contract(mutates = "param")
    void styleApply(final Style.Builder style);
    
    default void componentBuilderApply(@NotNull final ComponentBuilder<?, ?> component) {
        component.style(this::styleApply);
    }
}
