// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.enums;

import org.bukkit.entity.Player;
import me.jasperjh.animatedscoreboard.display.attribute.parser.StringParser;
import org.bukkit.plugin.java.JavaPlugin;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import me.jasperjh.animatedscoreboard.display.attribute.parser.DefaultParser;

public enum AttributeType
{
    BOOLEAN(false, (Class<?>)Boolean.class), 
    BYTE(false, (Class<?>)Byte.class), 
    INTEGER(false, (Class<?>)Integer.class), 
    LONG(false, (Class<?>)Long.class), 
    SHORT(false, (Class<?>)Short.class), 
    FLOAT(false, (Class<?>)Float.class), 
    DOUBLE(false, (Class<?>)Double.class), 
    STRING(false, (Class<?>)String.class), 
    PLACEHOLDER_BOOLEAN(true), 
    PLACEHOLDER_BYTE(true), 
    PLACEHOLDER_INTEGER(true), 
    PLACEHOLDER_LONG(true), 
    PLACEHOLDER_SHORT(true), 
    PLACEHOLDER_FLOAT(true), 
    PLACEHOLDER_DOUBLE(true), 
    PLACEHOLDER_STRING(true);
    
    private boolean placeholder;
    private DefaultParser<?> parser;
    private AnimatedScoreboard plugin;
    
    private AttributeType(final boolean placeholder, final Class<?> parserType) {
        this.plugin = (AnimatedScoreboard)JavaPlugin.getPlugin((Class)AnimatedScoreboard.class);
        this.placeholder = placeholder;
        this.parser = StringParser.getParser(parserType);
    }
    
    private AttributeType(final boolean placeholder) {
        this.plugin = (AnimatedScoreboard)JavaPlugin.getPlugin((Class)AnimatedScoreboard.class);
        this.placeholder = placeholder;
    }
    
    public <T> T parse(final Player player, String value) {
        if (this.parser == null) {
            value = this.plugin.getPlaceholderHandler().replacePlaceholders(player, value);
            return (T)this.getNormalType().parse(player, value);
        }
        return (T)this.parser.parse(value);
    }
    
    public AttributeType getPlaceholderType() {
        final AttributeType[] values = values();
        final int ordinal = this.ordinal();
        final int placeHolderType = ordinal + 8;
        if (values.length <= placeHolderType) {
            return this;
        }
        return values[placeHolderType];
    }
    
    public AttributeType getNormalType() {
        final AttributeType[] values = values();
        final int ordinal = this.ordinal();
        final int normalType = ordinal - 8;
        if (normalType < 0) {
            return this;
        }
        return values[normalType];
    }
    
    public boolean isPlaceholder() {
        return this.placeholder;
    }
    
    public DefaultParser<?> getParser() {
        return this.parser;
    }
    
    public AnimatedScoreboard getPlugin() {
        return this.plugin;
    }
}
