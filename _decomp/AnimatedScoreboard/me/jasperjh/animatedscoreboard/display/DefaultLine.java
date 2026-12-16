// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.display;

import me.jasperjh.animatedscoreboard.enums.LineType;
import org.bukkit.entity.Player;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardDisplayLine;

public class DefaultLine extends PlayerScoreboardDisplayLine
{
    private Player player;
    private String text;
    
    public DefaultLine(final Player player, final String text, final boolean placeholders) {
        super(placeholders, LineType.DEFAULT);
        this.player = player;
        this.text = text;
    }
    
    @Override
    public boolean shouldStay() {
        return false;
    }
    
    @Override
    public boolean shouldUpdate() {
        return false;
    }
    
    @Override
    public String update() {
        return this.text;
    }
    
    @Override
    public Player getPlayer() {
        return this.player;
    }
    
    @Override
    public void removeAll() {
        this.player = null;
        this.text = null;
    }
}
