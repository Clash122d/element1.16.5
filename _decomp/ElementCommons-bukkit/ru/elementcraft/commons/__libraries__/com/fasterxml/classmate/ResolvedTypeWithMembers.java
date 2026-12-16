// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate;

import java.util.HashMap;
import java.lang.annotation.Inherited;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.lang.reflect.Constructor;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.util.MethodKey;
import java.util.LinkedHashMap;
import java.util.Collections;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members.RawMethod;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members.RawConstructor;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members.RawField;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members.HierarchicType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members.ResolvedConstructor;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members.ResolvedField;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members.ResolvedMethod;

public class ResolvedTypeWithMembers
{
    private static final ResolvedType[] NO_RESOLVED_TYPES;
    private static final ResolvedMethod[] NO_RESOLVED_METHODS;
    private static final ResolvedField[] NO_RESOLVED_FIELDS;
    private static final ResolvedConstructor[] NO_RESOLVED_CONSTRUCTORS;
    protected static final AnnotationConfiguration DEFAULT_ANNOTATION_CONFIG;
    protected final TypeResolver _typeResolver;
    protected final AnnotationHandler _annotationHandler;
    protected final HierarchicType _mainType;
    protected final HierarchicType[] _types;
    protected Filter<RawField> _fieldFilter;
    protected Filter<RawConstructor> _constructorFilter;
    protected Filter<RawMethod> _methodFilter;
    protected ResolvedMethod[] _staticMethods;
    protected ResolvedField[] _staticFields;
    protected ResolvedMethod[] _memberMethods;
    protected ResolvedField[] _memberFields;
    protected ResolvedConstructor[] _constructors;
    
    public ResolvedTypeWithMembers(final TypeResolver typeResolver, AnnotationConfiguration annotationConfig, final HierarchicType mainType, final HierarchicType[] types, final Filter<RawConstructor> constructorFilter, final Filter<RawField> fieldFilter, final Filter<RawMethod> methodFilter) {
        this._staticMethods = null;
        this._staticFields = null;
        this._memberMethods = null;
        this._memberFields = null;
        this._constructors = null;
        this._typeResolver = typeResolver;
        this._mainType = mainType;
        this._types = types;
        if (annotationConfig == null) {
            annotationConfig = ResolvedTypeWithMembers.DEFAULT_ANNOTATION_CONFIG;
        }
        this._annotationHandler = new AnnotationHandler(annotationConfig);
        this._constructorFilter = constructorFilter;
        this._fieldFilter = fieldFilter;
        this._methodFilter = methodFilter;
    }
    
    public int size() {
        return this._types.length;
    }
    
    public List<HierarchicType> allTypesAndOverrides() {
        return Arrays.asList(this._types);
    }
    
    public List<HierarchicType> mainTypeAndOverrides() {
        List<HierarchicType> l = Arrays.asList(this._types);
        final int end = this._mainType.getPriority() + 1;
        if (end < l.size()) {
            l = l.subList(0, end);
        }
        return l;
    }
    
    public List<HierarchicType> overridesOnly() {
        final int index = this._mainType.getPriority();
        if (index == 0) {
            return Collections.emptyList();
        }
        final List<HierarchicType> l = Arrays.asList(this._types);
        return l.subList(0, index);
    }
    
    public ResolvedField[] getStaticFields() {
        if (this._staticFields == null) {
            this._staticFields = this.resolveStaticFields();
        }
        return this._staticFields;
    }
    
    public ResolvedMethod[] getStaticMethods() {
        if (this._staticMethods == null) {
            this._staticMethods = this.resolveStaticMethods();
        }
        return this._staticMethods;
    }
    
    public ResolvedField[] getMemberFields() {
        if (this._memberFields == null) {
            this._memberFields = this.resolveMemberFields();
        }
        return this._memberFields;
    }
    
    public ResolvedMethod[] getMemberMethods() {
        if (this._memberMethods == null) {
            this._memberMethods = this.resolveMemberMethods();
        }
        return this._memberMethods;
    }
    
    public ResolvedConstructor[] getConstructors() {
        if (this._constructors == null) {
            this._constructors = this.resolveConstructors();
        }
        return this._constructors;
    }
    
