// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.displays.lpcontext;

import us.ajg0702.leaderboards.LeaderboardPlugin;

public abstract class LuckpermsContextLoader
{
    final LeaderboardPlugin plugin;
    boolean loaded;
    
    public LuckpermsContextLoader(final LeaderboardPlugin leaderboardPlugin) {
        this.loaded = false;
        this.plugin = leaderboardPlugin;
    }
    
    public abstract void load();
    
    public void checkReload() {
        this.checkReload(this.plugin.getAConfig().getBoolean("register-lp-contexts"));
    }
    
    public abstract void checkReload(final boolean p0);
    
    public boolean isLoaded() {
        return this.loaded;
    }
    
    public abstract void calculatePotentialContexts();
}
