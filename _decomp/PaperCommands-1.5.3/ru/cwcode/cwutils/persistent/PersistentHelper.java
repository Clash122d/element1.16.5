// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.persistent;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import org.bukkit.plugin.Plugin;
import org.bukkit.NamespacedKey;
import java.util.Set;
import org.bukkit.persistence.PersistentDataHolder;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.persistence.PersistentDataType;
import java.util.Map;
import java.util.logging.Logger;

public class PersistentHelper
{
    private static final Logger log;
    static Map<Class<?>, PersistentDataType<?, ?>> persistentTypes;
    JavaPlugin plugin;
    
    public PersistentHelper(final JavaPlugin plugin) {
        this.plugin = plugin;
    }
    
    public static Set<NamespacedKey> getPersistentDataHolderKeys(final PersistentDataHolder holder) {
        return holder.getPersistentDataContainer().getKeys();
    }
    
    public static boolean hasIntTag(final PersistentDataHolder holder, final NamespacedKey key) {
        return holder.getPersistentDataContainer().has(key, PersistentDataType.INTEGER);
    }
    
    public static void set(final PersistentDataHolder holder, final NamespacedKey key, final int value) {
        holder.getPersistentDataContainer().set(key, PersistentDataType.INTEGER, (Object)value);
    }
    
    public static void incrementInt(final PersistentDataHolder holder, final NamespacedKey key) {
        addIntToIntTag(holder, key, 1);
    }
    
    public static void addIntToIntTag(final PersistentDataHolder holder, final NamespacedKey key, final int value) {
        if (!hasIntTag(holder, key)) {
            set(holder, key, value);
        }
        else {
            set(holder, key, value + get(holder, key, 0));
        }
    }
    
    public static int get(final PersistentDataHolder holder, final NamespacedKey key, final int defaultValue) {
        if (holder == null) {
            return defaultValue;
        }
        return (int)holder.getPersistentDataContainer().getOrDefault(key, PersistentDataType.INTEGER, (Object)defaultValue);
    }
    
    public static void decrementInt(final PersistentDataHolder holder, final NamespacedKey key) {
        addIntToIntTag(holder, key, -1);
    }
    
    public static boolean hasLongTag(final PersistentDataHolder holder, final NamespacedKey key) {
        return holder.getPersistentDataContainer().has(key, PersistentDataType.LONG);
    }
    
    public static void set(final PersistentDataHolder holder, final NamespacedKey key, final long value) {
        holder.getPersistentDataContainer().set(key, PersistentDataType.LONG, (Object)value);
    }
    
    public static void incrementLong(final PersistentDataHolder holder, final NamespacedKey key) {
        addLongToLongTag(holder, key, 1L);
    }
    
    public static void addLongToLongTag(final PersistentDataHolder holder, final NamespacedKey key, final long value) {
        if (!hasIntTag(holder, key)) {
            set(holder, key, value);
        }
        else {
            set(holder, key, value + get(holder, key, 0L));
        }
    }
    
    public static long get(final PersistentDataHolder holder, final NamespacedKey key, final long defaultValue) {
        if (holder == null) {
            return defaultValue;
        }
        return (long)holder.getPersistentDataContainer().getOrDefault(key, PersistentDataType.LONG, (Object)defaultValue);
    }
    
    public static void decrementLong(final PersistentDataHolder holder, final NamespacedKey key) {
        addLongToLongTag(holder, key, -1L);
    }
    
    public static boolean hasStringTag(final PersistentDataHolder holder, final NamespacedKey key) {
        return holder.getPersistentDataContainer().has(key, PersistentDataType.STRING);
    }
    
    public static void set(final PersistentDataHolder holder, final NamespacedKey key, final String value) {
        holder.getPersistentDataContainer().set(key, PersistentDataType.STRING, (Object)value);
    }
    
    public static String get(final PersistentDataHolder holder, final NamespacedKey key, final String defaultValue) {
        if (holder == null) {
            return defaultValue;
        }
        return (String)holder.getPersistentDataContainer().getOrDefault(key, PersistentDataType.STRING, (Object)defaultValue);
    }
    
    public static void set(final PersistentDataHolder holder, final NamespacedKey key, final double value) {
        holder.getPersistentDataContainer().set(key, PersistentDataType.DOUBLE, (Object)value);
    }
    
    public static double get(final PersistentDataHolder holder, final NamespacedKey key, final double defaultValue) {
        if (holder == null) {
            return defaultValue;
        }
        return (double)holder.getPersistentDataContainer().getOrDefault(key, PersistentDataType.DOUBLE, (Object)defaultValue);
    }
    
