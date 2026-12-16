// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.ClassUtil;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonSetter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonCreator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.KeyDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonProperty;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonFormat;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.annotation.JsonSerialize;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonInclude;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonSerializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JacksonInject;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.NameTransformer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.NamedType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonTypeInfo;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonIncludeProperties;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.MapperConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.PropertyName;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.Version;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.AnnotationIntrospector;

public class AnnotationIntrospectorPair extends AnnotationIntrospector implements Serializable
{
    private static final long serialVersionUID = 1L;
    protected final AnnotationIntrospector _primary;
    protected final AnnotationIntrospector _secondary;
    
    public AnnotationIntrospectorPair(final AnnotationIntrospector p, final AnnotationIntrospector s) {
        this._primary = p;
        this._secondary = s;
    }
    
    @Override
    public Version version() {
        return this._primary.version();
    }
    
    public static AnnotationIntrospector create(final AnnotationIntrospector primary, final AnnotationIntrospector secondary) {
        if (primary == null) {
            return secondary;
        }
        if (secondary == null) {
            return primary;
        }
        return new AnnotationIntrospectorPair(primary, secondary);
    }
    
    @Override
    public Collection<AnnotationIntrospector> allIntrospectors() {
        return this.allIntrospectors(new ArrayList<AnnotationIntrospector>());
    }
    
    @Override
    public Collection<AnnotationIntrospector> allIntrospectors(final Collection<AnnotationIntrospector> result) {
        this._primary.allIntrospectors(result);
        this._secondary.allIntrospectors(result);
        return result;
    }
    
    @Override
    public boolean isAnnotationBundle(final Annotation ann) {
        return this._primary.isAnnotationBundle(ann) || this._secondary.isAnnotationBundle(ann);
    }
    
    @Override
    public PropertyName findRootName(final AnnotatedClass ac) {
        return PropertyName.merge(this._primary.findRootName(ac), this._secondary.findRootName(ac));
    }
    
    @Override
    public JsonIgnoreProperties.Value findPropertyIgnoralByName(final MapperConfig<?> config, final Annotated ann) {
        final JsonIgnoreProperties.Value v2 = this._secondary.findPropertyIgnoralByName(config, ann);
        final JsonIgnoreProperties.Value v3 = this._primary.findPropertyIgnoralByName(config, ann);
        return (v2 == null) ? v3 : v2.withOverrides(v3);
    }
    
    @Override
    public JsonIncludeProperties.Value findPropertyInclusionByName(final MapperConfig<?> config, final Annotated a) {
        final JsonIncludeProperties.Value v2 = this._secondary.findPropertyInclusionByName(config, a);
        final JsonIncludeProperties.Value v3 = this._primary.findPropertyInclusionByName(config, a);
        return (v2 == null) ? v3 : v2.withOverrides(v3);
    }
    
    @Override
    public Boolean isIgnorableType(final AnnotatedClass ac) {
        Boolean result = this._primary.isIgnorableType(ac);
        if (result == null) {
            result = this._secondary.isIgnorableType(ac);
        }
        return result;
    }
    
    @Override
    public Object findFilterId(final Annotated ann) {
        Object id = this._primary.findFilterId(ann);
        if (id == null) {
            id = this._secondary.findFilterId(ann);
        }
        return id;
    }
    
    @Override
    public Object findNamingStrategy(final AnnotatedClass ac) {
        Object str = this._primary.findNamingStrategy(ac);
        if (str == null) {
            str = this._secondary.findNamingStrategy(ac);
        }
        return str;
    }
    
    @Override
    public Object findEnumNamingStrategy(final MapperConfig<?> config, final AnnotatedClass ac) {
        Object str = this._primary.findEnumNamingStrategy(config, ac);
        if (str == null) {
            str = this._secondary.findEnumNamingStrategy(config, ac);
        }
        return str;
    }
    
    @Override
    public String findClassDescription(final AnnotatedClass ac) {
        String str = this._primary.findClassDescription(ac);
        if (str == null || str.isEmpty()) {
            str = this._secondary.findClassDescription(ac);
        }
        return str;
    }
    
    @Deprecated
    @Override
    public JsonIgnoreProperties.Value findPropertyIgnorals(final Annotated a) {
        final JsonIgnoreProperties.Value v2 = this._secondary.findPropertyIgnorals(a);
        final JsonIgnoreProperties.Value v3 = this._primary.findPropertyIgnorals(a);
        return (v2 == null) ? v3 : v2.withOverrides(v3);
    }
    
