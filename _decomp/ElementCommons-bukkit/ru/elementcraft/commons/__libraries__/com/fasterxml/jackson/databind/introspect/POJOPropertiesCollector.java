// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.HandlerInstantiator;
import java.util.TreeMap;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.ClassUtil;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JacksonInject;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonCreator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.ConstructorDetector;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jdk14.JDK14Util;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.PropertyNamingStrategy;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.MapperFeature;
import java.util.Set;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonFormat;
import java.util.HashSet;
import java.util.LinkedList;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.PropertyName;
import java.util.Map;
import java.util.List;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.AnnotationIntrospector;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.MapperConfig;

public class POJOPropertiesCollector
{
    protected final MapperConfig<?> _config;
    protected final AccessorNamingStrategy _accessorNaming;
    protected final boolean _forSerialization;
    protected final JavaType _type;
    protected final AnnotatedClass _classDef;
    protected final VisibilityChecker<?> _visibilityChecker;
    protected final AnnotationIntrospector _annotationIntrospector;
    protected final boolean _useAnnotations;
    protected final boolean _isRecordType;
    protected boolean _collected;
    protected LinkedHashMap<String, POJOPropertyBuilder> _properties;
    protected List<POJOPropertyBuilder> _creatorProperties;
    protected PotentialCreators _potentialCreators;
    protected Map<PropertyName, PropertyName> _fieldRenameMappings;
    protected LinkedList<AnnotatedMember> _anyGetters;
    protected LinkedList<AnnotatedMember> _anyGetterField;
    protected LinkedList<AnnotatedMethod> _anySetters;
    protected LinkedList<AnnotatedMember> _anySetterField;
    protected LinkedList<AnnotatedMember> _jsonKeyAccessors;
    protected LinkedList<AnnotatedMember> _jsonValueAccessors;
    protected HashSet<String> _ignoredPropertyNames;
    protected LinkedHashMap<Object, AnnotatedMember> _injectables;
    protected JsonFormat.Value _formatOverrides;
    
    protected POJOPropertiesCollector(final MapperConfig<?> config, final boolean forSerialization, final JavaType type, final AnnotatedClass classDef, final AccessorNamingStrategy accessorNaming) {
        this._config = config;
        this._forSerialization = forSerialization;
        this._type = type;
        this._classDef = classDef;
        this._isRecordType = this._type.isRecordType();
        if (config.isAnnotationProcessingEnabled()) {
            this._useAnnotations = true;
            this._annotationIntrospector = this._config.getAnnotationIntrospector();
        }
        else {
            this._useAnnotations = false;
            this._annotationIntrospector = AnnotationIntrospector.nopInstance();
        }
        this._visibilityChecker = this._config.getDefaultVisibilityChecker(type.getRawClass(), classDef);
        this._accessorNaming = accessorNaming;
    }
    
    public MapperConfig<?> getConfig() {
        return this._config;
    }
    
    public JavaType getType() {
        return this._type;
    }
    
    public boolean isRecordType() {
        return this._isRecordType;
    }
    
    public AnnotatedClass getClassDef() {
        return this._classDef;
    }
    
    public AnnotationIntrospector getAnnotationIntrospector() {
        return this._annotationIntrospector;
    }
    
    public List<BeanPropertyDefinition> getProperties() {
        final Map<String, POJOPropertyBuilder> props = this.getPropertyMap();
        return new ArrayList<BeanPropertyDefinition>(props.values());
    }
    
    public PotentialCreators getPotentialCreators() {
        if (!this._collected) {
            this.collectAll();
        }
        return this._potentialCreators;
    }
    
    public Map<Object, AnnotatedMember> getInjectables() {
        if (!this._collected) {
            this.collectAll();
        }
        return this._injectables;
    }
    
    public AnnotatedMember getJsonKeyAccessor() {
        if (!this._collected) {
            this.collectAll();
        }
        if (this._jsonKeyAccessors != null) {
            if (this._jsonKeyAccessors.size() > 1 && !this._resolveFieldVsGetter(this._jsonKeyAccessors)) {
                this.reportProblem("Multiple 'as-key' properties defined (%s vs %s)", this._jsonKeyAccessors.get(0), this._jsonKeyAccessors.get(1));
            }
            return this._jsonKeyAccessors.get(0);
        }
        return null;
    }
    
    public AnnotatedMember getJsonValueAccessor() {
        if (!this._collected) {
            this.collectAll();
        }
        if (this._jsonValueAccessors != null) {
            if (this._jsonValueAccessors.size() > 1 && !this._resolveFieldVsGetter(this._jsonValueAccessors)) {
                this.reportProblem("Multiple 'as-value' properties defined (%s vs %s)", this._jsonValueAccessors.get(0), this._jsonValueAccessors.get(1));
            }
            return this._jsonValueAccessors.get(0);
        }
        return null;
    }
    
    @Deprecated
    public AnnotatedMember getAnyGetter() {
        return this.getAnyGetterMethod();
    }
    
    public AnnotatedMember getAnyGetterField() {
        if (!this._collected) {
            this.collectAll();
        }
        if (this._anyGetterField != null) {
            if (this._anyGetterField.size() > 1) {
                this.reportProblem("Multiple 'any-getter' fields defined (%s vs %s)", this._anyGetterField.get(0), this._anyGetterField.get(1));
            }
            return this._anyGetterField.getFirst();
        }
        return null;
    }
    
