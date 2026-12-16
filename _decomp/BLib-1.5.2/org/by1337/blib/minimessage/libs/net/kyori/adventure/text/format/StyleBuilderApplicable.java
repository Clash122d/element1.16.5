// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.adventure.text.format;

import org.jetbrains.annotations.NotNull;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.ComponentBuilder;
import org.jetbrains.annotations.Contract;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.ComponentBuilderApplicable;

@FunctionalInterface
public interface StyleBuilderApplicable extends ComponentBuilderApplicable
{
    @Contract(mutates = "param")
    void styleApply(final Style.Builder style);
    
    default void componentBuilderApply(@NotNull final ComponentBuilder<?, ?> component) {
        component.style(this::styleApply);
    }
}
