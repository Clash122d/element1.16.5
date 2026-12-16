// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils;

import java.lang.reflect.Method;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.NbtApiException;
import java.lang.reflect.Modifier;
import java.lang.reflect.Field;

public final class ReflectionUtil
{
    private static Field field_modifiers;
    
    public static Field makeNonFinal(final Field field) throws IllegalArgumentException, IllegalAccessException {
        final int mods = field.getModifiers();
        if (Modifier.isFinal(mods)) {
            ReflectionUtil.field_modifiers.set(field, mods & 0xFFFFFFEF);
        }
        return field;
    }
    
    public static void setFinal(final Object obj, Field field, final Object newValue) throws IllegalArgumentException, IllegalAccessException {
        field.setAccessible(true);
        field = makeNonFinal(field);
        field.set(obj, newValue);
    }
    
    static {
        try {
            (ReflectionUtil.field_modifiers = Field.class.getDeclaredField("modifiers")).setAccessible(true);
        }
        catch (final NoSuchFieldException ex) {
            try {
                final Method fieldGetter = Class.class.getDeclaredMethod("getDeclaredFields0", Boolean.TYPE);
                fieldGetter.setAccessible(true);
                final Field[] array;
                final Field[] fields = array = (Field[])fieldGetter.invoke(Field.class, false);
                for (final Field f : array) {
                    if (f.getName().equals("modifiers")) {
                        (ReflectionUtil.field_modifiers = f).setAccessible(true);
                        break;
                    }
                }
            }
            catch (final Exception e) {
                throw new NbtApiException(e);
            }
        }
        if (ReflectionUtil.field_modifiers == null) {
            throw new NbtApiException("Unable to init the modifiers Field.");
        }
    }
}
