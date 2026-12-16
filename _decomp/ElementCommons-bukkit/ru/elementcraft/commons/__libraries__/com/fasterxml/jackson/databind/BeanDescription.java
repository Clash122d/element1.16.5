// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.Converter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonFormat;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonInclude;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.PotentialCreators;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonCreator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedAndMetadata;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.Annotations;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.ObjectIdInfo;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedClass;

public abstract class BeanDescription
{
    protected final JavaType _type;
    
    protected BeanDescription(final JavaType type) {
        this._type = type;
    }
    
    public JavaType getType() {
        return this._type;
    }
    
    public Class<?> getBeanClass() {
        return this._type.getRawClass();
    }
    
    public boolean isRecordType() {
        return this._type.isRecordType();
    }
    
    public boolean isNonStaticInnerClass() {
        return this.getClassInfo().isNonStaticInnerClass();
    }
    
    public abstract AnnotatedClass getClassInfo();
    
    public abstract ObjectIdInfo getObjectIdInfo();
    
    public abstract boolean hasKnownClassAnnotations();
    
    public abstract Annotations getClassAnnotations();
    
    public abstract List<BeanPropertyDefinition> findProperties();
    
    public abstract Set<String> getIgnoredPropertyNames();
    
    public abstract List<BeanPropertyDefinition> findBackReferences();
    
    public abstract List<AnnotatedConstructor> getConstructors();
    
    public abstract List<AnnotatedAndMetadata<AnnotatedConstructor, JsonCreator.Mode>> getConstructorsWithMode();
    
    public abstract List<AnnotatedMethod> getFactoryMethods();
    
    public abstract List<AnnotatedAndMetadata<AnnotatedMethod, JsonCreator.Mode>> getFactoryMethodsWithMode();
    
    public abstract AnnotatedConstructor findDefaultConstructor();
    
    public abstract PotentialCreators getPotentialCreators();
    
    public AnnotatedMember findJsonKeyAccessor() {
        return null;
    }
    
    public abstract AnnotatedMember findJsonValueAccessor();
    
    public abstract AnnotatedMember findAnyGetter();
    
    public abstract AnnotatedMember findAnySetterAccessor();
    
    public abstract AnnotatedMethod findMethod(final String p0, final Class<?>[] p1);
    
    public abstract JsonInclude.Value findPropertyInclusion(final JsonInclude.Value p0);
    
    public abstract JsonFormat.Value findExpectedFormat();
    
    @Deprecated
    public JsonFormat.Value findExpectedFormat(final JsonFormat.Value defValue) {
        final JsonFormat.Value v = this.findExpectedFormat();
        if (defValue == null) {
            return v;
        }
        if (v == null) {
            return defValue;
        }
        return defValue.withOverrides(v);
    }
    
    public abstract Converter<Object, Object> findSerializationConverter();
    
    public abstract Converter<Object, Object> findDeserializationConverter();
    
    public String findClassDescription() {
        return null;
    }
    
    public abstract Map<Object, AnnotatedMember> findInjectables();
    
    public abstract Class<?> findPOJOBuilder();
    
    public abstract JsonPOJOBuilder.Value findPOJOBuilderConfig();
    
    public abstract Object instantiateBean(final boolean p0);
    
    public abstract Class<?>[] findDefaultViews();
}