    protected ResolvedConstructor[] resolveConstructors() {
        final LinkedHashMap<MethodKey, ResolvedConstructor> constructors = new LinkedHashMap<MethodKey, ResolvedConstructor>();
        for (final RawConstructor constructor : this._mainType.getType().getConstructors()) {
            if (this._constructorFilter == null || this._constructorFilter.include(constructor)) {
                constructors.put(constructor.createKey(), this.resolveConstructor(constructor));
            }
        }
        for (final HierarchicType type : this.overridesOnly()) {
            for (final RawConstructor raw : type.getType().getConstructors()) {
                final ResolvedConstructor constructor2 = constructors.get(raw.createKey());
                if (constructor2 != null) {
                    for (final Annotation ann : raw.getAnnotations()) {
                        if (this._annotationHandler.includeMethodAnnotation(ann)) {
                            constructor2.applyOverride(ann);
                        }
                    }
                    final Annotation[][] params = raw.getRawMember().getParameterAnnotations();
                    for (int i = 0; i < params.length; ++i) {
                        for (final Annotation annotation : params[i]) {
                            if (this._annotationHandler.includeParameterAnnotation(annotation)) {
                                constructor2.applyParamOverride(i, annotation);
                            }
                        }
                    }
                }
            }
        }
        if (constructors.size() == 0) {
            return ResolvedTypeWithMembers.NO_RESOLVED_CONSTRUCTORS;
        }
        return constructors.values().toArray(new ResolvedConstructor[0]);
    }
    
    protected ResolvedField[] resolveMemberFields() {
        final LinkedHashMap<String, ResolvedField> fields = new LinkedHashMap<String, ResolvedField>();
        int typeIndex = this._types.length;
        while (--typeIndex >= 0) {
            final HierarchicType thisType = this._types[typeIndex];
            if (thisType.isMixin()) {
                for (final RawField raw : thisType.getType().getMemberFields()) {
                    if (this._fieldFilter != null && !this._fieldFilter.include(raw)) {
                        continue;
                    }
                    final ResolvedField field = fields.get(raw.getName());
                    if (field == null) {
                        continue;
                    }
                    for (final Annotation ann : raw.getAnnotations()) {
                        if (this._annotationHandler.includeMethodAnnotation(ann)) {
                            field.applyOverride(ann);
                        }
                    }
                }
            }
            else {
                for (final RawField field2 : thisType.getType().getMemberFields()) {
                    if (this._fieldFilter != null && !this._fieldFilter.include(field2)) {
                        continue;
                    }
                    fields.put(field2.getName(), this.resolveField(field2));
                }
            }
        }
        if (fields.size() == 0) {
            return ResolvedTypeWithMembers.NO_RESOLVED_FIELDS;
        }
        return fields.values().toArray(new ResolvedField[0]);
    }
    
