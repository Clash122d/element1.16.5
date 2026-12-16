// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.spawn;

import com.earth2me.essentials.I18n;
import com.earth2me.essentials.OfflinePlayerStub;
import java.util.Iterator;
import com.earth2me.essentials.textreader.IText;
import java.util.List;
import com.earth2me.essentials.Kit;
import java.util.Locale;
import com.earth2me.essentials.textreader.KeywordReplacer;
import org.bukkit.event.player.PlayerTeleportEvent;
import java.util.concurrent.CompletableFuture;
import com.earth2me.essentials.IUser;
import java.util.logging.Level;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.Location;
import com.earth2me.essentials.User;
import com.earth2me.essentials.utils.VersionUtil;
import org.bukkit.event.player.PlayerRespawnEvent;
import net.ess3.api.IEssentials;
import java.util.logging.Logger;
import org.bukkit.event.Listener;

class EssentialsSpawnPlayerListener implements Listener
{
    private static final Logger logger;
    private final transient IEssentials ess;
    private final transient SpawnStorage spawns;
    
    EssentialsSpawnPlayerListener(final IEssentials ess, final SpawnStorage spawns) {
        this.ess = ess;
        this.spawns = spawns;
    }
    
    void onPlayerRespawn(final PlayerRespawnEvent event) {
        final User user = this.ess.getUser(event.getPlayer());
        if (user.isJailed() && user.getJail() != null && !user.getJail().isEmpty()) {
            return;
        }
        if (this.ess.getSettings().getRespawnAtHome()) {
            Location respawnLocation = null;
            if (this.ess.getSettings().isRespawnAtBed() && (!VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_16_1_R01) || !event.isAnchorSpawn() || this.ess.getSettings().isRespawnAtAnchor())) {
                if (VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_16_1_R01)) {
                    respawnLocation = user.getBase().getRespawnLocation();
                }
                else {
                    respawnLocation = user.getBase().getBedSpawnLocation();
                }
            }
            Location home;
            if (respawnLocation != null) {
                home = respawnLocation;
            }
            else {
                home = user.getHome(user.getLocation());
            }
            if (home != null) {
                event.setRespawnLocation(home);
                return;
            }
        }
        if (this.tryRandomTeleport(user, this.ess.getSettings().getRandomRespawnLocation())) {
            return;
        }
        final Location spawn = this.spawns.getSpawn(user.getGroup());
        if (spawn != null) {
            event.setRespawnLocation(spawn);
        }
    }
    
    void onPlayerJoin(final PlayerJoinEvent event) {
        this.ess.runTaskAsynchronously(() -> this.delayedJoin(event.getPlayer()));
    }
    
    private void delayedJoin(final Player player) {
        User user = null;
        if (player.hasPlayedBefore()) {
            EssentialsSpawnPlayerListener.logger.log(Level.FINE, "Old player join");
            final List<String> spawnOnJoinGroups = this.ess.getSettings().getSpawnOnJoinGroups();
            if (!spawnOnJoinGroups.isEmpty()) {
                user = this.ess.getUser(player);
                if (this.ess.getSettings().isUserInSpawnOnJoinGroup((IUser)user) && !user.isAuthorized("essentials.spawn-on-join.exempt")) {
                    this.ess.scheduleSyncDelayedTask(() -> {
                        final Location spawn = this.spawns.getSpawn(user.getGroup());
                        if (spawn != null) {
                            final CompletableFuture<Boolean> future = new CompletableFuture<Boolean>();
                            future.exceptionally(e -> {
                                this.ess.showError(user.getSource(), e, "spawn-on-join");
                                return (Boolean)(Boolean)Boolean.valueOf(false);
                            });
                            user.getAsyncTeleport().nowUnsafe(spawn, PlayerTeleportEvent.TeleportCause.PLUGIN, (CompletableFuture)future);
                        }
                    });
                }
            }
            return;
        }
        final User user2 = this.ess.getUser(player);
        final boolean spawnRandomly = this.tryRandomTeleport(user2, this.ess.getSettings().getRandomSpawnLocation());
        if (!spawnRandomly && !"none".equalsIgnoreCase(this.ess.getSettings().getNewbieSpawn())) {
            this.ess.scheduleSyncDelayedTask((Runnable)new NewPlayerTeleport(user2), 1L);
        }
        this.ess.scheduleSyncDelayedTask(() -> {
            if (!(!user.getBase().isOnline())) {
                if (this.ess.getSettings().getAnnounceNewPlayers()) {
                    final IText output = (IText)new KeywordReplacer(this.ess.getSettings().getAnnounceNewPlayerFormat(), user.getSource(), this.ess);
                    output.getLines().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final String line = iterator.next();
                        this.ess.broadcastMessage((IUser)user, line);
                    }
                }
                final String kitName = this.ess.getSettings().getNewPlayerKit();
                if (!kitName.isEmpty()) {
                    try {
                        final Kit kit = new Kit(kitName.toLowerCase(Locale.ENGLISH), this.ess);
                        kit.expandItems(user);
                    }
                    catch (final Exception ex) {
                        EssentialsSpawnPlayerListener.logger.log(Level.WARNING, ex.getMessage());
                    }
                }
                EssentialsSpawnPlayerListener.logger.log(Level.FINE, "New player join");
            }
        }, 2L);
    }
    
    private boolean tryRandomTeleport(final User user, final String name) {
        if (!this.ess.getRandomTeleport().hasLocation(name)) {
            return false;
        }
        this.ess.getRandomTeleport().getRandomLocation(name).thenAccept(location -> {
            final CompletableFuture<Boolean> future = new CompletableFuture<Boolean>();
            user.getAsyncTeleport().now(location, false, PlayerTeleportEvent.TeleportCause.PLUGIN, (CompletableFuture)future);
            return;
        });
        return true;
    }
    
    static {
        logger = EssentialsSpawn.getWrappedLogger();
    }
    
    private class NewPlayerTeleport implements Runnable
    {
        private final transient User user;
        
        NewPlayerTeleport(final User user) {
            this.user = user;
        }
        
        @Override
        public void run() {
            if (this.user.getBase() instanceof OfflinePlayerStub || !this.user.getBase().isOnline()) {
                return;
            }
            final Location spawn = EssentialsSpawnPlayerListener.this.spawns.getSpawn(EssentialsSpawnPlayerListener.this.ess.getSettings().getNewbieSpawn());
            if (spawn != null) {
                final CompletableFuture<Boolean> future = new CompletableFuture<Boolean>();
                future.exceptionally(e -> {
                    EssentialsSpawnPlayerListener.logger.log(Level.WARNING, I18n.tlLiteral("teleportNewPlayerError", new Object[0]), e);
                    return Boolean.valueOf(false);
                });
                this.user.getAsyncTeleport().now(spawn, false, PlayerTeleportEvent.TeleportCause.PLUGIN, (CompletableFuture)future);
            }
        }
    }
}
