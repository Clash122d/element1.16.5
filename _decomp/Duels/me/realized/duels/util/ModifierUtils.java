// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util;

import lombok.Generated;
import java.util.Iterator;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;

public final class ModifierUtils
{
    private static final String MODIFIER_NAME = "tmp_duels_maxhealth";
    
    public static void increaseMaxHealth(final Player player, final int modifier) {
        player.getAttribute(Attribute.GENERIC_MAX_HEALTH).addModifier(new AttributeModifier("tmp_duels_maxhealth", (double)modifier, AttributeModifier.Operation.MULTIPLY_SCALAR_1));
        player.setHealth(player.getAttribute(Attribute.GENERIC_MAX_HEALTH).getValue());
    }
    
    public static void removeMaxHealthModifier(final Player player) {
        final AttributeInstance attributeInstance = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);
        for (final AttributeModifier attributeModifier : attributeInstance.getModifiers()) {
            if (attributeModifier.getName().equals("tmp_duels_maxhealth")) {
                attributeInstance.removeModifier(attributeModifier);
            }
        }
    }
    
    @Generated
    private ModifierUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