    protected ResolvedMethod[] resolveMemberMethods() {
        final LinkedHashMap<MethodKey, ResolvedMethod> methods = new LinkedHashMap<MethodKey, ResolvedMethod>();
        final LinkedHashMap<MethodKey, Annotations> overrides = new LinkedHashMap<MethodKey, Annotations>();
        final LinkedHashMap<MethodKey, Annotations[]> paramOverrides = new LinkedHashMap<MethodKey, Annotations[]>();
        for (final HierarchicType type : this.allTypesAndOverrides()) {
            for (final RawMethod method : type.getType().getMemberMethods()) {
                if (this._methodFilter != null && !this._methodFilter.include(method)) {
                    continue;
                }
                final MethodKey key = method.createKey();
                final ResolvedMethod old = methods.get(key);
                if (type.isMixin()) {
                    for (final Annotation ann : method.getAnnotations()) {
                        if (old != null) {
                            if (this.methodCanInherit(ann)) {
                                old.applyDefault(ann);
                            }
                        }
                        else {
                            Annotations oldAnn = overrides.get(key);
                            if (oldAnn == null) {
                                oldAnn = new Annotations();
                                oldAnn.add(ann);
                                overrides.put(key, oldAnn);
                            }
                            else {
                                oldAnn.addAsDefault(ann);
                            }
                        }
                    }
                    final Annotation[][] argAnnotations = method.getRawMember().getParameterAnnotations();
                    if (old == null) {
                        Annotations[] oldParamAnns = paramOverrides.get(key);
                        if (oldParamAnns == null) {
                            oldParamAnns = new Annotations[argAnnotations.length];
                            for (int i = 0; i < argAnnotations.length; ++i) {
                                oldParamAnns[i] = new Annotations();
                                for (final Annotation annotation : argAnnotations[i]) {
                                    if (this.parameterCanInherit(annotation)) {
                                        oldParamAnns[i].add(annotation);
                                    }
                                }
                            }
                            paramOverrides.put(key, oldParamAnns);
                        }
                        else {
                            for (int i = 0; i < argAnnotations.length; ++i) {
                                for (final Annotation annotation : argAnnotations[i]) {
                                    if (this.parameterCanInherit(annotation)) {
                                        oldParamAnns[i].addAsDefault(annotation);
                                    }
                                }
                            }
                        }
                    }
                    else {
                        for (int j = 0; j < argAnnotations.length; ++j) {
                            for (final Annotation annotation2 : argAnnotations[j]) {
                                if (this.parameterCanInherit(annotation2)) {
                                    old.applyParamDefault(j, annotation2);
                                }
                            }
                        }
                    }
                }
                else if (old == null) {
                    final ResolvedMethod newMethod = this.resolveMethod(method);
                    methods.put(key, newMethod);
                    final Annotations overrideAnn = overrides.get(key);
                    if (overrideAnn != null) {
                        newMethod.applyOverrides(overrideAnn);
                    }
                    final Annotations[] annotations = paramOverrides.get(key);
                    if (annotations == null) {
                        continue;
                    }
                    for (int k = 0; k < annotations.length; ++k) {
                        newMethod.applyParamOverrides(k, annotations[k]);
                    }
                }
                else {
                    for (final Annotation ann : method.getAnnotations()) {
                        if (this.methodCanInherit(ann)) {
                            old.applyDefault(ann);
                        }
                    }
                    final Annotation[][] parameterAnnotations = method.getRawMember().getParameterAnnotations();
                    for (int j = 0; j < parameterAnnotations.length; ++j) {
                        for (final Annotation annotation2 : parameterAnnotations[j]) {
                            if (this.parameterCanInherit(annotation2)) {
                                old.applyParamDefault(j, annotation2);
                            }
                        }
                    }
                }
            }
        }
        if (methods.size() == 0) {
            return ResolvedTypeWithMembers.NO_RESOLVED_METHODS;
        }
        return methods.values().toArray(new ResolvedMethod[0]);
    }
    
    protected ResolvedField[] resolveStaticFields() {
        final LinkedHashMap<String, ResolvedField> fields = new LinkedHashMap<String, ResolvedField>();
        for (final RawField field : this._mainType.getType().getStaticFields()) {
            if (this._fieldFilter == null || this._fieldFilter.include(field)) {
                fields.put(field.getName(), this.resolveField(field));
            }
        }
        for (final HierarchicType type : this.overridesOnly()) {
            for (final RawField raw : type.getType().getStaticFields()) {
                final ResolvedField field2 = fields.get(raw.getName());
                if (field2 != null) {
                    for (final Annotation ann : raw.getAnnotations()) {
                        if (this._annotationHandler.includeFieldAnnotation(ann)) {
                            field2.applyOverride(ann);
                        }
                    }
                }
            }
        }
        if (fields.isEmpty()) {
            return ResolvedTypeWithMembers.NO_RESOLVED_FIELDS;
        }
        return fields.values().toArray(new ResolvedField[0]);
    }
    
    protected ResolvedMethod[] resolveStaticMethods() {
        final LinkedHashMap<MethodKey, ResolvedMethod> methods = new LinkedHashMap<MethodKey, ResolvedMethod>();
        for (final RawMethod method : this._mainType.getType().getStaticMethods()) {
            if (this._methodFilter == null || this._methodFilter.include(method)) {
                methods.put(method.createKey(), this.resolveMethod(method));
            }
        }
        for (final HierarchicType type : this.overridesOnly()) {
            for (final RawMethod raw : type.getType().getStaticMethods()) {
                final ResolvedMethod method2 = methods.get(raw.createKey());
                if (method2 != null) {
                    for (final Annotation ann : raw.getAnnotations()) {
                        if (this._annotationHandler.includeMethodAnnotation(ann)) {
                            method2.applyOverride(ann);
                        }
                    }
                }
            }
        }
        if (methods.size() == 0) {
            return ResolvedTypeWithMembers.NO_RESOLVED_METHODS;
        }
        return methods.values().toArray(new ResolvedMethod[0]);
    }
    
