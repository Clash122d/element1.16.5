// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped;

import java.lang.reflect.Modifier;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigValueException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigValidateException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigSection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigValue;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigPath;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigMappingException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigErrors;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection.ReflectField;
import com.google.common.collect.ImmutableList;
import java.util.List;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection.TypeInfo;

public class ConfigMapper<T extends MappedConfigSection>
{
    private final TypeInfo<T> mappedTypeInfo;
    private final List<MappedField<?>> mappedFields;
    
    public ConfigMapper(final TypeInfo<T> typeInfo) throws ConfigMappingException {
        try {
            this.mappedTypeInfo = typeInfo;
            final ImmutableList.Builder<MappedField<?>> mappedFieldsBuilder = (ImmutableList.Builder<MappedField<?>>)ImmutableList.builder();
            for (final ReflectField<?> field : typeInfo.getDeclaredFields()) {
                if (this.isMappable(field)) {
                    mappedFieldsBuilder.add((Object)new MappedField((ReflectField<Object>)field));
                }
            }
            this.mappedFields = (List<MappedField<?>>)mappedFieldsBuilder.build();
        }
        catch (final ReflectiveOperationException e) {
            throw new ConfigMappingException(ConfigErrors.mapperReflectionException(typeInfo), e);
        }
    }
    
    public T newMappedObjectInstance() throws ConfigMappingException {
        try {
            return this.mappedTypeInfo.newInstance();
        }
        catch (final NoSuchMethodException e) {
            throw new ConfigMappingException(ConfigErrors.noEmptyConstructor(this.mappedTypeInfo));
        }
        catch (final ReflectiveOperationException e2) {
            throw new ConfigMappingException(ConfigErrors.cannotCreateInstance(this.mappedTypeInfo), e2);
        }
    }
    
    public Map<ConfigPath, ConfigValue> getFieldsAsConfigValues(@NotNull final T mappedObject) throws ConfigMappingException {
        final Map<ConfigPath, ConfigValue> configValues = new LinkedHashMap<ConfigPath, ConfigValue>();
        for (final MappedField<?> mappedField : this.mappedFields) {
            final ConfigValue configValue = mappedField.readConfigValueFromObject(mappedObject);
            configValues.put(mappedField.getConfigPath(), configValue);
        }
        return configValues;
    }
    
    public void setConfigFromFields(@NotNull final T mappedObject, @NotNull final ConfigSection config) throws ConfigMappingException {
        for (final MappedField<?> mappedField : this.mappedFields) {
            final ConfigValue configValue = mappedField.readConfigValueFromObject(mappedObject);
            config.set(mappedField.getConfigPath(), configValue);
        }
    }
    
    public void setFieldsFromConfig(@NotNull final T mappedObject, @NotNull final ConfigSection config) throws ConfigMappingException, ConfigValidateException, ConfigValueException {
        for (final MappedField<?> mappedField : this.mappedFields) {
            mappedField.setFieldValueFromConfig(mappedObject, config);
        }
        mappedObject.afterLoad();
    }
    
    private boolean isMappable(final ReflectField<?> field) {
        final int modifiers = field.getModifiers();
        return !Modifier.isStatic(modifiers) && !Modifier.isTransient(modifiers) && !Modifier.isFinal(modifiers);
    }
    
    public boolean equalsConfig(@NotNull final T mappedObject, @NotNull final ConfigSection config) throws ConfigMappingException {
        for (final MappedField<?> mappedField : this.mappedFields) {
            if (!mappedField.equalsConfigValue(mappedObject, config)) {
                return false;
            }
        }
        return true;
    }
}
