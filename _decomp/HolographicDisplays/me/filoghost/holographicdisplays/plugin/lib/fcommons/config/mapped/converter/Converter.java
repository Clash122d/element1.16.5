// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.converter;

import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigValueException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigValidateException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigMappingException;
import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigValue;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigType;

public abstract class Converter<F, C>
{
    private final ConfigType<C> configType;
    
    protected Converter(final ConfigType<C> configType) {
        this.configType = configType;
    }
    
    protected final boolean isValidConfigValue(@NotNull final ConfigValue configValue) {
        return configValue.isPresentAs(this.configType);
    }
    
    @NotNull
    public final ConfigValue toConfigValue(@NotNull final F fieldValue) throws ConfigMappingException {
        final C configValue = this.toConfigValue0(fieldValue);
        return ConfigValue.of(this.configType, configValue);
    }
    
    @NotNull
    protected abstract C toConfigValue0(@NotNull final F p0) throws ConfigMappingException;
    
    @Nullable
    public final F toFieldValue(@NotNull final ConfigValue wrappedConfigValue, final boolean required) throws ConfigMappingException, ConfigValidateException, ConfigValueException {
        C configValue;
        if (required) {
            configValue = wrappedConfigValue.asRequired(this.configType);
        }
        else {
            configValue = wrappedConfigValue.as(this.configType);
        }
        if (configValue != null) {
            return this.toFieldValue0(configValue, required);
        }
        return null;
    }
    
    @NotNull
    protected abstract F toFieldValue0(@NotNull final C p0, final boolean p1) throws ConfigMappingException, ConfigValidateException, ConfigValueException;
    
    public final boolean equalsConfig(@Nullable final F fieldValue, @NotNull final ConfigValue wrappedConfigValue) throws ConfigMappingException {
        final C configValue = wrappedConfigValue.as(this.configType);
        return (fieldValue == null && configValue == null) || (fieldValue != null && configValue != null && this.equalsConfig0(fieldValue, configValue));
    }
    
    protected abstract boolean equalsConfig0(@NotNull final F p0, @NotNull final C p1) throws ConfigMappingException;
}
