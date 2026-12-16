// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features;

import java.util.Iterator;
import me.neznamy.tab.shared.ProtocolVersion;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.cpu.UsageType;
import me.neznamy.tab.shared.cpu.TabFeature;
import java.util.Arrays;
import java.util.HashSet;
import me.neznamy.tab.shared.features.sorting.Sorting;
import java.util.Set;
import java.util.List;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.interfaces.Refreshable;
import me.neznamy.tab.shared.features.interfaces.Feature;

public abstract class NameTag implements Feature, Refreshable
{
    protected TAB tab;
    protected List<String> usedPlaceholders;
    protected List<String> disabledWorlds;
    protected Set<String> invisiblePlayers;
    public Sorting sorting;
    
    public NameTag(final TAB tab) {
        this.invisiblePlayers = new HashSet<String>();
        this.tab = tab;
        this.disabledWorlds = tab.getConfiguration().config.getStringList("disable-features-in-" + tab.getPlatform().getSeparatorType() + "s.nametag", Arrays.asList("disabled" + tab.getPlatform().getSeparatorType()));
        this.sorting = new Sorting(tab);
    }
    
    public void startRefreshingTasks() {
        this.tab.getCPUManager().startRepeatingMeasuredTask(500, "refreshing nametag visibility", TabFeature.NAMETAGS, UsageType.REFRESHING_NAMETAG_VISIBILITY, new Runnable() {
            @Override
            public void run() {
                for (final TabPlayer p : NameTag.this.tab.getPlayers()) {
                    if (p.isLoaded()) {
                        if (NameTag.this.isDisabledWorld(p.getWorldName())) {
                            continue;
                        }
                        final boolean invisible = p.hasInvisibilityPotion();
                        if (invisible && !NameTag.this.invisiblePlayers.contains(p.getName())) {
                            NameTag.this.invisiblePlayers.add(p.getName());
                            p.updateTeamData();
                        }
                        if (invisible || !NameTag.this.invisiblePlayers.contains(p.getName())) {
                            continue;
                        }
                        NameTag.this.invisiblePlayers.remove(p.getName());
                        p.updateTeamData();
                    }
                }
                if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 9) {
                    for (final TabPlayer p : NameTag.this.tab.getPlayers()) {
                        if (p.isLoaded()) {
                            if (NameTag.this.isDisabledWorld(p.getWorldName())) {
                                continue;
                            }
                            p.updateCollision();
                        }
                    }
                }
            }
        });
    }
    
    public boolean isDisabledWorld(final String world) {
        return this.isDisabledWorld(this.disabledWorlds, world);
    }
    
    public Set<String> getInvisiblePlayers() {
        return this.invisiblePlayers;
    }
    
    @Override
    public List<String> getUsedPlaceholders() {
        return this.usedPlaceholders;
    }
}
