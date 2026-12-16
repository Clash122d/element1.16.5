// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.items;

import org.bukkit.plugin.Plugin;
import org.bukkit.persistence.PersistentDataHolder;
import java.util.Set;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

@Deprecated(forRemoval = true)
public class ItemTagHelper
{
    JavaPlugin plugin;
    
    public ItemTagHelper(final JavaPlugin plugin) {
        this.plugin = plugin;
    }
    
    public static boolean hasDoubleTag(final ItemMeta meta, final NamespacedKey key) {
        return meta.getPersistentDataContainer().has(key, PersistentDataType.DOUBLE);
    }
    
    public static boolean hasByteArrTag(final ItemMeta meta, final NamespacedKey key) {
        return meta.getPersistentDataContainer().has(key, PersistentDataType.BYTE_ARRAY);
    }
    
    public static Set<NamespacedKey> getItemMetaKeys(final ItemMeta meta) {
        return meta.getPersistentDataContainer().getKeys();
    }
    
    public static boolean hasDoubleTag(final PersistentDataHolder meta, final NamespacedKey key) {
        return meta.getPersistentDataContainer().has(key, PersistentDataType.DOUBLE);
    }
    
    public static boolean hasByteArrTag(final PersistentDataHolder meta, final NamespacedKey key) {
        return meta.getPersistentDataContainer().has(key, PersistentDataType.BYTE_ARRAY);
    }
    
    public static Set<NamespacedKey> getPersistentDataHolderKeys(final PersistentDataHolder meta) {
        return meta.getPersistentDataContainer().getKeys();
    }
    
    public static boolean hasIntTag(final ItemMeta meta, final NamespacedKey key) {
        return meta.getPersistentDataContainer().has(key, PersistentDataType.INTEGER);
    }
    
    public static void set(final ItemMeta meta, final NamespacedKey key, final int value) {
        meta.getPersistentDataContainer().set(key, PersistentDataType.INTEGER, (Object)value);
    }
    
    public static void incrementInt(final ItemMeta meta, final NamespacedKey key) {
        addIntToIntTag(meta, key, 1);
    }
    
    public static void addIntToIntTag(final ItemMeta meta, final NamespacedKey key, final int value) {
        if (!hasIntTag(meta, key)) {
            set(meta, key, value);
        }
        else {
            set(meta, key, value + get(meta, key, 0));
        }
    }
    
    public static int get(final ItemMeta meta, final NamespacedKey key, final int defaultValue) {
        if (meta == null) {
            return defaultValue;
        }
        return (int)meta.getPersistentDataContainer().getOrDefault(key, PersistentDataType.INTEGER, (Object)defaultValue);
    }
    
    public static void decrementInt(final ItemMeta meta, final NamespacedKey key) {
        addIntToIntTag(meta, key, -1);
    }
    
    public static boolean hasStringTag(final ItemMeta meta, final NamespacedKey key) {
        return meta.getPersistentDataContainer().has(key, PersistentDataType.STRING);
    }
    
    public static void set(final ItemMeta meta, final NamespacedKey key, final String value) {
        meta.getPersistentDataContainer().set(key, PersistentDataType.STRING, (Object)value);
    }
    
    public static String get(final ItemMeta meta, final NamespacedKey key, final String defaultValue) {
        if (meta == null) {
            return defaultValue;
        }
        return (String)meta.getPersistentDataContainer().getOrDefault(key, PersistentDataType.STRING, (Object)defaultValue);
    }
    
    public static void set(final ItemMeta meta, final NamespacedKey key, final byte[] value) {
        meta.getPersistentDataContainer().set(key, PersistentDataType.BYTE_ARRAY, (Object)value);
    }
    
    public static byte[] get(final ItemMeta meta, final NamespacedKey key, final byte[] defaultValue) {
        if (meta == null) {
            return defaultValue;
        }
        return (byte[])meta.getPersistentDataContainer().getOrDefault(key, PersistentDataType.BYTE_ARRAY, (Object)defaultValue);
    }
    
    public static void set(final ItemMeta meta, final NamespacedKey key, final double value) {
        meta.getPersistentDataContainer().set(key, PersistentDataType.DOUBLE, (Object)value);
    }
    
