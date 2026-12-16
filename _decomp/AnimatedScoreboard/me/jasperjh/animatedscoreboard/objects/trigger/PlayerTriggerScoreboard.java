// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects.trigger;

import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardLine;
import java.util.List;
import me.jasperjh.animatedscoreboard.objects.ScoreboardPlayer;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboard;

public class PlayerTriggerScoreboard extends PlayerScoreboard
{
    @Deprecated
    public PlayerTriggerScoreboard(final AnimatedScoreboard plugin, final String name, final ScoreboardPlayer player, final List<PlayerScoreboardLine> lines) {
        super(plugin, name, player, lines);
    }
    
    public PlayerTriggerScoreboard(final AnimatedScoreboard plugin, final String name, final ScoreboardPlayer player, final List<PlayerScoreboardLine> lines, final boolean hideScores) {
        super(plugin, name, player, lines, hideScores);
    }
}
