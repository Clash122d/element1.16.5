// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonSetter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.PotentialCreator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonCreator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonInclude;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.annotation.JsonSerialize;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedField;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonProperty;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonFormat;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JacksonInject;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.NameTransformer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.NamedType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonTypeInfo;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonIncludeProperties;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.MapperConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.ObjectIdInfo;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.Annotated;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.Version;
import java.util.Collections;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotationIntrospectorPair;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.Versioned;

public abstract class AnnotationIntrospector implements Versioned, Serializable
{
    public static AnnotationIntrospector nopInstance() {
        return NopAnnotationIntrospector.instance;
    }
    
    public static AnnotationIntrospector pair(final AnnotationIntrospector a1, final AnnotationIntrospector a2) {
        return new AnnotationIntrospectorPair(a1, a2);
    }
    
    public Collection<AnnotationIntrospector> allIntrospectors() {
        return Collections.singletonList(this);
    }
    
    public Collection<AnnotationIntrospector> allIntrospectors(final Collection<AnnotationIntrospector> result) {
        result.add(this);
        return result;
    }
    
    @Override
    public abstract Version version();
    
    public boolean isAnnotationBundle(final Annotation ann) {
        return false;
    }
    
    public ObjectIdInfo findObjectIdInfo(final Annotated ann) {
        return null;
    }
    
    public ObjectIdInfo findObjectReferenceInfo(final Annotated ann, final ObjectIdInfo objectIdInfo) {
        return objectIdInfo;
    }
    
    public PropertyName findRootName(final AnnotatedClass ac) {
        return null;
    }
    
    public Boolean isIgnorableType(final AnnotatedClass ac) {
        return null;
    }
    
    public JsonIgnoreProperties.Value findPropertyIgnoralByName(final MapperConfig<?> config, final Annotated ann) {
        return this.findPropertyIgnorals(ann);
    }
    
    public JsonIncludeProperties.Value findPropertyInclusionByName(final MapperConfig<?> config, final Annotated ann) {
        return JsonIncludeProperties.Value.all();
    }
    
    public Object findFilterId(final Annotated ann) {
        return null;
    }
    
    public Object findNamingStrategy(final AnnotatedClass ac) {
        return null;
    }
    
    public Object findEnumNamingStrategy(final MapperConfig<?> config, final AnnotatedClass ac) {
        return null;
    }
    
    public String findClassDescription(final AnnotatedClass ac) {
        return null;
    }
    
    @Deprecated
    public JsonIgnoreProperties.Value findPropertyIgnorals(final Annotated ac) {
        return JsonIgnoreProperties.Value.empty();
    }
    
    public VisibilityChecker<?> findAutoDetectVisibility(final AnnotatedClass ac, final VisibilityChecker<?> checker) {
        return checker;
    }
    
    public JsonTypeInfo.Value findPolymorphicTypeInfo(final MapperConfig<?> config, final Annotated ann) {
        return null;
    }
    
    public TypeResolverBuilder<?> findTypeResolver(final MapperConfig<?> config, final AnnotatedClass ac, final JavaType baseType) {
        return null;
    }
    
    public TypeResolverBuilder<?> findPropertyTypeResolver(final MapperConfig<?> config, final AnnotatedMember am, final JavaType baseType) {
        return null;
    }
    
    public TypeResolverBuilder<?> findPropertyContentTypeResolver(final MapperConfig<?> config, final AnnotatedMember am, final JavaType containerType) {
        return null;
    }
    
    public List<NamedType> findSubtypes(final Annotated a) {
        return null;
    }
    
    public String findTypeName(final AnnotatedClass ac) {
        return null;
    }
    
    public Boolean isTypeId(final AnnotatedMember am) {
        return null;
    }
    
    public ReferenceProperty findReferenceType(final AnnotatedMember member) {
        return null;
    }
    
    public NameTransformer findUnwrappingNameTransformer(final AnnotatedMember member) {
        return null;
    }
    
    public boolean hasIgnoreMarker(final AnnotatedMember m) {
        return false;
    }
    
    public JacksonInject.Value findInjectableValue(final AnnotatedMember m) {
        final Object id = this.findInjectableValueId(m);
        if (id != null) {
            return JacksonInject.Value.forId(id);
        }
        return null;
    }
    
