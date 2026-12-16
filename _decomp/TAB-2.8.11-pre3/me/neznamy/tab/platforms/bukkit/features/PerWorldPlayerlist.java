// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.features;

import me.neznamy.tab.shared.cpu.TabFeature;
import java.util.Collection;
import java.util.ArrayList;
import me.neznamy.tab.shared.packets.PacketPlayOutPlayerInfo;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import java.util.Iterator;
import me.neznamy.tab.api.TabPlayer;
import java.util.Arrays;
import java.util.Map;
import java.util.List;
import org.bukkit.plugin.java.JavaPlugin;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.interfaces.PlayerInfoPacketListener;
import me.neznamy.tab.shared.features.interfaces.WorldChangeListener;
import me.neznamy.tab.shared.features.interfaces.JoinEventListener;
import me.neznamy.tab.shared.features.interfaces.Loadable;

public class PerWorldPlayerlist implements Loadable, JoinEventListener, WorldChangeListener, PlayerInfoPacketListener
{
    private TAB tab;
    private JavaPlugin plugin;
    private boolean allowBypass;
    private List<String> ignoredWorlds;
    private Map<String, List<String>> sharedWorlds;
    
    public PerWorldPlayerlist(final JavaPlugin plugin, final TAB tab) {
        this.plugin = plugin;
        this.tab = tab;
    }
    
    @Override
    public void load() {
        this.allowBypass = this.tab.getConfiguration().config.getBoolean("per-world-playerlist.allow-bypass-permission", false);
        this.ignoredWorlds = this.tab.getConfiguration().config.getStringList("per-world-playerlist.ignore-effect-in-worlds", Arrays.asList("ignoredworld", "build"));
        this.sharedWorlds = this.tab.getConfiguration().config.getConfigurationSection("per-world-playerlist.shared-playerlist-world-groups");
        for (final TabPlayer p : this.tab.getPlayers()) {
            this.hidePlayer(p);
            this.showInSameWorldGroup(p);
        }
    }
    
    @Override
    public void unload() {
        for (final TabPlayer p : this.tab.getPlayers()) {
            for (final TabPlayer pl : this.tab.getPlayers()) {
                ((Player)p.getPlayer()).showPlayer((Player)pl.getPlayer());
            }
        }
    }
    
    @Override
    public void onJoin(final TabPlayer connectedPlayer) {
        this.hidePlayer(connectedPlayer);
        this.showInSameWorldGroup(connectedPlayer);
    }
    
    @Override
    public void onWorldChange(final TabPlayer p, final String from, final String to) {
        this.hidePlayer(p);
        this.showInSameWorldGroup(p);
    }
    
    private void showInSameWorldGroup(final TabPlayer shown) {
        Bukkit.getScheduler().runTask((Plugin)this.plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    for (final TabPlayer everyone : PerWorldPlayerlist.this.tab.getPlayers()) {
                        if (everyone == shown) {
                            continue;
                        }
                        if (PerWorldPlayerlist.this.shouldSee(shown, everyone)) {
                            ((Player)shown.getPlayer()).showPlayer((Player)everyone.getPlayer());
                        }
                        if (!PerWorldPlayerlist.this.shouldSee(everyone, shown)) {
                            continue;
                        }
                        ((Player)everyone.getPlayer()).showPlayer((Player)shown.getPlayer());
                    }
                }
                catch (final Throwable t) {
                    PerWorldPlayerlist.this.tab.getErrorManager().printError("Failed to show players", t);
                }
            }
        });
    }
    
    private boolean shouldSee(final TabPlayer viewer, final TabPlayer displayed) {
        if (displayed == viewer) {
            return true;
        }
        if ((this.allowBypass && viewer.hasPermission("tab.bypass")) || this.ignoredWorlds.contains(viewer.getWorldName())) {
            return true;
        }
        String viewerWorldGroup = viewer.getWorldName() + "-default";
        String targetWorldGroup = displayed.getWorldName() + "-default";
        for (final String group : this.sharedWorlds.keySet()) {
            if (this.sharedWorlds.get(group) != null) {
                if (this.sharedWorlds.get(group).contains(viewer.getWorldName())) {
                    viewerWorldGroup = group;
                }
                if (!this.sharedWorlds.get(group).contains(displayed.getWorldName())) {
                    continue;
                }
                targetWorldGroup = group;
            }
        }
        return viewerWorldGroup.equals(targetWorldGroup);
    }
    
    private void hidePlayer(final TabPlayer hidden) {
        Bukkit.getScheduler().runTask((Plugin)this.plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    for (final TabPlayer everyone : PerWorldPlayerlist.this.tab.getPlayers()) {
                        if (everyone == hidden) {
                            continue;
                        }
                        ((Player)hidden.getPlayer()).hidePlayer((Player)everyone.getPlayer());
                        ((Player)everyone.getPlayer()).hidePlayer((Player)hidden.getPlayer());
                    }
                }
                catch (final Throwable t) {
                    PerWorldPlayerlist.this.tab.getErrorManager().printError("Failed to hide players", t);
                }
            }
        });
    }
    
    @Override
    public void onPacketSend(final TabPlayer receiver, final PacketPlayOutPlayerInfo info) {
        if (info.action != PacketPlayOutPlayerInfo.EnumPlayerInfoAction.ADD_PLAYER) {
            return;
        }
        final List<PacketPlayOutPlayerInfo.PlayerInfoData> toRemove = new ArrayList<PacketPlayOutPlayerInfo.PlayerInfoData>();
        for (final PacketPlayOutPlayerInfo.PlayerInfoData data : info.entries) {
            final TabPlayer added = this.tab.getPlayerByTablistUUID(data.uniqueId);
            if (added != null && !this.shouldSee(receiver, added)) {
                toRemove.add(data);
            }
        }
        final List<PacketPlayOutPlayerInfo.PlayerInfoData> newList = new ArrayList<PacketPlayOutPlayerInfo.PlayerInfoData>();
        info.entries.forEach(d -> newList.add(d));
        newList.removeAll(toRemove);
        info.entries = newList;
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.PER_WORLD_PLAYERLIST;
    }
}
