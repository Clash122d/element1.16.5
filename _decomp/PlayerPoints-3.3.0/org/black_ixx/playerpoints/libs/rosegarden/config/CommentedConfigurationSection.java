// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.config;

import org.bukkit.Location;
import org.bukkit.Color;
import org.bukkit.inventory.ItemStack;
import org.bukkit.OfflinePlayer;
import org.bukkit.util.Vector;
import org.bukkit.configuration.serialization.ConfigurationSerializable;
import java.util.List;
import org.bukkit.configuration.Configuration;
import java.util.Map;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import org.bukkit.configuration.ConfigurationSection;

public class CommentedConfigurationSection implements ConfigurationSection
{
    private final AtomicInteger commentsCounter;
    protected ConfigurationSection config;
    
    public CommentedConfigurationSection(final ConfigurationSection configuration, final AtomicInteger commentsCounter) {
        this.config = configuration;
        this.commentsCounter = commentsCounter;
    }
    
    public void set(final String path, final Object value, final String... comments) {
        this.addPathedComments(path, comments);
        this.set(path, value);
    }
    
    public void addComments(final String... comments) {
        for (final String comment : comments) {
            this.set("_COMMENT_" + this.commentsCounter.getAndIncrement(), " " + comment);
        }
    }
    
    public void addPathedComments(final String path, final String... comments) {
        if (!this.contains(path)) {
            final int subpathIndex = path.lastIndexOf(46);
            final String subpath = (subpathIndex == -1) ? "" : (path.substring(0, subpathIndex) + '.');
            for (final String comment : comments) {
                this.set(subpath + "_COMMENT_" + this.commentsCounter.getAndIncrement(), " " + comment);
            }
        }
    }
    
    public Boolean getDefaultedBoolean(final String path) {
        if (this.isBoolean(path)) {
            return this.getBoolean(path);
        }
        if (this.isString(path)) {
            final String stringValue = this.getString(path);
            if (stringValue != null && stringValue.equalsIgnoreCase("default")) {
                return null;
            }
        }
        return null;
    }
    
    public Boolean getDefaultedBoolean(final String path, final Boolean def) {
        final Object value = this.get(path);
        if (value instanceof Boolean) {
            return (Boolean)value;
        }
        if (value instanceof String) {
            final String stringValue = (String)value;
            if (stringValue.equalsIgnoreCase("default")) {
                return null;
            }
        }
        if (value == null) {
            return def;
        }
        return null;
    }
    
    public Set<String> getKeys(final boolean b) {
        final Set<String> keys = new LinkedHashSet<String>(this.config.getKeys(b));
        keys.removeIf(x -> x.startsWith("_COMMENT_"));
        return keys;
    }
    
    public Map<String, Object> getValues(final boolean b) {
        return this.config.getValues(b);
    }
    
    public boolean contains(final String s) {
        return this.config.contains(s);
    }
    
    public boolean contains(final String s, final boolean b) {
        return this.config.contains(s, b);
    }
    
    public boolean isSet(final String s) {
        return this.config.isSet(s);
    }
    
    public String getCurrentPath() {
        return this.config.getCurrentPath();
    }
    
    public String getName() {
        return this.config.getName();
    }
    
    public Configuration getRoot() {
        return this.config.getRoot();
    }
    
    public ConfigurationSection getParent() {
        return this.config.getParent();
    }
    
    public Object get(final String s) {
        return this.config.get(s);
    }
    
    public Object get(final String s, final Object o) {
        return this.config.get(s, o);
    }
    
    public void set(final String s, final Object o) {
        this.config.set(s, o);
    }
    
    public CommentedConfigurationSection createSection(final String s) {
        return new CommentedConfigurationSection(this.config.createSection(s), this.commentsCounter);
    }
    
    public CommentedConfigurationSection createSection(final String s, final Map<?, ?> map) {
        return new CommentedConfigurationSection(this.config.createSection(s, (Map)map), this.commentsCounter);
    }
    
    public String getString(final String s) {
        return this.config.getString(s);
    }
    
    public String getString(final String s, final String s1) {
        return this.config.getString(s, s1);
    }
    
    public boolean isString(final String s) {
        return this.config.isString(s);
    }
    
    public int getInt(final String s) {
        return this.config.getInt(s);
    }
    
    public int getInt(final String s, final int i) {
        return this.config.getInt(s, i);
    }
    
    public boolean isInt(final String s) {
        return this.config.isInt(s);
    }
    
    public boolean getBoolean(final String s) {
        return this.config.getBoolean(s);
    }
    
    public boolean getBoolean(final String s, final boolean b) {
        return this.config.getBoolean(s, b);
    }
    
    public boolean isBoolean(final String s) {
        return this.config.isBoolean(s);
    }
    
    public double getDouble(final String s) {
        return this.config.getDouble(s);
    }
    
    public double getDouble(final String s, final double v) {
        return this.config.getDouble(s, v);
    }
    
    public boolean isDouble(final String s) {
        return this.config.isDouble(s);
    }
    
    public long getLong(final String s) {
        return this.config.getLong(s);
    }
    
