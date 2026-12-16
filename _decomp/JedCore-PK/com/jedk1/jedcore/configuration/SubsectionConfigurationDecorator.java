// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.configuration;

import org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Color;
import org.bukkit.inventory.ItemStack;
import org.bukkit.OfflinePlayer;
import org.bukkit.util.Vector;
import org.bukkit.configuration.serialization.ConfigurationSerializable;
import java.util.List;
import org.bukkit.configuration.Configuration;
import java.util.Map;
import java.util.Set;
import org.bukkit.configuration.ConfigurationSection;

public class SubsectionConfigurationDecorator implements ConfigurationSection
{
    private final ConfigurationSection parent;
    private String prefix;
    
    public SubsectionConfigurationDecorator(final ConfigurationSection parent, final String prefix) {
        this.parent = parent;
        this.prefix = prefix;
        if (!this.prefix.endsWith(".")) {
            this.prefix = this.prefix;
        }
    }
    
    public String getPrefix() {
        return this.prefix;
    }
    
    public Set<String> getKeys(final boolean deep) {
        return this.parent.getKeys(deep);
    }
    
    public Map<String, Object> getValues(final boolean deep) {
        return this.parent.getValues(deep);
    }
    
    public boolean contains(final String path) {
        final String newPath = this.getPrefix() + path;
        return this.parent.contains(newPath) || this.parent.contains(path);
    }
    
    public boolean contains(final String path, final boolean ignoreDefault) {
        final String newPath = this.getPrefix() + path;
        return this.parent.contains(newPath, ignoreDefault) || this.parent.contains(path, ignoreDefault);
    }
    
    public boolean isSet(final String path) {
        final String newPath = this.getPrefix() + path;
        return this.parent.isSet(newPath) || this.parent.isSet(path);
    }
    
    public String getCurrentPath() {
        return this.parent.getCurrentPath();
    }
    
    public String getName() {
        return this.parent.getName();
    }
    
    public Configuration getRoot() {
        return this.parent.getRoot();
    }
    
    public ConfigurationSection getParent() {
        return this.parent.getParent();
    }
    
