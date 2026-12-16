// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.HandlerInstantiator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonInclude;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.Converter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonFormat;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.ClassUtil;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.MapperFeature;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonCreator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonNode;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.Annotations;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.PropertyName;
import java.util.Iterator;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.AnnotationIntrospector;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.MapperConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanDescription;

public class BasicBeanDescription extends BeanDescription
{
    private static final Class<?>[] NO_VIEWS;
    protected final POJOPropertiesCollector _propCollector;
    protected final MapperConfig<?> _config;
    protected final AnnotationIntrospector _annotationIntrospector;
    protected final AnnotatedClass _classInfo;
    protected Class<?>[] _defaultViews;
    protected boolean _defaultViewsResolved;
    protected List<BeanPropertyDefinition> _properties;
    protected ObjectIdInfo _objectIdInfo;
    
    protected BasicBeanDescription(final POJOPropertiesCollector coll, final JavaType type, final AnnotatedClass classDef) {
        super(type);
        this._propCollector = coll;
        this._config = coll.getConfig();
        if (this._config == null) {
            this._annotationIntrospector = null;
        }
        else {
            this._annotationIntrospector = this._config.getAnnotationIntrospector();
        }
        this._classInfo = classDef;
    }
    
    protected BasicBeanDescription(final MapperConfig<?> config, final JavaType type, final AnnotatedClass classDef, final List<BeanPropertyDefinition> props) {
        super(type);
        this._propCollector = null;
        this._config = config;
        if (this._config == null) {
            this._annotationIntrospector = null;
        }
        else {
            this._annotationIntrospector = this._config.getAnnotationIntrospector();
        }
        this._classInfo = classDef;
        this._properties = props;
    }
    
    protected BasicBeanDescription(final POJOPropertiesCollector coll) {
        this(coll, coll.getType(), coll.getClassDef());
        this._objectIdInfo = coll.getObjectIdInfo();
    }
    
    public static BasicBeanDescription forDeserialization(final POJOPropertiesCollector coll) {
        return new BasicBeanDescription(coll);
    }
    
    public static BasicBeanDescription forSerialization(final POJOPropertiesCollector coll) {
        return new BasicBeanDescription(coll);
    }
    
    public static BasicBeanDescription forOtherUse(final MapperConfig<?> config, final JavaType type, final AnnotatedClass ac) {
        return new BasicBeanDescription(config, type, ac, Collections.emptyList());
    }
    
    protected List<BeanPropertyDefinition> _properties() {
        if (this._properties == null) {
            this._properties = this._propCollector.getProperties();
        }
        return this._properties;
    }
    
    public boolean removeProperty(final String propName) {
        final Iterator<BeanPropertyDefinition> it = this._properties().iterator();
        while (it.hasNext()) {
            final BeanPropertyDefinition prop = it.next();
            if (prop.getName().equals(propName)) {
                it.remove();
                return true;
            }
        }
        return false;
    }
    
    public boolean addProperty(final BeanPropertyDefinition def) {
        if (this.hasProperty(def.getFullName())) {
            return false;
        }
        this._properties().add(def);
        return true;
    }
    
    public boolean hasProperty(final PropertyName name) {
        return this.findProperty(name) != null;
    }
    
    public BeanPropertyDefinition findProperty(final PropertyName name) {
        for (final BeanPropertyDefinition prop : this._properties()) {
            if (prop.hasName(name)) {
                return prop;
            }
        }
        return null;
    }
    
    @Override
    public AnnotatedClass getClassInfo() {
        return this._classInfo;
    }
    
    @Override
    public ObjectIdInfo getObjectIdInfo() {
        return this._objectIdInfo;
    }
    
    @Override
    public List<BeanPropertyDefinition> findProperties() {
        return this._properties();
    }
    
    @Override
    public AnnotatedMember findJsonKeyAccessor() {
        return (this._propCollector == null) ? null : this._propCollector.getJsonKeyAccessor();
    }
    
    @Override
    public AnnotatedMember findJsonValueAccessor() {
        return (this._propCollector == null) ? null : this._propCollector.getJsonValueAccessor();
    }
    
