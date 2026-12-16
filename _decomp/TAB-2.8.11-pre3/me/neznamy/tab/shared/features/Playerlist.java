// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features;

import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.Property;
import me.neznamy.tab.shared.packets.IChatBaseComponent;
import me.neznamy.tab.shared.cpu.UsageType;
import me.neznamy.tab.shared.ProtocolVersion;
import me.neznamy.tab.shared.packets.UniversalPacketPlayOut;
import me.neznamy.tab.shared.packets.PacketPlayOutPlayerInfo;
import java.util.ArrayList;
import java.util.Iterator;
import me.neznamy.tab.api.TabPlayer;
import java.util.Arrays;
import java.util.List;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.interfaces.Refreshable;
import me.neznamy.tab.shared.features.interfaces.PlayerInfoPacketListener;
import me.neznamy.tab.shared.features.interfaces.WorldChangeListener;
import me.neznamy.tab.shared.features.interfaces.Loadable;
import me.neznamy.tab.shared.features.interfaces.JoinEventListener;

public class Playerlist implements JoinEventListener, Loadable, WorldChangeListener, PlayerInfoPacketListener, Refreshable
{
    private TAB tab;
    private List<String> usedPlaceholders;
    public List<String> disabledWorlds;
    
    public Playerlist(final TAB tab) {
        this.tab = tab;
        this.disabledWorlds = tab.getConfiguration().config.getStringList("disable-features-in-" + tab.getPlatform().getSeparatorType() + "s.tablist-names", Arrays.asList("disabled" + tab.getPlatform().getSeparatorType()));
        this.refreshUsedPlaceholders();
    }
    
    @Override
    public void load() {
        for (final TabPlayer all : this.tab.getPlayers()) {
            this.refresh(all, true);
        }
    }
    
