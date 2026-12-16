// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.entity.Player;
import me.jasperjh.animatedscoreboard.display.attribute.ConfigAttribute;
import java.util.List;

public class PlayerScoreboardLineTemplate
{
    private List<PlayerScoreboardTag> tags;
    private int update;
    private boolean random;
    private ConfigAttribute score;
    
    public PlayerScoreboardLine newLine(final Player player) {
        return new PlayerScoreboardLine(player, this.update, this.score, this.random, (List<PlayerScoreboardDisplayLine>)this.tags.stream().map(tag -> tag.getLine(player)).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
    }
    
    public PlayerScoreboardLineTemplate(final List<PlayerScoreboardTag> tags, final int update, final boolean random, final ConfigAttribute score) {
        this.tags = tags;
        this.update = update;
        this.random = random;
        this.score = score;
    }
}