    public static double get(final ItemMeta meta, final NamespacedKey key, final double defaultValue) {
        if (meta == null) {
            return defaultValue;
        }
        return (double)meta.getPersistentDataContainer().getOrDefault(key, PersistentDataType.DOUBLE, (Object)defaultValue);
    }
    
    public static boolean hasIntTag(final PersistentDataHolder meta, final NamespacedKey key) {
        return meta.getPersistentDataContainer().has(key, PersistentDataType.INTEGER);
    }
    
    public static void set(final PersistentDataHolder meta, final NamespacedKey key, final int value) {
        meta.getPersistentDataContainer().set(key, PersistentDataType.INTEGER, (Object)value);
    }
    
    public static void incrementInt(final PersistentDataHolder meta, final NamespacedKey key) {
        addIntToIntTag(meta, key, 1);
    }
    
    public static void addIntToIntTag(final PersistentDataHolder meta, final NamespacedKey key, final int value) {
        if (!hasIntTag(meta, key)) {
            set(meta, key, value);
        }
        else {
            set(meta, key, value + get(meta, key, 0));
        }
    }
    
    public static int get(final PersistentDataHolder meta, final NamespacedKey key, final int defaultValue) {
        if (meta == null) {
            return defaultValue;
        }
        return (int)meta.getPersistentDataContainer().getOrDefault(key, PersistentDataType.INTEGER, (Object)defaultValue);
    }
    
    public static void decrementInt(final PersistentDataHolder meta, final NamespacedKey key) {
        addIntToIntTag(meta, key, -1);
    }
    
    public static boolean hasStringTag(final PersistentDataHolder meta, final NamespacedKey key) {
        return meta.getPersistentDataContainer().has(key, PersistentDataType.STRING);
    }
    
    public static void set(final PersistentDataHolder meta, final NamespacedKey key, final String value) {
        meta.getPersistentDataContainer().set(key, PersistentDataType.STRING, (Object)value);
    }
    
    public static String get(final PersistentDataHolder meta, final NamespacedKey key, final String defaultValue) {
        if (meta == null) {
            return defaultValue;
        }
        return (String)meta.getPersistentDataContainer().getOrDefault(key, PersistentDataType.STRING, (Object)defaultValue);
    }
    
    public static void set(final PersistentDataHolder meta, final NamespacedKey key, final byte[] value) {
        meta.getPersistentDataContainer().set(key, PersistentDataType.BYTE_ARRAY, (Object)value);
    }
    
    public static byte[] get(final PersistentDataHolder meta, final NamespacedKey key, final byte[] defaultValue) {
        if (meta == null) {
            return defaultValue;
        }
        return (byte[])meta.getPersistentDataContainer().getOrDefault(key, PersistentDataType.BYTE_ARRAY, (Object)defaultValue);
    }
    
    public static void set(final PersistentDataHolder meta, final NamespacedKey key, final double value) {
        meta.getPersistentDataContainer().set(key, PersistentDataType.DOUBLE, (Object)value);
    }
    
    public static double get(final PersistentDataHolder meta, final NamespacedKey key, final double defaultValue) {
        if (meta == null) {
            return defaultValue;
        }
        return (double)meta.getPersistentDataContainer().getOrDefault(key, PersistentDataType.DOUBLE, (Object)defaultValue);
    }
    
    public boolean hasIntTag(final ItemMeta meta, final String key) {
        return hasIntTag(meta, new NamespacedKey((Plugin)this.plugin, key));
    }
    
    public void set(final ItemMeta meta, final String key, final int value) {
        set(meta, new NamespacedKey((Plugin)this.plugin, key), value);
    }
    
    public void incrementInt(final ItemMeta meta, final String key) {
        incrementInt(meta, new NamespacedKey((Plugin)this.plugin, key));
    }
    
    public void decrementInt(final ItemMeta meta, final String key) {
        decrementInt(meta, new NamespacedKey((Plugin)this.plugin, key));
    }
    
    public void addIntToIntTag(final ItemMeta meta, final String key, final int value) {
        addIntToIntTag(meta, new NamespacedKey((Plugin)this.plugin, key), value);
    }
    
    public boolean hasStringTag(final ItemMeta meta, final String key) {
        return hasStringTag(meta, new NamespacedKey((Plugin)this.plugin, key));
    }
    
