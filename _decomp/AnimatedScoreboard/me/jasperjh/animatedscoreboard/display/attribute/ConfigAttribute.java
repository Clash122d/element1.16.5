// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.display.attribute;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.entity.Player;
import me.jasperjh.animatedscoreboard.enums.AttributeType;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;

public class ConfigAttribute
{
    private final AnimatedScoreboard plugin;
    private final String name;
    private AttributeType type;
    private String value;
    
    public boolean containsPlaceholder() {
        return this.plugin.getPlaceholderHandler().containsPlaceholders(this.value);
    }
    
    public String getValue(final Player player) {
        return this.plugin.getPlaceholderHandler().replacePlaceholders(player, this.value);
    }
    
    public ConfigAttribute clone() {
        return new ConfigAttribute(this.name, this.type, this.value);
    }
    
    public ConfigAttribute(final String name, final AttributeType type, final String value) {
        this.plugin = (AnimatedScoreboard)JavaPlugin.getPlugin((Class)AnimatedScoreboard.class);
        this.name = name;
        this.type = type;
        this.value = value;
    }
    
    public AnimatedScoreboard getPlugin() {
        return this.plugin;
    }
    
    public String getName() {
        return this.name;
    }
    
    public AttributeType getType() {
        return this.type;
    }
    
    public String getValue() {
        return this.value;
    }
    
    public void setType(final AttributeType type) {
        this.type = type;
    }
    
    public void setValue(final String value) {
        this.value = value;
    }
}
