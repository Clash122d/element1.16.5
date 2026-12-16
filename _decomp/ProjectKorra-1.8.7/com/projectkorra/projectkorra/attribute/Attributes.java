// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.attribute;

import java.lang.reflect.Field;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.event.AttributeModifyEvent;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.Element;

public class Attributes
{
    public static void modify(final Element element, final String attribute, final AttributeModifier modifier) {
        for (final CoreAbility ability : CoreAbility.getAbilitiesByElement(element)) {
            modify(ability, attribute, modifier);
        }
    }
    
    public static void modify(final CoreAbility ability, final String attribute, final AttributeModifier modifier) {
        if (ability.getPlayer() == null) {
            for (final CoreAbility ability2 : CoreAbility.getAbilities(ability.getClass())) {
                modify(ability2, attribute, modifier);
            }
            return;
        }
        final Field[] declaredFields = ability.getClass().getDeclaredFields();
        for (int length = declaredFields.length, i = 0; i < length; ++i) {
            final Field field = declaredFields[i];
            if (field.isAnnotationPresent(Attribute.class)) {
                final Attribute annotation = field.getAnnotation(Attribute.class);
                String attrToTest = ability.getName() + annotation.value();
                if (!annotation.attribute().equals("")) {
                    attrToTest = annotation.attribute();
                }
                if (attrToTest.equalsIgnoreCase(attribute)) {
                    final boolean flag = field.isAccessible();
                    if (!flag) {
                        field.setAccessible(true);
                    }
                    try {
                        if (field.getDeclaringClass().equals(Double.TYPE.getClass())) {
                            final double oldValue = field.getDouble(ability);
                            double newValue = (modifier.getType() == AttributeModifier.AttributeModifierType.MULTIPLY) ? (oldValue * modifier.getModifier(ability)) : (oldValue + modifier.getModifier(ability));
                            final AttributeModifyEvent event = new AttributeModifyEvent(ability, attribute, oldValue, newValue, modifier);
                            Bukkit.getPluginManager().callEvent((Event)event);
                            newValue = event.getNewValue();
                            field.setDouble(ability, newValue);
                        }
                        else if (field.getDeclaringClass().equals(Long.TYPE.getClass())) {
                            final long oldValue2 = field.getLong(ability);
                            long newValue2 = (long)((modifier.getType() == AttributeModifier.AttributeModifierType.MULTIPLY) ? (oldValue2 * modifier.getModifier(ability)) : (oldValue2 + modifier.getModifier(ability)));
                            final AttributeModifyEvent event = new AttributeModifyEvent(ability, attribute, (double)oldValue2, (double)newValue2, modifier);
                            Bukkit.getPluginManager().callEvent((Event)event);
                            newValue2 = (long)event.getNewValue();
                            field.setLong(ability, newValue2);
                        }
                        else if (field.getDeclaringClass().equals(Integer.TYPE.getClass())) {
                            final int oldValue3 = field.getInt(ability);
                            int newValue3 = (int)((modifier.getType() == AttributeModifier.AttributeModifierType.MULTIPLY) ? (oldValue3 * modifier.getModifier(ability)) : (oldValue3 + modifier.getModifier(ability)));
                            final AttributeModifyEvent event2 = new AttributeModifyEvent(ability, attribute, oldValue3, newValue3, modifier);
                            Bukkit.getPluginManager().callEvent((Event)event2);
                            newValue3 = (int)event2.getNewValue();
                            field.setInt(ability, newValue3);
                        }
                    }
                    catch (final IllegalArgumentException e) {
                        e.printStackTrace();
                    }
                    catch (final IllegalAccessException e2) {
                        e2.printStackTrace();
                    }
                    if (!flag) {
                        field.setAccessible(false);
                    }
                }
            }
        }
    }
}