    public void set(final ItemMeta meta, final String key, final String value) {
        set(meta, new NamespacedKey((Plugin)this.plugin, key), value);
    }
    
    public String get(final ItemMeta meta, final String key, final String defaultValue) {
        return get(meta, new NamespacedKey((Plugin)this.plugin, key), defaultValue);
    }
    
    public boolean hasDoubleTag(final ItemMeta meta, final String key) {
        return hasStringTag(meta, new NamespacedKey((Plugin)this.plugin, key));
    }
    
    public boolean hasByteArrTag(final ItemMeta meta, final String key) {
        return hasStringTag(meta, new NamespacedKey((Plugin)this.plugin, key));
    }
    
    public void set(final ItemMeta meta, final String key, final byte[] value) {
        set(meta, new NamespacedKey((Plugin)this.plugin, key), value);
    }
    
    public byte[] get(final ItemMeta meta, final String key, final byte[] defaultValue) {
        return get(meta, new NamespacedKey((Plugin)this.plugin, key), defaultValue);
    }
    
    public int get(final ItemMeta meta, final String key, final int defaultValue) {
        return get(meta, new NamespacedKey((Plugin)this.plugin, key), defaultValue);
    }
    
    public void set(final ItemMeta meta, final String key, final double value) {
        set(meta, new NamespacedKey((Plugin)this.plugin, key), value);
    }
    
    public double get(final ItemMeta meta, final String key, final double defaultValue) {
        return get(meta, new NamespacedKey((Plugin)this.plugin, key), defaultValue);
    }
    
    public boolean hasIntTag(final PersistentDataHolder meta, final String key) {
        return hasIntTag(meta, new NamespacedKey((Plugin)this.plugin, key));
    }
    
    public void set(final PersistentDataHolder meta, final String key, final int value) {
        set(meta, new NamespacedKey((Plugin)this.plugin, key), value);
    }
    
    public void incrementInt(final PersistentDataHolder meta, final String key) {
        incrementInt(meta, new NamespacedKey((Plugin)this.plugin, key));
    }
    
    public void decrementInt(final PersistentDataHolder meta, final String key) {
        decrementInt(meta, new NamespacedKey((Plugin)this.plugin, key));
    }
    
    public void addIntToIntTag(final PersistentDataHolder meta, final String key, final int value) {
        addIntToIntTag(meta, new NamespacedKey((Plugin)this.plugin, key), value);
    }
    
    public boolean hasStringTag(final PersistentDataHolder meta, final String key) {
        return hasStringTag(meta, new NamespacedKey((Plugin)this.plugin, key));
    }
    
    public void set(final PersistentDataHolder meta, final String key, final String value) {
        set(meta, new NamespacedKey((Plugin)this.plugin, key), value);
    }
    
    public String get(final PersistentDataHolder meta, final String key, final String defaultValue) {
        return get(meta, new NamespacedKey((Plugin)this.plugin, key), defaultValue);
    }
    
    public boolean hasDoubleTag(final PersistentDataHolder meta, final String key) {
        return hasStringTag(meta, new NamespacedKey((Plugin)this.plugin, key));
    }
    
    public boolean hasByteArrTag(final PersistentDataHolder meta, final String key) {
        return hasStringTag(meta, new NamespacedKey((Plugin)this.plugin, key));
    }
    
    public void set(final PersistentDataHolder meta, final String key, final byte[] value) {
        set(meta, new NamespacedKey((Plugin)this.plugin, key), value);
    }
    
    public byte[] get(final PersistentDataHolder meta, final String key, final byte[] defaultValue) {
        return get(meta, new NamespacedKey((Plugin)this.plugin, key), defaultValue);
    }
    
    public int get(final PersistentDataHolder meta, final String key, final int defaultValue) {
        return get(meta, new NamespacedKey((Plugin)this.plugin, key), defaultValue);
    }
    
    public void set(final PersistentDataHolder meta, final String key, final double value) {
        set(meta, new NamespacedKey((Plugin)this.plugin, key), value);
    }
    
    public double get(final PersistentDataHolder meta, final String key, final double defaultValue) {
        return get(meta, new NamespacedKey((Plugin)this.plugin, key), defaultValue);
    }
}
