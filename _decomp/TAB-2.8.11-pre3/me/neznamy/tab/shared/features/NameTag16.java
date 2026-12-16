// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features;

import me.neznamy.tab.shared.cpu.TabFeature;
import java.util.Iterator;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.interfaces.LoginPacketListener;
import me.neznamy.tab.shared.features.interfaces.WorldChangeListener;
import me.neznamy.tab.shared.features.interfaces.QuitEventListener;
import me.neznamy.tab.shared.features.interfaces.JoinEventListener;
import me.neznamy.tab.shared.features.interfaces.Loadable;

public class NameTag16 extends NameTag implements Loadable, JoinEventListener, QuitEventListener, WorldChangeListener, LoginPacketListener
{
    public NameTag16(final TAB tab) {
        super(tab);
        this.refreshUsedPlaceholders();
    }
    
    @Override
    public void load() {
        for (final TabPlayer p : this.tab.getPlayers()) {
            p.setTeamName(this.sorting.getTeamName(p));
            this.updateProperties(p);
            if (p.hasInvisibilityPotion()) {
                this.invisiblePlayers.add(p.getName());
            }
            if (!this.isDisabledWorld(p.getWorldName())) {
                p.registerTeam();
            }
        }
        this.startRefreshingTasks();
    }
    
    @Override
    public void unload() {
        for (final TabPlayer p : this.tab.getPlayers()) {
            if (!this.isDisabledWorld(p.getWorldName())) {
                p.unregisterTeam();
            }
        }
    }
    
    @Override
    public void onJoin(final TabPlayer connectedPlayer) {
        connectedPlayer.setTeamName(this.sorting.getTeamName(connectedPlayer));
        this.updateProperties(connectedPlayer);
        for (final TabPlayer all : this.tab.getPlayers()) {
            if (!all.isLoaded()) {
                continue;
            }
            if (all == connectedPlayer) {
                continue;
            }
            if (this.isDisabledWorld(all.getWorldName())) {
                continue;
            }
            all.registerTeam(connectedPlayer);
        }
        if (this.isDisabledWorld(connectedPlayer.getWorldName())) {
            return;
        }
        connectedPlayer.registerTeam();
    }
    
    @Override
    public void onQuit(final TabPlayer disconnectedPlayer) {
        if (!this.isDisabledWorld(disconnectedPlayer.getWorldName())) {
            disconnectedPlayer.unregisterTeam();
        }
        this.invisiblePlayers.remove(disconnectedPlayer.getName());
        for (final TabPlayer all : this.tab.getPlayers()) {
            if (all == disconnectedPlayer) {
                continue;
            }
            all.showNametag(disconnectedPlayer.getUniqueId());
        }
    }
    
    @Override
    public void onWorldChange(final TabPlayer p, final String from, final String to) {
        this.updateProperties(p);
        if (this.isDisabledWorld(p.getWorldName()) && !this.isDisabledWorld(from)) {
            p.unregisterTeam();
        }
        else if (!this.isDisabledWorld(p.getWorldName()) && this.isDisabledWorld(from)) {
            p.registerTeam();
        }
        else {
            p.updateTeam();
        }
    }
    
    @Override
    public void refresh(final TabPlayer refreshed, final boolean force) {
        if (this.isDisabledWorld(refreshed.getWorldName())) {
            return;
        }
        boolean refresh;
        if (force) {
            this.updateProperties(refreshed);
            refresh = true;
        }
        else {
            final boolean prefix = refreshed.getProperty("tagprefix").update();
            final boolean suffix = refreshed.getProperty("tagsuffix").update();
            refresh = (prefix || suffix);
        }
        if (refresh) {
            refreshed.updateTeam();
        }
    }
    
    private void updateProperties(final TabPlayer p) {
        p.loadPropertyFromConfig("tagprefix");
        p.loadPropertyFromConfig("tagsuffix");
    }
    
    @Override
    public void refreshUsedPlaceholders() {
        this.usedPlaceholders = this.tab.getConfiguration().config.getUsedPlaceholderIdentifiersRecursive("tagprefix", "tagsuffix");
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.NAMETAGS;
    }
    
    @Override
    public void onLoginPacket(final TabPlayer packetReceiver) {
        for (final TabPlayer all : this.tab.getPlayers()) {
            if (!all.isLoaded()) {
                continue;
            }
            if (this.isDisabledWorld(all.getWorldName())) {
                continue;
            }
            all.registerTeam(packetReceiver);
        }
    }
}
