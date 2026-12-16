// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import net.william278.husksync.libraries.annotations.NotNull;

@FunctionalInterface
public interface ComponentApplicable
{
    @NotNull
    Component componentApply(@NotNull final Component component);
}
