// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config;

import java.util.Objects;
import org.jetbrains.annotations.Contract;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.InvalidConfigValueException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.MissingConfigValueException;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import org.jetbrains.annotations.NotNull;

public final class ConfigValue
{
    public static final ConfigValue NULL;
    private final ConfigPath sourcePath;
    private final Object rawValue;
    
    public static <T> ConfigValue of(@NotNull final ConfigType<T> type, @NotNull final T value) {
        Preconditions.notNull(type, "type");
        Preconditions.notNull(value, "value");
        return new ConfigValue(null, type.toRawValue(value));
    }
    
    static ConfigValue wrapRawValue(@Nullable final ConfigPath configPath, @Nullable final Object rawValue) {
        return new ConfigValue(configPath, rawValue);
    }
    
    private ConfigValue(@Nullable final ConfigPath sourcePath, @Nullable final Object rawValue) {
        this.sourcePath = sourcePath;
        this.rawValue = rawValue;
    }
    
    @Nullable
    public <T> T as(@NotNull final ConfigType<T> type) {
        return type.fromRawValueOrNull(this.rawValue);
    }
    
    @NotNull
    public <T> T asRequired(@NotNull final ConfigType<T> type) throws MissingConfigValueException, InvalidConfigValueException {
        return type.fromRawValueRequired(this.rawValue, this.sourcePath);
    }
    
    @Contract("_, !null -> !null")
    public <T> T asOrDefault(@NotNull final ConfigType<T> type, @Nullable final T defaultValue) {
        return type.fromRawValueOrDefault(this.rawValue, defaultValue);
    }
    
    public boolean isPresentAs(@NotNull final ConfigType<?> type) {
        return type.isConvertibleRawValue(this.rawValue);
    }
    
    Object getRawValue() {
        return this.rawValue;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final ConfigValue other = (ConfigValue)obj;
        return Objects.equals(this.rawValue, other.rawValue);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.rawValue);
    }
    
    @Override
    public String toString() {
        return Objects.toString(this.rawValue);
    }
    
    static {
        NULL = new ConfigValue(null, null);
    }
}
