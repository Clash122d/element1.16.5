// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.key;

import lonelibs.org.jetbrains.annotations.NotNull;

public interface Namespaced
{
    @NotNull
    @KeyPattern.Namespace
    String namespace();
}
