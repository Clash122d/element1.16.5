// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import net.william278.husksync.libraries.annotations.Contract;
import net.william278.husksync.libraries.annotations.NotNull;

@FunctionalInterface
public interface ComponentBuilderApplicable
{
    @Contract(mutates = "param")
    void componentBuilderApply(@NotNull final ComponentBuilder<?, ?> component);
}
