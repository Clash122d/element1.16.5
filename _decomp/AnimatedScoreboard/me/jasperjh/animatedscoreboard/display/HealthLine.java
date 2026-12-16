// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.display;

import com.google.common.base.Strings;
import net.md_5.bungee.api.ChatColor;
import me.jasperjh.animatedscoreboard.enums.LineType;
import me.jasperjh.animatedscoreboard.display.attribute.TagAttributes;
import org.bukkit.entity.Player;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardDisplayLine;

public class HealthLine extends PlayerScoreboardDisplayLine
{
    private Player player;
    private TagAttributes attributes;
    private String text;
    private int currentTime;
    
    public HealthLine(final Player player, final TagAttributes attributes, final String text, final boolean placeholders) {
        super(placeholders, LineType.HEALTH);
        this.player = player;
        this.attributes = attributes;
        this.text = text;
    }
    
    @Override
    public boolean shouldStay() {
        return false;
    }
    
    @Override
    public boolean shouldUpdate() {
        ++this.currentTime;
        if (this.currentTime == this.attributes.getParsedValue(this.player, "update")) {
            this.currentTime = 0;
            return true;
        }
        return false;
    }
    
    @Override
    public String update() {
        final double health = this.player.getHealth() * 0.5;
        double max = this.player.getMaxHealth() * 0.5;
        if (max < health) {
            max = health;
        }
        final String full = this.attributes.getParsedValue(this.player, "full");
        final String half = this.attributes.getParsedValue(this.player, "half");
        final String empty = this.attributes.getParsedValue(this.player, "empty");
        final StringBuilder builder = new StringBuilder();
        builder.append(ChatColor.translateAlternateColorCodes('&', full));
        builder.append(Strings.repeat(this.text, (int)Math.floor(health)));
        if (health % 1.0 != 0.0) {
            builder.append(ChatColor.translateAlternateColorCodes('&', half));
            builder.append(Strings.repeat(this.text, 1));
        }
        builder.append(ChatColor.translateAlternateColorCodes('&', empty));
        builder.append(Strings.repeat(this.text, (int)Math.floor(max - health)));
        return builder.toString();
    }
    
    @Override
    public Player getPlayer() {
        return this.player;
    }
    
    @Override
    public void removeAll() {
        this.player = null;
        this.attributes = null;
        this.text = null;
    }
}