    protected ResolvedConstructor resolveConstructor(final RawConstructor raw) {
        final ResolvedType context = raw.getDeclaringType();
        final TypeBindings bindings = context.getTypeBindings();
        final Constructor<?> ctor = raw.getRawMember();
        final Type[] rawTypes = ctor.getGenericParameterTypes();
        ResolvedType[] argTypes;
        if (rawTypes == null || rawTypes.length == 0) {
            argTypes = ResolvedTypeWithMembers.NO_RESOLVED_TYPES;
        }
        else {
            argTypes = new ResolvedType[rawTypes.length];
            for (int i = 0, len = rawTypes.length; i < len; ++i) {
                argTypes[i] = this._typeResolver.resolve(bindings, rawTypes[i]);
            }
        }
        final Annotations anns = new Annotations();
        for (final Annotation ann : ctor.getAnnotations()) {
            if (this._annotationHandler.includeConstructorAnnotation(ann)) {
                anns.add(ann);
            }
        }
        final ResolvedConstructor constructor = new ResolvedConstructor(context, anns, ctor, argTypes);
        final Annotation[][] annotations = ctor.getParameterAnnotations();
        for (int j = 0; j < argTypes.length; ++j) {
            for (final Annotation ann2 : annotations[j]) {
                constructor.applyParamOverride(j, ann2);
            }
        }
        return constructor;
    }
    
    protected ResolvedField resolveField(final RawField raw) {
        final ResolvedType context = raw.getDeclaringType();
        final Field field = raw.getRawMember();
        final ResolvedType type = this._typeResolver.resolve(context.getTypeBindings(), field.getGenericType());
        final Annotations anns = new Annotations();
        for (final Annotation ann : field.getAnnotations()) {
            if (this._annotationHandler.includeFieldAnnotation(ann)) {
                anns.add(ann);
            }
        }
        return new ResolvedField(context, anns, field, type);
    }
    
    protected ResolvedMethod resolveMethod(final RawMethod raw) {
        final ResolvedType context = raw.getDeclaringType();
        final TypeBindings bindings = context.getTypeBindings();
        final Method m = raw.getRawMember();
        final Type rawType = m.getGenericReturnType();
        final ResolvedType rt = (rawType == Void.TYPE) ? null : this._typeResolver.resolve(bindings, rawType);
        final Type[] rawTypes = m.getGenericParameterTypes();
        ResolvedType[] argTypes;
        if (rawTypes == null || rawTypes.length == 0) {
            argTypes = ResolvedTypeWithMembers.NO_RESOLVED_TYPES;
        }
        else {
            argTypes = new ResolvedType[rawTypes.length];
            for (int i = 0, len = rawTypes.length; i < len; ++i) {
                argTypes[i] = this._typeResolver.resolve(bindings, rawTypes[i]);
            }
        }
        final Annotations anns = new Annotations();
        for (final Annotation ann : m.getAnnotations()) {
            if (this._annotationHandler.includeMethodAnnotation(ann)) {
                anns.add(ann);
            }
        }
        final ResolvedMethod method = new ResolvedMethod(context, anns, m, rt, argTypes);
        final Annotation[][] annotations = m.getParameterAnnotations();
        for (int j = 0; j < argTypes.length; ++j) {
            for (final Annotation ann2 : annotations[j]) {
                method.applyParamOverride(j, ann2);
            }
        }
        return method;
    }
    
    protected boolean methodCanInherit(final Annotation annotation) {
        final AnnotationInclusion annotationInclusion = this._annotationHandler.methodInclusion(annotation);
        if (annotationInclusion == AnnotationInclusion.INCLUDE_AND_INHERIT_IF_INHERITED) {
            return annotation.annotationType().isAnnotationPresent(Inherited.class);
        }
        return annotationInclusion == AnnotationInclusion.INCLUDE_AND_INHERIT;
    }
    
    protected boolean parameterCanInherit(final Annotation annotation) {
        final AnnotationInclusion annotationInclusion = this._annotationHandler.parameterInclusion(annotation);
        if (annotationInclusion == AnnotationInclusion.INCLUDE_AND_INHERIT_IF_INHERITED) {
            return annotation.annotationType().isAnnotationPresent(Inherited.class);
        }
        return annotationInclusion == AnnotationInclusion.INCLUDE_AND_INHERIT;
    }
    
