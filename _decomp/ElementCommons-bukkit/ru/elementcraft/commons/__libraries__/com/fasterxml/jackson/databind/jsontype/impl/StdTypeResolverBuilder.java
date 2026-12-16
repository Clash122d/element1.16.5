// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.impl;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.AnnotationIntrospector;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.Annotated;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.ClassUtil;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.MapperFeature;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.annotation.NoClass;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanProperty;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.MapperConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.NamedType;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializationConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonTypeInfo;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder;

public class StdTypeResolverBuilder implements TypeResolverBuilder<StdTypeResolverBuilder>
{
    protected JsonTypeInfo.Id _idType;
    protected JsonTypeInfo.As _includeAs;
    protected String _typeProperty;
    protected boolean _typeIdVisible;
    protected Boolean _requireTypeIdForSubtypes;
    protected Class<?> _defaultImpl;
    protected TypeIdResolver _customIdResolver;
    
    public StdTypeResolverBuilder() {
        this._typeIdVisible = false;
    }
    
    protected StdTypeResolverBuilder(final JsonTypeInfo.Id idType, final JsonTypeInfo.As idAs, final String propName) {
        this._typeIdVisible = false;
        this._idType = idType;
        this._includeAs = idAs;
        this._typeProperty = this._propName(propName, idType);
    }
    
    protected StdTypeResolverBuilder(final StdTypeResolverBuilder base, final Class<?> defaultImpl) {
        this._typeIdVisible = false;
        this._idType = base._idType;
        this._includeAs = base._includeAs;
        this._typeProperty = base._typeProperty;
        this._typeIdVisible = base._typeIdVisible;
        this._customIdResolver = base._customIdResolver;
        this._defaultImpl = defaultImpl;
        this._requireTypeIdForSubtypes = base._requireTypeIdForSubtypes;
    }
    
    public StdTypeResolverBuilder(final JsonTypeInfo.Value settings) {
        this._typeIdVisible = false;
        if (settings != null) {
            this.withSettings(settings);
        }
    }
    
    public static StdTypeResolverBuilder noTypeInfoBuilder() {
        final JsonTypeInfo.Value typeInfo = JsonTypeInfo.Value.construct(JsonTypeInfo.Id.NONE, null, null, null, false, null);
        return new StdTypeResolverBuilder().withSettings(typeInfo);
    }
    
    @Override
    public TypeSerializer buildTypeSerializer(final SerializationConfig config, final JavaType baseType, final Collection<NamedType> subtypes) {
        if (this._idType == JsonTypeInfo.Id.NONE) {
            return null;
        }
        if (baseType.isPrimitive() && !this.allowPrimitiveTypes(config, baseType)) {
            return null;
        }
        if (this._idType == JsonTypeInfo.Id.DEDUCTION) {
            return AsDeductionTypeSerializer.instance();
        }
        final TypeIdResolver idRes = this.idResolver(config, baseType, this.subTypeValidator(config), subtypes, true, false);
        switch (this._includeAs) {
            case WRAPPER_ARRAY: {
                return new AsArrayTypeSerializer(idRes, null);
            }
            case PROPERTY: {
                return new AsPropertyTypeSerializer(idRes, null, this._typeProperty);
            }
            case WRAPPER_OBJECT: {
                return new AsWrapperTypeSerializer(idRes, null);
            }
            case EXTERNAL_PROPERTY: {
                return new AsExternalTypeSerializer(idRes, null, this._typeProperty);
            }
            case EXISTING_PROPERTY: {
                return new AsExistingPropertyTypeSerializer(idRes, null, this._typeProperty);
            }
            default: {
                throw new IllegalStateException("Do not know how to construct standard type serializer for inclusion type: " + this._includeAs);
            }
        }
    }
    
