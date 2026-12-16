// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config;

import java.util.List;
import java.util.Iterator;
import java.util.Map;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.InvalidConfigValueException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.MissingConfigValueException;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.util.LinkedHashMap;

public class ConfigSection extends BaseConfigSection
{
    public ConfigSection() {
        super(new LinkedHashMap<String, Object>());
    }
    
    protected ConfigSection(final LinkedHashMap<String, Object> rawValues) {
        super(rawValues);
    }
    
    public ConfigValue get(final String path) {
        return this.get(ConfigPath.dotDelimited(path));
    }
    
    public <T> T get(final String path, @NotNull final ConfigType<T> configType) {
        return (T)this.get(ConfigPath.dotDelimited(path), configType);
    }
    
    public <T> T getOrDefault(final String path, @NotNull final ConfigType<T> configType, @Nullable final T defaultValue) {
        return (T)this.getOrDefault(ConfigPath.dotDelimited(path), (ConfigType)configType, (Object)defaultValue);
    }
    
    public <T> T getRequired(final String path, @NotNull final ConfigType<T> configType) throws MissingConfigValueException, InvalidConfigValueException {
        return (T)this.getRequired(ConfigPath.dotDelimited(path), configType);
    }
    
    public void set(final String path, @NotNull final ConfigValue configValue) {
        this.set(ConfigPath.dotDelimited(path), configValue);
    }
    
    public <T> void set(final String path, @NotNull final ConfigType<T> configType, @Nullable final T value) {
        this.set(ConfigPath.dotDelimited(path), (ConfigType)configType, (Object)value);
    }
    
    public boolean contains(final String path) {
        return this.contains(ConfigPath.dotDelimited(path));
    }
    
    public void remove(final String path) {
        this.remove(ConfigPath.dotDelimited(path));
    }
    
    public Map<ConfigPath, ConfigValue> toMap() {
        final Map<ConfigPath, ConfigValue> map = new LinkedHashMap<ConfigPath, ConfigValue>();
        for (final Map.Entry<String, Object> entry : this.getRawValues().entrySet()) {
            final ConfigPath path = ConfigPath.literal(entry.getKey());
            final ConfigValue value = ConfigValue.wrapRawValue(path, entry.getValue());
            map.put(path, value);
        }
        return map;
    }
    
    public <T> Map<ConfigPath, T> toMap(final ConfigType<T> valueTypeFilter) {
        final Map<ConfigPath, T> map = new LinkedHashMap<ConfigPath, T>();
        for (final Map.Entry<String, Object> entry : this.getRawValues().entrySet()) {
            final ConfigPath path = ConfigPath.literal(entry.getKey());
            final T value = valueTypeFilter.fromRawValueOrNull(entry.getValue());
            if (value != null) {
                map.put(path, value);
            }
        }
        return map;
    }
    
    public ConfigSection getOrCreateSection(final String path) {
        final ConfigPath configPath = ConfigPath.dotDelimited(path);
        ConfigSection section = this.getConfigSection(configPath);
        if (section == null) {
            section = new ConfigSection();
            this.setConfigSection(configPath, section);
        }
        return section;
    }
    
    public String getString(final ConfigPath path) {
        return (String)this.getOrDefault(path, (ConfigType)ConfigType.STRING, (Object)null);
    }
    
    public String getString(final String path) {
        return this.getString(ConfigPath.dotDelimited(path));
    }
    
    public String getString(final ConfigPath path, final String defaultValue) {
        return (String)this.getOrDefault(path, (ConfigType)ConfigType.STRING, (Object)defaultValue);
    }
    
    public String getString(final String path, final String defaultValue) {
        return this.getString(ConfigPath.dotDelimited(path), defaultValue);
    }
    
    public String getRequiredString(final ConfigPath path) throws MissingConfigValueException, InvalidConfigValueException {
        return (String)this.getRequired(path, ConfigType.STRING);
    }
    
    public String getRequiredString(final String path) throws MissingConfigValueException, InvalidConfigValueException {
        return this.getRequiredString(ConfigPath.dotDelimited(path));
    }
    
    public void setString(final ConfigPath path, final String value) {
        this.set(path, (ConfigType)ConfigType.STRING, (Object)value);
    }
    