    public long getLong(final String s, final long l) {
        return this.config.getLong(s, l);
    }
    
    public boolean isLong(final String s) {
        return this.config.isLong(s);
    }
    
    public List<?> getList(final String s) {
        return this.config.getList(s);
    }
    
    public List<?> getList(final String s, final List<?> list) {
        return this.config.getList(s, (List)list);
    }
    
    public boolean isList(final String s) {
        return this.config.isList(s);
    }
    
    public List<String> getStringList(final String s) {
        return this.config.getStringList(s);
    }
    
    public List<Integer> getIntegerList(final String s) {
        return this.config.getIntegerList(s);
    }
    
    public List<Boolean> getBooleanList(final String s) {
        return this.config.getBooleanList(s);
    }
    
    public List<Double> getDoubleList(final String s) {
        return this.config.getDoubleList(s);
    }
    
    public List<Float> getFloatList(final String s) {
        return this.config.getFloatList(s);
    }
    
    public List<Long> getLongList(final String s) {
        return this.config.getLongList(s);
    }
    
    public List<Byte> getByteList(final String s) {
        return this.config.getByteList(s);
    }
    
    public List<Character> getCharacterList(final String s) {
        return this.config.getCharacterList(s);
    }
    
    public List<Short> getShortList(final String s) {
        return this.config.getShortList(s);
    }
    
    public List<Map<?, ?>> getMapList(final String s) {
        return this.config.getMapList(s);
    }
    
    public <T> T getObject(final String s, final Class<T> aClass) {
        return (T)this.config.getObject(s, (Class)aClass);
    }
    
    public <T> T getObject(final String s, final Class<T> aClass, final T t) {
        return (T)this.config.getObject(s, (Class)aClass, (Object)t);
    }
    
    public <T extends ConfigurationSerializable> T getSerializable(final String s, final Class<T> aClass) {
        return (T)this.config.getSerializable(s, (Class)aClass);
    }
    
    public <T extends ConfigurationSerializable> T getSerializable(final String s, final Class<T> aClass, final T t) {
        return (T)this.config.getSerializable(s, (Class)aClass, (ConfigurationSerializable)t);
    }
    
    public Vector getVector(final String s) {
        return this.config.getVector(s);
    }
    
    public Vector getVector(final String s, final Vector vector) {
        return this.config.getVector(s, vector);
    }
    
    public boolean isVector(final String s) {
        return this.config.isVector(s);
    }
    
    public OfflinePlayer getOfflinePlayer(final String s) {
        return this.config.getOfflinePlayer(s);
    }
    
    public OfflinePlayer getOfflinePlayer(final String s, final OfflinePlayer offlinePlayer) {
        return this.config.getOfflinePlayer(s, offlinePlayer);
    }
    
    public boolean isOfflinePlayer(final String s) {
        return this.config.isOfflinePlayer(s);
    }
    
    public ItemStack getItemStack(final String s) {
        return this.config.getItemStack(s);
    }
    
    public ItemStack getItemStack(final String s, final ItemStack itemStack) {
        return this.config.getItemStack(s, itemStack);
    }
    
    public boolean isItemStack(final String s) {
        return this.config.isItemStack(s);
    }
    
    public Color getColor(final String s) {
        return this.config.getColor(s);
    }
    
    public Color getColor(final String s, final Color color) {
        return this.config.getColor(s, color);
    }
    
    public boolean isColor(final String s) {
        return this.config.isColor(s);
    }
    
    public Location getLocation(final String path) {
        return this.getSerializable(path, Location.class);
    }
    
    public Location getLocation(final String path, final Location def) {
        return this.getSerializable(path, Location.class, def);
    }
    
    public boolean isLocation(final String path) {
        return this.getSerializable(path, Location.class) != null;
    }
    
    public CommentedConfigurationSection getConfigurationSection(final String s) {
        final ConfigurationSection section = this.config.getConfigurationSection(s);
        if (section == null) {
            return null;
        }
        return new CommentedConfigurationSection(section, this.commentsCounter);
    }
    
    public boolean isConfigurationSection(final String s) {
        return this.config.isConfigurationSection(s);
    }
    
    public CommentedConfigurationSection getDefaultSection() {
        return new CommentedConfigurationSection(this.config.getDefaultSection(), this.commentsCounter);
    }
    
    public void addDefault(final String s, final Object o) {
        this.config.addDefault(s, o);
    }
    
    public List<String> getComments(final String path) {
        throw new IllegalStateException("CommentedConfigurationSection does not support Spigot-API comment methods.");
    }
    
    public List<String> getInlineComments(final String path) {
        throw new IllegalStateException("CommentedConfigurationSection does not support Spigot-API comment methods.");
    }
    
    public void setComments(final String path, final List<String> comments) {
        throw new IllegalStateException("CommentedConfigurationSection does not support Spigot-API comment methods.");
    }
    
    public void setInlineComments(final String path, final List<String> comments) {
        throw new IllegalStateException("CommentedConfigurationSection does not support Spigot-API comment methods.");
    }
}
