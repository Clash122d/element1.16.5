// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects.trigger;

import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardLineTemplate;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardLine;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboard;
import me.jasperjh.animatedscoreboard.objects.ScoreboardPlayer;
import me.jasperjh.animatedscoreboard.config.PlayerScoreboardFile;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardTemplate;

public class PlayerScoreboardTriggerTemplate extends PlayerScoreboardTemplate
{
    public PlayerScoreboardTriggerTemplate(final PlayerScoreboardFile config) {
        super(config, null);
    }
    
    @Override
    public PlayerScoreboard newScoreboard(final ScoreboardPlayer player) {
        return new PlayerTriggerScoreboard(this.plugin, this.getName(), player, (List<PlayerScoreboardLine>)super.getTemplate().stream().map(line -> line.newLine(player.getPlayer())).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), this.isHidingScores());
    }
}