    @Override
    public VisibilityChecker<?> findAutoDetectVisibility(final AnnotatedClass ac, VisibilityChecker<?> checker) {
        checker = this._secondary.findAutoDetectVisibility(ac, checker);
        return this._primary.findAutoDetectVisibility(ac, checker);
    }
    
    @Override
    public JsonTypeInfo.Value findPolymorphicTypeInfo(final MapperConfig<?> config, final Annotated ann) {
        JsonTypeInfo.Value v = this._primary.findPolymorphicTypeInfo(config, ann);
        if (v == null) {
            v = this._secondary.findPolymorphicTypeInfo(config, ann);
        }
        return v;
    }
    
    @Override
    public TypeResolverBuilder<?> findTypeResolver(final MapperConfig<?> config, final AnnotatedClass ac, final JavaType baseType) {
        TypeResolverBuilder<?> b = this._primary.findTypeResolver(config, ac, baseType);
        if (b == null) {
            b = this._secondary.findTypeResolver(config, ac, baseType);
        }
        return b;
    }
    
    @Override
    public TypeResolverBuilder<?> findPropertyTypeResolver(final MapperConfig<?> config, final AnnotatedMember am, final JavaType baseType) {
        TypeResolverBuilder<?> b = this._primary.findPropertyTypeResolver(config, am, baseType);
        if (b == null) {
            b = this._secondary.findPropertyTypeResolver(config, am, baseType);
        }
        return b;
    }
    
    @Override
    public TypeResolverBuilder<?> findPropertyContentTypeResolver(final MapperConfig<?> config, final AnnotatedMember am, final JavaType baseType) {
        TypeResolverBuilder<?> b = this._primary.findPropertyContentTypeResolver(config, am, baseType);
        if (b == null) {
            b = this._secondary.findPropertyContentTypeResolver(config, am, baseType);
        }
        return b;
    }
    
    @Override
    public List<NamedType> findSubtypes(final Annotated a) {
        final List<NamedType> types1 = this._primary.findSubtypes(a);
        final List<NamedType> types2 = this._secondary.findSubtypes(a);
        if (types1 == null || types1.isEmpty()) {
            return types2;
        }
        if (types2 == null || types2.isEmpty()) {
            return types1;
        }
        final ArrayList<NamedType> result = new ArrayList<NamedType>(types1.size() + types2.size());
        result.addAll(types1);
        result.addAll(types2);
        return result;
    }
    
    @Override
    public String findTypeName(final AnnotatedClass ac) {
        String name = this._primary.findTypeName(ac);
        if (name == null || name.isEmpty()) {
            name = this._secondary.findTypeName(ac);
        }
        return name;
    }
    
    @Override
    public ReferenceProperty findReferenceType(final AnnotatedMember member) {
        final ReferenceProperty r = this._primary.findReferenceType(member);
        return (r == null) ? this._secondary.findReferenceType(member) : r;
    }
    
    @Override
    public NameTransformer findUnwrappingNameTransformer(final AnnotatedMember member) {
        final NameTransformer r = this._primary.findUnwrappingNameTransformer(member);
        return (r == null) ? this._secondary.findUnwrappingNameTransformer(member) : r;
    }
    
    @Override
    public JacksonInject.Value findInjectableValue(final AnnotatedMember m) {
        JacksonInject.Value r = this._primary.findInjectableValue(m);
        if (r == null || r.getUseInput() == null) {
            final JacksonInject.Value secondary = this._secondary.findInjectableValue(m);
            if (secondary != null) {
                r = ((r == null) ? secondary : r.withUseInput(secondary.getUseInput()));
            }
        }
        return r;
    }
    
    @Override
    public boolean hasIgnoreMarker(final AnnotatedMember m) {
        return this._primary.hasIgnoreMarker(m) || this._secondary.hasIgnoreMarker(m);
    }
    
    @Override
    public Boolean hasRequiredMarker(final AnnotatedMember m) {
        final Boolean r = this._primary.hasRequiredMarker(m);
        return (r == null) ? this._secondary.hasRequiredMarker(m) : r;
    }
    
