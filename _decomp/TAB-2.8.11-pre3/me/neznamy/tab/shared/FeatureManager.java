// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared;

import me.neznamy.tab.shared.features.NameTag;
import me.neznamy.tab.shared.packets.PacketPlayOutPlayerListHeaderFooter;
import me.neznamy.tab.shared.features.interfaces.HeaderFooterPacketListener;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardObjective;
import me.neznamy.tab.shared.features.interfaces.ObjectivePacketListener;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardDisplayObjective;
import me.neznamy.tab.shared.features.interfaces.DisplayObjectivePacketListener;
import me.neznamy.tab.shared.features.interfaces.LoginPacketListener;
import me.neznamy.tab.shared.features.interfaces.RespawnEventListener;
import me.neznamy.tab.shared.features.interfaces.RawPacketFeature;
import me.neznamy.tab.shared.features.interfaces.CommandListener;
import me.neznamy.tab.shared.features.interfaces.WorldChangeListener;
import me.neznamy.tab.shared.features.interfaces.JoinEventListener;
import me.neznamy.tab.shared.features.interfaces.QuitEventListener;
import me.neznamy.tab.shared.packets.PacketPlayOutPlayerInfo;
import java.util.List;
import me.neznamy.tab.shared.cpu.UsageType;
import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.features.interfaces.PlayerInfoPacketListener;
import java.util.ArrayList;
import me.neznamy.tab.shared.features.interfaces.Refreshable;
import me.neznamy.tab.api.TabPlayer;
import java.util.Iterator;
import me.neznamy.tab.shared.features.interfaces.Loadable;
import java.util.Collection;
import java.util.LinkedHashMap;
import me.neznamy.tab.shared.features.interfaces.Feature;
import java.util.Map;

public class FeatureManager
{
    private Map<String, Feature> features;
    private TAB tab;
    
    public FeatureManager(final TAB tab) {
        this.features = new LinkedHashMap<String, Feature>();
        this.tab = tab;
    }
    
    public void registerFeature(final String featureName, final Feature featureHandler) {
        this.features.put(featureName, featureHandler);
    }
    
    public boolean isFeatureEnabled(final String name) {
        return this.features.containsKey(name);
    }
    
    public Feature getFeature(final String name) {
        return this.features.get(name);
    }
    
    public Collection<Feature> getAllFeatures() {
        return this.features.values();
    }
    
    public void load() {
        for (final Feature f : this.getAllFeatures()) {
            if (!(f instanceof Loadable)) {
                continue;
            }
            ((Loadable)f).load();
        }
    }
    
    public void unload() {
        for (final Feature f : this.getAllFeatures()) {
            if (!(f instanceof Loadable)) {
                continue;
            }
            ((Loadable)f).unload();
        }
    }
    
    public void refresh(final TabPlayer refreshed, final boolean force) {
        for (final Feature f : this.getAllFeatures()) {
            if (!(f instanceof Refreshable)) {
                continue;
            }
            ((Refreshable)f).refresh(refreshed, force);
        }
    }
    
    public void refreshUsedPlaceholders() {
        for (final Feature f : this.getAllFeatures()) {
            if (!(f instanceof Refreshable)) {
                continue;
            }
            ((Refreshable)f).refreshUsedPlaceholders();
        }
    }
    
    public Object onPacketPlayOutPlayerInfo(final TabPlayer receiver, final Object packet) throws Exception {
        final List<PlayerInfoPacketListener> listeners = new ArrayList<PlayerInfoPacketListener>();
        for (final Feature f : this.getAllFeatures()) {
            if (f instanceof PlayerInfoPacketListener) {
                listeners.add((PlayerInfoPacketListener)f);
            }
        }
        if (listeners.isEmpty()) {
            return packet;
        }
        long time = System.nanoTime();
        final PacketPlayOutPlayerInfo info = this.tab.getPacketBuilder().readPlayerInfo(packet, receiver.getVersion());
        this.tab.getCPUManager().addTime(TabFeature.PACKET_DESERIALIZING, UsageType.PACKET_PLAYER_INFO, System.nanoTime() - time);
        for (final PlayerInfoPacketListener f2 : listeners) {
            time = System.nanoTime();
            f2.onPacketSend(receiver, info);
            this.tab.getCPUManager().addTime(f2.getFeatureType(), UsageType.PACKET_READING, System.nanoTime() - time);
        }
        time = System.nanoTime();
        final Object pack = info.create(receiver.getVersion());
        this.tab.getCPUManager().addTime(TabFeature.PACKET_SERIALIZING, UsageType.PACKET_PLAYER_INFO, System.nanoTime() - time);
        return pack;
    }
    
