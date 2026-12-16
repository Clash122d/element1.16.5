// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.minimessage;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shadow.kyori.adventure.text.Component;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.ApiStatus;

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
