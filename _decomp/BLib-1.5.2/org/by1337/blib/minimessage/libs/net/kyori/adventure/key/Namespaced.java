// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.adventure.key;

import org.jetbrains.annotations.NotNull;

public interface Namespaced
{
    @NotNull
    @KeyPattern.Namespace
    String namespace();
}
