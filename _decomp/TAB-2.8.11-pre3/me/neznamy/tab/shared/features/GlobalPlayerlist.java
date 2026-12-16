// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features;

import me.neznamy.tab.shared.cpu.TabFeature;
import java.util.UUID;
import me.neznamy.tab.shared.packets.IChatBaseComponent;
import me.neznamy.tab.shared.cpu.UsageType;
import me.neznamy.tab.shared.packets.PacketPlayOutPlayerInfo;
import java.util.Iterator;
import me.neznamy.tab.shared.packets.UniversalPacketPlayOut;
import me.neznamy.tab.api.TabPlayer;
import java.util.Arrays;
import java.util.Map;
import java.util.List;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.interfaces.PlayerInfoPacketListener;
import me.neznamy.tab.shared.features.interfaces.WorldChangeListener;
import me.neznamy.tab.shared.features.interfaces.QuitEventListener;
import me.neznamy.tab.shared.features.interfaces.JoinEventListener;
import me.neznamy.tab.shared.features.interfaces.Loadable;

public class GlobalPlayerlist implements Loadable, JoinEventListener, QuitEventListener, WorldChangeListener, PlayerInfoPacketListener
{
    private TAB tab;
    public final String PREMIUMVANISH_SEE_VANISHED_PERMISSION = "pv.see";
    private List<String> spyServers;
    private Map<String, List<String>> sharedServers;
    private boolean displayAsSpectators;
    public boolean vanishedAsSpectators;
    
    public GlobalPlayerlist(final TAB tab) {
        this.tab = tab;
    }
    
    @Override
    public void load() {
        this.spyServers = this.tab.getConfiguration().config.getStringList("global-playerlist.spy-servers", Arrays.asList("spaserver1"));
        this.sharedServers = this.tab.getConfiguration().config.getConfigurationSection("global-playerlist.server-groups");
        this.displayAsSpectators = this.tab.getConfiguration().config.getBoolean("global-playerlist.display-others-as-spectators", false);
        this.vanishedAsSpectators = this.tab.getConfiguration().config.getBoolean("global-playerlist.display-vanished-players-as-spectators", true);
        for (final TabPlayer displayed : this.tab.getPlayers()) {
            final PacketPlayOutPlayerInfo displayedAddPacket = this.getAddPacket(displayed);
            for (final TabPlayer viewer : this.tab.getPlayers()) {
                if (viewer.getWorldName().equals(displayed.getWorldName())) {
                    continue;
                }
                if (!this.shouldSee(viewer, displayed)) {
                    continue;
                }
                viewer.sendCustomPacket(displayedAddPacket, this.getFeatureType());
            }
        }
    }
    
    public boolean shouldSee(final TabPlayer viewer, final TabPlayer displayed) {
        return displayed == viewer || this.spyServers.contains(viewer.getWorldName()) || ((!displayed.isVanished() || viewer.hasPermission("pv.see")) && this.getServerGroup(viewer.getWorldName()).equals(this.getServerGroup(displayed.getWorldName())));
    }
    
    private String getServerGroup(final String serverName) {
        for (final String group : this.sharedServers.keySet()) {
            if (this.sharedServers.get(group).contains(serverName)) {
                return group;
            }
        }
        return "null";
    }
    
    @Override
    public void unload() {
        for (final TabPlayer displayed : this.tab.getPlayers()) {
            final PacketPlayOutPlayerInfo displayedRemovePacket = this.getRemovePacket(displayed);
            for (final TabPlayer viewer : this.tab.getPlayers()) {
                if (!displayed.getWorldName().equals(viewer.getWorldName())) {
                    viewer.sendCustomPacket(displayedRemovePacket, this.getFeatureType());
                }
            }
        }
    }
    
    @Override
    public void onJoin(final TabPlayer connectedPlayer) {
        final PacketPlayOutPlayerInfo addConnected = this.getAddPacket(connectedPlayer);
        for (final TabPlayer all : this.tab.getPlayers()) {
            if (all == connectedPlayer) {
                continue;
            }
            if (this.shouldSee(all, connectedPlayer)) {
                all.sendCustomPacket(addConnected, this.getFeatureType());
            }
            if (!this.shouldSee(connectedPlayer, all)) {
                continue;
            }
            connectedPlayer.sendCustomPacket(this.getAddPacket(all), this.getFeatureType());
        }
    }
    
