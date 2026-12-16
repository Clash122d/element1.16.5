// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.attribute;

import com.projectkorra.projectkorra.ability.FireAbility;
import com.projectkorra.projectkorra.ability.WaterAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.plugin.Plugin;

public class AttributeModifier
{
    public static AttributeModifier WATERBENDING_NIGHT;
    public static AttributeModifier FIREBENDING_DAY;
    private final AttributeModifierType type;
    private double modifier;
    
    public AttributeModifier(final String name, final double modifier, final AttributeModifierType type, final Plugin plugin) {
        this.modifier = 1.0;
        this.modifier = modifier;
        this.type = type;
    }
    
    public AttributeModifier(final String name, final AttributeModifierType type, final Plugin plugin) {
        this(name, 1.0, type, plugin);
    }
    
    protected AttributeModifier(final String name, final AttributeModifierType type, final double modifier) {
        this(name, modifier, type, (Plugin)ProjectKorra.plugin);
    }
    
    public double getModifier(final CoreAbility ability) {
        return this.modifier;
    }
    
    public AttributeModifierType getType() {
        return this.type;
    }
    
    static {
        AttributeModifier.WATERBENDING_NIGHT = new AttributeModifier(AttributeModifierType.MULTIPLY, 1.0) {
            @Override
            public double getModifier(final CoreAbility ability) {
                return WaterAbility.getNightFactor(ability.getPlayer().getWorld());
            }
        };
        AttributeModifier.FIREBENDING_DAY = new AttributeModifier(AttributeModifierType.MULTIPLY, 1.0) {
            @Override
            public double getModifier(final CoreAbility ability) {
                return FireAbility.getDayFactor(1.0, ability.getPlayer().getWorld());
            }
        };
    }
    
    public enum AttributeModifierType
    {
        MULTIPLY, 
        ADDITION;
    }
}