    public AnnotatedMember getAnyGetterMethod() {
        if (!this._collected) {
            this.collectAll();
        }
        if (this._anyGetters != null) {
            if (this._anyGetters.size() > 1) {
                this.reportProblem("Multiple 'any-getter' methods defined (%s vs %s)", this._anyGetters.get(0), this._anyGetters.get(1));
            }
            return this._anyGetters.getFirst();
        }
        return null;
    }
    
    public AnnotatedMember getAnySetterField() {
        if (!this._collected) {
            this.collectAll();
        }
        if (this._anySetterField != null) {
            if (this._anySetterField.size() > 1) {
                this.reportProblem("Multiple 'any-setter' fields defined (%s vs %s)", this._anySetterField.get(0), this._anySetterField.get(1));
            }
            return this._anySetterField.getFirst();
        }
        return null;
    }
    
    public AnnotatedMethod getAnySetterMethod() {
        if (!this._collected) {
            this.collectAll();
        }
        if (this._anySetters != null) {
            if (this._anySetters.size() > 1) {
                this.reportProblem("Multiple 'any-setter' methods defined (%s vs %s)", this._anySetters.get(0), this._anySetters.get(1));
            }
            return this._anySetters.getFirst();
        }
        return null;
    }
    
    public Set<String> getIgnoredPropertyNames() {
        return this._ignoredPropertyNames;
    }
    
    public ObjectIdInfo getObjectIdInfo() {
        ObjectIdInfo info = this._annotationIntrospector.findObjectIdInfo(this._classDef);
        if (info != null) {
            info = this._annotationIntrospector.findObjectReferenceInfo(this._classDef, info);
        }
        return info;
    }
    
    protected Map<String, POJOPropertyBuilder> getPropertyMap() {
        if (!this._collected) {
            this.collectAll();
        }
        return this._properties;
    }
    
    public JsonFormat.Value getFormatOverrides() {
        if (this._formatOverrides == null) {
            JsonFormat.Value format = null;
            if (this._annotationIntrospector != null) {
                format = this._annotationIntrospector.findFormat(this._classDef);
            }
            final JsonFormat.Value v = this._config.getDefaultPropertyFormat(this._type.getRawClass());
            if (v != null) {
                if (format == null) {
                    format = v;
                }
                else {
                    format = format.withOverrides(v);
                }
            }
            this._formatOverrides = ((format == null) ? JsonFormat.Value.empty() : format);
        }
        return this._formatOverrides;
    }
    
    protected void collectAll() {
        this._potentialCreators = new PotentialCreators();
        final LinkedHashMap<String, POJOPropertyBuilder> props = new LinkedHashMap<String, POJOPropertyBuilder>();
        this._addFields(props);
        this._addMethods(props);
        if (!this._classDef.isNonStaticInnerClass()) {
            this._addCreators(props);
        }
        this._removeUnwantedProperties(props);
        this._removeUnwantedAccessors(props);
        this._renameProperties(props);
        this._addInjectables(props);
        for (final POJOPropertyBuilder property : props.values()) {
            property.mergeAnnotations(this._forSerialization);
        }
        final PropertyNamingStrategy naming = this._findNamingStrategy();
        if (naming != null) {
            this._renameUsing(props, naming);
        }
        for (final POJOPropertyBuilder property2 : props.values()) {
            property2.trimByVisibility();
        }
        if (this._isRecordType && !this._forSerialization) {
            for (final POJOPropertyBuilder property2 : props.values()) {
                property2.removeFields();
            }
        }
        if (this._config.isEnabled(MapperFeature.USE_WRAPPER_NAME_AS_PROPERTY_NAME)) {
            this._renameWithWrappers(props);
        }
        this._sortProperties(props);
        this._properties = props;
        this._collected = true;
    }
    
    protected void _addFields(final Map<String, POJOPropertyBuilder> props) {
        final AnnotationIntrospector ai = this._annotationIntrospector;
        final boolean pruneFinalFields = !this._forSerialization && !this._config.isEnabled(MapperFeature.ALLOW_FINAL_FIELDS_AS_MUTATORS);
        final boolean transientAsIgnoral = this._config.isEnabled(MapperFeature.PROPAGATE_TRANSIENT_MARKER);
        for (final AnnotatedField f : this._classDef.fields()) {
            if (Boolean.TRUE.equals(ai.hasAsKey(this._config, f))) {
                if (this._jsonKeyAccessors == null) {
                    this._jsonKeyAccessors = new LinkedList<AnnotatedMember>();
                }
                this._jsonKeyAccessors.add(f);
            }
            if (Boolean.TRUE.equals(ai.hasAsValue(f))) {
                if (this._jsonValueAccessors == null) {
                    this._jsonValueAccessors = new LinkedList<AnnotatedMember>();
                }
                this._jsonValueAccessors.add(f);
            }
            else {
                final boolean anyGetter = Boolean.TRUE.equals(ai.hasAnyGetter(f));
                final boolean anySetter = Boolean.TRUE.equals(ai.hasAnySetter(f));
                if (anyGetter || anySetter) {
                    if (anyGetter) {
                        if (this._anyGetterField == null) {
                            this._anyGetterField = new LinkedList<AnnotatedMember>();
                        }
                        this._anyGetterField.add(f);
                    }
                    if (!anySetter) {
                        continue;
                    }
                    if (this._anySetterField == null) {
                        this._anySetterField = new LinkedList<AnnotatedMember>();
                    }
                    this._anySetterField.add(f);
                }
                else {
                    String implName = ai.findImplicitPropertyName(f);
                    if (implName == null) {
                        implName = f.getName();
                    }
                    implName = this._accessorNaming.modifyFieldName(f, implName);
                    if (implName == null) {
                        continue;
                    }
                    final PropertyName implNameP = this._propNameFromSimple(implName);
                    final PropertyName rename = ai.findRenameByField(this._config, f, implNameP);
                    if (rename != null && !rename.equals(implNameP)) {
                        if (this._fieldRenameMappings == null) {
                            this._fieldRenameMappings = new HashMap<PropertyName, PropertyName>();
                        }
                        this._fieldRenameMappings.put(rename, implNameP);
                    }
                    PropertyName pn;
                    if (this._forSerialization) {
                        pn = ai.findNameForSerialization(f);
                    }
                    else {
                        pn = ai.findNameForDeserialization(f);
                    }
                    boolean nameExplicit;
                    final boolean hasName = nameExplicit = (pn != null);
                    if (nameExplicit && pn.isEmpty()) {
                        pn = this._propNameFromSimple(implName);
                        nameExplicit = false;
                    }
                    boolean visible = pn != null;
                    if (!visible) {
                        visible = this._visibilityChecker.isFieldVisible(f);
                    }
                    boolean ignored = ai.hasIgnoreMarker(f);
                    if (f.isTransient() && !hasName) {
                        if (transientAsIgnoral) {
                            ignored = true;
                        }
                        else if (!ignored) {
                            continue;
                        }
                    }
                    if (pruneFinalFields && pn == null && !ignored && Modifier.isFinal(f.getModifiers())) {
                        continue;
                    }
                    this._property(props, implName).addField(f, pn, nameExplicit, visible, ignored);
                }
            }
        }
    }
    