    public Boolean hasRequiredMarker(final AnnotatedMember m) {
        return null;
    }
    
    public Class<?>[] findViews(final Annotated a) {
        return null;
    }
    
    public JsonFormat.Value findFormat(final Annotated memberOrClass) {
        return JsonFormat.Value.empty();
    }
    
    public PropertyName findWrapperName(final Annotated ann) {
        return null;
    }
    
    public String findPropertyDefaultValue(final Annotated ann) {
        return null;
    }
    
    public String findPropertyDescription(final Annotated ann) {
        return null;
    }
    
    public Integer findPropertyIndex(final Annotated ann) {
        return null;
    }
    
    public String findImplicitPropertyName(final AnnotatedMember member) {
        return null;
    }
    
    public List<PropertyName> findPropertyAliases(final Annotated ann) {
        return null;
    }
    
    public JsonProperty.Access findPropertyAccess(final Annotated ann) {
        return null;
    }
    
    public AnnotatedMethod resolveSetterConflict(final MapperConfig<?> config, final AnnotatedMethod setter1, final AnnotatedMethod setter2) {
        return null;
    }
    
    public PropertyName findRenameByField(final MapperConfig<?> config, final AnnotatedField f, final PropertyName implName) {
        return null;
    }
    
    @Deprecated
    public Object findInjectableValueId(final AnnotatedMember m) {
        return null;
    }
    
    public Object findSerializer(final Annotated am) {
        return null;
    }
    
    public Object findKeySerializer(final Annotated am) {
        return null;
    }
    
    public Object findContentSerializer(final Annotated am) {
        return null;
    }
    
    public Object findNullSerializer(final Annotated am) {
        return null;
    }
    
    public JsonSerialize.Typing findSerializationTyping(final Annotated a) {
        return null;
    }
    
    public Object findSerializationConverter(final Annotated a) {
        return null;
    }
    
    public Object findSerializationContentConverter(final AnnotatedMember a) {
        return null;
    }
    
    public JsonInclude.Value findPropertyInclusion(final Annotated a) {
        return JsonInclude.Value.empty();
    }
    
    public JavaType refineSerializationType(final MapperConfig<?> config, final Annotated a, final JavaType baseType) throws JsonMappingException {
        return baseType;
    }
    
    public String[] findSerializationPropertyOrder(final AnnotatedClass ac) {
        return null;
    }
    
    public Boolean findSerializationSortAlphabetically(final Annotated ann) {
        return null;
    }
    
    public void findAndAddVirtualProperties(final MapperConfig<?> config, final AnnotatedClass ac, final List<BeanPropertyWriter> properties) {
    }
    
    public PropertyName findNameForSerialization(final Annotated a) {
        return null;
    }
    
    public Boolean hasAsKey(final MapperConfig<?> config, final Annotated a) {
        return null;
    }
    
    public Boolean hasAsValue(final Annotated a) {
        if (a instanceof AnnotatedMethod && this.hasAsValueAnnotation((AnnotatedMethod)a)) {
            return true;
        }
        return null;
    }
    
    public Boolean hasAnyGetter(final Annotated ann) {
        if (ann instanceof AnnotatedMethod && this.hasAnyGetterAnnotation((AnnotatedMethod)ann)) {
            return true;
        }
        return null;
    }
    
    @Deprecated
    public String[] findEnumValues(final Class<?> enumType, final Enum<?>[] enumValues, final String[] names) {
        return names;
    }
    
    public String[] findEnumValues(final MapperConfig<?> config, final AnnotatedClass annotatedClass, final Enum<?>[] enumValues, final String[] names) {
        return names;
    }
    
    @Deprecated
    public void findEnumAliases(final Class<?> enumType, final Enum<?>[] enumValues, final String[][] aliases) {
    }
    
    public void findEnumAliases(final MapperConfig<?> config, final AnnotatedClass annotatedClass, final Enum<?>[] enumValues, final String[][] aliases) {
    }
    
    public Enum<?> findDefaultEnumValue(final AnnotatedClass ac, final Enum<?>[] enumValues) {
        final Class<Enum<?>> enumCls = (Class<Enum<?>>)ac.getRawType();
        return this.findDefaultEnumValue(enumCls);
    }
    
    @Deprecated
    public Enum<?> findDefaultEnumValue(final Class<Enum<?>> enumCls) {
        return null;
    }
    
