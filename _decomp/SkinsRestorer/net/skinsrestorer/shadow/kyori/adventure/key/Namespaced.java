// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.key;

import net.skinsrestorer.shadow.jbannotations.NotNull;

public interface Namespaced
{
    @NotNull
    @KeyPattern.Namespace
    String namespace();
}
