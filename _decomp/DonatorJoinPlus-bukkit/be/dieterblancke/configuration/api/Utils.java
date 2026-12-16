// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.api;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class Utils
{
    public static boolean isBukkit() {
        return isLoaded("org.bukkit.Bukkit");
    }
    
    public static Class<?> getClass(final String name) {
        try {
            return Class.forName(name);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static boolean isLoaded(final String clazz) {
        try {
            Class.forName(clazz);
            return true;
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    public static Method getMethod(final String name, final Class<?> clazz, final Class<?>... paramTypes) {
        for (final Method m : clazz.getMethods()) {
            final Class<?>[] types = m.getParameterTypes();
            if (m.getName().equals(name) && equalsTypeArray(types, paramTypes)) {
                return m;
            }
        }
        return null;
    }
    
    public static Method getMethod(final Class<?> clazz, final String name, final Class<?>... args) {
        for (final Method m : clazz.getDeclaredMethods()) {
            if (m.getName().equals(name) && (args.length == 0 || classList(args, m.getParameterTypes()))) {
                m.setAccessible(true);
                return m;
            }
        }
        for (final Method m : clazz.getMethods()) {
            if (m.getName().equals(name) && (args.length == 0 || classList(args, m.getParameterTypes()))) {
                m.setAccessible(true);
                return m;
            }
        }
        return null;
    }
    
    public static Field getField(final Class<?> clazz, final String name) {
        try {
            final Field field = clazz.getDeclaredField(name);
            field.setAccessible(true);
            return field;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static Constructor<?> getConstructor(final Class<?> clazz, final Class<?>... parameterTypes) throws NoSuchMethodException {
        return clazz.getConstructor(parameterTypes);
    }
    
    private static boolean equalsTypeArray(final Class<?>[] a, final Class<?>[] o) {
        if (a.length != o.length) {
            return false;
        }
        for (int i = 0; i < a.length; ++i) {
            if (!a[i].equals(o[i]) && !a[i].isAssignableFrom(o[i])) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean classList(final Class<?>[] l1, final Class<?>[] l2) {
        boolean equal = true;
        if (l1.length != l2.length) {
            return false;
        }
        for (int i = 0; i < l1.length; ++i) {
            if (l1[i] != l2[i]) {
                equal = false;
                break;
            }
        }
        return equal;
    }
    
    public static boolean isInteger(final Object object) {
        try {
            Integer.parseInt(object.toString());
            return true;
        }
        catch (final Exception exc) {
            return false;
        }
    }
    
    public static Boolean isShort(final Object object) {
        try {
            Short.parseShort(object.toString());
            return true;
        }
        catch (final Exception exc) {
            return false;
        }
    }
    
    public static boolean isDouble(final Object object) {
        try {
            Double.parseDouble(object.toString());
            return true;
        }
        catch (final Exception exc) {
            return false;
        }
    }
    
    public static boolean isLong(final Object object) {
        try {
            Long.parseLong(object.toString());
            return true;
        }
        catch (final Exception exc) {
            return false;
        }
    }
    
    public static boolean isByte(final Object object) {
        try {
            Byte.parseByte(object.toString());
            return true;
        }
        catch (final Exception exc) {
            return false;
        }
    }
    
    public static boolean isFloat(final Object object) {
        try {
            Float.parseFloat(object.toString());
            return true;
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    public static boolean isBigInteger(final Object object) {
        try {
            new BigInteger(object.toString());
            return true;
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    public static boolean isBigDecimal(final Object object) {
        try {
            new BigDecimal(object.toString());
            return true;
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    public static boolean isBoolean(final Object object) {
        try {
            Boolean.parseBoolean(object.toString());
            return true;
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    public boolean isBungee() {
        return isLoaded("net.md_5.bungee.api.ProxyServer");
    }
}
