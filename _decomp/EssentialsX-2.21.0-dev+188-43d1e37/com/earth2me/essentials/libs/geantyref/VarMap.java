// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.geantyref;

import java.lang.reflect.AnnotatedArrayType;
import java.lang.reflect.WildcardType;
import java.lang.reflect.AnnotatedWildcardType;
import java.util.function.Function;
import java.util.Arrays;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.AnnotatedParameterizedType;
import java.util.HashMap;
import java.lang.reflect.AnnotatedTypeVariable;
import java.lang.reflect.AnnotatedType;
import java.lang.reflect.TypeVariable;
import java.util.Map;

class VarMap
{
    private final Map<TypeVariable, AnnotatedType> map;
    private final Map<AnnotatedTypeVariable, AnnotatedTypeVariable> varCache;
    
    VarMap() {
        this.map = new HashMap<TypeVariable, AnnotatedType>();
        this.varCache = new HashMap<AnnotatedTypeVariable, AnnotatedTypeVariable>();
    }
    
    VarMap(AnnotatedParameterizedType type) {
        this.map = new HashMap<TypeVariable, AnnotatedType>();
        this.varCache = new HashMap<AnnotatedTypeVariable, AnnotatedTypeVariable>();
        do {
            final Class<?> clazz = (Class<?>)((ParameterizedType)type.getType()).getRawType();
            final AnnotatedType[] arguments = type.getAnnotatedActualTypeArguments();
            final TypeVariable[] typeParameters = clazz.getTypeParameters();
            if (arguments.length != typeParameters.length) {
                throw new IllegalStateException("The given type [" + type + "] is inconsistent: it has " + arguments.length + " arguments instead of " + typeParameters.length);
            }
            for (int i = 0; i < arguments.length; ++i) {
                this.add(typeParameters[i], arguments[i]);
            }
            final Type owner = ((ParameterizedType)type.getType()).getOwnerType();
            type = ((owner instanceof ParameterizedType) ? ((AnnotatedParameterizedType)GenericTypeReflector.annotate(owner)) : null);
        } while (type != null);
    }
    
    VarMap(final ParameterizedType type) {
        this((AnnotatedParameterizedType)GenericTypeReflector.annotate(type));
    }
    
    VarMap(final TypeVariable[] variables, final AnnotatedType[] values) {
        this.map = new HashMap<TypeVariable, AnnotatedType>();
        this.varCache = new HashMap<AnnotatedTypeVariable, AnnotatedTypeVariable>();
        this.addAll(variables, values);
    }
    
    void add(final TypeVariable variable, final AnnotatedType value) {
        this.map.put(variable, value);
    }
    
    void addAll(final TypeVariable[] variables, final AnnotatedType[] values) {
        assert variables.length == values.length;
        for (int i = 0; i < variables.length; ++i) {
            this.map.put(variables[i], values[i]);
        }
    }
    
    AnnotatedType map(final AnnotatedType type) {
        return this.map(type, MappingMode.EXACT);
    }
    