    public Object get(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.get(newPath);
        }
        return this.parent.get(path);
    }
    
    public Object get(final String path, final Object def) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.get(newPath, def);
        }
        return this.parent.get(path, def);
    }
    
    public void set(final String path, final Object value) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            this.parent.set(newPath, value);
            return;
        }
        this.parent.set(path, value);
    }
    
    public ConfigurationSection createSection(final String path) {
        return this.parent.createSection(this.getPrefix() + path);
    }
    
    public ConfigurationSection createSection(final String path, final Map<?, ?> map) {
        return this.parent.createSection(this.getPrefix() + path, (Map)map);
    }
    
    public String getString(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getString(newPath);
        }
        return this.parent.getString(path);
    }
    
    public String getString(final String path, final String def) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getString(newPath, def);
        }
        return this.parent.getString(path, def);
    }
    
    public boolean isString(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.isString(newPath);
        }
        return this.parent.isString(path);
    }
    
    public int getInt(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getInt(newPath);
        }
        return this.parent.getInt(path);
    }
    
    public int getInt(final String path, final int def) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getInt(newPath, def);
        }
        return this.parent.getInt(path, def);
    }
    
    public boolean isInt(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.isInt(newPath);
        }
        return this.parent.isInt(path);
    }
    
    public boolean getBoolean(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getBoolean(newPath);
        }
        return this.parent.getBoolean(path);
    }
    
    public boolean getBoolean(final String path, final boolean def) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getBoolean(newPath, def);
        }
        return this.parent.getBoolean(path, def);
    }
    
    public boolean isBoolean(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.isBoolean(newPath);
        }
        return this.parent.isBoolean(path);
    }
    
    public double getDouble(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getDouble(newPath);
        }
        return this.parent.getDouble(path);
    }
    
    public double getDouble(final String path, final double def) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getDouble(newPath, def);
        }
        return this.parent.getDouble(path, def);
    }
    
    public boolean isDouble(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.isDouble(newPath);
        }
        return this.parent.isDouble(path);
    }
    
    public long getLong(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getLong(newPath);
        }
        return this.parent.getLong(path);
    }
    
    public long getLong(final String path, final long def) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getLong(newPath, def);
        }
        return this.parent.getLong(path, def);
    }
    
    public boolean isLong(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.isLong(newPath);
        }
        return this.parent.isLong(path);
    }
    
    public List<?> getList(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getList(newPath);
        }
        return this.parent.getList(path);
    }
    
    public List<?> getList(final String path, final List<?> def) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getList(newPath, (List)def);
        }
        return this.parent.getList(path, (List)def);
    }
    
    public boolean isList(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.isList(newPath);
        }
        return this.parent.isList(path);
    }
    
    public List<String> getStringList(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getStringList(newPath);
        }
        return this.parent.getStringList(path);
    }
    
    public List<Integer> getIntegerList(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getIntegerList(newPath);
        }
        return this.parent.getIntegerList(path);
    }
    
    public List<Boolean> getBooleanList(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getBooleanList(newPath);
        }
        return this.parent.getBooleanList(path);
    }
    
    public List<Double> getDoubleList(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getDoubleList(newPath);
        }
        return this.parent.getDoubleList(path);
    }
    
    public List<Float> getFloatList(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getFloatList(newPath);
        }
        return this.parent.getFloatList(path);
    }
    
    public List<Long> getLongList(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getLongList(newPath);
        }
        return this.parent.getLongList(path);
    }
    
    public List<Byte> getByteList(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getByteList(newPath);
        }
        return this.parent.getByteList(path);
    }
    
    public List<Character> getCharacterList(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getCharacterList(newPath);
        }
        return this.parent.getCharacterList(path);
    }
    
    public List<Short> getShortList(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getShortList(newPath);
        }
        return this.parent.getShortList(path);
    }
    
    public List<Map<?, ?>> getMapList(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getMapList(newPath);
        }
        return this.parent.getMapList(path);
    }
    
    public <T extends ConfigurationSerializable> T getSerializable(final String path, final Class<T> clazz) {
        return null;
    }
    
    public <T extends ConfigurationSerializable> T getSerializable(final String path, final Class<T> clazz, final T def) {
        return null;
    }
    
    public Vector getVector(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getVector(newPath);
        }
        return this.parent.getVector(path);
    }
    
    public Vector getVector(final String path, final Vector def) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getVector(newPath, def);
        }
        return this.parent.getVector(path, def);
    }
    
    public boolean isVector(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.isVector(newPath);
        }
        return this.parent.isVector(path);
    }
    
    public OfflinePlayer getOfflinePlayer(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getOfflinePlayer(newPath);
        }
        return this.parent.getOfflinePlayer(path);
    }
    
    public OfflinePlayer getOfflinePlayer(final String path, final OfflinePlayer def) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getOfflinePlayer(newPath, def);
        }
        return this.parent.getOfflinePlayer(path, def);
    }
    
    public boolean isOfflinePlayer(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.isOfflinePlayer(newPath);
        }
        return this.parent.isOfflinePlayer(path);
    }
    
    public ItemStack getItemStack(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getItemStack(newPath);
        }
        return this.parent.getItemStack(path);
    }
    
    public ItemStack getItemStack(final String path, final ItemStack def) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getItemStack(newPath, def);
        }
        return this.parent.getItemStack(path, def);
    }
    
    public boolean isItemStack(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.isItemStack(newPath);
        }
        return this.parent.isItemStack(path);
    }
    
    public Color getColor(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getColor(newPath);
        }
        return this.parent.getColor(path);
    }
    
    public Color getColor(final String path, final Color def) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getColor(newPath, def);
        }
        return this.parent.getColor(path, def);
    }
    
    public boolean isColor(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.isColor(newPath);
        }
        return this.parent.isColor(path);
    }
    
    @Nullable
    public Location getLocation(@NotNull final String s) {
        final String newPath = this.getPrefix() + s;
        if (this.parent.contains(newPath)) {
            return this.parent.getLocation(newPath);
        }
        return this.parent.getLocation(s);
    }
    
    @Nullable
    public Location getLocation(@NotNull final String s, @Nullable final Location location) {
        final String newPath = this.getPrefix() + s;
        if (this.parent.contains(newPath)) {
            return this.parent.getLocation(newPath, location);
        }
        return this.parent.getLocation(s, location);
    }
    
    public boolean isLocation(@NotNull final String s) {
        final String newPath = this.getPrefix() + s;
        if (this.parent.contains(newPath)) {
            return this.parent.isLocation(newPath);
        }
        return this.parent.isLocation(s);
    }
    
    @Nullable
    public <T> T getObject(@NotNull final String s, @NotNull final Class<T> aClass) {
        final String newPath = this.getPrefix() + s;
        if (this.parent.contains(newPath)) {
            return (T)this.parent.getObject(newPath, (Class)aClass);
        }
        return (T)this.parent.getObject(s, (Class)aClass);
    }
    
    @Nullable
    public <T> T getObject(@NotNull final String s, @NotNull final Class<T> aClass, @Nullable final T t) {
        final String newPath = this.getPrefix() + s;
        if (this.parent.contains(newPath)) {
            return (T)this.parent.getObject(newPath, (Class)aClass, (Object)t);
        }
        return (T)this.parent.getObject(s, (Class)aClass, (Object)t);
    }
    
    public ConfigurationSection getConfigurationSection(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.getConfigurationSection(newPath);
        }
        return this.parent.getConfigurationSection(path);
    }
    
    public boolean isConfigurationSection(final String path) {
        final String newPath = this.getPrefix() + path;
        if (this.parent.contains(newPath)) {
            return this.parent.isConfigurationSection(newPath);
        }
        return this.parent.isConfigurationSection(path);
    }
    
    public ConfigurationSection getDefaultSection() {
        return this.parent.getDefaultSection();
    }
    
    public void addDefault(final String path, final Object value) {
        this.parent.addDefault(path, value);
    }
}
