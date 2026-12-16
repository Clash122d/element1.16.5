// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser;

import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.NavigableMap;
import java.util.TreeMap;
import java.util.SortedMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.AbstractMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.NavigableSet;
import java.util.Deque;
import java.util.AbstractSet;
import java.util.AbstractList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.TreeSet;
import java.util.SortedSet;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonCreator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.EnumNamingStrategy;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.EnumNamingStrategyFactory;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.TokenBufferDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.TypeFactory;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.StringDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.TokenBuffer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.DateDeserializers;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.JdkDeserializers;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.NumberDeserializers;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializers;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.NamedType;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.AtomicReferenceDeserializer;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.ReferenceType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonNode;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.EnumResolver;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.MapperFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.EnumDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.MapLikeType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonIncludeProperties;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.MapDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer;
import java.util.EnumMap;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.KeyDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.MapType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.CollectionLikeType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.ArrayBlockingQueueDeserializer;
import java.util.concurrent.ArrayBlockingQueue;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer;
import java.util.EnumSet;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.CollectionType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.ArrayType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.ConfigOverride;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonSetter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.Nulls;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanProperty;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.PropertyMetadata;
import java.math.BigDecimal;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.NameTransformer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JacksonInject;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.AnnotationIntrospector;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.HandlerInstantiator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.ClassUtil;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.PotentialCreator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.ConstructorDetector;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.PotentialCreators;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.MapperConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.impl.CreatorCollector;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.Annotated;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanDescription;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.AbstractTypeResolver;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.PropertyName;
import java.io.Serializable;

public abstract class BasicDeserializerFactory extends DeserializerFactory implements Serializable
{
    private static final Class<?> CLASS_OBJECT;
    private static final Class<?> CLASS_STRING;
    private static final Class<?> CLASS_CHAR_SEQUENCE;
    private static final Class<?> CLASS_ITERABLE;
    private static final Class<?> CLASS_MAP_ENTRY;
    private static final Class<?> CLASS_SERIALIZABLE;
    protected static final PropertyName UNWRAPPED_CREATOR_PARAM_NAME;
    protected final DeserializerFactoryConfig _factoryConfig;
    
    protected BasicDeserializerFactory(final DeserializerFactoryConfig config) {
        this._factoryConfig = config;
    }
    
    public DeserializerFactoryConfig getFactoryConfig() {
        return this._factoryConfig;
    }
    
    protected abstract DeserializerFactory withConfig(final DeserializerFactoryConfig p0);
    
    @Override
    public final DeserializerFactory withAdditionalDeserializers(final Deserializers additional) {
        return this.withConfig(this._factoryConfig.withAdditionalDeserializers(additional));
    }
    
    @Override
    public final DeserializerFactory withAdditionalKeyDeserializers(final KeyDeserializers additional) {
        return this.withConfig(this._factoryConfig.withAdditionalKeyDeserializers(additional));
    }
    
    @Override
    public final DeserializerFactory withDeserializerModifier(final BeanDeserializerModifier modifier) {
        return this.withConfig(this._factoryConfig.withDeserializerModifier(modifier));
    }
    
    @Override
    public final DeserializerFactory withAbstractTypeResolver(final AbstractTypeResolver resolver) {
        return this.withConfig(this._factoryConfig.withAbstractTypeResolver(resolver));
    }
    
    @Override
    public final DeserializerFactory withValueInstantiators(final ValueInstantiators instantiators) {
        return this.withConfig(this._factoryConfig.withValueInstantiators(instantiators));
    }
    
    @Override
    public JavaType mapAbstractType(final DeserializationConfig config, JavaType type) throws JsonMappingException {
        while (true) {
            final JavaType next = this._mapAbstractType2(config, type);
            if (next == null) {
                return type;
            }
            final Class<?> prevCls = type.getRawClass();
            final Class<?> nextCls = next.getRawClass();
            if (prevCls == nextCls || !prevCls.isAssignableFrom(nextCls)) {
                throw new IllegalArgumentException("Invalid abstract type resolution from " + type + " to " + next + ": latter is not a subtype of former");
            }
            type = next;
        }
    }
    
    private JavaType _mapAbstractType2(final DeserializationConfig config, final JavaType type) throws JsonMappingException {
        final Class<?> currClass = type.getRawClass();
        if (this._factoryConfig.hasAbstractTypeResolvers()) {
            for (final AbstractTypeResolver resolver : this._factoryConfig.abstractTypeResolvers()) {
                final JavaType concrete = resolver.findTypeMapping(config, type);
                if (concrete != null && !concrete.hasRawClass(currClass)) {
                    return concrete;
                }
            }
        }
        return null;
    }
    
    @Override
    public ValueInstantiator findValueInstantiator(final DeserializationContext ctxt, final BeanDescription beanDesc) throws JsonMappingException {
        final DeserializationConfig config = ctxt.getConfig();
        ValueInstantiator instantiator = null;
        final AnnotatedClass ac = beanDesc.getClassInfo();
        final Object instDef = config.getAnnotationIntrospector().findValueInstantiator(ac);
        if (instDef != null) {
            instantiator = this._valueInstantiatorInstance(config, ac, instDef);
        }
        if (instantiator == null) {
            instantiator = JDKValueInstantiators.findStdValueInstantiator(config, beanDesc.getBeanClass());
            if (instantiator == null) {
                instantiator = this._constructDefaultValueInstantiator(ctxt, beanDesc);
            }
        }
        if (this._factoryConfig.hasValueInstantiators()) {
            for (final ValueInstantiators insts : this._factoryConfig.valueInstantiators()) {
                instantiator = insts.findValueInstantiator(config, beanDesc, instantiator);
                if (instantiator == null) {
                    ctxt.reportBadTypeDefinition(beanDesc, "Broken registered ValueInstantiators (of type %s): returned null ValueInstantiator", insts.getClass().getName());
                }
            }
        }
        if (instantiator != null) {
            instantiator = instantiator.createContextual(ctxt, beanDesc);
        }
        return instantiator;
    }
    
    protected ValueInstantiator _constructDefaultValueInstantiator(final DeserializationContext ctxt, final BeanDescription beanDesc) throws JsonMappingException {
        final MapperConfig<?> config = ctxt.getConfig();
        final PotentialCreators potentialCreators = beanDesc.getPotentialCreators();
        final ConstructorDetector ctorDetector = config.getConstructorDetector();
        final VisibilityChecker<?> vchecker = config.getDefaultVisibilityChecker(beanDesc.getBeanClass(), beanDesc.getClassInfo());
        final CreatorCollector creators = new CreatorCollector(beanDesc, config);
        if (potentialCreators.hasPropertiesBased()) {
            final PotentialCreator primaryPropsBased = potentialCreators.propertiesBased;
            if (primaryPropsBased.paramCount() == 0) {
                creators.setDefaultCreator(primaryPropsBased.creator());
            }
            else {
                this._addSelectedPropertiesBasedCreator(ctxt, beanDesc, creators, CreatorCandidate.construct(config.getAnnotationIntrospector(), primaryPropsBased.creator(), primaryPropsBased.propertyDefs()));
            }
        }
        final boolean hasExplicitDelegating = this._addExplicitDelegatingCreators(ctxt, beanDesc, creators, potentialCreators.getExplicitDelegating());
        if (beanDesc.getType().isConcrete()) {
            final boolean isNonStaticInnerClass = beanDesc.isNonStaticInnerClass();
            if (!isNonStaticInnerClass) {
                if (!creators.hasDefaultCreator()) {
                    final AnnotatedConstructor defaultCtor = beanDesc.findDefaultConstructor();
                    if (defaultCtor != null) {
                        creators.setDefaultCreator(defaultCtor);
                    }
                }
                final boolean findImplicit = ctorDetector.shouldIntrospectorImplicitConstructors(beanDesc.getBeanClass());
                if (findImplicit) {
                    this._addImplicitDelegatingConstructors(ctxt, beanDesc, vchecker, creators, potentialCreators.getImplicitDelegatingConstructors());
                }
            }
        }
        if (!hasExplicitDelegating) {
            this._addImplicitDelegatingFactories(ctxt, vchecker, creators, potentialCreators.getImplicitDelegatingFactories());
        }
        return creators.constructValueInstantiator(ctxt);
    }
    
