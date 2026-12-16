// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects;

import me.jasperjh.animatedscoreboard.enums.LineType;
import org.bukkit.entity.Player;
import me.jasperjh.animatedscoreboard.display.attribute.TagAttributes;

public interface PlayerScoreboardTag
{
    TagAttributes getAttributes();
    
    PlayerScoreboardDisplayLine getLine(final Player p0);
    
    LineType getType();
}
