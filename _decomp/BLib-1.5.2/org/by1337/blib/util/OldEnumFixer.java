// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.HashMap;
import org.by1337.blib.text.MessageFormatter;
import java.util.Map;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public class OldEnumFixer
{
    private static final Class<?> OLD_ENUM;
    private static final Map<Class<?>, EnumData<?>> ENUMS;
    
    public static boolean isOldEnum(final Class<?> cl) {
        return OldEnumFixer.OLD_ENUM != null && OldEnumFixer.OLD_ENUM.isAssignableFrom(cl);
    }
    
    public static <T> T[] values(final Class<T> cl) {
        return getData(cl).values;
    }
    
    public static <T> String name(final T value) {
        return reqNonNull(getData(value.getClass()).toName.get(value), "Unknown enum constant {}.{}", value.getClass().getCanonicalName(), value);
    }
    
    public static <T> T valueOf(final String name, final Class<T> cl) {
        return reqNonNull(getData(cl).lookupByName.get(name), "No enum constant {}.{}", cl.getCanonicalName(), name);
    }
    
    public static <T> Map<String, T> getNameToValueMap(final Class<T> cl) {
        return getData(cl).lookupByName;
    }
    
    public static <T> Map<T, String> getValueToNameMap(final Class<T> cl) {
        return getData(cl).toName;
    }
    
    private static <T> T reqNonNull(final T val, final String message, final Object... args) {
        if (val == null) {
            throw new IllegalArgumentException(MessageFormatter.apply(message, args));
        }
        return val;
    }
    
    private static <T> EnumData<T> getData(final Class<T> cl) {
        final EnumData<T> data = (EnumData<T>)OldEnumFixer.ENUMS.computeIfAbsent(cl, ignore -> new EnumData(cl));
        if (data.loader.equals(cl.getClassLoader())) {
            return data;
        }
        final EnumData<T> newData = new EnumData<T>(cl);
        OldEnumFixer.ENUMS.put(cl, newData);
        return newData;
    }
    
    static {
        ENUMS = new HashMap<Class<?>, EnumData<?>>();
        Class<?> cl;
        try {
            cl = Class.forName("org.bukkit.util.OldEnum");
        }
        catch (final ClassNotFoundException ignore) {
            cl = null;
        }
        OLD_ENUM = cl;
    }
    
    private static class EnumData<T>
    {
        private final ClassLoader loader;
        private final Class<T> clazz;
        private final T[] values;
        private final Map<String, T> lookupByName;
        private final Map<T, String> toName;
        
        public EnumData(final Class<T> clazz) {
            this.clazz = clazz;
            this.loader = clazz.getClassLoader();
            final Map<String, T> lookupByName0 = new HashMap<String, T>();
            final Map<T, String> toName0 = new IdentityHashMap<T, String>();
            try {
                Method method = null;
                try {
                    method = clazz.getMethod("values", (Class<?>[])new Class[0]);
                }
                catch (final NoSuchMethodException ignore) {
                    final Class<?>[] interfaces = clazz.getInterfaces();
                    final int length = interfaces.length;
                    int i = 0;
                    while (i < length) {
                        final Class<?> anInterface = interfaces[i];
                        try {
                            method = anInterface.getMethod("values", (Class<?>[])new Class[0]);
                        }
                        catch (final NoSuchMethodException ex) {
                            ++i;
                        }
                    }
                }
                if (method == null) {
                    throw new NoSuchMethodException(clazz.getCanonicalName() + ".values()");
                }
                method.setAccessible(true);
                this.values = (T[])method.invoke(null, new Object[0]);
                for (final T value : this.values) {
                    lookupByName0.put(value.toString(), value);
                    toName0.put(value, value.toString());
                }
            }
            catch (final Throwable e) {
                throw new RuntimeException(e);
            }
            this.lookupByName = Collections.unmodifiableMap((Map<? extends String, ? extends T>)lookupByName0);
            this.toName = Collections.unmodifiableMap((Map<? extends T, ? extends String>)toName0);
        }
    }
}