    public ValueInstantiator _valueInstantiatorInstance(final DeserializationConfig config, final Annotated annotated, final Object instDef) throws JsonMappingException {
        if (instDef == null) {
            return null;
        }
        if (instDef instanceof ValueInstantiator) {
            return (ValueInstantiator)instDef;
        }
        if (!(instDef instanceof Class)) {
            throw new IllegalStateException("AnnotationIntrospector returned key deserializer definition of type " + instDef.getClass().getName() + "; expected type KeyDeserializer or Class<KeyDeserializer> instead");
        }
        final Class<?> instClass = (Class<?>)instDef;
        if (ClassUtil.isBogusClass(instClass)) {
            return null;
        }
        if (!ValueInstantiator.class.isAssignableFrom(instClass)) {
            throw new IllegalStateException("AnnotationIntrospector returned Class " + instClass.getName() + "; expected Class<ValueInstantiator>");
        }
        final HandlerInstantiator hi = config.getHandlerInstantiator();
        if (hi != null) {
            final ValueInstantiator inst = hi.valueInstantiatorInstance(config, annotated, instClass);
            if (inst != null) {
                return inst;
            }
        }
        return ClassUtil.createInstance(instClass, config.canOverrideAccessModifiers());
    }
    
    private boolean _addExplicitDelegatingCreators(final DeserializationContext ctxt, final BeanDescription beanDesc, final CreatorCollector creators, final List<PotentialCreator> potentials) throws JsonMappingException {
        final AnnotationIntrospector intr = ctxt.getAnnotationIntrospector();
        boolean added = false;
        for (final PotentialCreator ctor : potentials) {
            added |= this._addExplicitDelegatingCreator(ctxt, beanDesc, creators, CreatorCandidate.construct(intr, ctor.creator(), null));
        }
        return added;
    }
    
    private void _addImplicitDelegatingConstructors(final DeserializationContext ctxt, final BeanDescription beanDesc, final VisibilityChecker<?> vchecker, final CreatorCollector creators, final List<PotentialCreator> potentials) throws JsonMappingException {
        final AnnotationIntrospector intr = ctxt.getAnnotationIntrospector();
        for (final PotentialCreator candidate : potentials) {
            final int argCount = candidate.paramCount();
            final AnnotatedWithParams ctor = candidate.creator();
            if (argCount == 1) {
                this._handleSingleArgumentCreator(creators, ctor, false, vchecker.isCreatorVisible(ctor));
            }
            else {
                final SettableBeanProperty[] properties = new SettableBeanProperty[argCount];
                int injectCount = 0;
                for (int i = 0; i < argCount; ++i) {
                    final AnnotatedParameter param = ctor.getParameter(i);
                    final JacksonInject.Value injectable = intr.findInjectableValue(param);
                    if (injectable != null) {
                        ++injectCount;
                        properties[i] = this.constructCreatorProperty(ctxt, beanDesc, null, i, param, injectable);
                    }
                    else {
                        final NameTransformer unwrapper = intr.findUnwrappingNameTransformer(param);
                        if (unwrapper != null) {
                            this._reportUnwrappedCreatorProperty(ctxt, beanDesc, param);
                        }
                    }
                }
                if (injectCount + 1 != argCount) {
                    continue;
                }
                creators.addDelegatingCreator(ctor, false, properties, 0);
            }
        }
    }
    
    private void _addImplicitDelegatingFactories(final DeserializationContext ctxt, final VisibilityChecker<?> vchecker, final CreatorCollector creators, final List<PotentialCreator> potentials) throws JsonMappingException {
        for (final PotentialCreator candidate : potentials) {
            final int argCount = candidate.paramCount();
            final AnnotatedWithParams factory = candidate.creator();
            if (argCount == 1) {
                this._handleSingleArgumentCreator(creators, factory, false, vchecker.isCreatorVisible(factory));
            }
        }
    }
    
    private boolean _addExplicitDelegatingCreator(final DeserializationContext ctxt, final BeanDescription beanDesc, final CreatorCollector creators, final CreatorCandidate candidate) throws JsonMappingException {
        int ix = -1;
        final int argCount = candidate.paramCount();
        final SettableBeanProperty[] properties = new SettableBeanProperty[argCount];
        if (argCount == 0) {
            creators.addPropertyCreator(candidate.creator(), true, properties);
            return true;
        }
        for (int i = 0; i < argCount; ++i) {
            final AnnotatedParameter param = candidate.parameter(i);
            final JacksonInject.Value injectId = candidate.injection(i);
            if (injectId != null) {
                properties[i] = this.constructCreatorProperty(ctxt, beanDesc, null, i, param, injectId);
            }
            else if (ix < 0) {
                ix = i;
            }
            else {
                ctxt.reportBadTypeDefinition(beanDesc, "More than one argument (#%d and #%d) left as delegating for Creator %s: only one allowed", ix, i, candidate);
            }
        }
        if (ix < 0) {
            ctxt.reportBadTypeDefinition(beanDesc, "No argument left as delegating for Creator %s: exactly one required", candidate);
        }
        if (argCount == 1) {
            return this._handleSingleArgumentCreator(creators, candidate.creator(), true, true);
        }
        creators.addDelegatingCreator(candidate.creator(), true, properties, ix);
        return true;
    }
    
    private void _addSelectedPropertiesBasedCreator(final DeserializationContext ctxt, final BeanDescription beanDesc, final CreatorCollector creators, final CreatorCandidate candidate) throws JsonMappingException {
        final int paramCount = candidate.paramCount();
        final SettableBeanProperty[] properties = new SettableBeanProperty[paramCount];
        int anySetterIx = -1;
        for (int i = 0; i < paramCount; ++i) {
            final JacksonInject.Value injectId = candidate.injection(i);
            final AnnotatedParameter param = candidate.parameter(i);
            final PropertyName name = candidate.paramName(i);
            final boolean isAnySetter = Boolean.TRUE.equals(ctxt.getAnnotationIntrospector().hasAnySetter(param));
            if (isAnySetter) {
                if (anySetterIx >= 0) {
                    ctxt.reportBadTypeDefinition(beanDesc, "More than one 'any-setter' specified (parameter #%d vs #%d)", anySetterIx, i);
                }
                else {
                    anySetterIx = i;
                }
            }
            else if (name == null) {
                final NameTransformer unwrapper = ctxt.getAnnotationIntrospector().findUnwrappingNameTransformer(param);
                if (unwrapper != null) {
                    this._reportUnwrappedCreatorProperty(ctxt, beanDesc, param);
                }
                if (name == null && injectId == null) {
                    ctxt.reportBadTypeDefinition(beanDesc, "Argument #%d of Creator %s has no property name (and is not Injectable): can not use as property-based Creator", i, candidate);
                }
            }
            properties[i] = this.constructCreatorProperty(ctxt, beanDesc, name, i, param, injectId);
        }
        creators.addPropertyCreator(candidate.creator(), true, properties);
    }
    
