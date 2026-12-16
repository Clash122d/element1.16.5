// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.types.ListConfigType;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.types.WrappedListConfigType;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.types.SectionConfigType;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.types.NumberConfigType;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.types.BooleanConfigType;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.types.StringConfigType;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.MissingConfigValueException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.InvalidConfigValueException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;
import java.util.List;

public abstract class ConfigType<T>
{
    public static final ConfigType<String> STRING;
    public static final ConfigType<Boolean> BOOLEAN;
    public static final ConfigType<Long> LONG;
    public static final ConfigType<Integer> INTEGER;
    public static final ConfigType<Short> SHORT;
    public static final ConfigType<Byte> BYTE;
    public static final ConfigType<Double> DOUBLE;
    public static final ConfigType<Float> FLOAT;
    public static final ConfigType<ConfigSection> SECTION;
    public static final ConfigType<List<ConfigValue>> LIST;
    public static final ConfigType<List<String>> STRING_LIST;
    public static final ConfigType<List<Integer>> INTEGER_LIST;
    public static final ConfigType<List<ConfigSection>> SECTION_LIST;
    private final String name;
    private final String notConvertibleErrorMessage;
    
    protected ConfigType(final String name, final String notConvertibleErrorMessage) {
        this.name = name;
        this.notConvertibleErrorMessage = notConvertibleErrorMessage;
    }
    
    @Contract("null -> false")
    protected abstract boolean isConvertibleRawValue(@Nullable final Object p0);
    
    @NotNull
    protected abstract Object toRawValue(@NotNull final T p0);
    
    @NotNull
    protected abstract T fromRawValue(@NotNull final Object p0);
    
    @Nullable
    protected T fromRawValueOrNull(@Nullable final Object rawValue) {
        return this.fromRawValueOrDefault(rawValue, null);
    }
    
    @Contract("_, !null -> !null")
    protected T fromRawValueOrDefault(@Nullable final Object rawValue, final T defaultValue) {
        if (this.isConvertibleRawValue(rawValue)) {
            return this.fromRawValue(rawValue);
        }
        return defaultValue;
    }
    
    @NotNull
    protected T fromRawValueRequired(@Nullable final Object rawValue, @Nullable final ConfigPath configPath) throws InvalidConfigValueException, MissingConfigValueException {
        if (this.isConvertibleRawValue(rawValue)) {
            return this.fromRawValue(rawValue);
        }
        if (rawValue != null) {
            throw new InvalidConfigValueException(configPath, this.notConvertibleErrorMessage);
        }
        throw new MissingConfigValueException(configPath, "value is missing");
    }
    
    protected static ConfigValue wrapRawValue(@Nullable final Object rawValue) {
        return ConfigValue.wrapRawValue(null, rawValue);
    }
    
    protected static Object getRawValue(@NotNull final ConfigValue configValue) {
        return configValue.getRawValue();
    }
    
    protected static <T> Object toRawValue(@NotNull final ConfigType<T> type, @NotNull final T configValue) {
        return type.toRawValue(configValue);
    }
    
    protected static <T> T fromRawValueOrNull(@NotNull final ConfigType<T> type, @Nullable final Object rawValue) {
        return type.fromRawValueOrNull(rawValue);
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    static {
        STRING = new StringConfigType("STRING");
        BOOLEAN = new BooleanConfigType("BOOLEAN");
        LONG = new NumberConfigType<Long>("LONG", Number::longValue);
        INTEGER = new NumberConfigType<Integer>("INTEGER", Number::intValue);
        SHORT = new NumberConfigType<Short>("SHORT", Number::shortValue);
        BYTE = new NumberConfigType<Byte>("BYTE", Number::byteValue);
        DOUBLE = new NumberConfigType<Double>("DOUBLE", Number::doubleValue);
        FLOAT = new NumberConfigType<Float>("FLOAT", Number::floatValue);
        SECTION = new SectionConfigType("SECTION");
        LIST = new WrappedListConfigType("LIST");
        STRING_LIST = new ListConfigType("STRING_LIST", (ConfigType<Object>)ConfigType.STRING);
        INTEGER_LIST = new ListConfigType("INTEGER_LIST", (ConfigType<Object>)ConfigType.INTEGER);
        SECTION_LIST = new ListConfigType("SECTION_LIST", (ConfigType<Object>)ConfigType.SECTION);
    }
}
