// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped;

import com.google.common.collect.ImmutableList;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.modifier.ChatColorsModifier;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigValueException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigValidateException;
import java.util.Iterator;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigErrors;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigValue;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigSection;
import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection.UnexpectedActualClassException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigMappingException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.Arrays;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection.TypeInfo;
import java.lang.annotation.Annotation;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigPath;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.converter.Converter;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection.ReflectField;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.modifier.FieldValueModifier;
import java.util.List;

public class MappedField<T>
{
    private static final List<FieldValueModifier<?, ?>> VALUE_MODIFIERS;
    private final ReflectField<T> field;
    private final Converter<T, ?> converter;
    private final ConfigPath configPath;
    private final boolean required;
    private final List<Annotation> annotations;
    
    public MappedField(final ReflectField<T> field) throws ReflectiveOperationException, ConfigMappingException {
        this.field = field;
        this.converter = ConverterRegistry.fromObjectType((TypeInfo<T>)this.getFieldTypeInfo((ReflectField<T>)field));
        if (field.isAnnotationPresent(Path.class)) {
            this.configPath = ConfigPath.dotDelimited(field.getAnnotation(Path.class).value());
        }
        else {
            this.configPath = ConfigPath.delimitedBy(field.getName(), "__").replace("_", "-");
        }
        this.required = field.isAnnotationPresent(Required.class);
        this.annotations = Stream.concat((Stream<?>)Arrays.stream(field.getAnnotations()), (Stream<?>)Arrays.stream(field.getDeclaringClass().getDeclaredAnnotations())).collect((Collector<? super Object, ?, List<Annotation>>)Collectors.toList());
    }
    
    private TypeInfo<T> getFieldTypeInfo(final ReflectField<T> field) throws ReflectiveOperationException {
        final TypeInfo<?> typeInfo = TypeInfo.of(field);
        if (typeInfo.getTypeClass() == field.getExpectedClass()) {
            return (TypeInfo<T>)typeInfo;
        }
        throw new UnexpectedActualClassException("actual field type \"" + typeInfo + "\" doesn't have expected class \"" + field.getExpectedClass() + "\"");
    }
    
    public boolean equalsConfigValue(@NotNull final Object mappedObject, @NotNull final ConfigSection config) throws ConfigMappingException {
        final T fieldValue = this.readFromObject(mappedObject);
        final ConfigValue configValue = config.get(this.configPath);
        return this.converter.equalsConfig(fieldValue, configValue);
    }
    
    @NotNull
    public ConfigValue readConfigValueFromObject(@NotNull final Object mappedObject) throws ConfigMappingException {
        try {
            final T fieldValue = this.readFromObject(mappedObject);
            if (fieldValue != null) {
                return this.converter.toConfigValue(fieldValue);
            }
            return ConfigValue.NULL;
        }
        catch (final ConfigMappingException e) {
            throw new ConfigMappingException(ConfigErrors.conversionFailed(this), e);
        }
    }
    
    public void setFieldValueFromConfig(@NotNull final Object mappedObject, @NotNull final ConfigSection config) throws ConfigMappingException, ConfigValidateException, ConfigValueException {
        final ConfigValue configValue = config.get(this.configPath);
        try {
            T fieldValue = this.converter.toFieldValue(configValue, this.required);
            if (fieldValue == null) {
                return;
            }
            for (final Annotation annotation : this.annotations) {
                fieldValue = this.applyFieldValueModifiers(fieldValue, annotation);
            }
            this.writeToObject(mappedObject, fieldValue);
        }
        catch (final ConfigMappingException e) {
            throw new ConfigMappingException(ConfigErrors.conversionFailed(this), e);
        }
    }
    
    @Nullable
    private T readFromObject(@NotNull final Object mappedObject) throws ConfigMappingException {
        try {
            return this.field.get(mappedObject);
        }
        catch (final ReflectiveOperationException e) {
            throw new ConfigMappingException(ConfigErrors.fieldReadError(this), e);
        }
    }
    
    private void writeToObject(@NotNull final Object mappedObject, @Nullable final T fieldValue) throws ConfigMappingException {
        try {
            this.field.set(mappedObject, fieldValue);
        }
        catch (final ReflectiveOperationException e) {
            throw new ConfigMappingException(ConfigErrors.fieldWriteError(this), e);
        }
    }
    
    private <F, A extends Annotation> F applyFieldValueModifiers(@NotNull F fieldValue, @NotNull final A annotation) {
        for (final FieldValueModifier<?, ?> modifier : MappedField.VALUE_MODIFIERS) {
            if (modifier.isApplicable(annotation, fieldValue)) {
                fieldValue = (F)modifier.transform(annotation, fieldValue);
            }
        }
        return fieldValue;
    }
    
    public String getFieldName() {
        return this.field.getName();
    }
    
    public Class<?> getDeclaringClass() {
        return this.field.getDeclaringClass();
    }
    
    public ConfigPath getConfigPath() {
        return this.configPath;
    }
    
    static {
        VALUE_MODIFIERS = (List)ImmutableList.of((Object)new ChatColorsModifier());
    }
}