    @Deprecated
    @Override
    public Object findInjectableValueId(final AnnotatedMember m) {
        final Object r = this._primary.findInjectableValueId(m);
        return (r == null) ? this._secondary.findInjectableValueId(m) : r;
    }
    
    @Override
    public Object findSerializer(final Annotated am) {
        final Object r = this._primary.findSerializer(am);
        if (this._isExplicitClassOrOb(r, JsonSerializer.None.class)) {
            return r;
        }
        return this._explicitClassOrOb(this._secondary.findSerializer(am), JsonSerializer.None.class);
    }
    
    @Override
    public Object findKeySerializer(final Annotated a) {
        final Object r = this._primary.findKeySerializer(a);
        if (this._isExplicitClassOrOb(r, JsonSerializer.None.class)) {
            return r;
        }
        return this._explicitClassOrOb(this._secondary.findKeySerializer(a), JsonSerializer.None.class);
    }
    
    @Override
    public Object findContentSerializer(final Annotated a) {
        final Object r = this._primary.findContentSerializer(a);
        if (this._isExplicitClassOrOb(r, JsonSerializer.None.class)) {
            return r;
        }
        return this._explicitClassOrOb(this._secondary.findContentSerializer(a), JsonSerializer.None.class);
    }
    
    @Override
    public Object findNullSerializer(final Annotated a) {
        final Object r = this._primary.findNullSerializer(a);
        if (this._isExplicitClassOrOb(r, JsonSerializer.None.class)) {
            return r;
        }
        return this._explicitClassOrOb(this._secondary.findNullSerializer(a), JsonSerializer.None.class);
    }
    
    @Override
    public JsonInclude.Value findPropertyInclusion(final Annotated a) {
        final JsonInclude.Value v2 = this._secondary.findPropertyInclusion(a);
        final JsonInclude.Value v3 = this._primary.findPropertyInclusion(a);
        if (v2 == null) {
            return v3;
        }
        return v2.withOverrides(v3);
    }
    
    @Override
    public JsonSerialize.Typing findSerializationTyping(final Annotated a) {
        final JsonSerialize.Typing r = this._primary.findSerializationTyping(a);
        return (r == null) ? this._secondary.findSerializationTyping(a) : r;
    }
    
    @Override
    public Object findSerializationConverter(final Annotated a) {
        final Object r = this._primary.findSerializationConverter(a);
        return (r == null) ? this._secondary.findSerializationConverter(a) : r;
    }
    
    @Override
    public Object findSerializationContentConverter(final AnnotatedMember a) {
        final Object r = this._primary.findSerializationContentConverter(a);
        return (r == null) ? this._secondary.findSerializationContentConverter(a) : r;
    }
    
    @Override
    public Class<?>[] findViews(final Annotated a) {
        Class<?>[] result = this._primary.findViews(a);
        if (result == null) {
            result = this._secondary.findViews(a);
        }
        return result;
    }
    
    @Override
    public Boolean isTypeId(final AnnotatedMember member) {
        final Boolean b = this._primary.isTypeId(member);
        return (b == null) ? this._secondary.isTypeId(member) : b;
    }
    
    @Override
    public ObjectIdInfo findObjectIdInfo(final Annotated ann) {
        final ObjectIdInfo r = this._primary.findObjectIdInfo(ann);
        return (r == null) ? this._secondary.findObjectIdInfo(ann) : r;
    }
    
    @Override
    public ObjectIdInfo findObjectReferenceInfo(final Annotated ann, ObjectIdInfo objectIdInfo) {
        objectIdInfo = this._secondary.findObjectReferenceInfo(ann, objectIdInfo);
        objectIdInfo = this._primary.findObjectReferenceInfo(ann, objectIdInfo);
        return objectIdInfo;
    }
    
    @Override
    public JsonFormat.Value findFormat(final Annotated ann) {
        final JsonFormat.Value v1 = this._primary.findFormat(ann);
        final JsonFormat.Value v2 = this._secondary.findFormat(ann);
        if (v2 == null) {
            return v1;
        }
        return v2.withOverrides(v1);
    }
    
    @Override
    public PropertyName findWrapperName(final Annotated ann) {
        return PropertyName.merge(this._primary.findWrapperName(ann), this._secondary.findWrapperName(ann));
    }
    
