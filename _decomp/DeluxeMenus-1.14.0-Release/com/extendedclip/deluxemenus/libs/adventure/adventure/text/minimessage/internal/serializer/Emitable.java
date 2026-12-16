// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.internal.serializer;

import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface Emitable
{
    void emit(@NotNull final TokenEmitter emitter);
}
