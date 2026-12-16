// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features;

import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardDisplayObjective;
import java.util.Iterator;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardScore;
import me.neznamy.tab.shared.PacketAPI;
import me.neznamy.tab.shared.features.interfaces.Feature;
import me.neznamy.tab.shared.packets.UniversalPacketPlayOut;
import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardObjective;
import me.neznamy.tab.api.TabPlayer;
import java.util.Arrays;
import java.util.List;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.interfaces.DisplayObjectivePacketListener;
import me.neznamy.tab.shared.features.interfaces.LoginPacketListener;
import me.neznamy.tab.shared.features.interfaces.Refreshable;
import me.neznamy.tab.shared.features.interfaces.WorldChangeListener;
import me.neznamy.tab.shared.features.interfaces.JoinEventListener;
import me.neznamy.tab.shared.features.interfaces.Loadable;

public class BelowName implements Loadable, JoinEventListener, WorldChangeListener, Refreshable, LoginPacketListener, DisplayObjectivePacketListener
{
    public static final String ObjectiveName = "TAB-BelowName";
    public static final int DisplaySlot = 2;
    private final String numberPropertyName = "belowname-number";
    private final String textPropertyName = "belowname-text";
    private TAB tab;
    private String rawNumber;
    private String rawText;
    private List<String> usedPlaceholders;
    private List<String> disabledWorlds;
    
    public BelowName(final TAB tab) {
        this.tab = tab;
        this.rawNumber = tab.getConfiguration().config.getString("classic-vanilla-belowname.number", "%health%");
        this.rawText = tab.getConfiguration().config.getString("classic-vanilla-belowname.text", "Health");
        this.disabledWorlds = tab.getConfiguration().config.getStringList("disable-features-in-" + tab.getPlatform().getSeparatorType() + "s.belowname", Arrays.asList("disabled" + tab.getPlatform().getSeparatorType()));
        this.refreshUsedPlaceholders();
        tab.getFeatureManager().registerFeature("belowname-text", new Refreshable() {
            private List<String> usedPlaceholders;
            
            {
                this.refreshUsedPlaceholders();
            }
            
            @Override
            public void refresh(final TabPlayer refreshed, final boolean force) {
                if (this.isDisabledWorld(BelowName.this.disabledWorlds, refreshed.getWorldName())) {
                    return;
                }
                refreshed.sendCustomPacket(new PacketPlayOutScoreboardObjective(2, "TAB-BelowName", refreshed.getProperty("belowname-text").updateAndGet(), PacketPlayOutScoreboardObjective.EnumScoreboardHealthDisplay.INTEGER), TabFeature.BELOWNAME_TEXT);
            }
            
            @Override
            public List<String> getUsedPlaceholders() {
                return this.usedPlaceholders;
            }
            
            @Override
            public void refreshUsedPlaceholders() {
                this.usedPlaceholders = tab.getPlaceholderManager().getUsedPlaceholderIdentifiersRecursive(BelowName.this.rawText);
            }
            
            @Override
            public TabFeature getFeatureType() {
                return TabFeature.BELOWNAME_TEXT;
            }
        });
    }
    
    @Override
    public void load() {
        for (final TabPlayer loaded : this.tab.getPlayers()) {
            loaded.setProperty("belowname-number", this.rawNumber);
            loaded.setProperty("belowname-text", this.rawText);
            if (this.isDisabledWorld(this.disabledWorlds, loaded.getWorldName())) {
                continue;
            }
            PacketAPI.registerScoreboardObjective(loaded, "TAB-BelowName", loaded.getProperty("belowname-text").updateAndGet(), 2, PacketPlayOutScoreboardObjective.EnumScoreboardHealthDisplay.INTEGER, TabFeature.BELOWNAME_TEXT);
        }
        for (final TabPlayer viewer : this.tab.getPlayers()) {
            for (final TabPlayer target : this.tab.getPlayers()) {
                viewer.sendCustomPacket(new PacketPlayOutScoreboardScore(PacketPlayOutScoreboardScore.Action.CHANGE, "TAB-BelowName", target.getName(), this.getValue(target)), TabFeature.BELOWNAME_NUMBER);
            }
        }
    }
    
    @Override
    public void unload() {
        for (final TabPlayer p : this.tab.getPlayers()) {
            if (this.isDisabledWorld(this.disabledWorlds, p.getWorldName())) {
                continue;
            }
            p.sendCustomPacket(new PacketPlayOutScoreboardObjective("TAB-BelowName"), TabFeature.BELOWNAME_TEXT);
        }
    }
    