    @Override
    public String findPropertyDefaultValue(final Annotated ann) {
        final String str = this._primary.findPropertyDefaultValue(ann);
        return (str == null || str.isEmpty()) ? this._secondary.findPropertyDefaultValue(ann) : str;
    }
    
    @Override
    public String findPropertyDescription(final Annotated ann) {
        final String r = this._primary.findPropertyDescription(ann);
        return (r == null) ? this._secondary.findPropertyDescription(ann) : r;
    }
    
    @Override
    public Integer findPropertyIndex(final Annotated ann) {
        final Integer r = this._primary.findPropertyIndex(ann);
        return (r == null) ? this._secondary.findPropertyIndex(ann) : r;
    }
    
    @Override
    public String findImplicitPropertyName(final AnnotatedMember ann) {
        final String r = this._primary.findImplicitPropertyName(ann);
        return (r == null) ? this._secondary.findImplicitPropertyName(ann) : r;
    }
    
    @Override
    public List<PropertyName> findPropertyAliases(final Annotated ann) {
        final List<PropertyName> r = this._primary.findPropertyAliases(ann);
        return (r == null) ? this._secondary.findPropertyAliases(ann) : r;
    }
    
    @Override
    public JsonProperty.Access findPropertyAccess(final Annotated ann) {
        JsonProperty.Access acc = this._primary.findPropertyAccess(ann);
        if (acc != null && acc != JsonProperty.Access.AUTO) {
            return acc;
        }
        acc = this._secondary.findPropertyAccess(ann);
        if (acc != null) {
            return acc;
        }
        return JsonProperty.Access.AUTO;
    }
    
    @Override
    public AnnotatedMethod resolveSetterConflict(final MapperConfig<?> config, final AnnotatedMethod setter1, final AnnotatedMethod setter2) {
        AnnotatedMethod res = this._primary.resolveSetterConflict(config, setter1, setter2);
        if (res == null) {
            res = this._secondary.resolveSetterConflict(config, setter1, setter2);
        }
        return res;
    }
    
    @Override
    public PropertyName findRenameByField(final MapperConfig<?> config, final AnnotatedField f, final PropertyName implName) {
        return PropertyName.merge(this._secondary.findRenameByField(config, f, implName), this._primary.findRenameByField(config, f, implName));
    }
    
    @Override
    public JavaType refineSerializationType(final MapperConfig<?> config, final Annotated a, final JavaType baseType) throws JsonMappingException {
        final JavaType t = this._secondary.refineSerializationType(config, a, baseType);
        return this._primary.refineSerializationType(config, a, t);
    }
    
    @Override
    public String[] findSerializationPropertyOrder(final AnnotatedClass ac) {
        final String[] r = this._primary.findSerializationPropertyOrder(ac);
        return (r == null) ? this._secondary.findSerializationPropertyOrder(ac) : r;
    }
    
    @Override
    public Boolean findSerializationSortAlphabetically(final Annotated ann) {
        final Boolean r = this._primary.findSerializationSortAlphabetically(ann);
        return (r == null) ? this._secondary.findSerializationSortAlphabetically(ann) : r;
    }
    
    @Override
    public void findAndAddVirtualProperties(final MapperConfig<?> config, final AnnotatedClass ac, final List<BeanPropertyWriter> properties) {
        this._primary.findAndAddVirtualProperties(config, ac, properties);
        this._secondary.findAndAddVirtualProperties(config, ac, properties);
    }
    
    @Override
    public PropertyName findNameForSerialization(final Annotated a) {
        return PropertyName.merge(this._primary.findNameForSerialization(a), this._secondary.findNameForSerialization(a));
    }
    
    @Override
    public Boolean hasAsKey(final MapperConfig<?> config, final Annotated a) {
        Boolean b = this._primary.hasAsKey(config, a);
        if (b == null) {
            b = this._secondary.hasAsKey(config, a);
        }
        return b;
    }
    
    @Override
    public Boolean hasAsValue(final Annotated a) {
        Boolean b = this._primary.hasAsValue(a);
        if (b == null) {
            b = this._secondary.hasAsValue(a);
        }
        return b;
    }
    
    @Override
    public Boolean hasAnyGetter(final Annotated a) {
        Boolean b = this._primary.hasAnyGetter(a);
        if (b == null) {
            b = this._secondary.hasAnyGetter(a);
        }
        return b;
    }
    
