// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Locale;

public final class Messages
{
    private Messages() {
    }
    
    public static <T> T getBundle(final Class<T> type) {
        return getBundle(type, LoggingLocale.getLocale());
    }
    
    public static <T> T getBundle(final Class<T> type, final Locale locale) {
        if (System.getSecurityManager() == null) {
            return (T)doGetBundle((Class<Object>)type, locale);
        }
        return AccessController.doPrivileged((PrivilegedAction<T>)new PrivilegedAction<T>() {
            @Override
            public T run() {
                return (T)Messages.doGetBundle((Class<Object>)type, locale);
            }
        });
    }
    
    private static <T> T doGetBundle(final Class<T> type, final Locale locale) {
        final String language = locale.getLanguage();
        final String country = locale.getCountry();
        final String variant = locale.getVariant();
        Class<? extends T> bundleClass = null;
        if (variant != null && variant.length() > 0) {
            try {
                bundleClass = Class.forName(join(type.getName(), "$bundle", language, country, variant), true, type.getClassLoader()).asSubclass(type);
            }
            catch (final ClassNotFoundException ex) {}
        }
        if (bundleClass == null && country != null && country.length() > 0) {
            try {
                bundleClass = Class.forName(join(type.getName(), "$bundle", language, country, null), true, type.getClassLoader()).asSubclass(type);
            }
            catch (final ClassNotFoundException ex2) {}
        }
        if (bundleClass == null && language != null && language.length() > 0) {
            try {
                bundleClass = Class.forName(join(type.getName(), "$bundle", language, null, null), true, type.getClassLoader()).asSubclass(type);
            }
            catch (final ClassNotFoundException ex3) {}
        }
        if (bundleClass == null) {
            try {
                bundleClass = Class.forName(join(type.getName(), "$bundle", null, null, null), true, type.getClassLoader()).asSubclass(type);
            }
            catch (final ClassNotFoundException e) {
                throw new IllegalArgumentException("Invalid bundle " + type + " (implementation not found)");
            }
        }
        Field field;
        try {
            field = bundleClass.getField("INSTANCE");
        }
        catch (final NoSuchFieldException e2) {
            throw new IllegalArgumentException("Bundle implementation " + bundleClass + " has no instance field");
        }
        try {
            return type.cast(field.get(null));
        }
        catch (final IllegalAccessException e3) {
            throw new IllegalArgumentException("Bundle implementation " + bundleClass + " could not be instantiated", (Throwable)e3);
        }
    }
    
    private static String join(final String interfaceName, final String a, final String b, final String c, final String d) {
        final StringBuilder build = new StringBuilder();
        build.append(interfaceName).append('_').append(a);
        if (b != null && b.length() > 0) {
            build.append('_');
            build.append(b);
        }
        if (c != null && c.length() > 0) {
            build.append('_');
            build.append(c);
        }
        if (d != null && d.length() > 0) {
            build.append('_');
            build.append(d);
        }
        return build.toString();
    }
}