    protected void _addCreators(final Map<String, POJOPropertyBuilder> props) {
        final PotentialCreators creators = this._potentialCreators;
        final List<PotentialCreator> constructors = this._collectCreators(this._classDef.getConstructors());
        final List<PotentialCreator> factories = this._collectCreators(this._classDef.getFactoryMethods());
        PotentialCreator primaryCreator;
        if (this._isRecordType) {
            primaryCreator = JDK14Util.findCanonicalRecordConstructor(this._config, this._classDef, constructors);
        }
        else {
            primaryCreator = this._annotationIntrospector.findDefaultCreator(this._config, this._classDef, constructors, factories);
        }
        this._removeDisabledCreators(constructors);
        this._removeDisabledCreators(factories);
        this._removeNonFactoryStaticMethods(factories, primaryCreator);
        if (this._useAnnotations) {
            this._addExplicitlyAnnotatedCreators(creators, constructors, props, false);
            this._addExplicitlyAnnotatedCreators(creators, factories, props, creators.hasPropertiesBased());
        }
        if (!creators.hasPropertiesBased()) {
            this._addCreatorsWithAnnotatedNames(creators, constructors, primaryCreator);
        }
        if (primaryCreator != null && (constructors.remove(primaryCreator) || factories.remove(primaryCreator))) {
            if (this._isDelegatingConstructor(primaryCreator)) {
                if (!creators.hasDelegating()) {
                    creators.addExplicitDelegating(primaryCreator);
                }
            }
            else if (!creators.hasPropertiesBased()) {
                creators.setPropertiesBased(this._config, primaryCreator, "Primary");
            }
        }
        final ConstructorDetector ctorDetector = this._config.getConstructorDetector();
        if (!creators.hasPropertiesBasedOrDelegating() && !ctorDetector.requireCtorAnnotation() && (this._classDef.getDefaultConstructor() == null || ctorDetector.singleArgCreatorDefaultsToProperties())) {
            this._addImplicitConstructor(creators, constructors, props);
        }
        this._removeNonVisibleCreators(constructors);
        this._removeNonVisibleCreators(factories);
        creators.setImplicitDelegating(constructors, factories);
        final PotentialCreator propsCtor = creators.propertiesBased;
        if (propsCtor == null) {
            this._creatorProperties = Collections.emptyList();
        }
        else {
            this._addCreatorParams(props, propsCtor, this._creatorProperties = new ArrayList<POJOPropertyBuilder>());
        }
    }
    
    private boolean _isDelegatingConstructor(final PotentialCreator ctor) {
        switch (ctor.creatorModeOrDefault()) {
            case DELEGATING: {
                return true;
            }
            case DISABLED:
            case PROPERTIES: {
                return false;
            }
            default: {
                return ctor.paramCount() == 1 && this._jsonValueAccessors != null && !this._jsonValueAccessors.isEmpty();
            }
        }
    }
    
    private List<PotentialCreator> _collectCreators(final List<? extends AnnotatedWithParams> ctors) {
        if (ctors.isEmpty()) {
            return Collections.emptyList();
        }
        final List<PotentialCreator> result = new ArrayList<PotentialCreator>();
        for (final AnnotatedWithParams ctor : ctors) {
            final JsonCreator.Mode creatorMode = this._useAnnotations ? this._annotationIntrospector.findCreatorAnnotation(this._config, ctor) : null;
            result.add(new PotentialCreator(ctor, creatorMode));
        }
        return (result == null) ? Collections.emptyList() : result;
    }
    
    private void _removeDisabledCreators(final List<PotentialCreator> ctors) {
        final Iterator<PotentialCreator> it = ctors.iterator();
        while (it.hasNext()) {
            if (it.next().creatorMode() == JsonCreator.Mode.DISABLED) {
                it.remove();
            }
        }
    }
    