    public static void set(final PersistentDataHolder holder, final NamespacedKey key, final byte[] value) {
        holder.getPersistentDataContainer().set(key, PersistentDataType.BYTE_ARRAY, (Object)value);
    }
    
    public static byte[] get(final PersistentDataHolder holder, final NamespacedKey key, final byte[] defaultValue) {
        if (holder == null) {
            return defaultValue;
        }
        return (byte[])holder.getPersistentDataContainer().getOrDefault(key, PersistentDataType.BYTE_ARRAY, (Object)defaultValue);
    }
    
    public static boolean hasDoubleTag(final PersistentDataHolder holder, final NamespacedKey key) {
        return holder.getPersistentDataContainer().has(key, PersistentDataType.DOUBLE);
    }
    
    public static boolean hasByteArrTag(final PersistentDataHolder holder, final NamespacedKey key) {
        return holder.getPersistentDataContainer().has(key, PersistentDataType.BYTE_ARRAY);
    }
    
    public boolean hasIntTag(final PersistentDataHolder holder, final String key) {
        return hasIntTag(holder, new NamespacedKey((Plugin)this.plugin, key));
    }
    
    public void set(final PersistentDataHolder holder, final String key, final int value) {
        set(holder, new NamespacedKey((Plugin)this.plugin, key), value);
    }
    
    public void incrementInt(final PersistentDataHolder holder, final String key) {
        incrementInt(holder, new NamespacedKey((Plugin)this.plugin, key));
    }
    
    public void decrementInt(final PersistentDataHolder holder, final String key) {
        decrementInt(holder, new NamespacedKey((Plugin)this.plugin, key));
    }
    
    public int get(final PersistentDataHolder holder, final String key, final int defaultValue) {
        return get(holder, new NamespacedKey((Plugin)this.plugin, key), defaultValue);
    }
    
    public void addIntToIntTag(final PersistentDataHolder holder, final String key, final int value) {
        addIntToIntTag(holder, new NamespacedKey((Plugin)this.plugin, key), value);
    }
    
    public boolean hasStringTag(final PersistentDataHolder holder, final String key) {
        return hasStringTag(holder, new NamespacedKey((Plugin)this.plugin, key));
    }
    
    public void set(final PersistentDataHolder holder, final String key, final String value) {
        set(holder, new NamespacedKey((Plugin)this.plugin, key), value);
    }
    
    public String get(final PersistentDataHolder holder, final String key, final String defaultValue) {
        return get(holder, new NamespacedKey((Plugin)this.plugin, key), defaultValue);
    }
    
    public boolean hasDoubleTag(final PersistentDataHolder holder, final String key) {
        return hasStringTag(holder, new NamespacedKey((Plugin)this.plugin, key));
    }
    
    public void set(final PersistentDataHolder holder, final String key, final double value) {
        set(holder, new NamespacedKey((Plugin)this.plugin, key), value);
    }
    
    public double get(final PersistentDataHolder holder, final String key, final double defaultValue) {
        return get(holder, new NamespacedKey((Plugin)this.plugin, key), defaultValue);
    }
    
    public void set(final PersistentDataHolder holder, final String key, final byte[] value) {
        set(holder, new NamespacedKey((Plugin)this.plugin, key), value);
    }
    
    public boolean hasByteArrTag(final PersistentDataHolder holder, final String key) {
        return hasStringTag(holder, new NamespacedKey((Plugin)this.plugin, key));
    }
    
    public byte[] get(final PersistentDataHolder holder, final String key, final byte[] defaultValue) {
        return get(holder, new NamespacedKey((Plugin)this.plugin, key), defaultValue);
    }
    
    public static PersistentDataType<?, ?> detectType(final Object typeFor) {
        return PersistentHelper.persistentTypes.get(typeFor.getClass());
    }
    
    static {
        log = Logger.getLogger(PersistentHelper.class.getName());
        PersistentHelper.persistentTypes = new HashMap<Class<?>, PersistentDataType<?, ?>>();
        for (final Field field : PersistentDataType.class.getDeclaredFields()) {
            if (Modifier.isStatic(field.getModifiers())) {
                if (Modifier.isPublic(field.getModifiers())) {
                    if (field.getType().isAssignableFrom(PersistentDataType.PrimitivePersistentDataType.class)) {
                        try {
                            final PersistentDataType.PrimitivePersistentDataType<?> type = (PersistentDataType.PrimitivePersistentDataType<?>)field.get(null);
                            PersistentHelper.persistentTypes.put(type.getPrimitiveType(), (PersistentDataType<?, ?>)type);
                        }
                        catch (final IllegalAccessException ex) {}
                    }
                }
            }
        }
    }
}
