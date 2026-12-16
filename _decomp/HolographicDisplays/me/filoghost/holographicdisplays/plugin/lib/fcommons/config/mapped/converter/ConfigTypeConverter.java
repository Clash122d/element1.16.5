// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.converter;

import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigType;

public class ConfigTypeConverter<T> extends Converter<T, T>
{
    private final Class<T> mainClass;
    private final Class<T> primitiveClass;
    
    public ConfigTypeConverter(final ConfigType<T> configType, final Class<T> mainClass) {
        this(configType, mainClass, null);
    }
    
    public ConfigTypeConverter(final ConfigType<T> configType, final Class<T> mainClass, final Class<T> primitiveClass) {
        super(configType);
        this.mainClass = mainClass;
        this.primitiveClass = primitiveClass;
    }
    
    @NotNull
    @Override
    protected T toConfigValue0(@NotNull final T fieldValue) {
        return fieldValue;
    }
    
    @NotNull
    @Override
    protected T toFieldValue0(@NotNull final T configValue, final boolean required) {
        return configValue;
    }
    
    @Override
    protected boolean equalsConfig0(@NotNull final T fieldValue, @NotNull final T configValue) {
        return fieldValue.equals(configValue);
    }
    
    public boolean supports(final Class<?> typeClass) {
        return typeClass == this.mainClass || (this.primitiveClass != null && typeClass == this.primitiveClass);
    }
}