    AnnotatedType map(final AnnotatedType type, final MappingMode mappingMode) {
        if (type.getType() instanceof Class) {
            return GenericTypeReflector.updateAnnotations(type, ((Class)type.getType()).getAnnotations());
        }
        if (type instanceof AnnotatedTypeVariable) {
            final TypeVariable<?> tv = (TypeVariable<?>)type.getType();
            if (this.map.containsKey(tv)) {
                final TypeVariable varFromClass = this.map.keySet().stream().filter(key -> key.equals(tv)).findFirst().get();
                final Annotation[] merged = GenericTypeReflector.merge(new Annotation[][] { type.getAnnotations(), tv.getAnnotations(), this.map.get(tv).getAnnotations(), varFromClass.getAnnotations() });
                return GenericTypeReflector.updateAnnotations(this.map.get(tv), merged);
            }
            if (!mappingMode.equals(MappingMode.ALLOW_INCOMPLETE)) {
                throw new UnresolvedTypeVariableException(tv);
            }
            final AnnotatedTypeVariable variable = this.cloneVar((AnnotatedTypeVariable)type);
            if (this.varCache.containsKey(variable)) {
                return this.varCache.get(variable);
            }
            final Annotation[] merged = GenericTypeReflector.merge(new Annotation[][] { variable.getAnnotations(), tv.getAnnotations() });
            final AnnotatedTypeVariableImpl v = new AnnotatedTypeVariableImpl(tv, merged);
            this.varCache.put(variable, v);
            final AnnotatedType[] bounds = this.map(variable.getAnnotatedBounds(), mappingMode);
            return v.init(bounds);
        }
        else {
            if (type instanceof AnnotatedParameterizedType) {
                final AnnotatedParameterizedType pType = (AnnotatedParameterizedType)type;
                final ParameterizedType inner = (ParameterizedType)pType.getType();
                final Class raw = (Class)inner.getRawType();
                final AnnotatedType[] typeParameters = new AnnotatedType[raw.getTypeParameters().length];
                for (int i = 0; i < typeParameters.length; ++i) {
                    final AnnotatedType typeParameter = this.map(pType.getAnnotatedActualTypeArguments()[i], mappingMode);
                    typeParameters[i] = GenericTypeReflector.updateAnnotations(typeParameter, raw.getTypeParameters()[i].getAnnotations());
                }
                final Type[] rawArgs = Arrays.stream(typeParameters).map((Function<? super AnnotatedType, ?>)AnnotatedType::getType).toArray(Type[]::new);
                final Type innerOwnerType = (inner.getOwnerType() == null) ? null : this.map(GenericTypeReflector.annotate(inner.getOwnerType()), mappingMode).getType();
                final ParameterizedType newInner = new ParameterizedTypeImpl((Class<?>)inner.getRawType(), rawArgs, innerOwnerType);
                return new AnnotatedParameterizedTypeImpl(newInner, GenericTypeReflector.merge(new Annotation[][] { pType.getAnnotations(), raw.getAnnotations() }), typeParameters);
            }
            if (type instanceof AnnotatedWildcardType) {
                final AnnotatedWildcardType wType = (AnnotatedWildcardType)type;
                final AnnotatedType[] up = this.map(wType.getAnnotatedUpperBounds(), mappingMode);
                final AnnotatedType[] lw = this.map(wType.getAnnotatedLowerBounds(), mappingMode);
                Type[] upperBounds;
                if (up == null || up.length == 0) {
                    upperBounds = ((WildcardType)wType.getType()).getUpperBounds();
                }
                else {
                    upperBounds = Arrays.stream(up).map((Function<? super AnnotatedType, ?>)AnnotatedType::getType).toArray(Type[]::new);
                }
                final WildcardType w = new WildcardTypeImpl(upperBounds, Arrays.stream(lw).map((Function<? super AnnotatedType, ?>)AnnotatedType::getType).toArray(Type[]::new));
                return new AnnotatedWildcardTypeImpl(w, wType.getAnnotations(), lw, up);
            }
            if (type instanceof AnnotatedArrayType) {
                return AnnotatedArrayTypeImpl.createArrayType(this.map(((AnnotatedArrayType)type).getAnnotatedGenericComponentType(), mappingMode), type.getAnnotations());
            }
            throw new RuntimeException("Not implemented: mapping " + type.getClass() + " (" + type + ")");
        }
    }
    
    AnnotatedType[] map(final AnnotatedType[] types) {
        return this.map(types, MappingMode.EXACT);
    }
    
    AnnotatedType[] map(final AnnotatedType[] types, final MappingMode mappingMode) {
        final AnnotatedType[] result = new AnnotatedType[types.length];
        for (int i = 0; i < types.length; ++i) {
            result[i] = this.map(types[i], mappingMode);
        }
        return result;
    }
    
    Type[] map(final Type[] types) {
        final AnnotatedType[] result = this.map(Arrays.stream(types).map((Function<? super Type, ?>)GenericTypeReflector::annotate).toArray(AnnotatedType[]::new));
        return Arrays.stream(result).map((Function<? super AnnotatedType, ?>)AnnotatedType::getType).toArray(Type[]::new);
    }
    
    Type map(final Type type) {
        return this.map(GenericTypeReflector.annotate(type)).getType();
    }
    
    AnnotatedTypeVariable cloneVar(final AnnotatedTypeVariable v) {
        if (v instanceof AnnotatedTypeVariableImpl) {
            return v;
        }
        return new AnnotatedTypeVariableImpl((TypeVariable<?>)v.getType(), v.getAnnotations());
    }
    
    public enum MappingMode
    {
        EXACT, 
        ALLOW_INCOMPLETE;
    }
}