    private void _removeNonVisibleCreators(final List<PotentialCreator> ctors) {
        final Iterator<PotentialCreator> it = ctors.iterator();
        while (it.hasNext()) {
            final PotentialCreator ctor = it.next();
            if (!this._visibilityChecker.isCreatorVisible(ctor.creator())) {
                it.remove();
            }
        }
    }
    
    private void _removeNonFactoryStaticMethods(final List<PotentialCreator> ctors, final PotentialCreator primaryCreator) {
        final Class<?> rawType = this._type.getRawClass();
        final Iterator<PotentialCreator> it = ctors.iterator();
        while (it.hasNext()) {
            final PotentialCreator ctor = it.next();
            if (ctor.isAnnotated()) {
                continue;
            }
            if (primaryCreator == ctor) {
                continue;
            }
            final AnnotatedWithParams factory = ctor.creator();
            if (rawType.isAssignableFrom(factory.getRawType()) && ctor.paramCount() == 1) {
                final String name = factory.getName();
                if ("valueOf".equals(name)) {
                    continue;
                }
                if ("fromString".equals(name)) {
                    final Class<?> cls = factory.getRawParameterType(0);
                    if (cls == String.class) {
                        continue;
                    }
                    if (CharSequence.class.isAssignableFrom(cls)) {
                        continue;
                    }
                }
            }
            it.remove();
        }
    }
    
    private void _addExplicitlyAnnotatedCreators(final PotentialCreators collector, final List<PotentialCreator> ctors, final Map<String, POJOPropertyBuilder> props, final boolean skipPropsBased) {
        final ConstructorDetector ctorDetector = this._config.getConstructorDetector();
        final Iterator<PotentialCreator> it = ctors.iterator();
        while (it.hasNext()) {
            final PotentialCreator ctor = it.next();
            if (!ctor.isAnnotated()) {
                continue;
            }
            it.remove();
            boolean isPropsBased = false;
            switch (ctor.creatorMode()) {
                case DELEGATING: {
                    isPropsBased = false;
                    break;
                }
                case PROPERTIES: {
                    isPropsBased = true;
                    break;
                }
                default: {
                    isPropsBased = this._isExplicitlyAnnotatedCreatorPropsBased(ctor, props, ctorDetector);
                    break;
                }
            }
            if (isPropsBased) {
                if (skipPropsBased) {
                    continue;
                }
                collector.setPropertiesBased(this._config, ctor, "explicit");
            }
            else {
                collector.addExplicitDelegating(ctor);
            }
        }
    }
    
    private boolean _isExplicitlyAnnotatedCreatorPropsBased(final PotentialCreator ctor, final Map<String, POJOPropertyBuilder> props, final ConstructorDetector ctorDetector) {
        if (ctor.paramCount() == 1) {
            switch (ctorDetector.singleArgMode()) {
                case DELEGATING: {
                    return false;
                }
                case PROPERTIES: {
                    return true;
                }
                case REQUIRE_MODE: {
                    throw new IllegalArgumentException(String.format("Single-argument constructor (%s) is annotated but no 'mode' defined; `ConstructorDetector`configured with `SingleArgConstructor.REQUIRE_MODE`", ctor.creator()));
                }
            }
        }
        ctor.introspectParamNames(this._config);
        if (ctor.hasExplicitNames()) {
            return true;
        }
        if (this._jsonValueAccessors != null && !this._jsonValueAccessors.isEmpty()) {
            return false;
        }
        if (ctor.paramCount() == 1) {
            final PropertyName paramName = ctor.implicitName(0);
            if (paramName != null) {
                final POJOPropertyBuilder prop = props.get(paramName.getSimpleName());
                if (prop != null) {
                    if (prop.anyVisible() && !prop.anyIgnorals()) {
                        return true;
                    }
                }
                else {
                    for (final POJOPropertyBuilder pb : props.values()) {
                        if (pb.anyVisible() && !pb.anyIgnorals() && pb.hasExplicitName(paramName)) {
                            return true;
                        }
                    }
                }
            }
            return this._annotationIntrospector != null && this._annotationIntrospector.findInjectableValue(ctor.param(0)) != null;
        }
        return ctor.hasNameOrInjectForAllParams(this._config);
    }
    
    private void _addCreatorsWithAnnotatedNames(final PotentialCreators collector, final List<PotentialCreator> ctors, final PotentialCreator primaryCtor) {
        final List<PotentialCreator> found = this._findCreatorsWithAnnotatedNames(ctors);
        if (primaryCtor != null && found.contains(primaryCtor)) {
            collector.setPropertiesBased(this._config, primaryCtor, "implicit");
            return;
        }
        for (final PotentialCreator ctor : found) {
            collector.setPropertiesBased(this._config, ctor, "implicit");
        }
    }
    
    private List<PotentialCreator> _findCreatorsWithAnnotatedNames(final List<PotentialCreator> ctors) {
        List<PotentialCreator> found = null;
        final Iterator<PotentialCreator> it = ctors.iterator();
        while (it.hasNext()) {
            final PotentialCreator ctor = it.next();
            ctor.introspectParamNames(this._config);
            if (!ctor.hasExplicitNames()) {
                continue;
            }
            it.remove();
            if (found == null) {
                found = new ArrayList<PotentialCreator>(4);
            }
            found.add(ctor);
        }
        return (found == null) ? Collections.emptyList() : found;
    }
    