    @Deprecated
    @Override
    public String[] findEnumValues(final Class<?> enumType, final Enum<?>[] enumValues, String[] names) {
        names = this._secondary.findEnumValues(enumType, enumValues, names);
        names = this._primary.findEnumValues(enumType, enumValues, names);
        return names;
    }
    
    @Override
    public String[] findEnumValues(final MapperConfig<?> config, final AnnotatedClass annotatedClass, final Enum<?>[] enumValues, String[] names) {
        names = this._secondary.findEnumValues(config, annotatedClass, enumValues, names);
        names = this._primary.findEnumValues(config, annotatedClass, enumValues, names);
        return names;
    }
    
    @Deprecated
    @Override
    public void findEnumAliases(final Class<?> enumType, final Enum<?>[] enumValues, final String[][] aliases) {
        this._secondary.findEnumAliases(enumType, enumValues, aliases);
        this._primary.findEnumAliases(enumType, enumValues, aliases);
    }
    
    @Override
    public void findEnumAliases(final MapperConfig<?> config, final AnnotatedClass annotatedClass, final Enum<?>[] enumConstants, final String[][] aliases) {
        this._secondary.findEnumAliases(config, annotatedClass, enumConstants, aliases);
        this._primary.findEnumAliases(config, annotatedClass, enumConstants, aliases);
    }
    
    @Deprecated
    @Override
    public Enum<?> findDefaultEnumValue(final Class<Enum<?>> enumCls) {
        final Enum<?> en = this._primary.findDefaultEnumValue(enumCls);
        return (en == null) ? this._secondary.findDefaultEnumValue(enumCls) : en;
    }
    
    @Override
    public Enum<?> findDefaultEnumValue(final AnnotatedClass annotatedClass, final Enum<?>[] enumValues) {
        final Enum<?> en = this._primary.findDefaultEnumValue(annotatedClass, enumValues);
        return (en == null) ? this._secondary.findDefaultEnumValue(annotatedClass, enumValues) : en;
    }
    
    @Deprecated
    @Override
    public String findEnumValue(final Enum<?> value) {
        final String r = this._primary.findEnumValue(value);
        return (r == null) ? this._secondary.findEnumValue(value) : r;
    }
    
    @Deprecated
    @Override
    public boolean hasAsValueAnnotation(final AnnotatedMethod am) {
        return this._primary.hasAsValueAnnotation(am) || this._secondary.hasAsValueAnnotation(am);
    }
    
    @Deprecated
    @Override
    public boolean hasAnyGetterAnnotation(final AnnotatedMethod am) {
        return this._primary.hasAnyGetterAnnotation(am) || this._secondary.hasAnyGetterAnnotation(am);
    }
    
    @Override
    public Object findDeserializer(final Annotated a) {
        final Object r = this._primary.findDeserializer(a);
        if (this._isExplicitClassOrOb(r, JsonDeserializer.None.class)) {
            return r;
        }
        return this._explicitClassOrOb(this._secondary.findDeserializer(a), JsonDeserializer.None.class);
    }
    
    @Override
    public Object findKeyDeserializer(final Annotated a) {
        final Object r = this._primary.findKeyDeserializer(a);
        if (this._isExplicitClassOrOb(r, KeyDeserializer.None.class)) {
            return r;
        }
        return this._explicitClassOrOb(this._secondary.findKeyDeserializer(a), KeyDeserializer.None.class);
    }
    
    @Override
    public Object findContentDeserializer(final Annotated am) {
        final Object r = this._primary.findContentDeserializer(am);
        if (this._isExplicitClassOrOb(r, JsonDeserializer.None.class)) {
            return r;
        }
        return this._explicitClassOrOb(this._secondary.findContentDeserializer(am), JsonDeserializer.None.class);
    }
    
    @Override
    public Object findDeserializationConverter(final Annotated a) {
        final Object ob = this._primary.findDeserializationConverter(a);
        return (ob == null) ? this._secondary.findDeserializationConverter(a) : ob;
    }
    
    @Override
    public Object findDeserializationContentConverter(final AnnotatedMember a) {
        final Object ob = this._primary.findDeserializationContentConverter(a);
        return (ob == null) ? this._secondary.findDeserializationContentConverter(a) : ob;
    }
    