    public void setString(final String path, final String value) {
        this.setString(ConfigPath.dotDelimited(path), value);
    }
    
    public boolean getBoolean(final ConfigPath path) {
        return (boolean)this.getOrDefault(path, (ConfigType)ConfigType.BOOLEAN, (Object)false);
    }
    
    public boolean getBoolean(final String path) {
        return this.getBoolean(ConfigPath.dotDelimited(path));
    }
    
    public boolean getBoolean(final ConfigPath path, final boolean defaultValue) {
        return (boolean)this.getOrDefault(path, (ConfigType)ConfigType.BOOLEAN, (Object)defaultValue);
    }
    
    public boolean getBoolean(final String path, final boolean defaultValue) {
        return this.getBoolean(ConfigPath.dotDelimited(path), defaultValue);
    }
    
    public boolean getRequiredBoolean(final ConfigPath path) throws MissingConfigValueException, InvalidConfigValueException {
        return (boolean)this.getRequired(path, ConfigType.BOOLEAN);
    }
    
    public boolean getRequiredBoolean(final String path) throws MissingConfigValueException, InvalidConfigValueException {
        return this.getRequiredBoolean(ConfigPath.dotDelimited(path));
    }
    
    public void setBoolean(final ConfigPath path, final boolean value) {
        this.set(path, (ConfigType)ConfigType.BOOLEAN, (Object)value);
    }
    
    public void setBoolean(final String path, final boolean value) {
        this.setBoolean(ConfigPath.dotDelimited(path), value);
    }
    
    public int getInt(final ConfigPath path) {
        return (int)this.getOrDefault(path, (ConfigType)ConfigType.INTEGER, (Object)0);
    }
    
    public int getInt(final String path) {
        return this.getInt(ConfigPath.dotDelimited(path));
    }
    
    public int getInt(final ConfigPath path, final int defaultValue) {
        return (int)this.getOrDefault(path, (ConfigType)ConfigType.INTEGER, (Object)defaultValue);
    }
    
    public int getInt(final String path, final int defaultValue) {
        return this.getInt(ConfigPath.dotDelimited(path), defaultValue);
    }
    
    public int getRequiredInt(final ConfigPath path) throws MissingConfigValueException, InvalidConfigValueException {
        return (int)this.getRequired(path, ConfigType.INTEGER);
    }
    
    public int getRequiredInt(final String path) throws MissingConfigValueException, InvalidConfigValueException {
        return this.getRequiredInt(ConfigPath.dotDelimited(path));
    }
    
    public void setInt(final ConfigPath path, final int value) {
        this.set(path, (ConfigType)ConfigType.INTEGER, (Object)value);
    }
    
    public void setInt(final String path, final int value) {
        this.setInt(ConfigPath.dotDelimited(path), value);
    }
    
    public double getDouble(final ConfigPath path) {
        return (double)this.getOrDefault(path, (ConfigType)ConfigType.DOUBLE, (Object)0.0);
    }
    
    public double getDouble(final String path) {
        return this.getDouble(ConfigPath.dotDelimited(path));
    }
    
    public double getDouble(final ConfigPath path, final double defaultValue) {
        return (double)this.getOrDefault(path, (ConfigType)ConfigType.DOUBLE, (Object)defaultValue);
    }
    
    public double getDouble(final String path, final double defaultValue) {
        return this.getDouble(ConfigPath.dotDelimited(path), defaultValue);
    }
    
    public double getRequiredDouble(final ConfigPath path) throws MissingConfigValueException, InvalidConfigValueException {
        return (double)this.getRequired(path, ConfigType.DOUBLE);
    }
    
    public double getRequiredDouble(final String path) throws MissingConfigValueException, InvalidConfigValueException {
        return this.getRequiredDouble(ConfigPath.dotDelimited(path));
    }
    
    public void setDouble(final ConfigPath path, final double value) {
        this.set(path, (ConfigType)ConfigType.DOUBLE, (Object)value);
    }
    
    public void setDouble(final String path, final double value) {
        this.setDouble(ConfigPath.dotDelimited(path), value);
    }
    
    public ConfigSection getConfigSection(final ConfigPath path) {
        return (ConfigSection)this.getOrDefault(path, (ConfigType)ConfigType.SECTION, (Object)null);
    }
    
