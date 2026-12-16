// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.key;

import org.jetbrains.annotations.NotNull;

public interface Namespaced
{
    @NotNull
    @KeyPattern.Namespace
    String namespace();
}
