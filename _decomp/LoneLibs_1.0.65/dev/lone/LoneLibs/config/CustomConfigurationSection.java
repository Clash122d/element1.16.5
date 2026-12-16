// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs.config;

import java.util.Collection;
import java.util.ArrayList;
import dev.lone.LoneLibs.EnumUtil;
import java.util.function.Consumer;
import org.bukkit.Location;
import org.bukkit.Color;
import org.bukkit.inventory.ItemStack;
import org.bukkit.OfflinePlayer;
import org.bukkit.util.Vector;
import org.bukkit.configuration.serialization.ConfigurationSerializable;
import java.util.List;
import org.bukkit.configuration.Configuration;
import lonelibs.org.jetbrains.annotations.Nullable;
import java.util.Map;
import lonelibs.org.jetbrains.annotations.NotNull;
import java.util.Set;
import org.bukkit.configuration.ConfigurationSection;

public class CustomConfigurationSection
{
    public final ConfigurationSection s;
    
    public CustomConfigurationSection(final ConfigurationSection section) {
        this.s = section;
    }
    
    public CustomConfigurationSection(final ConfigFile config, final String path) {
        this.s = config.getSection(path);
    }
    
    @NotNull
    public Set<String> getKeys(final boolean deep) {
        return this.s.getKeys(deep);
    }
    
    @NotNull
    public Map<String, Object> getValues(final boolean deep) {
        return this.s.getValues(deep);
    }
    
    public boolean contains(@NotNull final String path) {
        return this.s.contains(path);
    }
    
    public boolean contains(@NotNull final String path, final boolean ignoreDefault) {
        return this.s.contains(path, ignoreDefault);
    }
    
    public boolean isSet(@NotNull final String path) {
        return this.s.isSet(path);
    }
    
    @Nullable
    public String getCurrentPath() {
        return this.s.getCurrentPath();
    }
    
    @NotNull
    public String getName() {
        return this.s.getName();
    }
    
    @Nullable
    public Configuration getRoot() {
        return this.s.getRoot();
    }
    
    @Nullable
    public ConfigurationSection getParent() {
        return this.s.getParent();
    }
    
    @Nullable
    public Object get(@NotNull final String path) {
        return this.s.get(path);
    }
    
    @Nullable
    public Object get(@NotNull final String path, @Nullable final Object def) {
        return this.s.get(path, def);
    }
    
    public void set(@NotNull final String path, @Nullable final Object value) {
        this.s.set(path, value);
    }
    
    @NotNull
    public ConfigurationSection createSection(@NotNull final String path) {
        return this.s.createSection(path);
    }
    
    @NotNull
    public ConfigurationSection createSection(@NotNull final String path, @NotNull final Map<?, ?> map) {
        return this.s.createSection(path, (Map)map);
    }
    
    @Nullable
    public String getString(@NotNull final String path) {
        return this.s.getString(path);
    }
    
    @Nullable
    public String getString(@NotNull final String path, @Nullable final String def) {
        return this.s.getString(path, def);
    }
    
    public boolean isString(@NotNull final String path) {
        return this.s.isString(path);
    }
    
    public int getInt(@NotNull final String path) {
        return this.s.getInt(path);
    }
    
    public int getInt(@NotNull final String path, final int def) {
        return this.s.getInt(path, def);
    }
    
    public boolean isInt(@NotNull final String path) {
        return this.s.isInt(path);
    }
    
    public boolean getBoolean(@NotNull final String path) {
        return this.s.getBoolean(path);
    }
    
    public boolean getBoolean(@NotNull final String path, final boolean def) {
        return this.s.getBoolean(path, def);
    }
    
    public boolean isBoolean(@NotNull final String path) {
        return this.s.isBoolean(path);
    }
    
    public double getDouble(@NotNull final String path) {
        return this.s.getDouble(path);
    }
    
    public double getDouble(@NotNull final String path, final double def) {
        return this.s.getDouble(path, def);
    }
    
    public boolean isDouble(@NotNull final String path) {
        return this.s.isDouble(path);
    }
    