    @Override
    public Set<String> getIgnoredPropertyNames() {
        final Set<String> ign = (this._propCollector == null) ? null : this._propCollector.getIgnoredPropertyNames();
        if (ign == null) {
            return Collections.emptySet();
        }
        return ign;
    }
    
    @Override
    public boolean hasKnownClassAnnotations() {
        return this._classInfo.hasAnnotations();
    }
    
    @Override
    public Annotations getClassAnnotations() {
        return this._classInfo.getAnnotations();
    }
    
    @Override
    public AnnotatedConstructor findDefaultConstructor() {
        return this._classInfo.getDefaultConstructor();
    }
    
    @Override
    public AnnotatedMember findAnySetterAccessor() throws IllegalArgumentException {
        if (this._propCollector != null) {
            final AnnotatedMethod anyMethod = this._propCollector.getAnySetterMethod();
            if (anyMethod != null) {
                final Class<?> type = anyMethod.getRawParameterType(0);
                if (type != String.class && type != Object.class) {
                    throw new IllegalArgumentException(String.format("Invalid 'any-setter' annotation on method '%s()': first argument not of type String or Object, but %s", anyMethod.getName(), type.getName()));
                }
                return anyMethod;
            }
            else {
                final AnnotatedMember anyField = this._propCollector.getAnySetterField();
                if (anyField != null) {
                    final Class<?> type2 = anyField.getRawType();
                    if (!Map.class.isAssignableFrom(type2) && !JsonNode.class.isAssignableFrom(type2)) {
                        throw new IllegalArgumentException(String.format("Invalid 'any-setter' annotation on field '%s': type is not instance of `java.util.Map` or `JsonNode`", anyField.getName()));
                    }
                    return anyField;
                }
            }
        }
        return null;
    }
    
    @Override
    public Map<Object, AnnotatedMember> findInjectables() {
        if (this._propCollector != null) {
            return this._propCollector.getInjectables();
        }
        return Collections.emptyMap();
    }
    
    @Override
    public List<AnnotatedConstructor> getConstructors() {
        return this._classInfo.getConstructors();
    }
    
    @Override
    public List<AnnotatedAndMetadata<AnnotatedConstructor, JsonCreator.Mode>> getConstructorsWithMode() {
        final List<AnnotatedConstructor> allCtors = this._classInfo.getConstructors();
        if (allCtors.isEmpty()) {
            return Collections.emptyList();
        }
        final List<AnnotatedAndMetadata<AnnotatedConstructor, JsonCreator.Mode>> result = new ArrayList<AnnotatedAndMetadata<AnnotatedConstructor, JsonCreator.Mode>>();
        for (final AnnotatedConstructor ctor : allCtors) {
            final JsonCreator.Mode mode = this._annotationIntrospector.findCreatorAnnotation(this._config, ctor);
            if (mode == JsonCreator.Mode.DISABLED) {
                continue;
            }
            result.add(AnnotatedAndMetadata.of(ctor, mode));
        }
        return result;
    }
    
    @Override
    public PotentialCreators getPotentialCreators() {
        if (this._propCollector == null) {
            return new PotentialCreators();
        }
        return this._propCollector.getPotentialCreators();
    }
    