    @Override
    public TypeDeserializer buildTypeDeserializer(final DeserializationConfig config, final JavaType baseType, final Collection<NamedType> subtypes) {
        if (this._idType == JsonTypeInfo.Id.NONE) {
            return null;
        }
        if (baseType.isPrimitive() && !this.allowPrimitiveTypes(config, baseType)) {
            return null;
        }
        final PolymorphicTypeValidator subTypeValidator = this.verifyBaseTypeValidity(config, baseType);
        final TypeIdResolver idRes = this.idResolver(config, baseType, subTypeValidator, subtypes, false, true);
        final JavaType defaultImpl = this.defineDefaultImpl(config, baseType);
        if (this._idType == JsonTypeInfo.Id.DEDUCTION) {
            return new AsDeductionTypeDeserializer(baseType, idRes, defaultImpl, config, subtypes);
        }
        switch (this._includeAs) {
            case WRAPPER_ARRAY: {
                return new AsArrayTypeDeserializer(baseType, idRes, this._typeProperty, this._typeIdVisible, defaultImpl);
            }
            case PROPERTY:
            case EXISTING_PROPERTY: {
                return new AsPropertyTypeDeserializer(baseType, idRes, this._typeProperty, this._typeIdVisible, defaultImpl, this._includeAs, this._strictTypeIdHandling(config, baseType));
            }
            case WRAPPER_OBJECT: {
                return new AsWrapperTypeDeserializer(baseType, idRes, this._typeProperty, this._typeIdVisible, defaultImpl);
            }
            case EXTERNAL_PROPERTY: {
                return new AsExternalTypeDeserializer(baseType, idRes, this._typeProperty, this._typeIdVisible, defaultImpl);
            }
            default: {
                throw new IllegalStateException("Do not know how to construct standard type serializer for inclusion type: " + this._includeAs);
            }
        }
    }
    
    protected JavaType defineDefaultImpl(final DeserializationConfig config, final JavaType baseType) {
        if (this._defaultImpl != null) {
            if (this._defaultImpl == Void.class || this._defaultImpl == NoClass.class) {
                return config.getTypeFactory().constructType(this._defaultImpl);
            }
            if (baseType.hasRawClass(this._defaultImpl)) {
                return baseType;
            }
            if (baseType.isTypeOrSuperTypeOf(this._defaultImpl)) {
                return config.getTypeFactory().constructSpecializedType(baseType, this._defaultImpl);
            }
            if (baseType.hasRawClass(this._defaultImpl)) {
                return baseType;
            }
        }
        if (config.isEnabled(MapperFeature.USE_BASE_TYPE_AS_DEFAULT_IMPL) && !baseType.isAbstract()) {
            return baseType;
        }
        return null;
    }
    
    @Override
    public StdTypeResolverBuilder init(final JsonTypeInfo.Id idType, final TypeIdResolver idRes) {
        if (idType == null) {
            throw new IllegalArgumentException("idType cannot be null");
        }
        this._idType = idType;
        this._customIdResolver = idRes;
        this._typeProperty = this._propName(null, idType);
        return this;
    }
    
    @Override
    public StdTypeResolverBuilder init(final JsonTypeInfo.Value settings, final TypeIdResolver idRes) {
        this._customIdResolver = idRes;
        if (settings != null) {
            this.withSettings(settings);
        }
        return this;
    }
    
    @Override
    public StdTypeResolverBuilder inclusion(final JsonTypeInfo.As includeAs) {
        if (includeAs == null) {
            throw new IllegalArgumentException("includeAs cannot be null");
        }
        this._includeAs = includeAs;
        return this;
    }
    
    @Override
    public StdTypeResolverBuilder typeProperty(final String typeIdPropName) {
        this._typeProperty = this._propName(typeIdPropName, this._idType);
        return this;
    }
    
    @Override
    public StdTypeResolverBuilder defaultImpl(final Class<?> defaultImpl) {
        this._defaultImpl = defaultImpl;
        return this;
    }
    
    @Override
    public StdTypeResolverBuilder typeIdVisibility(final boolean isVisible) {
        this._typeIdVisible = isVisible;
        return this;
    }
    
    @Override
    public StdTypeResolverBuilder withDefaultImpl(final Class<?> defaultImpl) {
        if (this._defaultImpl == defaultImpl) {
            return this;
        }
        ClassUtil.verifyMustOverride(StdTypeResolverBuilder.class, this, "withDefaultImpl");
        return new StdTypeResolverBuilder(this, defaultImpl);
    }
    
