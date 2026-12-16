// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.serialization;

import java.util.LinkedHashMap;
import java.lang.reflect.InvocationTargetException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import java.util.Map;

public class ConfigurationSerialization
{
    private static final Map<String, Class<? extends ConfigurationSerializable>> aliases;
    private final Class<? extends ConfigurationSerializable> clazz;
    
    private ConfigurationSerialization(final Class<? extends ConfigurationSerializable> clazz) {
        this.clazz = clazz;
    }
    
    public static ConfigurationSerializable deserializeObject(final Map<String, ?> args) {
        if (args.containsKey("==")) {
            try {
                final String alias = (String)args.get("==");
                if (alias == null) {
                    throw new IllegalArgumentException("Cannot have null alias");
                }
                final Class<? extends ConfigurationSerializable> clazz = getClassByAlias(alias);
                if (clazz == null) {
                    throw new IllegalArgumentException("Specified class does not exist ('" + alias + "')");
                }
                return new ConfigurationSerialization(clazz).deserialize(args);
            }
            catch (final ClassCastException ex) {
                ex.fillInStackTrace();
                throw ex;
            }
            throw new IllegalArgumentException("Args doesn't contain type key ('==')");
        }
        throw new IllegalArgumentException("Args doesn't contain type key ('==')");
    }
    
    public static void registerClass(final Class<? extends ConfigurationSerializable> clazz) {
        registerClass(clazz, getAlias(clazz));
        registerClass(clazz, clazz.getName());
    }
    
    public static void registerClass(final Class<? extends ConfigurationSerializable> clazz, final String alias) {
        ConfigurationSerialization.aliases.put(alias, clazz);
    }
    
    public static void unregisterClass(final String alias) {
        ConfigurationSerialization.aliases.remove(alias);
    }
    
    public static void unregisterClass(final Class<? extends ConfigurationSerializable> clazz) {
        while (ConfigurationSerialization.aliases.values().remove(clazz)) {}
    }
    
    public static Class<? extends ConfigurationSerializable> getClassByAlias(final String alias) {
        return ConfigurationSerialization.aliases.get(alias);
    }
    
    public static String getAlias(final Class<? extends ConfigurationSerializable> clazz) {
        final SerializableAs alias = clazz.getAnnotation(SerializableAs.class);
        if (alias != null && alias.value() != null) {
            return alias.value();
        }
        return clazz.getName();
    }
    
    private Method getMethod(final String name, final boolean isStatic) {
        try {
            final Method method = this.clazz.getDeclaredMethod(name, Map.class);
            if (!ConfigurationSerializable.class.isAssignableFrom(method.getReturnType())) {
                return null;
            }
            if (Modifier.isStatic(method.getModifiers()) != isStatic) {
                return null;
            }
            return method;
        }
        catch (final NoSuchMethodException | SecurityException ex) {
            return null;
        }
    }
    
    private ConfigurationSerializable deserializeViaMethod(final Method method, final Map<String, ?> args) {
        try {
            final ConfigurationSerializable result = (ConfigurationSerializable)method.invoke(null, args);
            if (result != null) {
                return result;
            }
            Logger.getLogger(ConfigurationSerialization.class.getName()).log(Level.SEVERE, "Could not call method '" + method + "' of " + this.clazz + " for deserialization: method returned null");
        }
        catch (final Throwable ex) {
            Logger.getLogger(ConfigurationSerialization.class.getName()).log(Level.SEVERE, "Could not call method '" + method.toString() + "' of " + this.clazz + " for deserialization", (ex instanceof InvocationTargetException) ? ex.getCause() : ex);
        }
        return null;
    }
    
    private ConfigurationSerializable deserialize(final Map<String, ?> args) {
        ConfigurationSerializable result = null;
        if (result == null) {
            final Method method = this.getMethod("deserialize", true);
            if (method != null) {
                result = this.deserializeViaMethod(method, args);
            }
        }
        return result;
    }
    
    static {
        aliases = new LinkedHashMap<String, Class<? extends ConfigurationSerializable>>();
    }
}