    @Override
    public Object instantiateBean(final boolean fixAccess) {
        final AnnotatedConstructor ac = this._classInfo.getDefaultConstructor();
        if (ac == null) {
            return null;
        }
        if (fixAccess) {
            ac.fixAccess(this._config.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        try {
            return ac.call();
        }
        catch (final Exception e) {
            Throwable t;
            for (t = e; t.getCause() != null; t = t.getCause()) {}
            ClassUtil.throwIfError(t);
            ClassUtil.throwIfRTE(t);
            throw new IllegalArgumentException("Failed to instantiate bean of type " + this._classInfo.getAnnotated().getName() + ": (" + t.getClass().getName() + ") " + ClassUtil.exceptionMessage(t), t);
        }
    }
    
    @Override
    public AnnotatedMethod findMethod(final String name, final Class<?>[] paramTypes) {
        return this._classInfo.findMethod(name, paramTypes);
    }
    
    @Override
    public JsonFormat.Value findExpectedFormat() {
        if (this._propCollector == null) {
            return JsonFormat.Value.empty();
        }
        return this._propCollector.getFormatOverrides();
    }
    
    @Override
    public Class<?>[] findDefaultViews() {
        if (!this._defaultViewsResolved) {
            this._defaultViewsResolved = true;
            Class<?>[] def = (Class<?>[])((this._annotationIntrospector == null) ? null : this._annotationIntrospector.findViews(this._classInfo));
            if (def == null && !this._config.isEnabled(MapperFeature.DEFAULT_VIEW_INCLUSION)) {
                def = BasicBeanDescription.NO_VIEWS;
            }
            this._defaultViews = def;
        }
        return this._defaultViews;
    }
    
    @Override
    public Converter<Object, Object> findSerializationConverter() {
        if (this._annotationIntrospector == null) {
            return null;
        }
        return this._createConverter(this._annotationIntrospector.findSerializationConverter(this._classInfo));
    }
    
    @Override
    public JsonInclude.Value findPropertyInclusion(final JsonInclude.Value defValue) {
        if (this._annotationIntrospector != null) {
            final JsonInclude.Value incl = this._annotationIntrospector.findPropertyInclusion(this._classInfo);
            if (incl != null) {
                return (defValue == null) ? incl : defValue.withOverrides(incl);
            }
        }
        return defValue;
    }
    
    @Override
    public AnnotatedMember findAnyGetter() throws IllegalArgumentException {
        if (this._propCollector != null) {
            final AnnotatedMember anyGetter = this._propCollector.getAnyGetterMethod();
            if (anyGetter != null) {
                final Class<?> type = anyGetter.getRawType();
                if (!Map.class.isAssignableFrom(type)) {
                    throw new IllegalArgumentException(String.format("Invalid 'any-getter' annotation on method %s(): return type is not instance of java.util.Map", anyGetter.getName()));
                }
                return anyGetter;
            }
            else {
                final AnnotatedMember anyField = this._propCollector.getAnyGetterField();
                if (anyField != null) {
                    final Class<?> type2 = anyField.getRawType();
                    if (!Map.class.isAssignableFrom(type2)) {
                        throw new IllegalArgumentException(String.format("Invalid 'any-getter' annotation on field '%s': type is not instance of java.util.Map", anyField.getName()));
                    }
                    return anyField;
                }
            }
        }
        return null;
    }
    
    @Override
    public List<BeanPropertyDefinition> findBackReferences() {
        List<BeanPropertyDefinition> result = null;
        HashSet<String> names = null;
        for (final BeanPropertyDefinition property : this._properties()) {
            final AnnotationIntrospector.ReferenceProperty refDef = property.findReferenceType();
            if (refDef != null) {
                if (!refDef.isBackReference()) {
                    continue;
                }
                final String refName = refDef.getName();
                if (result == null) {
                    result = new ArrayList<BeanPropertyDefinition>();
                    names = new HashSet<String>();
                    names.add(refName);
                }
                else if (!names.add(refName)) {
                    throw new IllegalArgumentException("Multiple back-reference properties with name " + ClassUtil.name(refName));
                }
                result.add(property);
            }
        }
        return result;
    }
    
    @Override
    public List<AnnotatedMethod> getFactoryMethods() {
        final List<AnnotatedMethod> candidates = this._classInfo.getFactoryMethods();
        if (candidates.isEmpty()) {
            return candidates;
        }
        List<AnnotatedMethod> result = null;
        for (final AnnotatedMethod am : candidates) {
            if (this.isFactoryMethod(am)) {
                if (result == null) {
                    result = new ArrayList<AnnotatedMethod>();
                }
                result.add(am);
            }
        }
        if (result == null) {
            return Collections.emptyList();
        }
        return result;
    }
    
    @Override
    public List<AnnotatedAndMetadata<AnnotatedMethod, JsonCreator.Mode>> getFactoryMethodsWithMode() {
        final List<AnnotatedMethod> candidates = this._classInfo.getFactoryMethods();
        if (candidates.isEmpty()) {
            return Collections.emptyList();
        }
        List<AnnotatedAndMetadata<AnnotatedMethod, JsonCreator.Mode>> result = null;
        for (final AnnotatedMethod am : candidates) {
            final AnnotatedAndMetadata<AnnotatedMethod, JsonCreator.Mode> match = this.findFactoryMethodMetadata(am);
            if (match != null) {
                if (result == null) {
                    result = new ArrayList<AnnotatedAndMetadata<AnnotatedMethod, JsonCreator.Mode>>();
                }
                result.add(match);
            }
        }
        if (result == null) {
            return Collections.emptyList();
        }
        return result;
    }
    
    protected boolean isFactoryMethod(final AnnotatedMethod am) {
        final Class<?> rt = am.getRawReturnType();
        if (!this.getBeanClass().isAssignableFrom(rt)) {
            return false;
        }
        final JsonCreator.Mode mode = this._annotationIntrospector.findCreatorAnnotation(this._config, am);
        if (mode != null && mode != JsonCreator.Mode.DISABLED) {
            return true;
        }
        final String name = am.getName();
        if ("valueOf".equals(name) && am.getParameterCount() == 1) {
            return true;
        }
        if ("fromString".equals(name) && am.getParameterCount() == 1) {
            final Class<?> cls = am.getRawParameterType(0);
            if (cls == String.class || CharSequence.class.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }
    
    protected AnnotatedAndMetadata<AnnotatedMethod, JsonCreator.Mode> findFactoryMethodMetadata(final AnnotatedMethod am) {
        final Class<?> rt = am.getRawReturnType();
        if (!this.getBeanClass().isAssignableFrom(rt)) {
            return null;
        }
        final JsonCreator.Mode mode = this._annotationIntrospector.findCreatorAnnotation(this._config, am);
        if (mode != null) {
            if (mode == JsonCreator.Mode.DISABLED) {
                return null;
            }
            return AnnotatedAndMetadata.of(am, mode);
        }
        else {
            final String name = am.getName();
            if ("valueOf".equals(name) && am.getParameterCount() == 1) {
                return AnnotatedAndMetadata.of(am, mode);
            }
            if ("fromString".equals(name) && am.getParameterCount() == 1) {
                final Class<?> cls = am.getRawParameterType(0);
                if (cls == String.class || CharSequence.class.isAssignableFrom(cls)) {
                    return AnnotatedAndMetadata.of(am, mode);
                }
            }
            return null;
        }
    }
    
    @Override
    public Class<?> findPOJOBuilder() {
        return (this._annotationIntrospector == null) ? null : this._annotationIntrospector.findPOJOBuilder(this._classInfo);
    }
    
    @Override
    public JsonPOJOBuilder.Value findPOJOBuilderConfig() {
        return (this._annotationIntrospector == null) ? null : this._annotationIntrospector.findPOJOBuilderConfig(this._classInfo);
    }
    
    @Override
    public Converter<Object, Object> findDeserializationConverter() {
        if (this._annotationIntrospector == null) {
            return null;
        }
        return this._createConverter(this._annotationIntrospector.findDeserializationConverter(this._classInfo));
    }
    
    @Override
    public String findClassDescription() {
        return (this._annotationIntrospector == null) ? null : this._annotationIntrospector.findClassDescription(this._classInfo);
    }
    
    protected Converter<Object, Object> _createConverter(final Object converterDef) {
        if (converterDef == null) {
            return null;
        }
        if (converterDef instanceof Converter) {
            return (Converter)converterDef;
        }
        if (!(converterDef instanceof Class)) {
            throw new IllegalStateException("AnnotationIntrospector returned Converter definition of type " + converterDef.getClass().getName() + "; expected type Converter or Class<Converter> instead");
        }
        final Class<?> converterClass = (Class<?>)converterDef;
        if (converterClass == Converter.None.class || ClassUtil.isBogusClass(converterClass)) {
            return null;
        }
        if (!Converter.class.isAssignableFrom(converterClass)) {
            throw new IllegalStateException("AnnotationIntrospector returned Class " + converterClass.getName() + "; expected Class<Converter>");
        }
        final HandlerInstantiator hi = this._config.getHandlerInstantiator();
        Converter<?, ?> conv = (hi == null) ? null : hi.converterInstance(this._config, this._classInfo, converterClass);
        if (conv == null) {
            conv = ClassUtil.createInstance(converterClass, this._config.canOverrideAccessModifiers());
        }
        return (Converter<Object, Object>)conv;
    }
    
    static {
        NO_VIEWS = new Class[0];
    }
}