    public long getLong(@NotNull final String path) {
        return this.s.getLong(path);
    }
    
    public long getLong(@NotNull final String path, final long def) {
        return this.s.getLong(path, def);
    }
    
    public boolean isLong(@NotNull final String path) {
        return this.s.isLong(path);
    }
    
    @Nullable
    public List<?> getList(@NotNull final String path) {
        return this.s.getList(path);
    }
    
    @Nullable
    public List<?> getList(@NotNull final String path, @Nullable final List<?> def) {
        return this.s.getList(path, (List)def);
    }
    
    public boolean isList(@NotNull final String path) {
        return this.s.isList(path);
    }
    
    @NotNull
    public List<String> getStringList(@NotNull final String path) {
        return this.s.getStringList(path);
    }
    
    @NotNull
    public List<Integer> getIntegerList(@NotNull final String path) {
        return this.s.getIntegerList(path);
    }
    
    @NotNull
    public List<Boolean> getBooleanList(@NotNull final String path) {
        return this.s.getBooleanList(path);
    }
    
    @NotNull
    public List<Double> getDoubleList(@NotNull final String path) {
        return this.s.getDoubleList(path);
    }
    
    @NotNull
    public List<Float> getFloatList(@NotNull final String path) {
        return this.s.getFloatList(path);
    }
    
    @NotNull
    public List<Long> getLongList(@NotNull final String path) {
        return this.s.getLongList(path);
    }
    
    @NotNull
    public List<Byte> getByteList(@NotNull final String path) {
        return this.s.getByteList(path);
    }
    
    @NotNull
    public List<Character> getCharacterList(@NotNull final String path) {
        return this.s.getCharacterList(path);
    }
    
    @NotNull
    public List<Short> getShortList(@NotNull final String path) {
        return this.s.getShortList(path);
    }
    
    @NotNull
    public List<Map<?, ?>> getMapList(@NotNull final String path) {
        return this.s.getMapList(path);
    }
    
    @Nullable
    public <T> T getObject(@NotNull final String path, @NotNull final Class<T> clazz) {
        return (T)this.s.getObject(path, (Class)clazz);
    }
    
    @Nullable
    public <T> T getObject(@NotNull final String path, @NotNull final Class<T> clazz, @Nullable final T def) {
        return (T)this.s.getObject(path, (Class)clazz, (Object)def);
    }
    
    @Nullable
    public <T extends ConfigurationSerializable> T getSerializable(@NotNull final String path, @NotNull final Class<T> clazz) {
        return (T)this.s.getSerializable(path, (Class)clazz);
    }
    
    @Nullable
    public <T extends ConfigurationSerializable> T getSerializable(@NotNull final String path, @NotNull final Class<T> clazz, @Nullable final T def) {
        return (T)this.s.getSerializable(path, (Class)clazz, (ConfigurationSerializable)def);
    }
    
    @Nullable
    public Vector getVector(@NotNull final String path) {
        return this.s.getVector(path);
    }
    
    @Nullable
    public Vector getVector(@NotNull final String path, @Nullable final Vector def) {
        return this.s.getVector(path, def);
    }
    
    public boolean isVector(@NotNull final String path) {
        return this.s.isVector(path);
    }
    
    @Nullable
    public OfflinePlayer getOfflinePlayer(@NotNull final String path) {
        return this.s.getOfflinePlayer(path);
    }
    
    @Nullable
    public OfflinePlayer getOfflinePlayer(@NotNull final String path, @Nullable final OfflinePlayer def) {
        return this.s.getOfflinePlayer(path, def);
    }
    
    public boolean isOfflinePlayer(@NotNull final String path) {
        return this.s.isOfflinePlayer(path);
    }
    
    @Nullable
    public ItemStack getItemStack(@NotNull final String path) {
        return this.s.getItemStack(path);
    }
    
    @Nullable
    public ItemStack getItemStack(@NotNull final String path, @Nullable final ItemStack def) {
        return this.s.getItemStack(path, def);
    }
    
