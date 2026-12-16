// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text;

import lonelibs.org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface ComponentApplicable
{
    @NotNull
    Component componentApply(@NotNull final Component component);
}
