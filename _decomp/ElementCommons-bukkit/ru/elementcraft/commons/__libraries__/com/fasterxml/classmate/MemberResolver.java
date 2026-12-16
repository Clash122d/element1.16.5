// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate;

import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members.HierarchicType;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.util.ClassKey;
import java.util.HashSet;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members.RawConstructor;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members.RawMethod;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members.RawField;
import java.io.Serializable;

public class MemberResolver implements Serializable
{
    protected final TypeResolver _typeResolver;
    protected boolean _cfgIncludeLangObject;
    protected Filter<RawField> _fieldFilter;
    protected Filter<RawMethod> _methodFilter;
    protected Filter<RawConstructor> _constructorFilter;
    
    public MemberResolver(final TypeResolver typeResolver) {
        this._typeResolver = typeResolver;
    }
    
    public MemberResolver setIncludeLangObject(final boolean state) {
        this._cfgIncludeLangObject = state;
        return this;
    }
    
    public MemberResolver setFieldFilter(final Filter<RawField> f) {
        this._fieldFilter = f;
        return this;
    }
    
    public MemberResolver setMethodFilter(final Filter<RawMethod> f) {
        this._methodFilter = f;
        return this;
    }
    
    public MemberResolver setConstructorFilter(final Filter<RawConstructor> f) {
        this._constructorFilter = f;
        return this;
    }
    
    public ResolvedTypeWithMembers resolve(final ResolvedType mainType, final AnnotationConfiguration annotationConfig, final AnnotationOverrides annotationOverrides) {
        List<ResolvedType> types = new ArrayList<ResolvedType>();
        final HashSet<ClassKey> seenTypes = new HashSet<ClassKey>();
        if (!this._cfgIncludeLangObject && mainType.getErasedType() == Object.class) {
            types = new ArrayList<ResolvedType>(1);
            types.add(mainType);
            seenTypes.add(new ClassKey(Object.class));
        }
        else {
            types = new ArrayList<ResolvedType>();
            this._gatherTypes(mainType, seenTypes, types);
        }
        HierarchicType mainHierarchicType = null;
        HierarchicType[] htypes;
        if (annotationOverrides == null) {
            final int len = types.size();
            htypes = new HierarchicType[len];
            for (int i = 0; i < len; ++i) {
                htypes[i] = new HierarchicType(types.get(i), false, i);
            }
            mainHierarchicType = htypes[0];
        }
        else {
            final ArrayList<HierarchicType> typesWithMixins = new ArrayList<HierarchicType>();
            for (final ResolvedType type : types) {
                final List<Class<?>> m = annotationOverrides.mixInsFor(type.getErasedType());
                if (m != null) {
                    for (final Class<?> mixinClass : m) {
                        this._addOverrides(typesWithMixins, seenTypes, mixinClass);
                    }
                }
                final HierarchicType ht = new HierarchicType(type, false, typesWithMixins.size());
                if (mainHierarchicType == null) {
                    mainHierarchicType = ht;
                }
                typesWithMixins.add(ht);
            }
            htypes = typesWithMixins.toArray(new HierarchicType[0]);
        }
        return new ResolvedTypeWithMembers(this._typeResolver, annotationConfig, mainHierarchicType, htypes, this._constructorFilter, this._fieldFilter, this._methodFilter);
    }
    
    private void _addOverrides(final List<HierarchicType> typesWithOverrides, final Set<ClassKey> seenTypes, final Class<?> override) {
        final ClassKey key = new ClassKey(override);
        if (!seenTypes.contains(key)) {
            seenTypes.add(key);
            final ResolvedType resolvedOverride = this._typeResolver.resolve(override, new Type[0]);
            typesWithOverrides.add(new HierarchicType(resolvedOverride, true, typesWithOverrides.size()));
            for (final ResolvedType r : resolvedOverride.getImplementedInterfaces()) {
                this._addOverrides(typesWithOverrides, seenTypes, r);
            }
            final ResolvedType superClass = resolvedOverride.getParentClass();
            this._addOverrides(typesWithOverrides, seenTypes, superClass);
        }
    }
    
    private void _addOverrides(final List<HierarchicType> typesWithOverrides, final Set<ClassKey> seenTypes, final ResolvedType override) {
        if (override == null) {
            return;
        }
        final Class<?> raw = override.getErasedType();
        if (!this._cfgIncludeLangObject && Object.class == raw) {
            return;
        }
        final ClassKey key = new ClassKey(raw);
        if (!seenTypes.contains(key)) {
            seenTypes.add(key);
            typesWithOverrides.add(new HierarchicType(override, true, typesWithOverrides.size()));
            for (final ResolvedType r : override.getImplementedInterfaces()) {
                this._addOverrides(typesWithOverrides, seenTypes, r);
            }
            final ResolvedType superClass = override.getParentClass();
            if (superClass != null) {
                this._addOverrides(typesWithOverrides, seenTypes, superClass);
            }
        }
    }
    
    protected void _gatherTypes(final ResolvedType currentType, final Set<ClassKey> seenTypes, final List<ResolvedType> types) {
        if (currentType == null) {
            return;
        }
        final Class<?> raw = currentType.getErasedType();
        if (!this._cfgIncludeLangObject && raw == Object.class) {
            return;
        }
        final ClassKey key = new ClassKey(currentType.getErasedType());
        if (seenTypes.contains(key)) {
            return;
        }
        seenTypes.add(key);
        types.add(currentType);
        for (final ResolvedType t : currentType.getImplementedInterfaces()) {
            this._gatherTypes(t, seenTypes, types);
        }
        this._gatherTypes(currentType.getParentClass(), seenTypes, types);
    }
}