    @Override
    public void onQuit(final TabPlayer disconnectedPlayer) {
        this.tab.getCPUManager().runTaskLater(50, "removing players", this.getFeatureType(), UsageType.PLAYER_QUIT_EVENT, () -> {
            final PacketPlayOutPlayerInfo remove = this.getRemovePacket(disconnectedPlayer);
            this.tab.getPlayers().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final TabPlayer all = iterator.next();
                if (all == disconnectedPlayer) {
                    continue;
                }
                else {
                    all.sendCustomPacket(remove, this.getFeatureType());
                }
            }
        });
    }
    
    @Override
    public void onWorldChange(final TabPlayer p, final String from, final String to) {
        final PacketPlayOutPlayerInfo addChanged = this.getAddPacket(p);
        final PacketPlayOutPlayerInfo removeChanged = this.getRemovePacket(p);
        for (final TabPlayer all : this.tab.getPlayers()) {
            if (all == p) {
                continue;
            }
            if (this.shouldSee(all, p)) {
                all.sendCustomPacket(addChanged, this.getFeatureType());
            }
            else {
                all.sendCustomPacket(removeChanged, this.getFeatureType());
            }
            if (this.shouldSee(p, all)) {
                p.sendCustomPacket(this.getAddPacket(all), this.getFeatureType());
            }
            else {
                p.sendCustomPacket(this.getRemovePacket(all), this.getFeatureType());
            }
        }
    }
    
    public PacketPlayOutPlayerInfo getRemovePacket(final TabPlayer p) {
        final PacketPlayOutPlayerInfo.PlayerInfoData data = new PacketPlayOutPlayerInfo.PlayerInfoData(p.getTablistUUID());
        data.name = p.getName();
        return new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.REMOVE_PLAYER, new PacketPlayOutPlayerInfo.PlayerInfoData[] { data });
    }
    
    public PacketPlayOutPlayerInfo getAddPacket(final TabPlayer p) {
        return new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.ADD_PLAYER, new PacketPlayOutPlayerInfo.PlayerInfoData[] { new PacketPlayOutPlayerInfo.PlayerInfoData(p.getName(), p.getTablistUUID(), p.getSkin(), (int)p.getPing(), (this.vanishedAsSpectators && p.isVanished()) ? PacketPlayOutPlayerInfo.EnumGamemode.SPECTATOR : PacketPlayOutPlayerInfo.EnumGamemode.CREATIVE, null) });
    }
    
    @Override
    public void onPacketSend(final TabPlayer receiver, final PacketPlayOutPlayerInfo info) {
        if (info.action == PacketPlayOutPlayerInfo.EnumPlayerInfoAction.REMOVE_PLAYER) {
            for (final PacketPlayOutPlayerInfo.PlayerInfoData playerInfoData : info.entries) {
                if (this.tab.getPlayerByTablistUUID(playerInfoData.uniqueId) != null && (playerInfoData.name == null || playerInfoData.name.length() == 0)) {
                    playerInfoData.uniqueId = UUID.randomUUID();
                }
            }
        }
        if (!this.displayAsSpectators) {
            return;
        }
        if (info.action == PacketPlayOutPlayerInfo.EnumPlayerInfoAction.ADD_PLAYER || info.action == PacketPlayOutPlayerInfo.EnumPlayerInfoAction.UPDATE_GAME_MODE) {
            for (final PacketPlayOutPlayerInfo.PlayerInfoData playerInfoData : info.entries) {
                final TabPlayer packetPlayer = this.tab.getPlayerByTablistUUID(playerInfoData.uniqueId);
                if (packetPlayer != null && !receiver.getWorldName().equals(packetPlayer.getWorldName())) {
                    playerInfoData.gameMode = PacketPlayOutPlayerInfo.EnumGamemode.SPECTATOR;
                }
            }
        }
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.GLOBAL_PLAYERLIST;
    }
}