    static {
        NO_RESOLVED_TYPES = new ResolvedType[0];
        NO_RESOLVED_METHODS = new ResolvedMethod[0];
        NO_RESOLVED_FIELDS = new ResolvedField[0];
        NO_RESOLVED_CONSTRUCTORS = new ResolvedConstructor[0];
        DEFAULT_ANNOTATION_CONFIG = new AnnotationConfiguration.StdConfiguration(AnnotationInclusion.DONT_INCLUDE);
    }
    
    private static final class AnnotationHandler
    {
        private final AnnotationConfiguration _annotationConfig;
        private HashMap<Class<? extends Annotation>, AnnotationInclusion> _fieldInclusions;
        private HashMap<Class<? extends Annotation>, AnnotationInclusion> _constructorInclusions;
        private HashMap<Class<? extends Annotation>, AnnotationInclusion> _methodInclusions;
        private HashMap<Class<? extends Annotation>, AnnotationInclusion> _parameterInclusions;
        
        public AnnotationHandler(final AnnotationConfiguration annotationConfig) {
            this._annotationConfig = annotationConfig;
        }
        
        public boolean includeConstructorAnnotation(final Annotation ann) {
            final Class<? extends Annotation> annType = ann.annotationType();
            if (this._constructorInclusions == null) {
                this._constructorInclusions = new HashMap<Class<? extends Annotation>, AnnotationInclusion>();
            }
            else {
                final AnnotationInclusion incl = this._constructorInclusions.get(annType);
                if (incl != null) {
                    return incl != AnnotationInclusion.DONT_INCLUDE;
                }
            }
            final AnnotationInclusion incl = this._annotationConfig.getInclusionForConstructor(annType);
            this._constructorInclusions.put(annType, incl);
            return incl != AnnotationInclusion.DONT_INCLUDE;
        }
        
        public boolean includeFieldAnnotation(final Annotation ann) {
            final Class<? extends Annotation> annType = ann.annotationType();
            if (this._fieldInclusions == null) {
                this._fieldInclusions = new HashMap<Class<? extends Annotation>, AnnotationInclusion>();
            }
            else {
                final AnnotationInclusion incl = this._fieldInclusions.get(annType);
                if (incl != null) {
                    return incl != AnnotationInclusion.DONT_INCLUDE;
                }
            }
            final AnnotationInclusion incl = this._annotationConfig.getInclusionForField(annType);
            this._fieldInclusions.put(annType, incl);
            return incl != AnnotationInclusion.DONT_INCLUDE;
        }
        
        public boolean includeMethodAnnotation(final Annotation ann) {
            return this.methodInclusion(ann) != AnnotationInclusion.DONT_INCLUDE;
        }
        
        public AnnotationInclusion methodInclusion(final Annotation ann) {
            final Class<? extends Annotation> annType = ann.annotationType();
            if (this._methodInclusions == null) {
                this._methodInclusions = new HashMap<Class<? extends Annotation>, AnnotationInclusion>();
            }
            else {
                final AnnotationInclusion incl = this._methodInclusions.get(annType);
                if (incl != null) {
                    return incl;
                }
            }
            final AnnotationInclusion incl = this._annotationConfig.getInclusionForMethod(annType);
            this._methodInclusions.put(annType, incl);
            return incl;
        }
        
        public boolean includeParameterAnnotation(final Annotation ann) {
            return this.parameterInclusion(ann) != AnnotationInclusion.DONT_INCLUDE;
        }
        
        public AnnotationInclusion parameterInclusion(final Annotation ann) {
            final Class<? extends Annotation> annType = ann.annotationType();
            if (this._parameterInclusions == null) {
                this._parameterInclusions = new HashMap<Class<? extends Annotation>, AnnotationInclusion>();
            }
            else {
                final AnnotationInclusion incl = this._parameterInclusions.get(annType);
                if (incl != null) {
                    return incl;
                }
            }
            final AnnotationInclusion incl = this._annotationConfig.getInclusionForParameter(annType);
            this._parameterInclusions.put(annType, incl);
            return incl;
        }
    }
}