    private boolean _handleSingleArgumentCreator(final CreatorCollector creators, final AnnotatedWithParams ctor, final boolean isCreator, final boolean isVisible) {
        final Class<?> type = ctor.getRawParameterType(0);
        if (type == String.class || type == BasicDeserializerFactory.CLASS_CHAR_SEQUENCE) {
            if (isCreator || isVisible) {
                creators.addStringCreator(ctor, isCreator);
            }
            return true;
        }
        if (type == Integer.TYPE || type == Integer.class) {
            if (isCreator || isVisible) {
                creators.addIntCreator(ctor, isCreator);
            }
            return true;
        }
        if (type == Long.TYPE || type == Long.class) {
            if (isCreator || isVisible) {
                creators.addLongCreator(ctor, isCreator);
            }
            return true;
        }
        if (type == Double.TYPE || type == Double.class) {
            if (isCreator || isVisible) {
                creators.addDoubleCreator(ctor, isCreator);
            }
            return true;
        }
        if (type == Boolean.TYPE || type == Boolean.class) {
            if (isCreator || isVisible) {
                creators.addBooleanCreator(ctor, isCreator);
            }
            return true;
        }
        if (type == BigInteger.class && (isCreator || isVisible)) {
            creators.addBigIntegerCreator(ctor, isCreator);
        }
        if (type == BigDecimal.class && (isCreator || isVisible)) {
            creators.addBigDecimalCreator(ctor, isCreator);
        }
        if (isCreator) {
            creators.addDelegatingCreator(ctor, isCreator, null, 0);
            return true;
        }
        return false;
    }
    
    private void _reportUnwrappedCreatorProperty(final DeserializationContext ctxt, final BeanDescription beanDesc, final AnnotatedParameter param) throws JsonMappingException {
        ctxt.reportBadTypeDefinition(beanDesc, "Cannot define Creator parameter %d as `@JsonUnwrapped`: combination not yet supported", param.getIndex());
    }
    
    protected SettableBeanProperty constructCreatorProperty(final DeserializationContext ctxt, final BeanDescription beanDesc, final PropertyName name, final int index, final AnnotatedParameter param, final JacksonInject.Value injectable) throws JsonMappingException {
        final DeserializationConfig config = ctxt.getConfig();
        final AnnotationIntrospector intr = ctxt.getAnnotationIntrospector();
        PropertyMetadata metadata;
        PropertyName wrapperName;
        if (intr == null) {
            metadata = PropertyMetadata.STD_REQUIRED_OR_OPTIONAL;
            wrapperName = null;
        }
        else {
            final Boolean b = intr.hasRequiredMarker(param);
            final String desc = intr.findPropertyDescription(param);
            final Integer idx = intr.findPropertyIndex(param);
            final String def = intr.findPropertyDefaultValue(param);
            metadata = PropertyMetadata.construct(b, desc, idx, def);
            wrapperName = intr.findWrapperName(param);
        }
        final JavaType type = this.resolveMemberAndTypeAnnotations(ctxt, param, param.getType());
        final BeanProperty.Std property = new BeanProperty.Std(name, type, wrapperName, param, metadata);
        TypeDeserializer typeDeser = type.getTypeHandler();
        if (typeDeser == null) {
            typeDeser = this.findTypeDeserializer(config, type);
        }
        metadata = this._getSetterInfo(config, property, metadata);
        SettableBeanProperty prop = CreatorProperty.construct(name, type, property.getWrapperName(), typeDeser, beanDesc.getClassAnnotations(), param, index, injectable, metadata);
        JsonDeserializer<?> deser = this.findDeserializerFromAnnotation(ctxt, param);
        if (deser == null) {
            deser = type.getValueHandler();
        }
        if (deser != null) {
            deser = ctxt.handlePrimaryContextualization(deser, prop, type);
            prop = prop.withValueDeserializer(deser);
        }
        return prop;
    }
    
    private PropertyMetadata _getSetterInfo(final MapperConfig<?> config, final BeanProperty prop, PropertyMetadata metadata) {
        final AnnotationIntrospector intr = config.getAnnotationIntrospector();
        final boolean needMerge = true;
        Nulls valueNulls = null;
        Nulls contentNulls = null;
        final AnnotatedMember prim = prop.getMember();
        if (prim != null) {
            if (intr != null) {
                final JsonSetter.Value setterInfo = intr.findSetterInfo(prim);
                if (setterInfo != null) {
                    valueNulls = setterInfo.nonDefaultValueNulls();
                    contentNulls = setterInfo.nonDefaultContentNulls();
                }
            }
            if (needMerge || valueNulls == null || contentNulls == null) {
                final ConfigOverride co = config.getConfigOverride(prop.getType().getRawClass());
                final JsonSetter.Value setterInfo2 = co.getSetterInfo();
                if (setterInfo2 != null) {
                    if (valueNulls == null) {
                        valueNulls = setterInfo2.nonDefaultValueNulls();
                    }
                    if (contentNulls == null) {
                        contentNulls = setterInfo2.nonDefaultContentNulls();
                    }
                }
            }
        }
        if (needMerge || valueNulls == null || contentNulls == null) {
            final JsonSetter.Value setterInfo = config.getDefaultSetterInfo();
            if (valueNulls == null) {
                valueNulls = setterInfo.nonDefaultValueNulls();
            }
            if (contentNulls == null) {
                contentNulls = setterInfo.nonDefaultContentNulls();
            }
        }
        if (valueNulls != null || contentNulls != null) {
            metadata = metadata.withNulls(valueNulls, contentNulls);
        }
        return metadata;
    }
    
    @Override
    public JsonDeserializer<?> createArrayDeserializer(final DeserializationContext ctxt, final ArrayType type, final BeanDescription beanDesc) throws JsonMappingException {
        final DeserializationConfig config = ctxt.getConfig();
        final JavaType elemType = type.getContentType();
        final JsonDeserializer<Object> contentDeser = elemType.getValueHandler();
        TypeDeserializer elemTypeDeser = elemType.getTypeHandler();
        if (elemTypeDeser == null) {
            elemTypeDeser = this.findTypeDeserializer(config, elemType);
        }
        JsonDeserializer<?> deser = this._findCustomArrayDeserializer(type, config, beanDesc, elemTypeDeser, contentDeser);
        if (deser == null) {
            if (contentDeser == null) {
                if (elemType.isPrimitive()) {
                    deser = PrimitiveArrayDeserializers.forType(elemType.getRawClass());
                }
                else if (elemType.hasRawClass(String.class)) {
                    deser = StringArrayDeserializer.instance;
                }
            }
            if (deser == null) {
                deser = new ObjectArrayDeserializer(type, contentDeser, elemTypeDeser);
            }
        }
        if (this._factoryConfig.hasDeserializerModifiers()) {
            for (final BeanDeserializerModifier mod : this._factoryConfig.deserializerModifiers()) {
                deser = mod.modifyArrayDeserializer(config, type, beanDesc, deser);
            }
        }
        return deser;
    }
    
