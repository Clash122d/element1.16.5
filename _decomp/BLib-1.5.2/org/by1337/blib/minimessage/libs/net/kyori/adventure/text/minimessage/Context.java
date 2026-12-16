// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage;

import org.jetbrains.annotations.Nullable;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface Context
{
    @NotNull
    Component deserialize(@NotNull final String message);
    
    @NotNull
    Component deserialize(@NotNull final String message, @NotNull final TagResolver resolver);
    
    @NotNull
    Component deserialize(@NotNull final String message, @NotNull final TagResolver... resolvers);
    
    @NotNull
    ParsingException newException(@NotNull final String message, @NotNull final ArgumentQueue tags);
    
    @NotNull
    ParsingException newException(@NotNull final String message);
    
    @NotNull
    ParsingException newException(@NotNull final String message, @Nullable final Throwable cause, @NotNull final ArgumentQueue args);
}