    public void onQuit(final TabPlayer disconnectedPlayer) {
        if (disconnectedPlayer == null) {
            return;
        }
        for (final Feature f : this.getAllFeatures()) {
            if (!(f instanceof QuitEventListener)) {
                continue;
            }
            final long time = System.nanoTime();
            ((QuitEventListener)f).onQuit(disconnectedPlayer);
            this.tab.getCPUManager().addTime(f.getFeatureType(), UsageType.PLAYER_QUIT_EVENT, System.nanoTime() - time);
        }
        this.tab.removePlayer(disconnectedPlayer);
    }
    
    public void onJoin(final TabPlayer connectedPlayer) {
        this.tab.addPlayer(connectedPlayer);
        for (final Feature f : this.getAllFeatures()) {
            if (!(f instanceof JoinEventListener)) {
                continue;
            }
            final long time = System.nanoTime();
            ((JoinEventListener)f).onJoin(connectedPlayer);
            this.tab.getCPUManager().addTime(f.getFeatureType(), UsageType.PLAYER_JOIN_EVENT, System.nanoTime() - time);
        }
        connectedPlayer.markAsLoaded();
    }
    
    public void onWorldChange(final TabPlayer changed, final String to) {
        if (changed == null || !changed.isLoaded()) {
            return;
        }
        final String from = changed.getWorldName();
        changed.setWorldName(to);
        for (final Feature f : this.getAllFeatures()) {
            if (!(f instanceof WorldChangeListener)) {
                continue;
            }
            final long time = System.nanoTime();
            ((WorldChangeListener)f).onWorldChange(changed, from, to);
            this.tab.getCPUManager().addTime(f.getFeatureType(), UsageType.WORLD_SWITCH_EVENT, System.nanoTime() - time);
        }
    }
    
    public boolean onCommand(final TabPlayer sender, final String command) {
        if (sender == null) {
            return false;
        }
        boolean cancel = false;
        for (final Feature f : this.getAllFeatures()) {
            if (!(f instanceof CommandListener)) {
                continue;
            }
            final long time = System.nanoTime();
            if (((CommandListener)f).onCommand(sender, command)) {
                cancel = true;
            }
            this.tab.getCPUManager().addTime(f.getFeatureType(), UsageType.COMMAND_PREPROCESS, System.nanoTime() - time);
        }
        return cancel;
    }
    
    public Object onPacketReceive(final TabPlayer receiver, final Object packet) {
        Object newPacket = packet;
        for (final Feature f : this.getAllFeatures()) {
            if (!(f instanceof RawPacketFeature)) {
                continue;
            }
            final long time = System.nanoTime();
            try {
                if (newPacket != null) {
                    newPacket = ((RawPacketFeature)f).onPacketReceive(receiver, newPacket);
                }
            }
            catch (final Throwable e) {
                this.tab.getErrorManager().printError("Feature " + f.getFeatureType() + " failed to read packet", e);
            }
            this.tab.getCPUManager().addTime(f.getFeatureType(), UsageType.PACKET_READING, System.nanoTime() - time);
        }
        return newPacket;
    }
    
    public void onPacketSend(final TabPlayer receiver, final Object packet) {
        for (final Feature f : this.getAllFeatures()) {
            if (!(f instanceof RawPacketFeature)) {
                continue;
            }
            final long time = System.nanoTime();
            try {
                ((RawPacketFeature)f).onPacketSend(receiver, packet);
            }
            catch (final Throwable e) {
                this.tab.getErrorManager().printError("Feature " + f.getFeatureType() + " failed to read packet", e);
            }
            this.tab.getCPUManager().addTime(f.getFeatureType(), UsageType.PACKET_READING, System.nanoTime() - time);
        }
    }
    