    @Override
    public JsonDeserializer<?> createCollectionDeserializer(final DeserializationContext ctxt, CollectionType type, BeanDescription beanDesc) throws JsonMappingException {
        final JavaType contentType = type.getContentType();
        final JsonDeserializer<Object> contentDeser = contentType.getValueHandler();
        final DeserializationConfig config = ctxt.getConfig();
        TypeDeserializer contentTypeDeser = contentType.getTypeHandler();
        if (contentTypeDeser == null) {
            contentTypeDeser = this.findTypeDeserializer(config, contentType);
        }
        JsonDeserializer<?> deser = this._findCustomCollectionDeserializer(type, config, beanDesc, contentTypeDeser, contentDeser);
        if (deser == null) {
            final Class<?> collectionClass = type.getRawClass();
            if (contentDeser == null && EnumSet.class.isAssignableFrom(collectionClass)) {
                deser = new EnumSetDeserializer(contentType, null, contentTypeDeser);
            }
        }
        if (deser == null) {
            if (type.isInterface() || type.isAbstract()) {
                final CollectionType implType = this._mapAbstractCollectionType(type, config);
                if (implType != null) {
                    type = implType;
                    beanDesc = config.introspectForCreation(type);
                }
            }
            if (deser == null) {
                final ValueInstantiator inst = this.findValueInstantiator(ctxt, beanDesc);
                if (!inst.canCreateUsingDefault()) {
                    if (type.hasRawClass(ArrayBlockingQueue.class)) {
                        return new ArrayBlockingQueueDeserializer(type, contentDeser, contentTypeDeser, inst);
                    }
                    deser = JavaUtilCollectionsDeserializers.findForCollection(ctxt, type);
                    if (deser != null) {
                        return deser;
                    }
                }
                if (contentType.hasRawClass(String.class)) {
                    deser = new StringCollectionDeserializer(type, contentDeser, inst);
                }
                else {
                    deser = new CollectionDeserializer(type, contentDeser, contentTypeDeser, inst);
                }
            }
        }
        if (this._factoryConfig.hasDeserializerModifiers()) {
            for (final BeanDeserializerModifier mod : this._factoryConfig.deserializerModifiers()) {
                deser = mod.modifyCollectionDeserializer(config, type, beanDesc, deser);
            }
        }
        return deser;
    }
    
    protected CollectionType _mapAbstractCollectionType(final JavaType type, final DeserializationConfig config) {
        final Class<?> collectionClass = ContainerDefaultMappings.findCollectionFallback(type);
        if (collectionClass != null) {
            return (CollectionType)config.getTypeFactory().constructSpecializedType(type, collectionClass, true);
        }
        return null;
    }
    
    @Override
    public JsonDeserializer<?> createCollectionLikeDeserializer(final DeserializationContext ctxt, final CollectionLikeType type, final BeanDescription beanDesc) throws JsonMappingException {
        final JavaType contentType = type.getContentType();
        final JsonDeserializer<Object> contentDeser = contentType.getValueHandler();
        final DeserializationConfig config = ctxt.getConfig();
        TypeDeserializer contentTypeDeser = contentType.getTypeHandler();
        if (contentTypeDeser == null) {
            contentTypeDeser = this.findTypeDeserializer(config, contentType);
        }
        JsonDeserializer<?> deser = this._findCustomCollectionLikeDeserializer(type, config, beanDesc, contentTypeDeser, contentDeser);
        if (deser != null && this._factoryConfig.hasDeserializerModifiers()) {
            for (final BeanDeserializerModifier mod : this._factoryConfig.deserializerModifiers()) {
                deser = mod.modifyCollectionLikeDeserializer(config, type, beanDesc, deser);
            }
        }
        return deser;
    }
    
    @Override
    public JsonDeserializer<?> createMapDeserializer(final DeserializationContext ctxt, MapType type, BeanDescription beanDesc) throws JsonMappingException {
        final DeserializationConfig config = ctxt.getConfig();
        final JavaType keyType = type.getKeyType();
        final JavaType contentType = type.getContentType();
        final JsonDeserializer<Object> contentDeser = contentType.getValueHandler();
        final KeyDeserializer keyDes = keyType.getValueHandler();
        TypeDeserializer contentTypeDeser = contentType.getTypeHandler();
        if (contentTypeDeser == null) {
            contentTypeDeser = this.findTypeDeserializer(config, contentType);
        }
        JsonDeserializer<?> deser = this._findCustomMapDeserializer(type, config, beanDesc, keyDes, contentTypeDeser, contentDeser);
        if (deser == null) {
            Class<?> mapClass = type.getRawClass();
            if (EnumMap.class.isAssignableFrom(mapClass)) {
                ValueInstantiator inst;
                if (mapClass == EnumMap.class) {
                    inst = null;
                }
                else {
                    inst = this.findValueInstantiator(ctxt, beanDesc);
                }
                if (!keyType.isEnumImplType()) {
                    throw new IllegalArgumentException("Cannot construct EnumMap; generic (key) type not available");
                }
                deser = new EnumMapDeserializer(type, inst, null, contentDeser, contentTypeDeser, null);
            }
            if (deser == null) {
                if (type.isInterface() || type.isAbstract()) {
                    final MapType implType = this._mapAbstractMapType(type, config);
                    if (implType != null) {
                        type = implType;
                        mapClass = type.getRawClass();
                        beanDesc = config.introspectForCreation(type);
                    }
                    else {
                        if (type.getTypeHandler() == null) {
                            throw new IllegalArgumentException("Cannot find a deserializer for non-concrete Map type " + type);
                        }
                        deser = AbstractDeserializer.constructForNonPOJO(beanDesc);
                    }
                }
                else {
                    deser = JavaUtilCollectionsDeserializers.findForMap(ctxt, type);
                    if (deser != null) {
                        return deser;
                    }
                }
                if (deser == null) {
                    final ValueInstantiator inst = this.findValueInstantiator(ctxt, beanDesc);
                    final MapDeserializer md = new MapDeserializer(type, inst, keyDes, contentDeser, contentTypeDeser);
                    final JsonIgnoreProperties.Value ignorals = config.getDefaultPropertyIgnorals(Map.class, beanDesc.getClassInfo());
                    final Set<String> ignored = (ignorals == null) ? null : ignorals.findIgnoredForDeserialization();
                    md.setIgnorableProperties(ignored);
                    final JsonIncludeProperties.Value inclusions = config.getDefaultPropertyInclusions(Map.class, beanDesc.getClassInfo());
                    final Set<String> included = (inclusions == null) ? null : inclusions.getIncluded();
                    md.setIncludableProperties(included);
                    deser = md;
                }
            }
        }
        if (this._factoryConfig.hasDeserializerModifiers()) {
            for (final BeanDeserializerModifier mod : this._factoryConfig.deserializerModifiers()) {
                deser = mod.modifyMapDeserializer(config, type, beanDesc, deser);
            }
        }
        return deser;
    }
    
    protected MapType _mapAbstractMapType(final JavaType type, final DeserializationConfig config) {
        final Class<?> mapClass = ContainerDefaultMappings.findMapFallback(type);
        if (mapClass != null) {
            return (MapType)config.getTypeFactory().constructSpecializedType(type, mapClass, true);
        }
        return null;
    }
    
