// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.spigot.listeners;

import java.util.Optional;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.command.CommandSender;
import com.dbsoftwares.djp.spigot.utils.XSound;
import net.md_5.bungee.api.chat.BaseComponent;
import com.dbsoftwares.djp.spigot.data.WorldEventData;
import com.dbsoftwares.djp.spigot.data.EventData;
import com.dbsoftwares.djp.spigot.data.RankData;
import java.util.Arrays;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import java.util.function.Consumer;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.World;
import com.dbsoftwares.djp.spigot.utils.SpigotUtils;
import org.bukkit.Bukkit;
import java.util.logging.Level;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.entity.Player;
import com.dbsoftwares.djp.spigot.utils.MessageBuilder;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.Plugin;
import com.dbsoftwares.djp.spigot.DonatorJoinPlus;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.CacheBuilder;
import com.dbsoftwares.djp.user.User;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.Cache;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final Cache<UUID, CompletableFuture<User>> loadingCache;
    
    public PlayerListener() {
        this.loadingCache = (Cache<UUID, CompletableFuture<User>>)CacheBuilder.newBuilder().expireAfterWrite(15L, TimeUnit.SECONDS).build();
        new BukkitRunnable() {
            public void run() {
                if (DonatorJoinPlus.i().isDebugMode()) {
                    DonatorJoinPlus.i().getLogger().info(String.format("Cleaning up loading cache ... [initialSize=%s]", PlayerListener.this.loadingCache.size()));
                }
                PlayerListener.this.loadingCache.cleanUp();
                if (DonatorJoinPlus.i().isDebugMode()) {
                    DonatorJoinPlus.i().getLogger().info(String.format("Successfully up loading cache ... [currentSize=%s]", PlayerListener.this.loadingCache.size()));
                }
            }
        }.runTaskTimerAsynchronously((Plugin)DonatorJoinPlus.i(), 3600L, 3600L);
    }
    
    @EventHandler
    public void onFirstJoin(final PlayerJoinEvent event) {
        if (!DonatorJoinPlus.i().getConfiguration().getBoolean("firstjoin.enabled", false)) {
            return;
        }
        final Player player = event.getPlayer();
        if (!player.hasPlayedBefore()) {
            for (final String message : DonatorJoinPlus.i().getConfiguration().getStringList("firstjoin.message")) {
                this.broadcast(MessageBuilder.buildMessage(player, message.replace("{player}", player.getName()), new Object[0]));
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onLoad(final PlayerLoginEvent event) {
        if (event.getResult() != PlayerLoginEvent.Result.ALLOWED) {
            return;
        }
        final Player player = event.getPlayer();
        DonatorJoinPlus.i().debug("Initializing loading of storage for player " + player.getName());
        final CompletableFuture<User> future = this.getUser0(player.getUniqueId());
        this.loadingCache.put((Object)player.getUniqueId(), (Object)future);
    }
    
    @EventHandler
    public void onJoin(final PlayerJoinEvent event) {
        final Player p = event.getPlayer();
        final CompletableFuture<User> future = this.getUser(p.getUniqueId());
        future.whenComplete((user, throwable) -> {
            if (throwable != null) {
                DonatorJoinPlus.i().getLogger().log(Level.SEVERE, "Failed to get user", throwable);
            }
            else {
                Bukkit.getScheduler().runTask((Plugin)DonatorJoinPlus.i(), () -> {
                    SpigotUtils.setMetaData(p, "DJP_USER", user);
                    DonatorJoinPlus.i().debug("User loaded for " + p.getName() + ": " + user.toString());
                    if (!DonatorJoinPlus.i().isDisableJoinMessage()) {
                        event.setJoinMessage((String)null);
                    }
                    if (!SpigotUtils.isVanished(p) && !user.isToggled()) {
                        DonatorJoinPlus.i().debug("Executing login event for player " + p.getName());
                        this.executeEvent(user, true, null, p);
                    }
                });
            }
        });
    }
    
    @EventHandler
    public void onQuit(final PlayerQuitEvent event) {
        if (!DonatorJoinPlus.i().isDisableQuitMessage()) {
            event.setQuitMessage((String)null);
        }
        final Player p = event.getPlayer();
        final User user = (User)SpigotUtils.getMetaData(p, "DJP_USER", null);
        final Consumer<User> task = u -> {
            final boolean toggled = u != null && u.isToggled();
            if (SpigotUtils.isVanished(p) || toggled) {
                return;
            }
            else {
                this.executeEvent(u, false, null, p);
                DonatorJoinPlus.i().debug("Executing logout event for player " + p.getName());
                return;
            }
        };
        if (user != null) {
            task.accept(user);
            return;
        }
        this.getUser0(p.getUniqueId()).whenComplete((user1, throwable) -> {
            if (throwable != null) {
                DonatorJoinPlus.i().getLogger().log(Level.SEVERE, "Failed to get user", throwable);
            }
            else {
                Bukkit.getScheduler().runTask((Plugin)DonatorJoinPlus.i(), () -> task.accept(user1));
            }
        });
    }
    
    @EventHandler
    public void onWorldChange(final PlayerChangedWorldEvent event) {
        final Player p = event.getPlayer();
        final User user = (User)SpigotUtils.getMetaData(p, "DJP_USER", null);
        final Consumer<User> task = u -> {
            final boolean toggled = u != null && u.isToggled();
            if (SpigotUtils.isVanished(p) || toggled) {
                return;
            }
            else {
                this.executeEvent(u, false, event.getFrom(), p);
                this.executeEvent(u, true, event.getPlayer().getWorld(), p);
                return;
            }
        };
        if (user != null) {
            task.accept(user);
            return;
        }
        this.getUser0(p.getUniqueId()).whenComplete((u, throwable) -> {
            if (throwable != null) {
                DonatorJoinPlus.i().getLogger().log(Level.SEVERE, "Failed to get user", throwable);
            }
            else {
                Bukkit.getScheduler().runTask((Plugin)DonatorJoinPlus.i(), () -> {
                    SpigotUtils.setMetaData(p, "DJP_USER", u);
                    task.accept(u);
                });
            }
        });
    }
    
    private CompletableFuture<User> getUser(final UUID uuid) {
        final CompletableFuture<User> future = (CompletableFuture<User>)this.loadingCache.getIfPresent((Object)uuid);
        if (future == null) {
            return this.getUser0(uuid);
        }
        return future;
    }
    
    private CompletableFuture<User> getUser0(final UUID uuid) {
        return CompletableFuture.supplyAsync(() -> DonatorJoinPlus.i().getStorage().getUser(uuid));
    }
    
    private void executeEvent(final User user, final boolean join, final World world, final Player p) {
        final String[] groups = DonatorJoinPlus.i().getPermission().getPlayerGroups(p);
        DonatorJoinPlus.i().debug("List of groups for player " + p.getName() + ": " + Arrays.toString(groups));
        for (RankData data : DonatorJoinPlus.i().getRankData()) {
            final EventData.EventType type = join ? EventData.EventType.JOIN : EventData.EventType.QUIT;
            final EventData eventData = ((world != null) ? data.getWorldEvents() : data.getEvents()).getOrDefault(type, null);
            if (eventData == null) {
                continue;
            }
            if (DonatorJoinPlus.i().isUsePermissions()) {
                if (DonatorJoinPlus.i().getPermission().has(p, data.getPermission())) {
                    DonatorJoinPlus.i().debug("Player " + p.getName() + " has the permission " + data.getPermission() + ", executing event ...");
                    this.executeEventData(user, p, eventData, world, eventData.getDelay());
                    if (DonatorJoinPlus.i().getConfiguration().getBoolean("usepriorities")) {
                        break;
                    }
                    continue;
                }
                else {
                    DonatorJoinPlus.i().debug("Player " + p.getName() + " does not have the permission " + data.getPermission());
                }
            }
            else {
                if (!SpigotUtils.contains(groups, data.getName())) {
                    continue;
                }
                DonatorJoinPlus.i().debug("Player " + p.getName() + " is in the group " + data.getName() + ", executing event ...");
                this.executeEventData(user, p, eventData, world, eventData.getDelay());
                if (DonatorJoinPlus.i().getConfiguration().getBoolean("usepriorities")) {
                    break;
                }
                continue;
            }
        }
    }
    
    private void executeEventData(final User user, final Player p, final EventData eventData, final World world, final long delay) {
        if (delay > 0L) {
            Bukkit.getScheduler().runTaskLater((Plugin)DonatorJoinPlus.i(), () -> this.executeEventData(user, p, eventData, world), delay);
        }
        else {
            this.executeEventData(user, p, eventData, world);
        }
    }
    
    private void executeEventData(final User user, final Player p, final EventData eventData, final World world) {
        if (eventData instanceof WorldEventData && world != null && ((WorldEventData)eventData).ckeckWorld(world.getName())) {
            return;
        }
        if (eventData.isEnabled()) {
            final TextComponent textComponent = MessageBuilder.buildMessage(p, eventData.getMessage(), new Object[0]);
            if (textComponent != null) {
                if (world != null) {
                    for (final Player player : world.getPlayers()) {
                        player.spigot().sendMessage((BaseComponent)textComponent);
                    }
                    Bukkit.getConsoleSender().spigot().sendMessage((BaseComponent)textComponent);
                }
                else {
                    this.broadcast(textComponent);
                }
            }
            if (eventData.isFirework() && !user.isFireworkToggled()) {
                SpigotUtils.spawnFirework(p.getLocation());
            }
            if (eventData.isSoundEnabled() && (user == null || !user.isSoundToggled())) {
                final String soundName = (user == null) ? null : ((eventData.getType() == EventData.EventType.JOIN) ? user.getJoinSound() : user.getLeaveSound());
                final Optional<XSound> optionalXSound = XSound.matchXSound(soundName);
                if (soundName != null && optionalXSound.isPresent()) {
                    final XSound sound = optionalXSound.get();
                    sound.play(p.getLocation(), 20.0f, -20.0f);
                }
                else if (eventData.getSound() != null) {
                    final XSound sound = XSound.matchXSound(eventData.getSound());
                    sound.play(p.getLocation(), 20.0f, -20.0f);
                }
            }
            if (eventData.isCommandsEnabled() && eventData.getCommands() != null && !eventData.getCommands().isEmpty()) {
                for (String command : eventData.getCommands()) {
                    command = SpigotUtils.formatString(p, command);
                    DonatorJoinPlus.i().debug("Executing command " + command + " for player " + p.getName());
                    if (command.startsWith("player:")) {
                        p.performCommand(command.replaceFirst("player:", ""));
                    }
                    else {
                        Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command);
                    }
                }
            }
        }
    }
    
    private void broadcast(final TextComponent component) {
        for (final Player player : Bukkit.getOnlinePlayers()) {
            final User user = (User)SpigotUtils.getMetaData(player, "DJP_USER", null);
            if (user == null || !user.isMessagesMuted()) {
                player.spigot().sendMessage((BaseComponent)component);
            }
        }
    }
}
