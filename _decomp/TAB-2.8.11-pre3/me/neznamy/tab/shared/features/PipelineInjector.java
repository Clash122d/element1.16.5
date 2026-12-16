// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features;

import me.neznamy.tab.shared.cpu.TabFeature;
import java.util.Iterator;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.interfaces.Loadable;
import me.neznamy.tab.shared.features.interfaces.JoinEventListener;

public abstract class PipelineInjector implements JoinEventListener, Loadable
{
    public final String DECODER_NAME = "TAB";
    protected TAB tab;
    
    public PipelineInjector(final TAB tab) {
        this.tab = tab;
    }
    
    public abstract void inject(final TabPlayer p0);
    
    public abstract void uninject(final TabPlayer p0);
    
    @Override
    public void load() {
        for (final TabPlayer p : this.tab.getPlayers()) {
            this.inject(p);
        }
    }
    
    @Override
    public void unload() {
        for (final TabPlayer p : this.tab.getPlayers()) {
            this.uninject(p);
        }
    }
    
    @Override
    public void onJoin(final TabPlayer connectedPlayer) {
        this.inject(connectedPlayer);
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.PIPELINE_INJECTION;
    }
    
    protected void logTeamOverride(final String team, final String player) {
        this.tab.getErrorManager().printError("Something just tried to add player " + player + " into team " + team, null, false, this.tab.getErrorManager().antiOverrideLog);
    }
}
