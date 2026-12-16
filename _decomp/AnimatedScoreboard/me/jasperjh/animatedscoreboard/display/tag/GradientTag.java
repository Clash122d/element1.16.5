// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.display.tag;

import me.jasperjh.animatedscoreboard.enums.LineType;
import me.jasperjh.animatedscoreboard.display.GradientLine;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardDisplayLine;
import org.bukkit.entity.Player;
import me.jasperjh.animatedscoreboard.display.attribute.TagAttributes;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardTag;

public class GradientTag implements PlayerScoreboardTag
{
    private final TagAttributes attributes;
    private final String text;
    private final boolean placeholders;
    
    @Override
    public PlayerScoreboardDisplayLine getLine(final Player player) {
        return new GradientLine(player, this.attributes, this.text, this.placeholders);
    }
    
    @Override
    public LineType getType() {
        return LineType.GRADIENT;
    }
    
    public GradientTag(final TagAttributes attributes, final String text, final boolean placeholders) {
        this.attributes = attributes;
        this.text = text;
        this.placeholders = placeholders;
    }
    
    @Override
    public TagAttributes getAttributes() {
        return this.attributes;
    }
    
    public String getText() {
        return this.text;
    }
    
    public boolean isPlaceholders() {
        return this.placeholders;
    }
}
