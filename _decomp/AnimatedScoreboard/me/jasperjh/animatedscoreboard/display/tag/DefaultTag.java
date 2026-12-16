// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.display.tag;

import me.jasperjh.animatedscoreboard.enums.LineType;
import me.jasperjh.animatedscoreboard.display.attribute.TagAttributes;
import me.jasperjh.animatedscoreboard.display.DefaultLine;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardDisplayLine;
import org.bukkit.entity.Player;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardTag;

public class DefaultTag implements PlayerScoreboardTag
{
    private final String text;
    private final boolean placeholders;
    
    @Override
    public PlayerScoreboardDisplayLine getLine(final Player player) {
        return new DefaultLine(player, this.text, this.placeholders);
    }
    
    @Override
    public TagAttributes getAttributes() {
        return null;
    }
    
    @Override
    public LineType getType() {
        return LineType.DEFAULT;
    }
    
    public DefaultTag(final String text, final boolean placeholders) {
        this.text = text;
        this.placeholders = placeholders;
    }
}
