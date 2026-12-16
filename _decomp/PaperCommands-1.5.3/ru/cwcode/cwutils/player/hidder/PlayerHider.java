// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.player.hidder;

import java.util.Iterator;
import java.util.HashSet;
import java.util.function.Predicate;
import java.util.Collection;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import java.util.HashMap;
import java.util.Set;
import java.util.UUID;
import java.util.Map;
import org.bukkit.plugin.java.JavaPlugin;

public class PlayerHider<Option extends HideOption>
{
    private final JavaPlugin plugin;
    private final HideOptions<Option> hiddenForAllPlayers;
    private final Map<UUID, HideOptions<Option>> options;
    private final Map<UUID, Set<UUID>> cache;
    
    public PlayerHider(final JavaPlugin plugin, final long period) {
        this.hiddenForAllPlayers = new HideOptions<Option>();
        this.options = new HashMap<UUID, HideOptions<Option>>();
        this.cache = new HashMap<UUID, Set<UUID>>();
        this.plugin = plugin;
        Bukkit.getPluginManager().registerEvents((Listener)new HiderListener(this), (Plugin)plugin);
        Bukkit.getScheduler().runTaskTimer((Plugin)plugin, this::scheduler, 0L, period);
    }
    
    public HideOptions<Option> getHiddenPlayers(final UUID player) {
        final HideOptions<Option> hideOptions = this.options.getOrDefault(player, new HideOptions<Option>());
        if (this.options.containsKey(player) && hideOptions.isEmpty()) {
            this.options.remove(player);
        }
        return hideOptions;
    }
    
    public HideOptions<Option> getHiddenPlayers(final Player onlinePlayer) {
        return this.getHiddenPlayers(onlinePlayer.getUniqueId());
    }
    
    public boolean isHiddenFor(final UUID hidden, final UUID player) {
        if (hidden.equals(player)) {
            return false;
        }
        final boolean isHiddenForAll = this.isHiddenForAll(hidden);
        final HideOptions<Option> hideOptions = this.getHiddenPlayers(player);
        final List<Option> options = hideOptions.getHideOptions(hidden);
        if (options.isEmpty()) {
            return isHiddenForAll;
        }
        final Option hideOption = options.get(options.size() - 1);
        return hideOption.getType() == HideType.HIDE_ONLY_FOR || (hideOption.getType() != HideType.VIEW_ONLY_FOR && isHiddenForAll);
    }
    
    public boolean isHiddenFor(final Player hiddenPlayer, final Player onlinePlayer) {
        return this.isHiddenFor(hiddenPlayer.getUniqueId(), onlinePlayer.getUniqueId());
    }
    
    public boolean isHiddenForAll(final UUID hidden) {
        return !this.hiddenForAllPlayers.isEmpty(hidden);
    }
    
    public boolean isHiddenForAll(final Player hiddenPlayer) {
        return this.isHiddenForAll(hiddenPlayer.getUniqueId());
    }
    
    public void hide(final Player hiddenPlayer, final Option hideOption, final Player... players) {
        final UUID hidden = hiddenPlayer.getUniqueId();
        final HideType type = hideOption.getType();
        if (type == HideType.VIEW_ONLY_FOR) {
            this.hiddenForAllPlayers.hide(hidden, hideOption);
        }
        for (final Player onlinePlayer : players) {
            final UUID player = onlinePlayer.getUniqueId();
            if (!hidden.equals(player)) {
                final HideOptions<Option> hideOptions = this.gerOrCreateHiddenPlayers(player);
                hideOptions.hide(hidden, hideOption);
                final Set<UUID> cash = this.getOrCreateCache(hidden);
                cash.add(hidden);
                this.updateHidden(hiddenPlayer);
            }
        }
    }
    
    public void hide(final Player hiddenPlayer, final Option hideOption, final Collection<Player> players) {
        this.hide(hiddenPlayer, hideOption, (Player[])players.toArray(new Player[0]));
    }
    
    public void hideGroup(final Option hideOption, final Player... players) {
        for (final Player onlinePlayer : players) {
            this.hide(onlinePlayer, hideOption, players);
        }
    }
    
    public void hideGroup(final Option hideOption, final Collection<Player> players) {
        this.hideGroup(hideOption, (Player[])players.toArray(new Player[0]));
    }
    
    public void showFor(final Player hiddenPlayer, final Player onlinePlayer) {
        final UUID hidden = hiddenPlayer.getUniqueId();
        final UUID player = onlinePlayer.getUniqueId();
        onlinePlayer.showPlayer((Plugin)this.plugin, hiddenPlayer);
        this.getHiddenPlayers(player).show(hidden);
        this.getCache(hidden).remove(player);
    }
    
    public void show(final Player hiddenPlayer, final Predicate<Option> showIf) {
        final UUID hidden = hiddenPlayer.getUniqueId();
        boolean changed = false;
        if (this.hiddenForAllPlayers.hasOptions(hidden)) {
            this.hiddenForAllPlayers.show(hidden, showIf);
            changed = true;
        }
        final Set<UUID> cache = this.getCache(hidden);
        if (!cache.isEmpty()) {
            for (final UUID player : new HashSet(cache)) {
                final HideOptions<Option> hideOptions = this.getHiddenPlayers(player);
                hideOptions.show(hidden, showIf);
                if (hideOptions.isEmpty(hidden)) {
                    cache.remove(player);
                    changed = true;
                }
            }
        }
        if (changed) {
            this.updateHidden(hiddenPlayer);
        }
    }
    
    public void show(final Player hiddenPlayer) {
        this.show(hiddenPlayer, option -> true);
    }
    
    public void updateHidden(final Player hiddenPlayer) {
        for (final Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            final boolean isHidden = this.isHiddenFor(hiddenPlayer, onlinePlayer);
            if (isHidden) {
                onlinePlayer.hidePlayer((Plugin)this.plugin, hiddenPlayer);
            }
            else {
                onlinePlayer.showPlayer((Plugin)this.plugin, hiddenPlayer);
            }
        }
    }
    
    public void updateViewer(final Player onlinePlayer) {
        for (final Player hiddenPlayer : Bukkit.getOnlinePlayers()) {
            final boolean isHidden = this.isHiddenFor(hiddenPlayer, onlinePlayer);
            if (isHidden) {
                onlinePlayer.hidePlayer((Plugin)this.plugin, hiddenPlayer);
            }
            else {
                onlinePlayer.showPlayer((Plugin)this.plugin, hiddenPlayer);
            }
        }
    }
    
    private void scheduler() {
        for (final Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            this.updateHidden(onlinePlayer);
        }
    }
    
    private HideOptions<Option> gerOrCreateHiddenPlayers(final UUID player) {
        return this.options.computeIfAbsent(player, k -> new HideOptions());
    }
    
    private Set<UUID> getCache(final UUID hidden) {
        final Set<UUID> cache = this.cache.getOrDefault(hidden, new HashSet<UUID>());
        if (this.cache.containsKey(hidden) && cache.isEmpty()) {
            this.cache.remove(hidden);
        }
        return cache;
    }
    
    private Set<UUID> getOrCreateCache(final UUID hidden) {
        return this.cache.computeIfAbsent(hidden, k -> new HashSet());
    }
}
