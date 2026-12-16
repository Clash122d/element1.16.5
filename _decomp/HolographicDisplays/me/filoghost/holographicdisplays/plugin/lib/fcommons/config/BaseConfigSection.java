// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config;

import org.jetbrains.annotations.Contract;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.InvalidConfigValueException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.MissingConfigValueException;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import java.util.LinkedHashMap;

abstract class BaseConfigSection
{
    private LinkedHashMap<String, Object> rawValues;
    
    protected BaseConfigSection(final LinkedHashMap<String, Object> rawValues) {
        this.setRawValues(rawValues);
    }
    
    protected void setRawValues(final LinkedHashMap<String, Object> rawValues) {
        Preconditions.notNull(rawValues, "rawValues");
        this.rawValues = rawValues;
    }
    
    protected LinkedHashMap<String, Object> getRawValues() {
        return this.rawValues;
    }
    
    @NotNull
    public ConfigValue get(final ConfigPath path) {
        return ConfigValue.wrapRawValue(path, this.getRawValue(path));
    }
    
    @Nullable
    public <T> T get(final ConfigPath path, @NotNull final ConfigType<T> type) {
        return this.getOrDefault(path, type, (T)null);
    }
    
    public <T> T getOrDefault(final ConfigPath path, @NotNull final ConfigType<T> type, @Nullable final T defaultValue) {
        return type.fromRawValueOrDefault(this.getRawValue(path), defaultValue);
    }
    
    @NotNull
    public <T> T getRequired(final ConfigPath path, @NotNull final ConfigType<T> type) throws MissingConfigValueException, InvalidConfigValueException {
        return type.fromRawValueRequired(this.getRawValue(path), path);
    }
    
    public void set(final ConfigPath path, @NotNull final ConfigValue configValue) {
        this.setRawValue(path, configValue.getRawValue());
    }
    
    public <T> void set(final ConfigPath path, @NotNull final ConfigType<T> type, @Nullable final T value) {
        Object rawValue;
        if (value != null) {
            rawValue = type.toRawValue(value);
        }
        else {
            rawValue = null;
        }
        this.setRawValue(path, rawValue);
    }
    
    public boolean contains(final ConfigPath path) {
        return this.getRawValue(path) != null;
    }
    
    public void remove(final ConfigPath path) {
        this.setRawValue(path, null);
    }
    
    @Nullable
    private Object getRawValue(final ConfigPath path) {
        Preconditions.notNull(path, "path");
        final BaseConfigSection targetSection = this.getParentSectionForPath(path);
        if (targetSection == null) {
            return null;
        }
        return targetSection.rawValues.get(path.getLastPart());
    }
    
    private void setRawValue(final ConfigPath path, @Nullable final Object value) {
        Preconditions.notNull(path, "path");
        if (value != null) {
            this.getOrCreateParentSectionForPath(path).rawValues.put(path.getLastPart(), value);
        }
        else {
            final BaseConfigSection section = this.getParentSectionForPath(path);
            if (section != null) {
                section.rawValues.remove(path.getLastPart());
            }
        }
    }
    
    @Nullable
    private BaseConfigSection getParentSectionForPath(final ConfigPath path) {
        return this.getParentSectionForPath(path, false);
    }
    
    @NotNull
    protected BaseConfigSection getOrCreateParentSectionForPath(final ConfigPath path) {
        return this.getParentSectionForPath(path, true);
    }
    
    @Contract("_, true -> !null")
    private BaseConfigSection getParentSectionForPath(final ConfigPath path, final boolean createIfNotExisting) {
        BaseConfigSection currentSection = this;
        for (int i = 0; i < path.getPartsLength() - 1; ++i) {
            final String pathPart = path.getPart(i);
            final Object rawSectionValue = currentSection.rawValues.get(pathPart);
            if (createIfNotExisting && rawSectionValue == null) {
                final ConfigSection innerSection = new ConfigSection();
                currentSection.rawValues.put(pathPart, ConfigType.SECTION.toRawValue(innerSection));
                currentSection = innerSection;
            }
            else {
                currentSection = ConfigType.SECTION.fromRawValueOrNull(rawSectionValue);
                if (currentSection == null) {
                    return null;
                }
            }
        }
        return currentSection;
    }
    
    @Override
    public final boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseConfigSection)) {
            return false;
        }
        final BaseConfigSection other = (BaseConfigSection)obj;
        return this.rawValues.equals(other.rawValues);
    }
    
    @Override
    public final int hashCode() {
        return this.rawValues.hashCode();
    }
    
    @Override
    public String toString() {
        return this.rawValues.toString();
    }
}
