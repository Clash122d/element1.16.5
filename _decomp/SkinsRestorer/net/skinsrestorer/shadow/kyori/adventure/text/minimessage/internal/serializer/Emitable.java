// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.minimessage.internal.serializer;

import net.skinsrestorer.shadow.jbannotations.NotNull;

@FunctionalInterface
public interface Emitable
{
    void emit(@NotNull final TokenEmitter emitter);
}