    @Override
    public StdTypeResolverBuilder withSettings(final JsonTypeInfo.Value settings) {
        this._idType = Objects.requireNonNull(settings.getIdType());
        this._includeAs = settings.getInclusionType();
        this._typeProperty = this._propName(settings.getPropertyName(), this._idType);
        this._defaultImpl = settings.getDefaultImpl();
        this._typeIdVisible = settings.getIdVisible();
        this._requireTypeIdForSubtypes = settings.getRequireTypeIdForSubtypes();
        return this;
    }
    
    protected String _propName(String propName, final JsonTypeInfo.Id idType) {
        if (propName == null || propName.isEmpty()) {
            propName = idType.getDefaultPropertyName();
        }
        return propName;
    }
    
    @Override
    public Class<?> getDefaultImpl() {
        return this._defaultImpl;
    }
    
    public String getTypeProperty() {
        return this._typeProperty;
    }
    
    public boolean isTypeIdVisible() {
        return this._typeIdVisible;
    }
    
    protected TypeIdResolver idResolver(final MapperConfig<?> config, final JavaType baseType, final PolymorphicTypeValidator subtypeValidator, final Collection<NamedType> subtypes, final boolean forSer, final boolean forDeser) {
        if (this._customIdResolver != null) {
            return this._customIdResolver;
        }
        if (this._idType == null) {
            throw new IllegalStateException("Cannot build, 'init()' not yet called");
        }
        switch (this._idType) {
            case DEDUCTION:
            case CLASS: {
                return ClassNameIdResolver.construct(baseType, config, subtypeValidator);
            }
            case MINIMAL_CLASS: {
                return MinimalClassNameIdResolver.construct(baseType, config, subtypeValidator);
            }
            case SIMPLE_NAME: {
                return SimpleNameIdResolver.construct(config, baseType, subtypes, forSer, forDeser);
            }
            case NAME: {
                return TypeNameIdResolver.construct(config, baseType, subtypes, forSer, forDeser);
            }
            case NONE: {
                return null;
            }
            default: {
                throw new IllegalStateException("Do not know how to construct standard type id resolver for idType: " + this._idType);
            }
        }
    }
    
    public PolymorphicTypeValidator subTypeValidator(final MapperConfig<?> config) {
        return config.getPolymorphicTypeValidator();
    }
    
    protected PolymorphicTypeValidator verifyBaseTypeValidity(final MapperConfig<?> config, final JavaType baseType) {
        final PolymorphicTypeValidator ptv = this.subTypeValidator(config);
        if (this._idType == JsonTypeInfo.Id.CLASS || this._idType == JsonTypeInfo.Id.MINIMAL_CLASS) {
            final PolymorphicTypeValidator.Validity validity = ptv.validateBaseType(config, baseType);
            if (validity == PolymorphicTypeValidator.Validity.DENIED) {
                return this.reportInvalidBaseType(config, baseType, ptv);
            }
            if (validity == PolymorphicTypeValidator.Validity.ALLOWED) {
                return LaissezFaireSubTypeValidator.instance;
            }
        }
        return ptv;
    }
    
    protected PolymorphicTypeValidator reportInvalidBaseType(final MapperConfig<?> config, final JavaType baseType, final PolymorphicTypeValidator ptv) {
        throw new IllegalArgumentException(String.format("Configured `PolymorphicTypeValidator` (of type %s) denied resolution of all subtypes of base type %s", ClassUtil.classNameOf(ptv), ClassUtil.classNameOf(baseType.getRawClass())));
    }
    
    protected boolean allowPrimitiveTypes(final MapperConfig<?> config, final JavaType baseType) {
        return false;
    }
    
    protected boolean _strictTypeIdHandling(final DeserializationConfig config, final JavaType baseType) {
        if (this._requireTypeIdForSubtypes != null && baseType.isConcrete()) {
            return this._requireTypeIdForSubtypes;
        }
        return config.isEnabled(MapperFeature.REQUIRE_TYPE_ID_FOR_SUBTYPES) || this._hasTypeResolver(config, baseType);
    }
    
    protected boolean _hasTypeResolver(final DeserializationConfig config, final JavaType baseType) {
        final AnnotatedClass ac = AnnotatedClassResolver.resolveWithoutSuperTypes(config, baseType.getRawClass());
        final AnnotationIntrospector ai = config.getAnnotationIntrospector();
        return ai.findPolymorphicTypeInfo(config, ac) != null;
    }
}
