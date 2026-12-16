// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features;

import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardDisplayObjective;
import me.neznamy.tab.shared.cpu.TabFeature;
import java.util.Iterator;
import me.neznamy.tab.shared.packets.UniversalPacketPlayOut;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardScore;
import me.neznamy.tab.shared.PacketAPI;
import me.neznamy.tab.api.TabPlayer;
import java.util.Arrays;
import java.util.List;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardObjective;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.interfaces.DisplayObjectivePacketListener;
import me.neznamy.tab.shared.features.interfaces.LoginPacketListener;
import me.neznamy.tab.shared.features.interfaces.Refreshable;
import me.neznamy.tab.shared.features.interfaces.WorldChangeListener;
import me.neznamy.tab.shared.features.interfaces.JoinEventListener;
import me.neznamy.tab.shared.features.interfaces.Loadable;

public class TabObjective implements Loadable, JoinEventListener, WorldChangeListener, Refreshable, LoginPacketListener, DisplayObjectivePacketListener
{
    public static final String ObjectiveName = "TAB-YellowNumber";
    public static final int DisplaySlot = 0;
    private final String propertyName = "tablist-objective";
    private final String title = "ms";
    private TAB tab;
    private String rawValue;
    private PacketPlayOutScoreboardObjective.EnumScoreboardHealthDisplay displayType;
    private List<String> usedPlaceholders;
    private List<String> disabledWorlds;
    
    public TabObjective(final TAB tab) {
        this.tab = tab;
        this.rawValue = tab.getConfiguration().config.getString("yellow-number-in-tablist", "%ping%");
        this.disabledWorlds = tab.getConfiguration().config.getStringList("disable-features-in-" + tab.getPlatform().getSeparatorType() + "s.yellow-number", Arrays.asList("disabled" + tab.getPlatform().getSeparatorType()));
        this.refreshUsedPlaceholders();
        if (this.rawValue.equals("%health%") || this.rawValue.equals("%player_health%") || this.rawValue.equals("%player_health_rounded%")) {
            this.displayType = PacketPlayOutScoreboardObjective.EnumScoreboardHealthDisplay.HEARTS;
        }
        else {
            this.displayType = PacketPlayOutScoreboardObjective.EnumScoreboardHealthDisplay.INTEGER;
        }
    }
    
    @Override
    public void load() {
        for (final TabPlayer loaded : this.tab.getPlayers()) {
            loaded.setProperty("tablist-objective", this.rawValue);
            if (this.isDisabledWorld(this.disabledWorlds, loaded.getWorldName())) {
                continue;
            }
            PacketAPI.registerScoreboardObjective(loaded, "TAB-YellowNumber", "ms", 0, this.displayType, this.getFeatureType());
        }
        for (final TabPlayer viewer : this.tab.getPlayers()) {
            for (final TabPlayer target : this.tab.getPlayers()) {
                viewer.sendCustomPacket(new PacketPlayOutScoreboardScore(PacketPlayOutScoreboardScore.Action.CHANGE, "TAB-YellowNumber", target.getName(), this.getValue(target)), this.getFeatureType());
            }
        }
    }
    
    @Override
    public void unload() {
        for (final TabPlayer p : this.tab.getPlayers()) {
            if (this.isDisabledWorld(this.disabledWorlds, p.getWorldName())) {
                continue;
            }
            p.sendCustomPacket(new PacketPlayOutScoreboardObjective("TAB-YellowNumber"), this.getFeatureType());
        }
    }
    
    @Override
    public void onJoin(final TabPlayer connectedPlayer) {
        connectedPlayer.setProperty("tablist-objective", this.rawValue);
        if (this.isDisabledWorld(this.disabledWorlds, connectedPlayer.getWorldName())) {
            return;
        }
        PacketAPI.registerScoreboardObjective(connectedPlayer, "TAB-YellowNumber", "ms", 0, this.displayType, this.getFeatureType());
        final int value = this.getValue(connectedPlayer);
        for (final TabPlayer all : this.tab.getPlayers()) {
            all.sendCustomPacket(new PacketPlayOutScoreboardScore(PacketPlayOutScoreboardScore.Action.CHANGE, "TAB-YellowNumber", connectedPlayer.getName(), value), this.getFeatureType());
            if (all.isLoaded()) {
                connectedPlayer.sendCustomPacket(new PacketPlayOutScoreboardScore(PacketPlayOutScoreboardScore.Action.CHANGE, "TAB-YellowNumber", all.getName(), this.getValue(all)), this.getFeatureType());
            }
        }
    }
    
    @Override
    public void onWorldChange(final TabPlayer p, final String from, final String to) {
        if (this.isDisabledWorld(this.disabledWorlds, p.getWorldName()) && !this.isDisabledWorld(this.disabledWorlds, from)) {
            p.sendCustomPacket(new PacketPlayOutScoreboardObjective("TAB-YellowNumber"), this.getFeatureType());
            return;
        }
        if (!this.isDisabledWorld(this.disabledWorlds, p.getWorldName()) && this.isDisabledWorld(this.disabledWorlds, from)) {
            this.onJoin(p);
        }
    }
    
    private int getValue(final TabPlayer p) {
        return this.tab.getErrorManager().parseInteger(p.getProperty("tablist-objective").updateAndGet(), 0, "yellow number");
    }
    
    @Override
    public void refresh(final TabPlayer refreshed, final boolean force) {
        if (this.isDisabledWorld(this.disabledWorlds, refreshed.getWorldName())) {
            return;
        }
        final int value = this.getValue(refreshed);
        for (final TabPlayer all : this.tab.getPlayers()) {
            all.sendCustomPacket(new PacketPlayOutScoreboardScore(PacketPlayOutScoreboardScore.Action.CHANGE, "TAB-YellowNumber", refreshed.getName(), value), this.getFeatureType());
        }
    }
    
    @Override
    public List<String> getUsedPlaceholders() {
        return this.usedPlaceholders;
    }
    
    @Override
    public void refreshUsedPlaceholders() {
        this.usedPlaceholders = this.tab.getPlaceholderManager().getUsedPlaceholderIdentifiersRecursive(this.rawValue);
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.BOSSBAR;
    }
    
    @Override
    public void onLoginPacket(final TabPlayer packetReceiver) {
        if (this.isDisabledWorld(this.disabledWorlds, packetReceiver.getWorldName())) {
            return;
        }
        PacketAPI.registerScoreboardObjective(packetReceiver, "TAB-YellowNumber", "ms", 0, this.displayType, this.getFeatureType());
        for (final TabPlayer all : this.tab.getPlayers()) {
            if (all.isLoaded()) {
                packetReceiver.sendCustomPacket(new PacketPlayOutScoreboardScore(PacketPlayOutScoreboardScore.Action.CHANGE, "TAB-YellowNumber", all.getName(), this.getValue(all)), this.getFeatureType());
            }
        }
    }
    
    @Override
    public boolean onPacketSend(final TabPlayer receiver, final PacketPlayOutScoreboardDisplayObjective packet) {
        if (this.isDisabledWorld(this.disabledWorlds, receiver.getWorldName())) {
            return false;
        }
        if (packet.slot == 0 && !packet.objectiveName.equals("TAB-YellowNumber")) {
            this.tab.getErrorManager().printError("Something just tried to register objective \"" + packet.objectiveName + "\" in position " + packet.slot + " (playerlist)", null, false, this.tab.getErrorManager().antiOverrideLog);
            return true;
        }
        return false;
    }
}
