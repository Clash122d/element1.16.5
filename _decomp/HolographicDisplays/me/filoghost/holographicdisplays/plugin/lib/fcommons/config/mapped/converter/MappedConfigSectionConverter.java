// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.converter;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigValueException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigValidateException;
import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigMappingException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigType;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection.TypeInfo;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.ConfigMapper;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigSection;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.MappedConfigSection;

public class MappedConfigSectionConverter<T extends MappedConfigSection> extends Converter<T, ConfigSection>
{
    private final ConfigMapper<T> configMapper;
    
    public MappedConfigSectionConverter(final TypeInfo<T> fieldTypeInfo) throws ConfigMappingException {
        super(ConfigType.SECTION);
        this.configMapper = new ConfigMapper<T>(fieldTypeInfo);
    }
    
    @NotNull
    @Override
    protected ConfigSection toConfigValue0(@NotNull final T mappedObject) throws ConfigMappingException {
        final ConfigSection configSection = new ConfigSection();
        this.configMapper.setConfigFromFields(mappedObject, configSection);
        return configSection;
    }
    
    @NotNull
    @Override
    protected T toFieldValue0(@NotNull final ConfigSection configSection, final boolean required) throws ConfigMappingException, ConfigValidateException, ConfigValueException {
        final T mappedObject = this.configMapper.newMappedObjectInstance();
        this.configMapper.setFieldsFromConfig(mappedObject, configSection);
        return mappedObject;
    }
    
    @Override
    protected boolean equalsConfig0(@NotNull final T fieldValue, @NotNull final ConfigSection configSection) throws ConfigMappingException {
        return this.configMapper.equalsConfig(fieldValue, configSection);
    }
    
    public static boolean supports(final Class<?> typeClass) {
        return MappedConfigSection.class.isAssignableFrom(typeClass);
    }
}
