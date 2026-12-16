// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.enums;

import me.jasperjh.animatedscoreboard.display.tag.GradientTag;
import me.jasperjh.animatedscoreboard.display.tag.HealthTag;
import me.jasperjh.animatedscoreboard.display.tag.UpdateTag;
import me.jasperjh.animatedscoreboard.display.tag.StayTag;
import me.jasperjh.animatedscoreboard.display.tag.ScrollTag;
import me.jasperjh.animatedscoreboard.display.tag.RepeatTag;
import me.jasperjh.animatedscoreboard.util.Strings;
import java.lang.reflect.InvocationTargetException;
import me.jasperjh.animatedscoreboard.display.tag.DefaultTag;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardTag;
import me.jasperjh.animatedscoreboard.display.attribute.TagAttributes;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import me.jasperjh.animatedscoreboard.display.attribute.ConfigAttribute;
import java.lang.reflect.Constructor;

public enum LineType
{
    DEFAULT("", false, false, (Class<?>)DefaultTag.class, new ConfigAttribute[0]), 
    REPEAT("repeat", false, false, (Class<?>)RepeatTag.class, new ConfigAttribute[] { new ConfigAttribute("times", AttributeType.DOUBLE, "5") }), 
    SCROLL("scroll", true, true, (Class<?>)ScrollTag.class, new ConfigAttribute[] { new ConfigAttribute("space", AttributeType.INTEGER, "5"), new ConfigAttribute("width", AttributeType.INTEGER, "16"), new ConfigAttribute("update", AttributeType.INTEGER, "20") }), 
    STAY("stay", false, true, (Class<?>)StayTag.class, new ConfigAttribute[] { new ConfigAttribute("ticks", AttributeType.INTEGER, "5") }), 
    UPDATE("update", true, true, (Class<?>)UpdateTag.class, new ConfigAttribute[] { new ConfigAttribute("ticks", AttributeType.INTEGER, "5"), new ConfigAttribute("stay", AttributeType.INTEGER, "60") }), 
    HEALTH("health", true, false, (Class<?>)HealthTag.class, new ConfigAttribute[] { new ConfigAttribute("full", AttributeType.STRING, "&4"), new ConfigAttribute("half", AttributeType.STRING, "&c"), new ConfigAttribute("empty", AttributeType.STRING, "&f"), new ConfigAttribute("update", AttributeType.INTEGER, "5") }), 
    GRADIENT("gradient", false, false, (Class<?>)GradientTag.class, new ConfigAttribute[] { new ConfigAttribute("start", AttributeType.STRING, "&#ffffff"), new ConfigAttribute("end", AttributeType.STRING, "&#000000") });
    
    private String name;
    private Constructor<?> constructor;
    private ConfigAttribute[] attributes;
    private boolean shouldOverrideUpdate;
    private boolean shouldOverrideStay;
    
    private LineType(final String name, final boolean overrideUpdate, final boolean overrideStay, final Class<?> tagClass, final ConfigAttribute[] attributes) {
        this.name = name;
        this.attributes = attributes;
        this.shouldOverrideUpdate = overrideUpdate;
        this.shouldOverrideStay = overrideStay;
        try {
            this.constructor = tagClass.getConstructors()[0];
        }
        catch (final SecurityException e) {
            e.printStackTrace();
        }
    }
    
    public ConfigAttribute[] getAttributes() {
        final ConfigAttribute[] array = new ConfigAttribute[this.attributes.length];
        for (int i = 0; i < array.length; ++i) {
            array[i] = this.attributes[i].clone();
        }
        return array;
    }
    
    public boolean hasAttributes() {
        return this.attributes != null;
    }
    
    public PlayerScoreboardTag newTag(final AnimatedScoreboard plugin, final TagAttributes tagAttributes, String text) {
        text = this.prepareText(text);
        final boolean containsPlaceholders = plugin.getPlaceholderHandler().containsPlaceholders(text);
        try {
            if (this != LineType.DEFAULT) {
                return (PlayerScoreboardTag)this.constructor.newInstance(tagAttributes, text, containsPlaceholders);
            }
            return (PlayerScoreboardTag)this.constructor.newInstance(text, containsPlaceholders);
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
            return new DefaultTag(text, containsPlaceholders);
        }
    }
    
    public TagAttributes newAttributes() {
        return new TagAttributes(this);
    }
    
    private String prepareText(final String text) {
        return Strings.parseColors(text);
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean shouldOverrideUpdate() {
        return this.shouldOverrideUpdate;
    }
    
    public boolean shouldOverrideStay() {
        return this.shouldOverrideStay;
    }
}
