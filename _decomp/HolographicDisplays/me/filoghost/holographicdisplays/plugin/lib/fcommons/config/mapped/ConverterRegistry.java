// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped;

import com.google.common.collect.Lists;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigSection;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigType;
import org.jetbrains.annotations.NotNull;
import java.util.Iterator;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigMappingException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.converter.ListConverter;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.converter.MappedConfigSectionConverter;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.converter.Converter;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection.TypeInfo;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.converter.ConfigTypeConverter;
import java.util.List;

public class ConverterRegistry
{
    private static final List<ConfigTypeConverter<?>> CONFIG_VALUE_TYPE_CONVERTERS;
    
    @NotNull
    public static <T> Converter<T, ?> fromObjectType(final TypeInfo<T> typeInfo) throws ConfigMappingException {
        final Class<T> typeClass = typeInfo.getTypeClass();
        if (typeClass != null) {
            for (final ConfigTypeConverter<?> configTypeConverter : ConverterRegistry.CONFIG_VALUE_TYPE_CONVERTERS) {
                if (configTypeConverter.supports(typeClass)) {
                    return (Converter<T, ?>)configTypeConverter;
                }
            }
            if (MappedConfigSectionConverter.supports(typeClass)) {
                return (Converter<T, ?>)new MappedConfigSectionConverter((TypeInfo<MappedConfigSection>)typeInfo);
            }
            if (ListConverter.supports(typeClass)) {
                return (Converter<T, ?>)new ListConverter((TypeInfo<List<Object>>)typeInfo);
            }
        }
        throw new ConfigMappingException("cannot find suitable converter for type \"" + typeInfo + "\"");
    }
    
    static {
        CONFIG_VALUE_TYPE_CONVERTERS = Lists.newArrayList((Object[])new ConfigTypeConverter[] { new ConfigTypeConverter((ConfigType<T>)ConfigType.DOUBLE, (Class<T>)Double.class, (Class<T>)Double.TYPE), new ConfigTypeConverter((ConfigType<T>)ConfigType.FLOAT, (Class<T>)Float.class, (Class<T>)Float.TYPE), new ConfigTypeConverter((ConfigType<T>)ConfigType.LONG, (Class<T>)Long.class, (Class<T>)Long.TYPE), new ConfigTypeConverter((ConfigType<T>)ConfigType.INTEGER, (Class<T>)Integer.class, (Class<T>)Integer.TYPE), new ConfigTypeConverter((ConfigType<T>)ConfigType.SHORT, (Class<T>)Short.class, (Class<T>)Short.TYPE), new ConfigTypeConverter((ConfigType<T>)ConfigType.BYTE, (Class<T>)Byte.class, (Class<T>)Byte.TYPE), new ConfigTypeConverter((ConfigType<T>)ConfigType.BOOLEAN, (Class<T>)Boolean.class, (Class<T>)Boolean.TYPE), new ConfigTypeConverter((ConfigType<T>)ConfigType.STRING, (Class<T>)String.class), new ConfigTypeConverter((ConfigType<T>)ConfigType.SECTION, (Class<T>)ConfigSection.class) });
    }
}
