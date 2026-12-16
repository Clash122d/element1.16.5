// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.internal.serializer;

import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface Emitable
{
    void emit(@NotNull final TokenEmitter emitter);
}