    private boolean _addImplicitConstructor(final PotentialCreators collector, final List<PotentialCreator> ctors, final Map<String, POJOPropertyBuilder> props) {
        if (ctors.size() != 1) {
            return false;
        }
        final PotentialCreator ctor = ctors.get(0);
        if (!this._visibilityChecker.isCreatorVisible(ctor.creator())) {
            return false;
        }
        ctor.introspectParamNames(this._config);
        if (ctor.paramCount() != 1) {
            if (!ctor.hasNameOrInjectForAllParams(this._config)) {
                return false;
            }
        }
        else if (this._annotationIntrospector == null || this._annotationIntrospector.findInjectableValue(ctor.param(0)) == null) {
            final ConstructorDetector ctorDetector = this._config.getConstructorDetector();
            if (ctorDetector.singleArgCreatorDefaultsToDelegating()) {
                return false;
            }
            if (!ctorDetector.singleArgCreatorDefaultsToProperties()) {
                final POJOPropertyBuilder prop = props.get(ctor.implicitNameSimple(0));
                if (prop == null || !prop.anyVisible() || prop.anyIgnorals()) {
                    return false;
                }
            }
        }
        ctors.remove(0);
        collector.setPropertiesBased(this._config, ctor, "implicit");
        return true;
    }
    
    private void _addCreatorParams(final Map<String, POJOPropertyBuilder> props, final PotentialCreator ctor, final List<POJOPropertyBuilder> creatorProps) {
        for (int paramCount = ctor.paramCount(), i = 0; i < paramCount; ++i) {
            final AnnotatedParameter param = ctor.param(i);
            final PropertyName explName = ctor.explicitName(i);
            PropertyName implName = ctor.implicitName(i);
            final boolean hasExplicit = explName != null;
            POJOPropertyBuilder prop;
            if (!hasExplicit && implName == null) {
                prop = null;
            }
            else {
                if (implName != null) {
                    final String n = this._checkRenameByField(implName.getSimpleName());
                    implName = PropertyName.construct(n);
                }
                prop = ((implName == null) ? this._property(props, explName) : this._property(props, implName));
                prop.addCtor(param, hasExplicit ? explName : implName, hasExplicit, true, false);
            }
            creatorProps.add(prop);
        }
        ctor.assignPropertyDefs(creatorProps);
    }
    
    protected void _addMethods(final Map<String, POJOPropertyBuilder> props) {
        for (final AnnotatedMethod m : this._classDef.memberMethods()) {
            final int argCount = m.getParameterCount();
            if (argCount == 0) {
                this._addGetterMethod(props, m, this._annotationIntrospector);
            }
            else if (argCount == 1) {
                this._addSetterMethod(props, m, this._annotationIntrospector);
            }
            else {
                if (argCount != 2 || !Boolean.TRUE.equals(this._annotationIntrospector.hasAnySetter(m))) {
                    continue;
                }
                if (this._anySetters == null) {
                    this._anySetters = new LinkedList<AnnotatedMethod>();
                }
                this._anySetters.add(m);
            }
        }
    }
    
    protected void _addGetterMethod(final Map<String, POJOPropertyBuilder> props, final AnnotatedMethod m, final AnnotationIntrospector ai) {
        final Class<?> rt = m.getRawReturnType();
        if (rt == Void.TYPE || (rt == Void.class && !this._config.isEnabled(MapperFeature.ALLOW_VOID_VALUED_PROPERTIES))) {
            return;
        }
        if (Boolean.TRUE.equals(ai.hasAnyGetter(m))) {
            if (this._anyGetters == null) {
                this._anyGetters = new LinkedList<AnnotatedMember>();
            }
            this._anyGetters.add(m);
            return;
        }
        if (Boolean.TRUE.equals(ai.hasAsKey(this._config, m))) {
            if (this._jsonKeyAccessors == null) {
                this._jsonKeyAccessors = new LinkedList<AnnotatedMember>();
            }
            this._jsonKeyAccessors.add(m);
            return;
        }
        if (Boolean.TRUE.equals(ai.hasAsValue(m))) {
            if (this._jsonValueAccessors == null) {
                this._jsonValueAccessors = new LinkedList<AnnotatedMember>();
            }
            this._jsonValueAccessors.add(m);
            return;
        }
        PropertyName pn = ai.findNameForSerialization(m);
        boolean nameExplicit = pn != null;
        String implName;
        boolean visible;
        if (!nameExplicit) {
            implName = ai.findImplicitPropertyName(m);
            if (implName == null) {
                implName = this._accessorNaming.findNameForRegularGetter(m, m.getName());
            }
            if (implName == null) {
                implName = this._accessorNaming.findNameForIsGetter(m, m.getName());
                if (implName == null) {
                    return;
                }
                visible = this._visibilityChecker.isIsGetterVisible(m);
            }
            else {
                visible = this._visibilityChecker.isGetterVisible(m);
            }
        }
        else {
            implName = ai.findImplicitPropertyName(m);
            if (implName == null) {
                implName = this._accessorNaming.findNameForRegularGetter(m, m.getName());
                if (implName == null) {
                    implName = this._accessorNaming.findNameForIsGetter(m, m.getName());
                }
            }
            if (implName == null) {
                implName = m.getName();
            }
            if (pn.isEmpty()) {
                pn = this._propNameFromSimple(implName);
                nameExplicit = false;
            }
            visible = true;
        }
        implName = this._checkRenameByField(implName);
        final boolean ignore = ai.hasIgnoreMarker(m);
        this._property(props, implName).addGetter(m, pn, nameExplicit, visible, ignore);
    }
    