    public void onRespawn(final TabPlayer respawned) {
        if (respawned == null) {
            return;
        }
        for (final Feature f : this.getAllFeatures()) {
            if (!(f instanceof RespawnEventListener)) {
                continue;
            }
            final long time = System.nanoTime();
            ((RespawnEventListener)f).onRespawn(respawned);
            this.tab.getCPUManager().addTime(f.getFeatureType(), UsageType.PLAYER_RESPAWN_EVENT, System.nanoTime() - time);
        }
    }
    
    public void onLoginPacket(final TabPlayer packetReceiver) {
        for (final Feature f : this.getAllFeatures()) {
            if (!(f instanceof LoginPacketListener)) {
                continue;
            }
            final long time = System.nanoTime();
            ((LoginPacketListener)f).onLoginPacket(packetReceiver);
            this.tab.getCPUManager().addTime(f.getFeatureType(), UsageType.PACKET_LOGIN, System.nanoTime() - time);
        }
    }
    
    public boolean onDisplayObjective(final TabPlayer packetReceiver, final Object packet) throws Exception {
        long time = System.nanoTime();
        final PacketPlayOutScoreboardDisplayObjective display = this.tab.getPacketBuilder().readDisplayObjective(packet, packetReceiver.getVersion());
        this.tab.getCPUManager().addTime(TabFeature.PACKET_DESERIALIZING, UsageType.PACKET_DISPLAY_OBJECTIVE, System.nanoTime() - time);
        for (final Feature f : this.getAllFeatures()) {
            if (!(f instanceof DisplayObjectivePacketListener)) {
                continue;
            }
            time = System.nanoTime();
            final boolean cancel = ((DisplayObjectivePacketListener)f).onPacketSend(packetReceiver, display);
            this.tab.getCPUManager().addTime(f.getFeatureType(), UsageType.ANTI_OVERRIDE, System.nanoTime() - time);
            if (cancel) {
                return true;
            }
        }
        return false;
    }
    
    public void onObjective(final TabPlayer packetReceiver, final Object packet) throws Exception {
        long time = System.nanoTime();
        final PacketPlayOutScoreboardObjective display = this.tab.getPacketBuilder().readObjective(packet, packetReceiver.getVersion());
        this.tab.getCPUManager().addTime(TabFeature.PACKET_DESERIALIZING, UsageType.PACKET_OBJECTIVE, System.nanoTime() - time);
        for (final Feature f : this.getAllFeatures()) {
            if (!(f instanceof ObjectivePacketListener)) {
                continue;
            }
            time = System.nanoTime();
            ((ObjectivePacketListener)f).onPacketSend(packetReceiver, display);
            this.tab.getCPUManager().addTime(f.getFeatureType(), UsageType.ANTI_OVERRIDE, System.nanoTime() - time);
        }
    }
    
    public boolean onHeaderFooter(final TabPlayer packetReceiver, final Object packet) throws Exception {
        long time = System.nanoTime();
        final PacketPlayOutPlayerListHeaderFooter display = this.tab.getPacketBuilder().readHeaderFooter(packet, packetReceiver.getVersion());
        this.tab.getCPUManager().addTime(TabFeature.PACKET_DESERIALIZING, UsageType.PACKET_DISPLAY_OBJECTIVE, System.nanoTime() - time);
        for (final Feature f : this.getAllFeatures()) {
            if (!(f instanceof HeaderFooterPacketListener)) {
                continue;
            }
            time = System.nanoTime();
            final boolean cancel = ((HeaderFooterPacketListener)f).onPacketSend(packetReceiver, display);
            this.tab.getCPUManager().addTime(f.getFeatureType(), UsageType.ANTI_OVERRIDE, System.nanoTime() - time);
            if (cancel) {
                return true;
            }
        }
        return false;
    }
    
    public NameTag getNameTagFeature() {
        if (this.isFeatureEnabled("nametag16")) {
            return (NameTag)this.getFeature("nametag16");
        }
        return (NameTag)this.getFeature("nametagx");
    }
}
