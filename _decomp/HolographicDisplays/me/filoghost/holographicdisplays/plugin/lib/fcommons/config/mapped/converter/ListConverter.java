// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.converter;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigValueException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigValidateException;
import java.util.Iterator;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigMappingException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.ConverterRegistry;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigType;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection.TypeInfo;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigValue;
import java.util.List;

public class ListConverter<E> extends Converter<List<E>, List<ConfigValue>>
{
    private final Converter<E, ?> elementConverter;
    
    public ListConverter(final TypeInfo<List<E>> fieldTypeInfo) throws ConfigMappingException {
        super(ConfigType.LIST);
        final TypeInfo<E> elementTypeInfo = (TypeInfo<E>)ConverterHelper.getSingleGenericType(fieldTypeInfo);
        this.elementConverter = ConverterRegistry.fromObjectType(elementTypeInfo);
    }
    
    @NotNull
    @Override
    protected List<ConfigValue> toConfigValue0(@NotNull final List<E> fieldValue) throws ConfigMappingException {
        final List<ConfigValue> configList = new ArrayList<ConfigValue>();
        for (final E fieldElement : fieldValue) {
            if (fieldElement != null) {
                configList.add(this.elementConverter.toConfigValue(fieldElement));
            }
            else {
                configList.add(ConfigValue.NULL);
            }
        }
        return configList;
    }
    
    @NotNull
    @Override
    protected List<E> toFieldValue0(@NotNull final List<ConfigValue> configList, final boolean required) throws ConfigMappingException, ConfigValidateException, ConfigValueException {
        final List<E> fieldList = new ArrayList<E>();
        for (final ConfigValue configElement : configList) {
            if (this.elementConverter.isValidConfigValue(configElement)) {
                final E fieldValue = this.elementConverter.toFieldValue(configElement, false);
                fieldList.add(fieldValue);
            }
        }
        return fieldList;
    }
    
    @Override
    protected boolean equalsConfig0(@NotNull final List<E> fieldList, @NotNull final List<ConfigValue> configList) throws ConfigMappingException {
        final List<ConfigValue> filteredConfigList = new ArrayList<ConfigValue>();
        for (final ConfigValue configValue : configList) {
            if (this.elementConverter.isValidConfigValue(configValue)) {
                filteredConfigList.add(configValue);
            }
        }
        if (filteredConfigList.size() != fieldList.size()) {
            return false;
        }
        for (int i = 0; i < filteredConfigList.size(); ++i) {
            final ConfigValue configElement = filteredConfigList.get(i);
            final E fieldElement = fieldList.get(i);
            if (!this.elementConverter.equalsConfig(fieldElement, configElement)) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean supports(final Class<?> typeClass) {
        return typeClass == List.class;
    }
}