    @Override
    public JsonDeserializer<?> createMapLikeDeserializer(final DeserializationContext ctxt, final MapLikeType type, final BeanDescription beanDesc) throws JsonMappingException {
        final JavaType keyType = type.getKeyType();
        final JavaType contentType = type.getContentType();
        final DeserializationConfig config = ctxt.getConfig();
        final JsonDeserializer<Object> contentDeser = contentType.getValueHandler();
        final KeyDeserializer keyDes = keyType.getValueHandler();
        TypeDeserializer contentTypeDeser = contentType.getTypeHandler();
        if (contentTypeDeser == null) {
            contentTypeDeser = this.findTypeDeserializer(config, contentType);
        }
        JsonDeserializer<?> deser = this._findCustomMapLikeDeserializer(type, config, beanDesc, keyDes, contentTypeDeser, contentDeser);
        if (deser != null && this._factoryConfig.hasDeserializerModifiers()) {
            for (final BeanDeserializerModifier mod : this._factoryConfig.deserializerModifiers()) {
                deser = mod.modifyMapLikeDeserializer(config, type, beanDesc, deser);
            }
        }
        return deser;
    }
    
    @Override
    public JsonDeserializer<?> createEnumDeserializer(final DeserializationContext ctxt, final JavaType type, final BeanDescription beanDesc) throws JsonMappingException {
        final DeserializationConfig config = ctxt.getConfig();
        final Class<?> enumClass = type.getRawClass();
        JsonDeserializer<?> deser = this._findCustomEnumDeserializer(enumClass, config, beanDesc);
        if (deser == null) {
            if (enumClass == Enum.class) {
                return AbstractDeserializer.constructForNonPOJO(beanDesc);
            }
            final ValueInstantiator valueInstantiator = this._constructDefaultValueInstantiator(ctxt, beanDesc);
            final SettableBeanProperty[] creatorProps = (SettableBeanProperty[])((valueInstantiator == null) ? null : valueInstantiator.getFromObjectArguments(ctxt.getConfig()));
            for (final AnnotatedMethod factory : beanDesc.getFactoryMethods()) {
                if (this._hasCreatorAnnotation(config, factory)) {
                    if (factory.getParameterCount() == 0) {
                        deser = EnumDeserializer.deserializerForNoArgsCreator(config, enumClass, factory);
                        break;
                    }
                    final Class<?> returnType = factory.getRawReturnType();
                    if (!returnType.isAssignableFrom(enumClass)) {
                        ctxt.reportBadDefinition(type, String.format("Invalid `@JsonCreator` annotated Enum factory method [%s]: needs to return compatible type", factory.toString()));
                    }
                    deser = EnumDeserializer.deserializerForCreator(config, enumClass, factory, valueInstantiator, creatorProps);
                    break;
                }
            }
            if (deser == null) {
                deser = new EnumDeserializer(this.constructEnumResolver(enumClass, config, beanDesc), config.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS), this.constructEnumNamingStrategyResolver(config, beanDesc.getClassInfo()), EnumResolver.constructUsingToString(config, beanDesc.getClassInfo()));
            }
        }
        if (this._factoryConfig.hasDeserializerModifiers()) {
            for (final BeanDeserializerModifier mod : this._factoryConfig.deserializerModifiers()) {
                deser = mod.modifyEnumDeserializer(config, type, beanDesc, deser);
            }
        }
        return deser;
    }
    
    @Override
    public JsonDeserializer<?> createTreeDeserializer(final DeserializationConfig config, final JavaType nodeType, final BeanDescription beanDesc) throws JsonMappingException {
        final Class<? extends JsonNode> nodeClass = (Class<? extends JsonNode>)nodeType.getRawClass();
        final JsonDeserializer<?> custom = this._findCustomTreeNodeDeserializer(nodeClass, config, beanDesc);
        if (custom != null) {
            return custom;
        }
        return JsonNodeDeserializer.getDeserializer(nodeClass);
    }
    
    @Override
    public JsonDeserializer<?> createReferenceDeserializer(final DeserializationContext ctxt, final ReferenceType type, final BeanDescription beanDesc) throws JsonMappingException {
        final JavaType contentType = type.getContentType();
        final JsonDeserializer<Object> contentDeser = contentType.getValueHandler();
        final DeserializationConfig config = ctxt.getConfig();
        TypeDeserializer contentTypeDeser = contentType.getTypeHandler();
        if (contentTypeDeser == null) {
            contentTypeDeser = this.findTypeDeserializer(config, contentType);
        }
        JsonDeserializer<?> deser = this._findCustomReferenceDeserializer(type, config, beanDesc, contentTypeDeser, contentDeser);
        if (deser == null && type.isTypeOrSubTypeOf(AtomicReference.class)) {
            final Class<?> rawType = type.getRawClass();
            ValueInstantiator inst;
            if (rawType == AtomicReference.class) {
                inst = null;
            }
            else {
                inst = this.findValueInstantiator(ctxt, beanDesc);
            }
            return new AtomicReferenceDeserializer(type, inst, contentTypeDeser, contentDeser);
        }
        if (deser != null && this._factoryConfig.hasDeserializerModifiers()) {
            for (final BeanDeserializerModifier mod : this._factoryConfig.deserializerModifiers()) {
                deser = mod.modifyReferenceDeserializer(config, type, beanDesc, deser);
            }
        }
        return deser;
    }
    
    @Override
    public TypeDeserializer findTypeDeserializer(final DeserializationConfig config, final JavaType baseType) throws JsonMappingException {
        final BeanDescription bean = config.introspectClassAnnotations(baseType.getRawClass());
        final AnnotatedClass ac = bean.getClassInfo();
        final AnnotationIntrospector ai = config.getAnnotationIntrospector();
        TypeResolverBuilder<?> b = ai.findTypeResolver(config, ac, baseType);
        if (b == null) {
            b = config.getDefaultTyper(baseType);
            if (b == null) {
                return null;
            }
        }
        final Collection<NamedType> subtypes = config.getSubtypeResolver().collectAndResolveSubtypesByTypeId(config, ac);
        if (b.getDefaultImpl() == null && baseType.isAbstract()) {
            final JavaType defaultType = this.mapAbstractType(config, baseType);
            if (defaultType != null && !defaultType.hasRawClass(baseType.getRawClass())) {
                b = (TypeResolverBuilder<?>)b.withDefaultImpl(defaultType.getRawClass());
            }
        }
        try {
            return b.buildTypeDeserializer(config, baseType, subtypes);
        }
        catch (final IllegalArgumentException | IllegalStateException e0) {
            throw InvalidDefinitionException.from((JsonParser)null, ClassUtil.exceptionMessage(e0), baseType).withCause(e0);
        }
    }
    
    protected JsonDeserializer<?> findOptionalStdDeserializer(final DeserializationContext ctxt, final JavaType type, final BeanDescription beanDesc) throws JsonMappingException {
        return OptionalHandlerFactory.instance.findDeserializer(type, ctxt.getConfig(), beanDesc);
    }
    
    @Override
    public KeyDeserializer createKeyDeserializer(final DeserializationContext ctxt, final JavaType type) throws JsonMappingException {
        final DeserializationConfig config = ctxt.getConfig();
        BeanDescription beanDesc = null;
        KeyDeserializer deser = null;
        if (this._factoryConfig.hasKeyDeserializers()) {
            beanDesc = config.introspectClassAnnotations(type);
            for (final KeyDeserializers d : this._factoryConfig.keyDeserializers()) {
                deser = d.findKeyDeserializer(type, config, beanDesc);
                if (deser != null) {
                    break;
                }
            }
        }
        if (deser == null) {
            if (beanDesc == null) {
                beanDesc = config.introspectClassAnnotations(type.getRawClass());
            }
            deser = this.findKeyDeserializerFromAnnotation(ctxt, beanDesc.getClassInfo());
            if (deser == null) {
                if (type.isEnumType()) {
                    deser = this._createEnumKeyDeserializer(ctxt, type);
                }
                else {
                    deser = StdKeyDeserializers.findStringBasedKeyDeserializer(config, type);
                }
            }
        }
        if (deser != null && this._factoryConfig.hasDeserializerModifiers()) {
            for (final BeanDeserializerModifier mod : this._factoryConfig.deserializerModifiers()) {
                deser = mod.modifyKeyDeserializer(config, type, deser);
            }
        }
        return deser;
    }
    
    private KeyDeserializer _createEnumKeyDeserializer(final DeserializationContext ctxt, final JavaType type) throws JsonMappingException {
        final DeserializationConfig config = ctxt.getConfig();
        final Class<?> enumClass = type.getRawClass();
        final BeanDescription beanDesc = config.introspect(type);
        final KeyDeserializer des = this.findKeyDeserializerFromAnnotation(ctxt, beanDesc.getClassInfo());
        if (des != null) {
            return des;
        }
        final JsonDeserializer<?> custom = this._findCustomEnumDeserializer(enumClass, config, beanDesc);
        if (custom != null) {
            return StdKeyDeserializers.constructDelegatingKeyDeserializer(config, type, custom);
        }
        final JsonDeserializer<?> valueDesForKey = this.findDeserializerFromAnnotation(ctxt, beanDesc.getClassInfo());
        if (valueDesForKey != null) {
            return StdKeyDeserializers.constructDelegatingKeyDeserializer(config, type, valueDesForKey);
        }
        final EnumResolver enumRes = this.constructEnumResolver(enumClass, config, beanDesc);
        final EnumResolver byEnumNamingResolver = this.constructEnumNamingStrategyResolver(config, beanDesc.getClassInfo());
        final EnumResolver byToStringResolver = EnumResolver.constructUsingToString(config, beanDesc.getClassInfo());
        final EnumResolver byIndexResolver = EnumResolver.constructUsingIndex(config, beanDesc.getClassInfo());
        for (final AnnotatedMethod factory : beanDesc.getFactoryMethods()) {
            if (this._hasCreatorAnnotation(config, factory)) {
                final int argCount = factory.getParameterCount();
                if (argCount == 1) {
                    final Class<?> returnType = factory.getRawReturnType();
                    if (returnType.isAssignableFrom(enumClass)) {
                        if (factory.getRawParameterType(0) != String.class) {
                            continue;
                        }
                        if (config.canOverrideAccessModifiers()) {
                            ClassUtil.checkAndFixAccess(factory.getMember(), ctxt.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                        }
                        return StdKeyDeserializers.constructEnumKeyDeserializer(enumRes, factory, byEnumNamingResolver, byToStringResolver, byIndexResolver);
                    }
                }
                throw new IllegalArgumentException("Unsuitable method (" + factory + ") decorated with @JsonCreator (for Enum type " + enumClass.getName() + ")");
            }
        }
        return StdKeyDeserializers.constructEnumKeyDeserializer(enumRes, byEnumNamingResolver, byToStringResolver, byIndexResolver);
    }
    
    @Override
    public boolean hasExplicitDeserializerFor(final DeserializationConfig config, Class<?> valueType) {
        while (valueType.isArray()) {
            valueType = valueType.getComponentType();
        }
        if (Enum.class.isAssignableFrom(valueType)) {
            return true;
        }
        final String clsName = valueType.getName();
        if (clsName.startsWith("java.")) {
            if (Collection.class.isAssignableFrom(valueType)) {
                return true;
            }
            if (Map.class.isAssignableFrom(valueType)) {
                return true;
            }
            if (Number.class.isAssignableFrom(valueType)) {
                return NumberDeserializers.find(valueType, clsName) != null;
            }
            return JdkDeserializers.hasDeserializerFor(valueType) || valueType == BasicDeserializerFactory.CLASS_STRING || valueType == Boolean.class || valueType == EnumMap.class || valueType == AtomicReference.class || DateDeserializers.hasDeserializerFor(valueType);
        }
        else {
            if (clsName.startsWith("com.fasterxml.")) {
                return JsonNode.class.isAssignableFrom(valueType) || valueType == TokenBuffer.class;
            }
            return OptionalHandlerFactory.instance.hasDeserializerFor(valueType);
        }
    }
    
    public TypeDeserializer findPropertyTypeDeserializer(final DeserializationConfig config, final JavaType baseType, final AnnotatedMember annotated) throws JsonMappingException {
        final AnnotationIntrospector ai = config.getAnnotationIntrospector();
        final TypeResolverBuilder<?> b = ai.findPropertyTypeResolver(config, annotated, baseType);
        if (b == null) {
            return this.findTypeDeserializer(config, baseType);
        }
        final Collection<NamedType> subtypes = config.getSubtypeResolver().collectAndResolveSubtypesByTypeId(config, annotated, baseType);
        try {
            return b.buildTypeDeserializer(config, baseType, subtypes);
        }
        catch (final IllegalArgumentException | IllegalStateException e0) {
            throw InvalidDefinitionException.from((JsonParser)null, ClassUtil.exceptionMessage(e0), baseType).withCause(e0);
        }
    }
    
    public TypeDeserializer findPropertyContentTypeDeserializer(final DeserializationConfig config, final JavaType containerType, final AnnotatedMember propertyEntity) throws JsonMappingException {
        final AnnotationIntrospector ai = config.getAnnotationIntrospector();
        final TypeResolverBuilder<?> b = ai.findPropertyContentTypeResolver(config, propertyEntity, containerType);
        final JavaType contentType = containerType.getContentType();
        if (b == null) {
            return this.findTypeDeserializer(config, contentType);
        }
        final Collection<NamedType> subtypes = config.getSubtypeResolver().collectAndResolveSubtypesByTypeId(config, propertyEntity, contentType);
        return b.buildTypeDeserializer(config, contentType, subtypes);
    }
    
    public JsonDeserializer<?> findDefaultDeserializer(final DeserializationContext ctxt, final JavaType type, final BeanDescription beanDesc) throws JsonMappingException {
        final Class<?> rawType = type.getRawClass();
        if (rawType == BasicDeserializerFactory.CLASS_OBJECT || rawType == BasicDeserializerFactory.CLASS_SERIALIZABLE) {
            final DeserializationConfig config = ctxt.getConfig();
            JavaType lt;
            JavaType mt;
            if (this._factoryConfig.hasAbstractTypeResolvers()) {
                lt = this._findRemappedType(config, List.class);
                mt = this._findRemappedType(config, Map.class);
            }
            else {
                mt = (lt = null);
            }
            return new UntypedObjectDeserializer(lt, mt);
        }
        if (rawType == BasicDeserializerFactory.CLASS_STRING || rawType == BasicDeserializerFactory.CLASS_CHAR_SEQUENCE) {
            return StringDeserializer.instance;
        }
        if (rawType == BasicDeserializerFactory.CLASS_ITERABLE) {
            final TypeFactory tf = ctxt.getTypeFactory();
            final JavaType[] tps = tf.findTypeParameters(type, BasicDeserializerFactory.CLASS_ITERABLE);
            final JavaType elemType = (tps == null || tps.length != 1) ? TypeFactory.unknownType() : tps[0];
            final CollectionType ct = tf.constructCollectionType(Collection.class, elemType);
            return this.createCollectionDeserializer(ctxt, ct, beanDesc);
        }
        if (rawType == BasicDeserializerFactory.CLASS_MAP_ENTRY) {
            final JavaType kt = type.containedTypeOrUnknown(0);
            final JavaType vt = type.containedTypeOrUnknown(1);
            TypeDeserializer vts = vt.getTypeHandler();
            if (vts == null) {
                vts = this.findTypeDeserializer(ctxt.getConfig(), vt);
            }
            final JsonDeserializer<Object> valueDeser = vt.getValueHandler();
            final KeyDeserializer keyDes = kt.getValueHandler();
            return new MapEntryDeserializer(type, keyDes, valueDeser, vts);
        }
        final String clsName = rawType.getName();
        if (rawType.isPrimitive() || clsName.startsWith("java.")) {
            JsonDeserializer<?> deser = NumberDeserializers.find(rawType, clsName);
            if (deser == null) {
                deser = DateDeserializers.find(rawType, clsName);
            }
            if (deser != null) {
                return deser;
            }
        }
        if (rawType == TokenBuffer.class) {
            return new TokenBufferDeserializer();
        }
        JsonDeserializer<?> deser = this.findOptionalStdDeserializer(ctxt, type, beanDesc);
        if (deser != null) {
            return deser;
        }
        return JdkDeserializers.find(ctxt, rawType, clsName);
    }
    
    protected JavaType _findRemappedType(final DeserializationConfig config, final Class<?> rawType) throws JsonMappingException {
        final JavaType type = this.mapAbstractType(config, config.constructType(rawType));
        return (type == null || type.hasRawClass(rawType)) ? null : type;
    }
    
    protected JsonDeserializer<?> _findCustomTreeNodeDeserializer(final Class<? extends JsonNode> type, final DeserializationConfig config, final BeanDescription beanDesc) throws JsonMappingException {
        for (final Deserializers d : this._factoryConfig.deserializers()) {
            final JsonDeserializer<?> deser = d.findTreeNodeDeserializer(type, config, beanDesc);
            if (deser != null) {
                return deser;
            }
        }
        return null;
    }
    
    protected JsonDeserializer<?> _findCustomReferenceDeserializer(final ReferenceType type, final DeserializationConfig config, final BeanDescription beanDesc, final TypeDeserializer contentTypeDeserializer, final JsonDeserializer<?> contentDeserializer) throws JsonMappingException {
        for (final Deserializers d : this._factoryConfig.deserializers()) {
            final JsonDeserializer<?> deser = d.findReferenceDeserializer(type, config, beanDesc, contentTypeDeserializer, contentDeserializer);
            if (deser != null) {
                return deser;
            }
        }
        return null;
    }
    
    protected JsonDeserializer<Object> _findCustomBeanDeserializer(final JavaType type, final DeserializationConfig config, final BeanDescription beanDesc) throws JsonMappingException {
        for (final Deserializers d : this._factoryConfig.deserializers()) {
            final JsonDeserializer<?> deser = d.findBeanDeserializer(type, config, beanDesc);
            if (deser != null) {
                return (JsonDeserializer<Object>)deser;
            }
        }
        return null;
    }
    
    protected JsonDeserializer<?> _findCustomArrayDeserializer(final ArrayType type, final DeserializationConfig config, final BeanDescription beanDesc, final TypeDeserializer elementTypeDeserializer, final JsonDeserializer<?> elementDeserializer) throws JsonMappingException {
        for (final Deserializers d : this._factoryConfig.deserializers()) {
            final JsonDeserializer<?> deser = d.findArrayDeserializer(type, config, beanDesc, elementTypeDeserializer, elementDeserializer);
            if (deser != null) {
                return deser;
            }
        }
        return null;
    }
    
    protected JsonDeserializer<?> _findCustomCollectionDeserializer(final CollectionType type, final DeserializationConfig config, final BeanDescription beanDesc, final TypeDeserializer elementTypeDeserializer, final JsonDeserializer<?> elementDeserializer) throws JsonMappingException {
        for (final Deserializers d : this._factoryConfig.deserializers()) {
            final JsonDeserializer<?> deser = d.findCollectionDeserializer(type, config, beanDesc, elementTypeDeserializer, elementDeserializer);
            if (deser != null) {
                return deser;
            }
        }
        return null;
    }
    
    protected JsonDeserializer<?> _findCustomCollectionLikeDeserializer(final CollectionLikeType type, final DeserializationConfig config, final BeanDescription beanDesc, final TypeDeserializer elementTypeDeserializer, final JsonDeserializer<?> elementDeserializer) throws JsonMappingException {
        for (final Deserializers d : this._factoryConfig.deserializers()) {
            final JsonDeserializer<?> deser = d.findCollectionLikeDeserializer(type, config, beanDesc, elementTypeDeserializer, elementDeserializer);
            if (deser != null) {
                return deser;
            }
        }
        return null;
    }
    
    protected JsonDeserializer<?> _findCustomEnumDeserializer(final Class<?> type, final DeserializationConfig config, final BeanDescription beanDesc) throws JsonMappingException {
        for (final Deserializers d : this._factoryConfig.deserializers()) {
            final JsonDeserializer<?> deser = d.findEnumDeserializer(type, config, beanDesc);
            if (deser != null) {
                return deser;
            }
        }
        return null;
    }
    
    protected JsonDeserializer<?> _findCustomMapDeserializer(final MapType type, final DeserializationConfig config, final BeanDescription beanDesc, final KeyDeserializer keyDeserializer, final TypeDeserializer elementTypeDeserializer, final JsonDeserializer<?> elementDeserializer) throws JsonMappingException {
        for (final Deserializers d : this._factoryConfig.deserializers()) {
            final JsonDeserializer<?> deser = d.findMapDeserializer(type, config, beanDesc, keyDeserializer, elementTypeDeserializer, elementDeserializer);
            if (deser != null) {
                return deser;
            }
        }
        return null;
    }
    
    protected JsonDeserializer<?> _findCustomMapLikeDeserializer(final MapLikeType type, final DeserializationConfig config, final BeanDescription beanDesc, final KeyDeserializer keyDeserializer, final TypeDeserializer elementTypeDeserializer, final JsonDeserializer<?> elementDeserializer) throws JsonMappingException {
        for (final Deserializers d : this._factoryConfig.deserializers()) {
            final JsonDeserializer<?> deser = d.findMapLikeDeserializer(type, config, beanDesc, keyDeserializer, elementTypeDeserializer, elementDeserializer);
            if (deser != null) {
                return deser;
            }
        }
        return null;
    }
    
    protected JsonDeserializer<Object> findDeserializerFromAnnotation(final DeserializationContext ctxt, final Annotated ann) throws JsonMappingException {
        final AnnotationIntrospector intr = ctxt.getAnnotationIntrospector();
        if (intr != null) {
            final Object deserDef = intr.findDeserializer(ann);
            if (deserDef != null) {
                return ctxt.deserializerInstance(ann, deserDef);
            }
        }
        return null;
    }
    
    protected KeyDeserializer findKeyDeserializerFromAnnotation(final DeserializationContext ctxt, final Annotated ann) throws JsonMappingException {
        final AnnotationIntrospector intr = ctxt.getAnnotationIntrospector();
        if (intr != null) {
            final Object deserDef = intr.findKeyDeserializer(ann);
            if (deserDef != null) {
                return ctxt.keyDeserializerInstance(ann, deserDef);
            }
        }
        return null;
    }
    
    protected JsonDeserializer<Object> findContentDeserializerFromAnnotation(final DeserializationContext ctxt, final Annotated ann) throws JsonMappingException {
        final AnnotationIntrospector intr = ctxt.getAnnotationIntrospector();
        if (intr != null) {
            final Object deserDef = intr.findContentDeserializer(ann);
            if (deserDef != null) {
                return ctxt.deserializerInstance(ann, deserDef);
            }
        }
        return null;
    }
    
    protected JavaType resolveMemberAndTypeAnnotations(final DeserializationContext ctxt, final AnnotatedMember member, JavaType type) throws JsonMappingException {
        final AnnotationIntrospector intr = ctxt.getAnnotationIntrospector();
        if (intr == null) {
            return type;
        }
        if (type.isMapLikeType()) {
            JavaType keyType = type.getKeyType();
            if (keyType != null) {
                final Object kdDef = intr.findKeyDeserializer(member);
                final KeyDeserializer kd = ctxt.keyDeserializerInstance(member, kdDef);
                if (kd != null) {
                    type = ((MapLikeType)type).withKeyValueHandler(kd);
                    keyType = type.getKeyType();
                }
            }
        }
        if (type.hasContentType()) {
            final Object cdDef = intr.findContentDeserializer(member);
            final JsonDeserializer<?> cd = ctxt.deserializerInstance(member, cdDef);
            if (cd != null) {
                type = type.withContentValueHandler(cd);
            }
            final TypeDeserializer contentTypeDeser = this.findPropertyContentTypeDeserializer(ctxt.getConfig(), type, member);
            if (contentTypeDeser != null) {
                type = type.withContentTypeHandler(contentTypeDeser);
            }
        }
        final TypeDeserializer valueTypeDeser = this.findPropertyTypeDeserializer(ctxt.getConfig(), type, member);
        if (valueTypeDeser != null) {
            type = type.withTypeHandler(valueTypeDeser);
        }
        type = intr.refineDeserializationType(ctxt.getConfig(), member, type);
        return type;
    }
    
    protected EnumResolver constructEnumResolver(final Class<?> enumClass, final DeserializationConfig config, final BeanDescription beanDesc) {
        final AnnotatedMember jvAcc = beanDesc.findJsonValueAccessor();
        if (jvAcc != null) {
            if (config.canOverrideAccessModifiers()) {
                ClassUtil.checkAndFixAccess(jvAcc.getMember(), config.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            }
            return EnumResolver.constructUsingMethod(config, beanDesc.getClassInfo(), jvAcc);
        }
        return EnumResolver.constructFor(config, beanDesc.getClassInfo());
    }
    
    protected EnumResolver constructEnumNamingStrategyResolver(final DeserializationConfig config, final AnnotatedClass annotatedClass) {
        final Object namingDef = config.getAnnotationIntrospector().findEnumNamingStrategy(config, annotatedClass);
        final EnumNamingStrategy enumNamingStrategy = EnumNamingStrategyFactory.createEnumNamingStrategyInstance(namingDef, config.canOverrideAccessModifiers());
        return (enumNamingStrategy == null) ? null : EnumResolver.constructUsingEnumNamingStrategy(config, annotatedClass, enumNamingStrategy);
    }
    
    @Deprecated
    protected EnumResolver constructEnumNamingStrategyResolver(final DeserializationConfig config, final Class<?> enumClass, final AnnotatedClass annotatedClass) {
        final Object namingDef = config.getAnnotationIntrospector().findEnumNamingStrategy(config, annotatedClass);
        final EnumNamingStrategy enumNamingStrategy = EnumNamingStrategyFactory.createEnumNamingStrategyInstance(namingDef, config.canOverrideAccessModifiers());
        return (enumNamingStrategy == null) ? null : EnumResolver.constructUsingEnumNamingStrategy(config, enumClass, enumNamingStrategy);
    }
    
    protected boolean _hasCreatorAnnotation(final MapperConfig<?> config, final Annotated ann) {
        final AnnotationIntrospector intr = config.getAnnotationIntrospector();
        if (intr != null) {
            final JsonCreator.Mode mode = intr.findCreatorAnnotation(config, ann);
            return mode != null && mode != JsonCreator.Mode.DISABLED;
        }
        return false;
    }
    
    static {
        CLASS_OBJECT = Object.class;
        CLASS_STRING = String.class;
        CLASS_CHAR_SEQUENCE = CharSequence.class;
        CLASS_ITERABLE = Iterable.class;
        CLASS_MAP_ENTRY = Map.Entry.class;
        CLASS_SERIALIZABLE = Serializable.class;
        UNWRAPPED_CREATOR_PARAM_NAME = new PropertyName("@JsonUnwrapped");
    }
    
    protected static class ContainerDefaultMappings
    {
        static final HashMap<String, Class<? extends Collection>> _collectionFallbacks;
        static final HashMap<String, Class<? extends Map>> _mapFallbacks;
        
        public static Class<?> findCollectionFallback(final JavaType type) {
            return ContainerDefaultMappings._collectionFallbacks.get(type.getRawClass().getName());
        }
        
        public static Class<?> findMapFallback(final JavaType type) {
            return ContainerDefaultMappings._mapFallbacks.get(type.getRawClass().getName());
        }
        
        static {
            final HashMap<String, Class<? extends Collection>> fallbacks = new HashMap<String, Class<? extends Collection>>();
            final Class<? extends Collection> DEFAULT_LIST = ArrayList.class;
            final Class<? extends Collection> DEFAULT_SET = HashSet.class;
            fallbacks.put(Collection.class.getName(), DEFAULT_LIST);
            fallbacks.put(List.class.getName(), DEFAULT_LIST);
            fallbacks.put(Set.class.getName(), DEFAULT_SET);
            fallbacks.put(SortedSet.class.getName(), TreeSet.class);
            fallbacks.put(Queue.class.getName(), LinkedList.class);
            fallbacks.put(AbstractList.class.getName(), DEFAULT_LIST);
            fallbacks.put(AbstractSet.class.getName(), DEFAULT_SET);
            fallbacks.put(Deque.class.getName(), LinkedList.class);
            fallbacks.put(NavigableSet.class.getName(), TreeSet.class);
            fallbacks.put("java.util.SequencedCollection", DEFAULT_LIST);
            fallbacks.put("java.util.SequencedSet", LinkedHashSet.class);
            _collectionFallbacks = fallbacks;
            final HashMap<String, Class<? extends Map>> fallbacks2 = new HashMap<String, Class<? extends Map>>();
            final Class<? extends Map> DEFAULT_MAP = LinkedHashMap.class;
            fallbacks2.put(Map.class.getName(), DEFAULT_MAP);
            fallbacks2.put(AbstractMap.class.getName(), DEFAULT_MAP);
            fallbacks2.put(ConcurrentMap.class.getName(), ConcurrentHashMap.class);
            fallbacks2.put(SortedMap.class.getName(), TreeMap.class);
            fallbacks2.put(NavigableMap.class.getName(), TreeMap.class);
            fallbacks2.put(ConcurrentNavigableMap.class.getName(), ConcurrentSkipListMap.class);
            fallbacks2.put("java.util.SequencedMap", LinkedHashMap.class);
            _mapFallbacks = fallbacks2;
        }
    }
}
