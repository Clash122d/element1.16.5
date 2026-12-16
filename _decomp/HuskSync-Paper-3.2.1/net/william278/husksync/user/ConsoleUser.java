// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.user;

import net.kyori.adventure.platform.AudienceProvider;
import net.william278.husksync.libraries.annotations.NotNull;
import net.kyori.adventure.audience.Audience;

public final class ConsoleUser implements CommandUser
{
    @NotNull
    private final Audience audience;
    
    public ConsoleUser(@NotNull final AudienceProvider audiences) {
        this.audience = audiences.console();
    }
    
    @NotNull
    @Override
    public Audience getAudience() {
        return this.audience;
    }
    
    @Override
    public boolean hasPermission(@NotNull final String permission) {
        return true;
    }
}
