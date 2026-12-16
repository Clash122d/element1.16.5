// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.spectate;

import org.bukkit.event.EventPriority;
import java.util.Iterator;
import me.realized.duels.util.BlockUtil;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.entity.Projectile;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerQuitEvent;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.List;
import java.util.Collection;
import me.realized.duels.player.PlayerInfo;
import me.realized.duels.api.event.spectate.SpectateEndEvent;
import ru.elementcraft.commons.paper.spectate.exceptions.PlayerNotSpectatorException;
import org.bukkit.OfflinePlayer;
import me.realized.duels.arena.MatchImpl;
import me.realized.duels.arena.ArenaImpl;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import ru.elementcraft.commons.paper.spectate.exceptions.PlayerAlreadySpectatorException;
import org.bukkit.GameMode;
import me.realized.duels.util.PlayerUtil;
import me.realized.duels.util.compat.CompatUtil;
import org.bukkit.event.Event;
import me.realized.duels.api.spectate.Spectator;
import me.realized.duels.api.event.spectate.SpectateStartEvent;
import org.jetbrains.annotations.Nullable;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.HashMultimap;
import java.util.HashMap;
import me.realized.duels.hook.hooks.MyPetHook;
import me.realized.duels.teleport.Teleport;
import me.realized.duels.api.arena.Arena;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Multimap;
import java.util.UUID;
import java.util.Map;
import ru.elementcraft.commons.paper.spectate.SpectateService;
import me.realized.duels.request.RequestManagerImpl;
import me.realized.duels.player.PlayerInfoManager;
import me.realized.duels.arena.ArenaManagerImpl;
import me.realized.duels.config.Lang;
import me.realized.duels.config.Config;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.api.spectate.SpectateManager;
import me.realized.duels.util.Loadable;

public class SpectateManagerImpl implements Loadable, SpectateManager
{
    private final DuelsPlugin plugin;
    private final Config config;
    private final Lang lang;
    private final ArenaManagerImpl arenaManager;
    private final PlayerInfoManager playerManager;
    private final RequestManagerImpl requestManager;
    private final SpectateService spectateService;
    private final Map<UUID, SpectatorImpl> spectators;
    private final Multimap<Arena, SpectatorImpl> arenas;
    private Teleport teleport;
    private MyPetHook myPet;
    
    public SpectateManagerImpl(final DuelsPlugin plugin) {
        this.spectators = new HashMap<UUID, SpectatorImpl>();
        this.arenas = (Multimap<Arena, SpectatorImpl>)HashMultimap.create();
        this.plugin = plugin;
        this.config = plugin.getConfiguration();
        this.lang = plugin.getLang();
        this.arenaManager = plugin.getArenaManager();
        this.playerManager = plugin.getPlayerManager();
        this.requestManager = plugin.getRequestManager();
        this.spectateService = (SpectateService)plugin.getServer().getServicesManager().getRegistration((Class)SpectateService.class).getProvider();
        Bukkit.getPluginManager().registerEvents((Listener)new SpectateListener(), (Plugin)plugin);
    }
    
    @Override
    public void handleLoad() {
        this.teleport = this.plugin.getTeleport();
        this.myPet = this.plugin.getHookManager().getHook(MyPetHook.class);
    }
    
    @Override
    public void handleUnload() {
        this.spectators.clear();
    }
    
    @Nullable
    @Override
    public SpectatorImpl get(@NotNull final Player player) {
        Objects.requireNonNull(player, "player");
        return this.spectators.get(player.getUniqueId());
    }
    
    @Override
    public boolean isSpectating(@NotNull final Player player) {
        Objects.requireNonNull(player, "player");
        return this.get(player) != null;
    }
    
    @NotNull
    @Override
    public Result startSpectating(@NotNull final Player player, @NotNull final Player target) {
        return this.startSpectating0(player, target, true);
    }
    
    @NotNull
    @Override
    public Result startSpectatingTeleport(@NotNull final Player player, @NotNull final Player target) {
        return this.startSpectating0(player, target, false);
    }
    
