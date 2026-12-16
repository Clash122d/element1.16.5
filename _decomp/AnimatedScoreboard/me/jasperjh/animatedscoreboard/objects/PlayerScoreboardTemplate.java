// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import me.jasperjh.animatedscoreboard.config.PlayerScoreboardFile;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import java.util.List;

public class PlayerScoreboardTemplate
{
    private final String permission;
    private final List<PlayerScoreboardLineTemplate> template;
    private final String name;
    private final boolean hidingScores;
    protected final AnimatedScoreboard plugin;
    
    public PlayerScoreboardTemplate(final PlayerScoreboardFile config, final String permission) {
        this.template = config.loadLines();
        this.permission = permission;
        this.name = config.getFileNameWithoutExtension();
        this.hidingScores = config.isHidingScores();
        this.plugin = config.getPlugin();
    }
    
    public PlayerScoreboard newScoreboard(final ScoreboardPlayer player) {
        return new PlayerScoreboard(this.plugin, this.name, player, (List<PlayerScoreboardLine>)this.template.stream().map(line -> line.newLine(player.getPlayer())).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), this.hidingScores);
    }
    
    public boolean hasPermission() {
        return this.permission != null;
    }
    
    public String getPermission() {
        return this.permission;
    }
    
    public List<PlayerScoreboardLineTemplate> getTemplate() {
        return this.template;
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean isHidingScores() {
        return this.hidingScores;
    }
    
    public AnimatedScoreboard getPlugin() {
        return this.plugin;
    }
}