    @Override
    public void onJoin(final TabPlayer connectedPlayer) {
        connectedPlayer.setProperty("belowname-number", this.rawNumber);
        connectedPlayer.setProperty("belowname-text", this.rawText);
        if (this.isDisabledWorld(this.disabledWorlds, connectedPlayer.getWorldName())) {
            return;
        }
        PacketAPI.registerScoreboardObjective(connectedPlayer, "TAB-BelowName", connectedPlayer.getProperty("belowname-text").get(), 2, PacketPlayOutScoreboardObjective.EnumScoreboardHealthDisplay.INTEGER, TabFeature.BELOWNAME_TEXT);
        final int number = this.getValue(connectedPlayer);
        for (final TabPlayer all : this.tab.getPlayers()) {
            all.sendCustomPacket(new PacketPlayOutScoreboardScore(PacketPlayOutScoreboardScore.Action.CHANGE, "TAB-BelowName", connectedPlayer.getName(), number), TabFeature.BELOWNAME_NUMBER);
            if (all.isLoaded()) {
                connectedPlayer.sendCustomPacket(new PacketPlayOutScoreboardScore(PacketPlayOutScoreboardScore.Action.CHANGE, "TAB-BelowName", all.getName(), this.getValue(all)), TabFeature.BELOWNAME_NUMBER);
            }
        }
    }
    
    @Override
    public void onWorldChange(final TabPlayer p, final String from, final String to) {
        if (this.isDisabledWorld(this.disabledWorlds, p.getWorldName()) && !this.isDisabledWorld(this.disabledWorlds, from)) {
            p.sendCustomPacket(new PacketPlayOutScoreboardObjective("TAB-BelowName"), TabFeature.BELOWNAME_TEXT);
            return;
        }
        if (!this.isDisabledWorld(this.disabledWorlds, p.getWorldName()) && this.isDisabledWorld(this.disabledWorlds, from)) {
            this.onJoin(p);
        }
    }
    
    private int getValue(final TabPlayer p) {
        return this.tab.getErrorManager().parseInteger(p.getProperty("belowname-number").updateAndGet(), 0, "belowname");
    }
    
    @Override
    public void refresh(final TabPlayer refreshed, final boolean force) {
        if (this.isDisabledWorld(this.disabledWorlds, refreshed.getWorldName())) {
            return;
        }
        final int number = this.getValue(refreshed);
        for (final TabPlayer all : this.tab.getPlayers()) {
            all.sendCustomPacket(new PacketPlayOutScoreboardScore(PacketPlayOutScoreboardScore.Action.CHANGE, "TAB-BelowName", refreshed.getName(), number), TabFeature.BELOWNAME_NUMBER);
        }
    }
    
    @Override
    public List<String> getUsedPlaceholders() {
        return this.usedPlaceholders;
    }
    
    @Override
    public void refreshUsedPlaceholders() {
        this.usedPlaceholders = this.tab.getPlaceholderManager().getUsedPlaceholderIdentifiersRecursive(this.rawNumber);
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.BELOWNAME_NUMBER;
    }
    
    @Override
    public void onLoginPacket(final TabPlayer packetReceiver) {
        if (this.isDisabledWorld(this.disabledWorlds, packetReceiver.getWorldName())) {
            return;
        }
        PacketAPI.registerScoreboardObjective(packetReceiver, "TAB-BelowName", packetReceiver.getProperty("belowname-text").get(), 2, PacketPlayOutScoreboardObjective.EnumScoreboardHealthDisplay.INTEGER, TabFeature.BELOWNAME_TEXT);
        for (final TabPlayer all : this.tab.getPlayers()) {
            if (all.isLoaded()) {
                packetReceiver.sendCustomPacket(new PacketPlayOutScoreboardScore(PacketPlayOutScoreboardScore.Action.CHANGE, "TAB-BelowName", all.getName(), this.getValue(all)), TabFeature.BELOWNAME_NUMBER);
            }
        }
    }
    
    @Override
    public boolean onPacketSend(final TabPlayer receiver, final PacketPlayOutScoreboardDisplayObjective packet) {
        if (this.isDisabledWorld(this.disabledWorlds, receiver.getWorldName())) {
            return false;
        }
        if (packet.slot == 2 && !packet.objectiveName.equals("TAB-BelowName")) {
            this.tab.getErrorManager().printError("Something just tried to register objective \"" + packet.objectiveName + "\" in position " + packet.slot + " (belowname)", null, false, this.tab.getErrorManager().antiOverrideLog);
            return true;
        }
        return false;
    }
}
