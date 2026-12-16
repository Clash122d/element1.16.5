// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.scoreboard;

import javax.annotation.Nonnull;
import me.lucko.helper.plugin.HelperPlugin;

public final class PacketScoreboardProvider implements ScoreboardProvider
{
    private final HelperPlugin plugin;
    private PacketScoreboard scoreboard;
    
    public PacketScoreboardProvider(final HelperPlugin plugin) {
        this.scoreboard = null;
        this.plugin = plugin;
    }
    
    @Nonnull
    @Override
    public synchronized PacketScoreboard getScoreboard() {
        if (this.scoreboard == null) {
            this.scoreboard = new PacketScoreboard(this.plugin);
        }
        return this.scoreboard;
    }
}
