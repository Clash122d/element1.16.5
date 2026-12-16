// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects;

import java.util.List;
import me.jasperjh.animatedscoreboard.display.attribute.ConfigAttribute;
import org.bukkit.entity.Player;

public class PlayerScoreboardTemporaryLine extends PlayerScoreboardLine
{
    private long stayTime;
    private final PlayerScoreboardLine oldLine;
    
    public PlayerScoreboardTemporaryLine(final Player player, final int update, final ConfigAttribute score, final boolean random, final List<PlayerScoreboardDisplayLine> lines, final long stayTime, final PlayerScoreboardLine oldLine) {
        super(player, update, score, random, lines);
        this.stayTime = stayTime;
        this.oldLine = oldLine;
    }
    
    public long getStayTime() {
        return this.stayTime;
    }
    
    public PlayerScoreboardLine getOldLine() {
        return this.oldLine;
    }
    
    public void setStayTime(final long stayTime) {
        this.stayTime = stayTime;
    }
}
