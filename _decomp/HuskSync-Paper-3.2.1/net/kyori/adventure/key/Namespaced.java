// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.key;

import net.william278.husksync.libraries.annotations.NotNull;

public interface Namespaced
{
    @NotNull
    @KeyPattern.Namespace
    String namespace();
}