    protected void _addSetterMethod(final Map<String, POJOPropertyBuilder> props, final AnnotatedMethod m, final AnnotationIntrospector ai) {
        PropertyName pn = ai.findNameForDeserialization(m);
        boolean nameExplicit = pn != null;
        String implName;
        boolean visible;
        if (!nameExplicit) {
            implName = ai.findImplicitPropertyName(m);
            if (implName == null) {
                implName = this._accessorNaming.findNameForMutator(m, m.getName());
            }
            if (implName == null) {
                return;
            }
            visible = this._visibilityChecker.isSetterVisible(m);
        }
        else {
            implName = ai.findImplicitPropertyName(m);
            if (implName == null) {
                implName = this._accessorNaming.findNameForMutator(m, m.getName());
            }
            if (implName == null) {
                implName = m.getName();
            }
            if (pn.isEmpty()) {
                pn = this._propNameFromSimple(implName);
                nameExplicit = false;
            }
            visible = true;
        }
        implName = this._checkRenameByField(implName);
        final boolean ignore = ai.hasIgnoreMarker(m);
        this._property(props, implName).addSetter(m, pn, nameExplicit, visible, ignore);
    }
    
    protected void _addInjectables(final Map<String, POJOPropertyBuilder> props) {
        for (final AnnotatedField f : this._classDef.fields()) {
            this._doAddInjectable(this._annotationIntrospector.findInjectableValue(f), f);
        }
        for (final AnnotatedMethod m : this._classDef.memberMethods()) {
            if (m.getParameterCount() != 1) {
                continue;
            }
            this._doAddInjectable(this._annotationIntrospector.findInjectableValue(m), m);
        }
    }
    
    protected void _doAddInjectable(final JacksonInject.Value injectable, final AnnotatedMember m) {
        if (injectable == null) {
            return;
        }
        final Object id = injectable.getId();
        if (this._injectables == null) {
            this._injectables = new LinkedHashMap<Object, AnnotatedMember>();
        }
        final AnnotatedMember prev = this._injectables.put(id, m);
        if (prev != null && prev.getClass() == m.getClass()) {
            this.reportProblem("Duplicate injectable value with id '%s' (of type %s)", id, ClassUtil.classNameOf(id));
        }
    }
    
    private PropertyName _propNameFromSimple(final String simpleName) {
        return PropertyName.construct(simpleName, null);
    }
    
    private String _checkRenameByField(String implName) {
        if (this._fieldRenameMappings != null) {
            final PropertyName p = this._fieldRenameMappings.get(this._propNameFromSimple(implName));
            if (p != null) {
                implName = p.getSimpleName();
                return implName;
            }
        }
        return implName;
    }
    
    protected void _removeUnwantedProperties(final Map<String, POJOPropertyBuilder> props) {
        final Iterator<POJOPropertyBuilder> it = props.values().iterator();
        while (it.hasNext()) {
            final POJOPropertyBuilder prop = it.next();
            if (!prop.anyVisible()) {
                it.remove();
            }
            else {
                if (!prop.anyIgnorals()) {
                    continue;
                }
                if (this.isRecordType() && !this._forSerialization) {
                    prop.removeIgnored();
                    this._collectIgnorals(prop.getName());
                }
                else if (!prop.anyExplicitsWithoutIgnoral()) {
                    it.remove();
                    this._collectIgnorals(prop.getName());
                }
                else {
                    prop.removeIgnored();
                    if (prop.couldDeserialize()) {
                        continue;
                    }
                    this._collectIgnorals(prop.getName());
                }
            }
        }
    }
    
    protected void _removeUnwantedAccessors(final Map<String, POJOPropertyBuilder> props) {
        final boolean inferMutators = this._config.isEnabled(MapperFeature.INFER_PROPERTY_MUTATORS);
        for (final POJOPropertyBuilder prop : props.values()) {
            prop.removeNonVisible(inferMutators, this._forSerialization ? null : this);
        }
    }
    
    protected void _collectIgnorals(final String name) {
        if (!this._forSerialization && name != null) {
            if (this._ignoredPropertyNames == null) {
                this._ignoredPropertyNames = new HashSet<String>();
            }
            this._ignoredPropertyNames.add(name);
        }
    }
    
    protected void _renameProperties(final Map<String, POJOPropertyBuilder> props) {
        final Iterator<Map.Entry<String, POJOPropertyBuilder>> it = props.entrySet().iterator();
        LinkedList<POJOPropertyBuilder> renamed = null;
        while (it.hasNext()) {
            final Map.Entry<String, POJOPropertyBuilder> entry = it.next();
            final POJOPropertyBuilder prop = entry.getValue();
            final Collection<PropertyName> l = prop.findExplicitNames();
            if (l.isEmpty()) {
                continue;
            }
            it.remove();
            if (renamed == null) {
                renamed = new LinkedList<POJOPropertyBuilder>();
            }
            if (l.size() == 1) {
                final PropertyName n = l.iterator().next();
                renamed.add(prop.withName(n));
            }
            else {
                renamed.addAll(prop.explode(l));
            }
        }
        if (renamed != null) {
            for (final POJOPropertyBuilder prop : renamed) {
                final String name = prop.getName();
                final POJOPropertyBuilder old = props.get(name);
                if (old == null) {
                    props.put(name, prop);
                }
                else {
                    old.addAll(prop);
                }
                if (this._replaceCreatorProperty(this._creatorProperties, prop) && this._ignoredPropertyNames != null) {
                    this._ignoredPropertyNames.remove(name);
                }
            }
        }
    }
    