    public ConfigSection getConfigSection(final String path) {
        return this.getConfigSection(ConfigPath.dotDelimited(path));
    }
    
    public ConfigSection getConfigSection(final ConfigPath path, final ConfigSection defaultValue) {
        return (ConfigSection)this.getOrDefault(path, (ConfigType)ConfigType.SECTION, (Object)defaultValue);
    }
    
    public ConfigSection getConfigSection(final String path, final ConfigSection defaultValue) {
        return this.getConfigSection(ConfigPath.dotDelimited(path), defaultValue);
    }
    
    public ConfigSection getRequiredConfigSection(final ConfigPath path) throws MissingConfigValueException, InvalidConfigValueException {
        return (ConfigSection)this.getRequired(path, ConfigType.SECTION);
    }
    
    public ConfigSection getRequiredConfigSection(final String path) throws MissingConfigValueException, InvalidConfigValueException {
        return this.getRequiredConfigSection(ConfigPath.dotDelimited(path));
    }
    
    public void setConfigSection(final ConfigPath path, final ConfigSection value) {
        this.set(path, (ConfigType)ConfigType.SECTION, (Object)value);
    }
    
    public void setConfigSection(final String path, final ConfigSection value) {
        this.setConfigSection(ConfigPath.dotDelimited(path), value);
    }
    
    public List<String> getStringList(final ConfigPath path) {
        return (List)this.getOrDefault(path, (ConfigType)ConfigType.STRING_LIST, (Object)null);
    }
    
    public List<String> getStringList(final String path) {
        return this.getStringList(ConfigPath.dotDelimited(path));
    }
    
    public List<String> getStringList(final ConfigPath path, final List<String> defaultValue) {
        return (List)this.getOrDefault(path, (ConfigType)ConfigType.STRING_LIST, (Object)defaultValue);
    }
    
    public List<String> getStringList(final String path, final List<String> defaultValue) {
        return this.getStringList(ConfigPath.dotDelimited(path), defaultValue);
    }
    
    public List<String> getRequiredStringList(final ConfigPath path) throws MissingConfigValueException, InvalidConfigValueException {
        return (List)this.getRequired(path, ConfigType.STRING_LIST);
    }
    
    public List<String> getRequiredStringList(final String path) throws MissingConfigValueException, InvalidConfigValueException {
        return this.getRequiredStringList(ConfigPath.dotDelimited(path));
    }
    
    public void setStringList(final ConfigPath path, final List<String> value) {
        this.set(path, (ConfigType)ConfigType.STRING_LIST, (Object)value);
    }
    
    public void setStringList(final String path, final List<String> value) {
        this.setStringList(ConfigPath.dotDelimited(path), value);
    }
    
    public List<ConfigSection> getSectionList(final ConfigPath path) {
        return (List)this.getOrDefault(path, (ConfigType)ConfigType.SECTION_LIST, (Object)null);
    }
    
    public List<ConfigSection> getSectionList(final String path) {
        return this.getSectionList(ConfigPath.dotDelimited(path));
    }
    
    public List<ConfigSection> getSectionList(final ConfigPath path, final List<ConfigSection> defaultValue) {
        return (List)this.getOrDefault(path, (ConfigType)ConfigType.SECTION_LIST, (Object)defaultValue);
    }
    
    public List<ConfigSection> getSectionList(final String path, final List<ConfigSection> defaultValue) {
        return this.getSectionList(ConfigPath.dotDelimited(path), defaultValue);
    }
    
    public List<ConfigSection> getRequiredSectionList(final ConfigPath path) throws MissingConfigValueException, InvalidConfigValueException {
        return (List)this.getRequired(path, ConfigType.SECTION_LIST);
    }
    
    public List<ConfigSection> getRequiredSectionList(final String path) throws MissingConfigValueException, InvalidConfigValueException {
        return this.getRequiredSectionList(ConfigPath.dotDelimited(path));
    }
    
    public void setSectionList(final ConfigPath path, final List<ConfigSection> value) {
        this.set(path, (ConfigType)ConfigType.SECTION_LIST, (Object)value);
    }
    
    public void setSectionList(final String path, final List<ConfigSection> value) {
        this.setSectionList(ConfigPath.dotDelimited(path), value);
    }
}
