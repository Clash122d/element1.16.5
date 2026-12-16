// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import java.lang.reflect.Field;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.ability.CoreAbility;

public class Attribute
{
    public static boolean setField(final CoreAbility ability, final String field, final Object value) {
        try {
            final Field _field = ability.getClass().getDeclaredField(field);
            final boolean oldVisibility = _field.isAccessible();
            _field.setAccessible(true);
            try {
                _field.set(ability, value);
            }
            catch (final IllegalArgumentException | IllegalAccessException e) {
                e.printStackTrace();
                ProjectKorra.log.warning(e.getClass().getName() + ": Failed to set field '" + _field.getName() + "' (" + _field.getType().getSimpleName() + ") in " + ability.getClass().getSimpleName() + " to '" + value.toString() + "' (" + value.getClass().getSimpleName() + ") at");
                return false;
            }
            _field.setAccessible(oldVisibility);
        }
        catch (final NoSuchFieldException | SecurityException e2) {
            e2.printStackTrace();
            ProjectKorra.log.warning(e2.getClass().getName() + ": Failed to set field '" + field + "' in " + ability.getClass().getSimpleName() + " to '" + value.toString() + "' (" + value.getClass().getSimpleName());
            return false;
        }
        return true;
    }
    
    public static Object getField(final CoreAbility ability, final String field) {
        try {
            final Field _field = ability.getClass().getDeclaredField(field);
            final boolean oldVisibility = _field.isAccessible();
            _field.setAccessible(true);
            try {
                final Object object = _field.get(ability);
                _field.setAccessible(oldVisibility);
                return object;
            }
            catch (final IllegalArgumentException | IllegalAccessException e) {
                e.printStackTrace();
                ProjectKorra.log.warning(e.getClass().getName() + ": Failed to get field '" + _field.getName() + "' in " + ability.getClass().getSimpleName());
                return null;
            }
        }
        catch (final NoSuchFieldException | SecurityException e2) {
            e2.printStackTrace();
            ProjectKorra.log.warning(e2.getClass().getName() + ": Failed to get field '" + field + "' in " + ability.getClass().getSimpleName());
            return null;
        }
    }
}