    protected void _renameUsing(final Map<String, POJOPropertyBuilder> propMap, final PropertyNamingStrategy naming) {
        if (this._type.isEnumType() && this.getFormatOverrides().getShape() != JsonFormat.Shape.OBJECT) {
            return;
        }
        final POJOPropertyBuilder[] props = propMap.values().toArray(new POJOPropertyBuilder[propMap.size()]);
        propMap.clear();
        for (POJOPropertyBuilder prop : props) {
            final PropertyName fullName = prop.getFullName();
            String rename = null;
            if (!prop.isExplicitlyNamed() || this._config.isEnabled(MapperFeature.ALLOW_EXPLICIT_PROPERTY_RENAMING)) {
                if (this._forSerialization) {
                    if (prop.hasGetter()) {
                        rename = naming.nameForGetterMethod(this._config, prop.getGetter(), fullName.getSimpleName());
                    }
                    else if (prop.hasField()) {
                        rename = naming.nameForField(this._config, prop.getField(), fullName.getSimpleName());
                    }
                }
                else if (prop.hasSetter()) {
                    rename = naming.nameForSetterMethod(this._config, prop.getSetterUnchecked(), fullName.getSimpleName());
                }
                else if (prop.hasConstructorParameter()) {
                    rename = naming.nameForConstructorParameter(this._config, prop.getConstructorParameter(), fullName.getSimpleName());
                }
                else if (prop.hasField()) {
                    rename = naming.nameForField(this._config, prop.getFieldUnchecked(), fullName.getSimpleName());
                }
                else if (prop.hasGetter()) {
                    rename = naming.nameForGetterMethod(this._config, prop.getGetterUnchecked(), fullName.getSimpleName());
                }
            }
            String simpleName;
            if (rename != null && !fullName.hasSimpleName(rename)) {
                prop = prop.withSimpleName(rename);
                simpleName = rename;
            }
            else {
                simpleName = fullName.getSimpleName();
            }
            final POJOPropertyBuilder old = propMap.get(simpleName);
            if (old == null) {
                propMap.put(simpleName, prop);
            }
            else {
                old.addAll(prop);
            }
            this._replaceCreatorProperty(this._creatorProperties, prop);
        }
    }
    
    protected void _renameWithWrappers(final Map<String, POJOPropertyBuilder> props) {
        final Iterator<Map.Entry<String, POJOPropertyBuilder>> it = props.entrySet().iterator();
        LinkedList<POJOPropertyBuilder> renamed = null;
        while (it.hasNext()) {
            final Map.Entry<String, POJOPropertyBuilder> entry = it.next();
            POJOPropertyBuilder prop = entry.getValue();
            final AnnotatedMember member = prop.getPrimaryMember();
            if (member == null) {
                continue;
            }
            final PropertyName wrapperName = this._annotationIntrospector.findWrapperName(member);
            if (wrapperName == null) {
                continue;
            }
            if (!wrapperName.hasSimpleName()) {
                continue;
            }
            if (wrapperName.equals(prop.getFullName())) {
                continue;
            }
            if (renamed == null) {
                renamed = new LinkedList<POJOPropertyBuilder>();
            }
            prop = prop.withName(wrapperName);
            renamed.add(prop);
            it.remove();
        }
        if (renamed != null) {
            for (final POJOPropertyBuilder prop : renamed) {
                final String name = prop.getName();
                final POJOPropertyBuilder old = props.get(name);
                if (old == null) {
                    props.put(name, prop);
                }
                else {
                    old.addAll(prop);
                }
            }
        }
    }
    
    protected void _sortProperties(final Map<String, POJOPropertyBuilder> props) {
        final AnnotationIntrospector intr = this._annotationIntrospector;
        final Boolean alpha = intr.findSerializationSortAlphabetically(this._classDef);
        final boolean sortAlpha = (alpha == null) ? this._config.shouldSortPropertiesAlphabetically() : alpha;
        final boolean indexed = this._anyIndexed(props.values());
        final String[] propertyOrder = intr.findSerializationPropertyOrder(this._classDef);
        if (!sortAlpha && !indexed && this._creatorProperties == null && propertyOrder == null) {
            return;
        }
        final int size = props.size();
        Map<String, POJOPropertyBuilder> all;
        if (sortAlpha) {
            all = new TreeMap<String, POJOPropertyBuilder>();
        }
        else {
            all = new LinkedHashMap<String, POJOPropertyBuilder>(size + size);
        }
        for (final POJOPropertyBuilder prop : props.values()) {
            all.put(prop.getName(), prop);
        }
        final Map<String, POJOPropertyBuilder> ordered = new LinkedHashMap<String, POJOPropertyBuilder>(size + size);
        if (propertyOrder != null) {
            for (String name : propertyOrder) {
                POJOPropertyBuilder w = all.remove(name);
                if (w == null) {
                    for (final POJOPropertyBuilder prop2 : props.values()) {
                        if (name.equals(prop2.getInternalName())) {
                            w = prop2;
                            name = prop2.getName();
                            break;
                        }
                    }
                }
                if (w != null) {
                    ordered.put(name, w);
                }
            }
        }
        if (indexed) {
            final Map<Integer, POJOPropertyBuilder> byIndex = new TreeMap<Integer, POJOPropertyBuilder>();
            final Iterator<Map.Entry<String, POJOPropertyBuilder>> it = all.entrySet().iterator();
            while (it.hasNext()) {
                final Map.Entry<String, POJOPropertyBuilder> entry = it.next();
                final POJOPropertyBuilder prop3 = entry.getValue();
                final Integer index = prop3.getMetadata().getIndex();
                if (index != null) {
                    byIndex.put(index, prop3);
                    it.remove();
                }
            }
            final Iterator<POJOPropertyBuilder> iterator3 = byIndex.values().iterator();
            while (iterator3.hasNext()) {
                final POJOPropertyBuilder prop3 = iterator3.next();
                ordered.put(prop3.getName(), prop3);
            }
        }
        if (this._creatorProperties != null && (!sortAlpha || this._config.isEnabled(MapperFeature.SORT_CREATOR_PROPERTIES_FIRST))) {
            final boolean sortCreatorPropsByAlpha = sortAlpha && !this._config.isEnabled(MapperFeature.SORT_CREATOR_PROPERTIES_BY_DECLARATION_ORDER);
            Collection<POJOPropertyBuilder> cr;
            if (sortCreatorPropsByAlpha) {
                final TreeMap<String, POJOPropertyBuilder> sorted = new TreeMap<String, POJOPropertyBuilder>();
                for (final POJOPropertyBuilder prop4 : this._creatorProperties) {
                    if (prop4 != null) {
                        sorted.put(prop4.getName(), prop4);
                    }
                }
                cr = sorted.values();
            }
            else {
                cr = this._creatorProperties;
            }
            for (final POJOPropertyBuilder prop3 : cr) {
                if (prop3 == null) {
                    continue;
                }
                final String name2 = prop3.getName();
                if (!all.containsKey(name2)) {
                    continue;
                }
                ordered.put(name2, prop3);
            }
        }
        ordered.putAll(all);
        props.clear();
        props.putAll(ordered);
    }
    
