// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text.minimessage;

import lonelibs.net.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import lonelibs.net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import lonelibs.net.kyori.adventure.text.Component;
import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.org.jetbrains.annotations.Nullable;
import lonelibs.net.kyori.adventure.pointer.Pointered;
import lonelibs.org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface Context
{
    @Nullable
    Pointered target();
    
    @NotNull
    Pointered targetOrThrow();
    
    @NotNull
     <T extends Pointered> T targetAsType(@NotNull final Class<T> targetClass);
    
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