    @Deprecated
    public String findEnumValue(final Enum<?> value) {
        return value.name();
    }
    
    @Deprecated
    public boolean hasAsValueAnnotation(final AnnotatedMethod am) {
        return false;
    }
    
    @Deprecated
    public boolean hasAnyGetterAnnotation(final AnnotatedMethod am) {
        return false;
    }
    
    public Object findDeserializer(final Annotated am) {
        return null;
    }
    
    public Object findKeyDeserializer(final Annotated am) {
        return null;
    }
    
    public Object findContentDeserializer(final Annotated am) {
        return null;
    }
    
    public Object findDeserializationConverter(final Annotated a) {
        return null;
    }
    
    public Object findDeserializationContentConverter(final AnnotatedMember a) {
        return null;
    }
    
    public JavaType refineDeserializationType(final MapperConfig<?> config, final Annotated a, final JavaType baseType) throws JsonMappingException {
        return baseType;
    }
    
    public Object findValueInstantiator(final AnnotatedClass ac) {
        return null;
    }
    
    public Class<?> findPOJOBuilder(final AnnotatedClass ac) {
        return null;
    }
    
    public JsonPOJOBuilder.Value findPOJOBuilderConfig(final AnnotatedClass ac) {
        return null;
    }
    
    public JsonCreator.Mode findCreatorAnnotation(final MapperConfig<?> config, final Annotated ann) {
        return null;
    }
    
    public PotentialCreator findDefaultCreator(final MapperConfig<?> config, final AnnotatedClass valueClass, final List<PotentialCreator> declaredConstructors, final List<PotentialCreator> declaredFactories) {
        return null;
    }
    
    @Deprecated
    public boolean hasCreatorAnnotation(final Annotated ann) {
        return false;
    }
    
    @Deprecated
    public JsonCreator.Mode findCreatorBinding(final Annotated ann) {
        return null;
    }
    
    public PropertyName findNameForDeserialization(final Annotated ann) {
        return null;
    }
    
    public Boolean hasAnySetter(final Annotated ann) {
        return null;
    }
    
    public JsonSetter.Value findSetterInfo(final Annotated ann) {
        return JsonSetter.Value.empty();
    }
    
    public Boolean findMergeInfo(final Annotated ann) {
        return null;
    }
    
    @Deprecated
    public boolean hasAnySetterAnnotation(final AnnotatedMethod am) {
        return false;
    }
    
    protected <A extends Annotation> A _findAnnotation(final Annotated ann, final Class<A> annoClass) {
        return ann.getAnnotation(annoClass);
    }
    
    protected boolean _hasAnnotation(final Annotated ann, final Class<? extends Annotation> annoClass) {
        return ann.hasAnnotation(annoClass);
    }
    
    protected boolean _hasOneOf(final Annotated ann, final Class<? extends Annotation>[] annoClasses) {
        return ann.hasOneOf(annoClasses);
    }
    
    public static class ReferenceProperty
    {
        private final Type _type;
        private final String _name;
        
        public ReferenceProperty(final Type t, final String n) {
            this._type = t;
            this._name = n;
        }
        
        public static ReferenceProperty managed(final String name) {
            return new ReferenceProperty(Type.MANAGED_REFERENCE, name);
        }
        
        public static ReferenceProperty back(final String name) {
            return new ReferenceProperty(Type.BACK_REFERENCE, name);
        }
        
        public Type getType() {
            return this._type;
        }
        
        public String getName() {
            return this._name;
        }
        
        public boolean isManagedReference() {
            return this._type == Type.MANAGED_REFERENCE;
        }
        
        public boolean isBackReference() {
            return this._type == Type.BACK_REFERENCE;
        }
        
        public enum Type
        {
            MANAGED_REFERENCE, 
            BACK_REFERENCE;
        }
    }
    
    public interface XmlExtensions
    {
        String findNamespace(final MapperConfig<?> p0, final Annotated p1);
        
        Boolean isOutputAsAttribute(final MapperConfig<?> p0, final Annotated p1);
        
        Boolean isOutputAsText(final MapperConfig<?> p0, final Annotated p1);
        
        Boolean isOutputAsCData(final MapperConfig<?> p0, final Annotated p1);
    }
}
