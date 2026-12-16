// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import org.jetbrains.annotations.Contract;

@FunctionalInterface
public interface ComponentBuilderApplicable
{
    @Contract(mutates = "param")
    void componentBuilderApply(final ComponentBuilder<?, ?> component);
}