    @Override
    public JavaType refineDeserializationType(final MapperConfig<?> config, final Annotated a, final JavaType baseType) throws JsonMappingException {
        final JavaType t = this._secondary.refineDeserializationType(config, a, baseType);
        return this._primary.refineDeserializationType(config, a, t);
    }
    
    @Override
    public Object findValueInstantiator(final AnnotatedClass ac) {
        final Object result = this._primary.findValueInstantiator(ac);
        return (result == null) ? this._secondary.findValueInstantiator(ac) : result;
    }
    
    @Override
    public Class<?> findPOJOBuilder(final AnnotatedClass ac) {
        final Class<?> result = this._primary.findPOJOBuilder(ac);
        return (result == null) ? this._secondary.findPOJOBuilder(ac) : result;
    }
    
    @Override
    public JsonPOJOBuilder.Value findPOJOBuilderConfig(final AnnotatedClass ac) {
        final JsonPOJOBuilder.Value result = this._primary.findPOJOBuilderConfig(ac);
        return (result == null) ? this._secondary.findPOJOBuilderConfig(ac) : result;
    }
    
    @Deprecated
    @Override
    public boolean hasCreatorAnnotation(final Annotated a) {
        return this._primary.hasCreatorAnnotation(a) || this._secondary.hasCreatorAnnotation(a);
    }
    
    @Deprecated
    @Override
    public JsonCreator.Mode findCreatorBinding(final Annotated a) {
        final JsonCreator.Mode mode = this._primary.findCreatorBinding(a);
        if (mode != null) {
            return mode;
        }
        return this._secondary.findCreatorBinding(a);
    }
    
    @Override
    public JsonCreator.Mode findCreatorAnnotation(final MapperConfig<?> config, final Annotated a) {
        final JsonCreator.Mode mode = this._primary.findCreatorAnnotation(config, a);
        return (mode == null) ? this._secondary.findCreatorAnnotation(config, a) : mode;
    }
    
    @Override
    public PotentialCreator findDefaultCreator(final MapperConfig<?> config, final AnnotatedClass valueClass, final List<PotentialCreator> declaredConstructors, final List<PotentialCreator> declaredFactories) {
        PotentialCreator primaryCtor = this._primary.findDefaultCreator(config, valueClass, declaredConstructors, declaredFactories);
        if (primaryCtor == null) {
            primaryCtor = this._secondary.findDefaultCreator(config, valueClass, declaredConstructors, declaredFactories);
        }
        return primaryCtor;
    }
    
    @Override
    public PropertyName findNameForDeserialization(final Annotated a) {
        return PropertyName.merge(this._primary.findNameForDeserialization(a), this._secondary.findNameForDeserialization(a));
    }
    
    @Override
    public Boolean hasAnySetter(final Annotated a) {
        Boolean b = this._primary.hasAnySetter(a);
        if (b == null) {
            b = this._secondary.hasAnySetter(a);
        }
        return b;
    }
    
    @Override
    public JsonSetter.Value findSetterInfo(final Annotated a) {
        final JsonSetter.Value v2 = this._secondary.findSetterInfo(a);
        final JsonSetter.Value v3 = this._primary.findSetterInfo(a);
        return (v2 == null) ? v3 : v2.withOverrides(v3);
    }
    
    @Override
    public Boolean findMergeInfo(final Annotated a) {
        Boolean b = this._primary.findMergeInfo(a);
        if (b == null) {
            b = this._secondary.findMergeInfo(a);
        }
        return b;
    }
    
    @Deprecated
    @Override
    public boolean hasAnySetterAnnotation(final AnnotatedMethod am) {
        return this._primary.hasAnySetterAnnotation(am) || this._secondary.hasAnySetterAnnotation(am);
    }
    
    protected boolean _isExplicitClassOrOb(final Object maybeCls, final Class<?> implicit) {
        return maybeCls != null && maybeCls != implicit && (!(maybeCls instanceof Class) || !ClassUtil.isBogusClass((Class<?>)maybeCls));
    }
    
    protected Object _explicitClassOrOb(final Object maybeCls, final Class<?> implicit) {
        if (maybeCls == null || maybeCls == implicit) {
            return null;
        }
        if (maybeCls instanceof Class && ClassUtil.isBogusClass((Class<?>)maybeCls)) {
            return null;
        }
        return maybeCls;
    }
}