    private boolean _anyIndexed(final Collection<POJOPropertyBuilder> props) {
        for (final POJOPropertyBuilder prop : props) {
            if (prop.getMetadata().hasIndex()) {
                return true;
            }
        }
        return false;
    }
    
    protected boolean _resolveFieldVsGetter(final List<AnnotatedMember> accessors) {
        do {
            final AnnotatedMember acc1 = accessors.get(0);
            final AnnotatedMember acc2 = accessors.get(1);
            if (acc1 instanceof AnnotatedField) {
                if (acc2 instanceof AnnotatedMethod) {
                    accessors.remove(0);
                    continue;
                }
            }
            else if (acc1 instanceof AnnotatedMethod && acc2 instanceof AnnotatedField) {
                accessors.remove(1);
                continue;
            }
            return false;
        } while (accessors.size() > 1);
        return true;
    }
    
    protected void reportProblem(String msg, final Object... args) {
        if (args.length > 0) {
            msg = String.format(msg, args);
        }
        throw new IllegalArgumentException("Problem with definition of " + this._classDef + ": " + msg);
    }
    
    protected POJOPropertyBuilder _property(final Map<String, POJOPropertyBuilder> props, final PropertyName name) {
        final String simpleName = name.getSimpleName();
        POJOPropertyBuilder prop = props.get(simpleName);
        if (prop == null) {
            prop = new POJOPropertyBuilder(this._config, this._annotationIntrospector, this._forSerialization, name);
            props.put(simpleName, prop);
        }
        return prop;
    }
    
    protected POJOPropertyBuilder _property(final Map<String, POJOPropertyBuilder> props, final String implName) {
        POJOPropertyBuilder prop = props.get(implName);
        if (prop == null) {
            prop = new POJOPropertyBuilder(this._config, this._annotationIntrospector, this._forSerialization, PropertyName.construct(implName));
            props.put(implName, prop);
        }
        return prop;
    }
    
    private PropertyNamingStrategy _findNamingStrategy() {
        final Object namingDef = this._annotationIntrospector.findNamingStrategy(this._classDef);
        if (namingDef == null) {
            return this._config.getPropertyNamingStrategy();
        }
        if (namingDef instanceof PropertyNamingStrategy) {
            return (PropertyNamingStrategy)namingDef;
        }
        if (!(namingDef instanceof Class)) {
            this.reportProblem("AnnotationIntrospector returned PropertyNamingStrategy definition of type %s; expected type `PropertyNamingStrategy` or `Class<PropertyNamingStrategy>` instead", ClassUtil.classNameOf(namingDef));
        }
        final Class<?> namingClass = (Class<?>)namingDef;
        if (namingClass == PropertyNamingStrategy.class) {
            return null;
        }
        if (!PropertyNamingStrategy.class.isAssignableFrom(namingClass)) {
            this.reportProblem("AnnotationIntrospector returned Class %s; expected `Class<PropertyNamingStrategy>`", ClassUtil.classNameOf(namingClass));
        }
        final HandlerInstantiator hi = this._config.getHandlerInstantiator();
        if (hi != null) {
            final PropertyNamingStrategy pns = hi.namingStrategyInstance(this._config, this._classDef, namingClass);
            if (pns != null) {
                return pns;
            }
        }
        return ClassUtil.createInstance(namingClass, this._config.canOverrideAccessModifiers());
    }
    
    protected boolean _replaceCreatorProperty(final List<POJOPropertyBuilder> creatorProperties, final POJOPropertyBuilder prop) {
        final AnnotatedParameter ctorParam = prop.getConstructorParameter();
        if (creatorProperties != null) {
            for (int i = 0, len = creatorProperties.size(); i < len; ++i) {
                final POJOPropertyBuilder cprop = creatorProperties.get(i);
                if (cprop != null && cprop.getConstructorParameter() == ctorParam) {
                    creatorProperties.set(i, prop);
                    return true;
                }
            }
        }
        return false;
    }
}