    private Result startSpectating0(@NotNull final Player player, @NotNull final Player target, final boolean shouldTeleport) {
        Objects.requireNonNull(player, "player");
        Objects.requireNonNull(target, "target");
        if (this.isSpectating(player)) {
            return Result.ALREADY_SPECTATING;
        }
        if (this.plugin.getQueueManager().isInQueue(player)) {
            return Result.IN_QUEUE;
        }
        if (this.arenaManager.isInMatch(player)) {
            return Result.IN_MATCH;
        }
        final ArenaImpl arena = this.arenaManager.get(target);
        if (arena == null) {
            return Result.TARGET_NOT_IN_MATCH;
        }
        final SpectatorImpl spectator = new SpectatorImpl(player, target, arena);
        final SpectateStartEvent event = new SpectateStartEvent(player, spectator);
        Bukkit.getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return Result.EVENT_CANCELLED;
        }
        this.requestManager.autoRemoveAutoRequest(player);
        final MatchImpl match = arena.getMatch();
        if (match != null) {
            match.getAllPlayers().stream().filter(arenaPlayer -> arenaPlayer.isOnline() && arenaPlayer.canSee(player)).forEach(arenaPlayer -> {
                if (CompatUtil.hasHidePlayer()) {
                    arenaPlayer.hidePlayer((Plugin)this.plugin, player);
                }
                else {
                    arenaPlayer.hidePlayer(player);
                }
                return;
            });
        }
        if (this.myPet != null) {
            this.myPet.removePet(player);
        }
        this.playerManager.create(player);
        PlayerUtil.reset(player);
        if (shouldTeleport) {
            this.teleport.tryTeleport(player, target.getLocation().clone().add(0.0, 2.0, 0.0));
        }
        this.spectators.put(player.getUniqueId(), spectator);
        this.arenas.put((Object)arena, (Object)spectator);
        if (!this.config.isSpecUseSpectatorGamemode()) {
            player.setGameMode(GameMode.ADVENTURE);
            player.setAllowFlight(true);
            player.setFlying(true);
        }
        else {
            try {
                this.spectateService.startSpectating(player, (SpectateService.SpectateOwner)spectator);
            }
            catch (final PlayerAlreadySpectatorException e) {
                return Result.ALREADY_SPECTATING;
            }
        }
        if (CompatUtil.hasSetCollidable()) {
            player.setCollidable(false);
        }
        else {
            player.spigot().setCollidesWithEntities(false);
        }
        if (this.config.isSpecAddInvisibilityEffect()) {
            player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 1, false, false));
        }
        if (!player.hasPermission("duels.spectate.anonymously")) {
            arena.getMatch().getAllPlayers().forEach(matchPlayer -> this.lang.sendMessage((CommandSender)matchPlayer, "SPECTATE.arena-broadcast", "name", player.getName()));
        }
        final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(player.getUniqueId());
        if (bendingPlayer != null) {
            bendingPlayer.blockChi();
        }
        return Result.SUCCESS;
    }
    
    public void stopSpectating(final Player player, final SpectatorImpl spectator) {
        this.spectators.remove(player.getUniqueId());
        this.arenas.remove((Object)spectator.getArena(), (Object)spectator);
        player.setGameMode(GameMode.SURVIVAL);
        player.setFlying(false);
        player.setAllowFlight(false);
        PlayerUtil.reset(player);
        if (CompatUtil.hasSetCollidable()) {
            player.setCollidable(true);
        }
        else {
            player.spigot().setCollidesWithEntities(true);
        }
        final PlayerInfo info = this.playerManager.remove(player);
        if (info != null) {
            this.teleport.tryTeleport(player, info.getLocation());
            info.restore(player);
        }
        else {
            this.teleport.tryTeleport(player, this.playerManager.getLobby());
        }
        final MatchImpl match = spectator.getArena().getMatch();
        if (match != null) {
            match.getAllPlayers().stream().filter(OfflinePlayer::isOnline).forEach(arenaPlayer -> {
                if (CompatUtil.hasHidePlayer()) {
                    arenaPlayer.showPlayer((Plugin)this.plugin, player);
                }
                else {
                    arenaPlayer.showPlayer(player);
                }
                return;
            });
        }
        try {
            this.spectateService.stopSpectating(player);
        }
        catch (final PlayerNotSpectatorException ex) {}
        final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(player.getUniqueId());
        if (bendingPlayer != null) {
            bendingPlayer.unblockChi();
        }
        final SpectateEndEvent event = new SpectateEndEvent(player, spectator);
        Bukkit.getPluginManager().callEvent((Event)event);
    }
    
    @Override
    public void stopSpectating(@NotNull final Player player) {
        Objects.requireNonNull(player, "player");
        this.stopSpectating(player, this.get(player));
    }
    
    public void stopSpectating(final ArenaImpl arena) {
        final Collection<SpectatorImpl> spectators = this.arenas.asMap().remove(arena);
        if (spectators == null || spectators.isEmpty()) {
            return;
        }
        spectators.forEach(spectator -> {
            final Player player = Bukkit.getPlayer(spectator.getUuid());
            if (player != null) {
                this.stopSpectating(player, spectator);
                this.lang.sendMessage((CommandSender)player, "SPECTATE.match-end", new Object[0]);
            }
        });
    }
    
    @NotNull
    @Override
    public List<Spectator> getSpectators(@NotNull final Arena arena) {
        Objects.requireNonNull(arena, "arena");
        return Collections.unmodifiableList((List<? extends Spectator>)Lists.newArrayList((Iterable)this.getSpectatorsImpl(arena)));
    }
    
    public Collection<SpectatorImpl> getSpectatorsImpl(final Arena arena) {
        return this.arenas.asMap().getOrDefault(arena, Collections.emptyList());
    }
    
    public Collection<Player> getAllSpectators() {
        return this.spectators.values().stream().map(spectator -> Bukkit.getPlayer(spectator.getUuid())).collect((Collector<? super Object, ?, Collection<Player>>)Collectors.toList());
    }
    
    private class SpectateListener implements Listener
    {
        @EventHandler
        public void on(final PlayerQuitEvent event) {
            final Player player = event.getPlayer();
            final SpectatorImpl spectator = SpectateManagerImpl.this.get(player);
            if (spectator == null) {
                return;
            }
            SpectateManagerImpl.this.stopSpectating(player, spectator);
        }
        
        @EventHandler(ignoreCancelled = true)
        public void on(final PlayerCommandPreprocessEvent event) {
            final Player player = event.getPlayer();
            if (!SpectateManagerImpl.this.isSpectating(player)) {
                return;
            }
            final String command = event.getMessage().substring(1).split(" ")[0].toLowerCase();
            if (command.equalsIgnoreCase("spectate") || command.equalsIgnoreCase("spec") || SpectateManagerImpl.this.config.getSpecWhitelistedCommands().contains(command)) {
                return;
            }
            event.setCancelled(true);
            SpectateManagerImpl.this.lang.sendMessage((CommandSender)player, "SPECTATE.prevent.command", "command", event.getMessage());
        }
        
        @EventHandler(ignoreCancelled = true)
        public void on(final PlayerTeleportEvent event) {
            final Player player = event.getPlayer();
            final SpectatorImpl spectator = SpectateManagerImpl.this.get(player);
            if (spectator == null) {
                return;
            }
            event.setCancelled(true);
            SpectateManagerImpl.this.lang.sendMessage((CommandSender)player, "SPECTATE.prevent.teleportation", new Object[0]);
        }
        
        @EventHandler(ignoreCancelled = true)
        public void on(final PlayerInteractEvent event) {
            if (!SpectateManagerImpl.this.isSpectating(event.getPlayer())) {
                return;
            }
            event.setCancelled(true);
        }
        
        @EventHandler(ignoreCancelled = true)
        public void on(final PlayerPickupItemEvent event) {
            if (!SpectateManagerImpl.this.isSpectating(event.getPlayer())) {
                return;
            }
            event.setCancelled(true);
        }
        
        @EventHandler(ignoreCancelled = true)
        public void on(final EntityDamageByEntityEvent event) {
            Player player;
            if (event.getDamager() instanceof final Player player2) {
                player = player2;
            }
            else {
                if (!(event.getDamager() instanceof Projectile) || !(((Projectile)event.getDamager()).getShooter() instanceof Player)) {
                    return;
                }
                player = (Player)((Projectile)event.getDamager()).getShooter();
            }
            if (!SpectateManagerImpl.this.isSpectating(player)) {
                return;
            }
            event.setCancelled(true);
        }
        
        @EventHandler(ignoreCancelled = true)
        public void on(final EntityDamageEvent event) {
            if (!(event.getEntity() instanceof Player) || !SpectateManagerImpl.this.isSpectating((Player)event.getEntity())) {
                return;
            }
            event.setCancelled(true);
        }
        
        @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
        public void on(final BlockPlaceEvent event) {
            if (!CompatUtil.hasGetPlayer() || SpectateManagerImpl.this.config.isSpecUseSpectatorGamemode()) {
                return;
            }
            final Player player = event.getPlayer();
            if (player == null || BlockUtil.near(player, event.getBlock(), 0, 2)) {
                return;
            }
            final ArenaImpl arena = SpectateManagerImpl.this.arenaManager.get(player);
            if (arena == null) {
                return;
            }
            for (final SpectatorImpl spectator : SpectateManagerImpl.this.getSpectatorsImpl(arena)) {
                final Player specPlayer = spectator.getPlayer();
                if (specPlayer == null) {
                    continue;
                }
                if (BlockUtil.near(specPlayer, event.getBlock(), 1, 2)) {
                    event.setCancelled(true);
                    break;
                }
            }
        }
    }
}
