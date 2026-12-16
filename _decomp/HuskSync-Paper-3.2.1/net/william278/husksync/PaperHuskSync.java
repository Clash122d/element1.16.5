// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync;

import org.bukkit.World;
import org.bukkit.NamespacedKey;
import net.kyori.adventure.key.Key;
import java.util.UUID;
import org.bukkit.Bukkit;
import java.util.function.Predicate;
import org.bukkit.entity.Player;
import net.kyori.adventure.audience.Audience;
import org.bukkit.command.CommandSender;
import net.kyori.adventure.text.flattener.ComponentFlattener;
import net.kyori.adventure.platform.bukkit.BukkitAudiences;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.listener.PaperEventListener;
import net.william278.husksync.listener.BukkitEventListener;

public class PaperHuskSync extends BukkitHuskSync
{
    @NotNull
    @Override
    protected BukkitEventListener createEventListener() {
        return new PaperEventListener(this);
    }
    
    @Override
    protected BukkitAudiences initializeAudience() {
        return new BukkitAudiences() {
            private ComponentFlattener FLATTENER = ComponentFlattener.builder().build();
            
            @NotNull
            @Override
            public Audience sender(@NotNull final CommandSender sender) {
                return (Audience)sender;
            }
            
            @NotNull
            @Override
            public Audience player(@NotNull final Player player) {
                return (Audience)player;
            }
            
            @NotNull
            @Override
            public Audience filter(@NotNull final Predicate<CommandSender> filter) {
                return Audience.empty();
            }
            
            @NotNull
            @Override
            public Audience all() {
                return Audience.audience(this.players(), this.console());
            }
            
            @NotNull
            @Override
            public Audience console() {
                return (Audience)Bukkit.getConsoleSender();
            }
            
            @NotNull
            @Override
            public Audience players() {
                return Audience.audience(Audience.audience(Bukkit.getOnlinePlayers()));
            }
            
            @NotNull
            @Override
            public Audience player(@NotNull final UUID playerId) {
                final Player player = Bukkit.getPlayer(playerId);
                return (Audience)((player == null) ? Audience.empty() : player);
            }
            
            @NotNull
            @Override
            public Audience permission(@NotNull final String permission) {
                return Audience.empty();
            }
            
            @NotNull
            @Override
            public Audience world(@NotNull final Key world) {
                final World w = Bukkit.getWorld(NamespacedKey.fromString(world.asString()));
                return (Audience)((w == null) ? Audience.empty() : w);
            }
            
            @NotNull
            @Override
            public Audience server(@NotNull final String serverName) {
                return (Audience)Bukkit.getServer();
            }
            
            @NotNull
            @Override
            public ComponentFlattener flattener() {
                return this.FLATTENER;
            }
            
            @Override
            public void close() {
            }
        };
    }
    
    @NotNull
    public Audience getAudience(@NotNull final UUID user) {
        final Player player = this.getServer().getPlayer(user);
        return (Audience)((player == null || !player.isOnline()) ? Audience.empty() : player);
    }
}
