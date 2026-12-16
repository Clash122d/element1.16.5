// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage;

import org.jetbrains.annotations.Nullable;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.resolver.TagResolver;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.Component;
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
