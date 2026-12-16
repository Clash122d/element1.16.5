// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.platform.bungeecord;

import java.util.function.Predicate;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.skinsrestorer.shadow.kyori.adventure.audience.Audience;
import net.md_5.bungee.api.CommandSender;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.md_5.bungee.api.plugin.Plugin;
import net.skinsrestorer.shadow.kyori.adventure.platform.AudienceProvider;

public interface BungeeAudiences extends AudienceProvider
{
    @NotNull
    default BungeeAudiences create(@NotNull final Plugin plugin) {
        return BungeeAudiencesImpl.instanceFor(plugin);
    }
    
    @NotNull
    default Builder builder(@NotNull final Plugin plugin) {
        return BungeeAudiencesImpl.builder(plugin);
    }
    
    @NotNull
    Audience sender(@NotNull final CommandSender sender);
    
    @NotNull
    Audience player(@NotNull final ProxiedPlayer player);
    
    @NotNull
    Audience filter(@NotNull final Predicate<CommandSender> filter);
    
    public interface Builder extends AudienceProvider.Builder<BungeeAudiences, Builder>
    {
    }
}
