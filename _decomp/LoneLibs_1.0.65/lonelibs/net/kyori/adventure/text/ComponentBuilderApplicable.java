// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text;

import lonelibs.org.jetbrains.annotations.Contract;
import lonelibs.org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface ComponentBuilderApplicable
{
    @Contract(mutates = "param")
    void componentBuilderApply(@NotNull final ComponentBuilder<?, ?> component);
}