    public boolean isItemStack(@NotNull final String path) {
        return this.s.isItemStack(path);
    }
    
    @Nullable
    public Color getColor(@NotNull final String path) {
        return this.s.getColor(path);
    }
    
    @Nullable
    public Color getColor(@NotNull final String path, @Nullable final Color def) {
        return this.s.getColor(path, def);
    }
    
    public boolean isColor(@NotNull final String path) {
        return this.s.isColor(path);
    }
    
    @Nullable
    public Location getLocation(@NotNull final String path) {
        return this.s.getLocation(path);
    }
    
    @Nullable
    public Location getLocation(@NotNull final String path, @Nullable final Location def) {
        return this.s.getLocation(path, def);
    }
    
    public boolean isLocation(@NotNull final String path) {
        return this.s.isLocation(path);
    }
    
    @Nullable
    public ConfigurationSection getConfigurationSection(@NotNull final String path) {
        return this.s.getConfigurationSection(path);
    }
    
    public boolean isConfigurationSection(@NotNull final String path) {
        return this.s.isConfigurationSection(path);
    }
    
    @Nullable
    public ConfigurationSection getDefaultSection() {
        return this.s.getDefaultSection();
    }
    
    public void addDefault(@NotNull final String path, @Nullable final Object value) {
        this.s.addDefault(path, value);
    }
    
    @NotNull
    public List<String> getComments(@NotNull final String path) {
        return this.s.getComments(path);
    }
    
    @NotNull
    public List<String> getInlineComments(@NotNull final String path) {
        return this.s.getInlineComments(path);
    }
    
    public void setComments(@NotNull final String path, @Nullable final List<String> comments) {
        this.s.setComments(path, (List)comments);
    }
    
    public void setInlineComments(@NotNull final String path, @Nullable final List<String> comments) {
        this.s.setInlineComments(path, (List)comments);
    }
    
    public <T extends Enum<T>> T getEnum(final String path, final Class<T> type) {
        return ConfigFile.getEnum(this.s, path, type, (T)null);
    }
    
    public <T extends Enum<T>> T getEnum(final String path, final Class<T> type, final T defaultValue) {
        return ConfigFile.getEnum(this.s, path, type, defaultValue);
    }
    
    public <T extends Enum<T>> T getEnum(final String path, final Class<T> type, final T defaultValue, final Consumer<String> errorCallback) {
        final String str = this.s.getString(path);
        final T t = (str != null) ? EnumUtil.safeGet(str.toUpperCase(), type, defaultValue) : defaultValue;
        if (t == null) {
            errorCallback.accept(str);
        }
        return t;
    }
    
    public List<String> getKeysList(final String path) {
        return this.getKeysList(path, false);
    }
    
    @NotNull
    public List<String> getKeysList(final String path, final boolean deep) {
        final ConfigurationSection tmp = this.s.getConfigurationSection(path);
        if (tmp == null) {
            return new ArrayList<String>();
        }
        return new ArrayList<String>(tmp.getKeys(deep));
    }
    
    @NotNull
    public List<String> getKeysList(final boolean deep) {
        return new ArrayList<String>(this.s.getKeys(deep));
    }
    
    public boolean hasKey(final String path) {
        return this.s.contains(path);
    }
    
    public Integer getInt(@NotNull final String path, final Integer def) {
        if (this.hasKey(path)) {
            return this.s.getInt(path);
        }
        return def;
    }
    
    public float getFloat(final String path, final float defaultValue) {
        if (this.hasKey(path)) {
            return (float)this.s.getDouble(path);
        }
        return defaultValue;
    }
    
    public float getFloat(final String path) {
        return this.getFloat(path, 0.0f);
    }
    
    public Float getFloat(final String path, final Float defaultValue) {
        if (this.hasKey(path)) {
            return (float)this.s.getDouble(path);
        }
        return defaultValue;
    }
    
    public Boolean getBoolean(final String path, final Boolean defaultValue) {
        if (this.hasKey(path)) {
            return this.s.getBoolean(path);
        }
        return defaultValue;
    }
}