    @Override
    public void unload() {
        final List<PacketPlayOutPlayerInfo.PlayerInfoData> updatedPlayers = new ArrayList<PacketPlayOutPlayerInfo.PlayerInfoData>();
        for (final TabPlayer p : this.tab.getPlayers()) {
            if (!this.isDisabledWorld(this.disabledWorlds, p.getWorldName())) {
                updatedPlayers.add(new PacketPlayOutPlayerInfo.PlayerInfoData(p.getUniqueId()));
            }
        }
        for (final TabPlayer all : this.tab.getPlayers()) {
            if (all.getVersion().getMinorVersion() >= 8) {
                all.sendCustomPacket(new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.UPDATE_DISPLAY_NAME, updatedPlayers), this.getFeatureType());
            }
        }
    }
    
    @Override
    public void onWorldChange(final TabPlayer p, final String from, final String to) {
        this.refresh(p, true);
    }
    
    @Override
    public void onPacketSend(final TabPlayer receiver, final PacketPlayOutPlayerInfo info) {
        final boolean UPDATE_NAME = info.action == PacketPlayOutPlayerInfo.EnumPlayerInfoAction.UPDATE_DISPLAY_NAME;
        final boolean ADD = info.action == PacketPlayOutPlayerInfo.EnumPlayerInfoAction.ADD_PLAYER;
        if (!UPDATE_NAME && !ADD) {
            return;
        }
        final List<PacketPlayOutPlayerInfo.PlayerInfoData> v180PrefixBugFixList = new ArrayList<PacketPlayOutPlayerInfo.PlayerInfoData>();
        for (final PacketPlayOutPlayerInfo.PlayerInfoData playerInfoData : info.entries) {
            final TabPlayer packetPlayer = this.tab.getPlayerByTablistUUID(playerInfoData.uniqueId);
            if (packetPlayer != null && !this.isDisabledWorld(this.disabledWorlds, packetPlayer.getWorldName())) {
                playerInfoData.displayName = this.getTabFormat(packetPlayer, receiver);
                if (ADD && this.tab.getFeatureManager().getNameTagFeature() != null && !playerInfoData.name.equals(packetPlayer.getName())) {
                    this.tab.debug("Blocking name change of player " + packetPlayer.getName() + " to " + playerInfoData.name + " for " + receiver.getName());
                    playerInfoData.name = packetPlayer.getName();
                }
            }
            if (ADD && packetPlayer != null && receiver.getVersion() == ProtocolVersion.v1_8) {
                v180PrefixBugFixList.add(playerInfoData.clone());
            }
        }
        if (ADD && receiver.getVersion() == ProtocolVersion.v1_8 && !v180PrefixBugFixList.isEmpty()) {
            this.tab.getCPUManager().runTaskLater(50, "sending PacketPlayOutPlayerInfo", this.getFeatureType(), UsageType.v1_8_0_BUG_COMPENSATION, () -> receiver.sendCustomPacket(new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.UPDATE_DISPLAY_NAME, v180PrefixBugFixList), this.getFeatureType()));
        }
    }
    
    public IChatBaseComponent getTabFormat(final TabPlayer p, final TabPlayer viewer) {
        final Property prefix = p.getProperty("tabprefix");
        final Property name = p.getProperty("customtabname");
        final Property suffix = p.getProperty("tabsuffix");
        if (prefix == null || name == null || suffix == null) {
            return null;
        }
        final AlignedSuffix alignedSuffix = (AlignedSuffix)this.tab.getFeatureManager().getFeature("alignedsuffix");
        String format;
        if (alignedSuffix != null) {
            format = alignedSuffix.fixTextWidth(p, prefix.getFormat(viewer) + name.getFormat(viewer), suffix.getFormat(viewer));
        }
        else {
            format = prefix.getFormat(viewer) + name.getFormat(viewer) + suffix.getFormat(viewer);
        }
        if (viewer.getVersion().getMinorVersion() >= 9) {
            return IChatBaseComponent.optimizedComponent(format);
        }
        return new IChatBaseComponent(IChatBaseComponent.fromColoredText(format).toLegacyText());
    }
    
    @Override
    public void refresh(final TabPlayer refreshed, final boolean force) {
        boolean refresh;
        if (force) {
            this.updateProperties(refreshed);
            refresh = true;
        }
        else {
            final boolean prefix = refreshed.getProperty("tabprefix").update();
            final boolean name = refreshed.getProperty("customtabname").update();
            final boolean suffix = refreshed.getProperty("tabsuffix").update();
            refresh = (prefix || name || suffix);
        }
        if (refresh) {
            for (final TabPlayer all : this.tab.getPlayers()) {
                if (all.getVersion().getMinorVersion() >= 8) {
                    all.sendCustomPacket(new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.UPDATE_DISPLAY_NAME, new PacketPlayOutPlayerInfo.PlayerInfoData[] { new PacketPlayOutPlayerInfo.PlayerInfoData(refreshed.getTablistUUID()) }), this.getFeatureType());
                }
            }
        }
    }
    
    private void updateProperties(final TabPlayer p) {
        p.loadPropertyFromConfig("tabprefix");
        p.loadPropertyFromConfig("customtabname", p.getName());
        p.loadPropertyFromConfig("tabsuffix");
    }
    
    @Override
    public List<String> getUsedPlaceholders() {
        return this.usedPlaceholders;
    }
    
    @Override
    public void onJoin(final TabPlayer connectedPlayer) {
        this.refresh(connectedPlayer, true);
        if (connectedPlayer.getVersion().getMinorVersion() < 8) {
            return;
        }
        final List<PacketPlayOutPlayerInfo.PlayerInfoData> list = new ArrayList<PacketPlayOutPlayerInfo.PlayerInfoData>();
        for (final TabPlayer all : this.tab.getPlayers()) {
            list.add(new PacketPlayOutPlayerInfo.PlayerInfoData(all.getTablistUUID()));
        }
        connectedPlayer.sendCustomPacket(new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.UPDATE_DISPLAY_NAME, list), this.getFeatureType());
    }
    
    @Override
    public void refreshUsedPlaceholders() {
        this.usedPlaceholders = this.tab.getConfiguration().config.getUsedPlaceholderIdentifiersRecursive("tabprefix", "customtabname", "tabsuffix");
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.TABLIST_NAMES;
    }
}
