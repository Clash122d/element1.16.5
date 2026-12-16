// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.types.ResolvedPrimitiveType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.types.ResolvedInterfaceType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.util.ResolvedTypeKey;
import java.lang.reflect.WildcardType;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.types.ResolvedRecursiveType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.types.TypePlaceHolder;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.types.ResolvedArrayType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.util.ClassStack;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.util.ResolvedTypeCache;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.util.ClassKey;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.types.ResolvedObjectType;
import java.io.Serializable;

public class TypeResolver implements Serializable
{
    private static final ResolvedType[] NO_TYPES;
    private static final ResolvedObjectType sJavaLangObject;
    protected static final HashMap<ClassKey, ResolvedType> _primitiveTypes;
    protected final ResolvedTypeCache _resolvedTypes;
    
    public TypeResolver() {
        this(ResolvedTypeCache.lruCache(200));
    }
    
    public TypeResolver(final ResolvedTypeCache typeCache) {
        this._resolvedTypes = typeCache;
    }
    
    public ResolvedType resolve(final Type type, final Type... typeParameters) {
        final boolean noParams = typeParameters == null || typeParameters.length == 0;
        TypeBindings bindings;
        Class<?> rawBase;
        if (type instanceof Class) {
            bindings = TypeBindings.emptyBindings();
            if (noParams) {
                return this._fromClass(null, (Class<?>)type, bindings);
            }
            rawBase = (Class)type;
        }
        else if (type instanceof GenericType) {
            bindings = TypeBindings.emptyBindings();
            if (noParams) {
                return this._fromGenericType(null, (GenericType<?>)type, bindings);
            }
            final ResolvedType rt = this._fromAny(null, type, bindings);
            rawBase = rt.getErasedType();
        }
        else if (type instanceof ResolvedType) {
            final ResolvedType rt = (ResolvedType)type;
            if (noParams) {
                return rt;
            }
            bindings = rt.getTypeBindings();
            rawBase = rt.getErasedType();
        }
        else {
            bindings = TypeBindings.emptyBindings();
            if (noParams) {
                return this.resolve(bindings, type);
            }
            final ResolvedType rt = this._fromAny(null, type, bindings);
            rawBase = rt.getErasedType();
        }
        final int len = typeParameters.length;
        final ResolvedType[] resolvedParams = new ResolvedType[len];
        for (int i = 0; i < len; ++i) {
            resolvedParams[i] = this._fromAny(null, typeParameters[i], bindings);
        }
        return this._fromClass(null, rawBase, TypeBindings.create(rawBase, resolvedParams));
    }
    
    public ResolvedArrayType arrayType(final Type elementType) {
        final ResolvedType resolvedElementType = this.resolve(TypeBindings.emptyBindings(), elementType);
        final Object emptyArray = Array.newInstance(resolvedElementType.getErasedType(), 0);
        return new ResolvedArrayType(emptyArray.getClass(), TypeBindings.emptyBindings(), resolvedElementType);
    }
    
    public ResolvedType resolve(final TypeBindings typeBindings, final Type jdkType) {
        return this._fromAny(null, jdkType, typeBindings);
    }
    
    public ResolvedType resolveSubtype(ResolvedType supertype, final Class<?> subtype) throws IllegalArgumentException, UnsupportedOperationException {
        final ResolvedType refType = supertype.getSelfReferencedType();
        if (refType != null) {
            supertype = refType;
        }
        final Class<?> superclass = supertype.getErasedType();
        if (superclass == subtype) {
            return supertype;
        }
        if (!supertype.canCreateSubtypes()) {
            throw new UnsupportedOperationException("Can not subtype primitive or array types (type " + supertype.getFullDescription() + ")");
        }
        if (!superclass.isAssignableFrom(subtype)) {
            throw new IllegalArgumentException("Can not sub-class " + supertype.getBriefDescription() + " into " + subtype.getName());
        }
        final int paramCount = subtype.getTypeParameters().length;
        TypePlaceHolder[] placeholders;
        TypeBindings tbForPlaceholders;
        if (paramCount == 0) {
            placeholders = null;
            tbForPlaceholders = TypeBindings.emptyBindings();
        }
        else {
            placeholders = new TypePlaceHolder[paramCount];
            final ResolvedType[] resolvedParams = new ResolvedType[paramCount];
            for (int i = 0; i < paramCount; ++i) {
                resolvedParams[i] = (placeholders[i] = new TypePlaceHolder(i));
            }
            tbForPlaceholders = TypeBindings.create(subtype, resolvedParams);
        }
        final ResolvedType resolvedSubtype = this._fromClass(null, subtype, tbForPlaceholders);
        final ResolvedType resolvedSupertype = resolvedSubtype.findSupertype(superclass);
        if (resolvedSupertype == null) {
            throw new IllegalArgumentException("Internal error: unable to locate supertype (" + subtype.getName() + ") for type " + supertype.getBriefDescription());
        }
        this._resolveTypePlaceholders(supertype, resolvedSupertype);
        if (paramCount == 0) {
            return resolvedSubtype;
        }
        final ResolvedType[] typeParams = new ResolvedType[paramCount];
        for (int j = 0; j < paramCount; ++j) {
            final ResolvedType t = placeholders[j].actualType();
            if (t == null) {
                throw new IllegalArgumentException("Failed to find type parameter #" + (j + 1) + "/" + paramCount + " for " + subtype.getName());
            }
            typeParams[j] = t;
        }
        return this.resolve(subtype, (Type[])typeParams);
    }
    
    public static boolean isSelfReference(final ResolvedType type) {
        return type instanceof ResolvedRecursiveType;
    }
    
    private ResolvedType _fromAny(final ClassStack context, final Type mainType, final TypeBindings typeBindings) {
        if (mainType instanceof Class) {
            return this._fromClass(context, (Class<?>)mainType, typeBindings);
        }
        if (mainType instanceof ParameterizedType) {
            return this._fromParamType(context, (ParameterizedType)mainType, typeBindings);
        }
        if (mainType instanceof ResolvedType) {
            return (ResolvedType)mainType;
        }
        if (mainType instanceof GenericType) {
            return this._fromGenericType(context, (GenericType<?>)mainType, typeBindings);
        }
        if (mainType instanceof GenericArrayType) {
            return this._fromArrayType(context, (GenericArrayType)mainType, typeBindings);
        }
        if (mainType instanceof TypeVariable) {
            return this._fromVariable(context, (TypeVariable<?>)mainType, typeBindings);
        }
        if (mainType instanceof WildcardType) {
            return this._fromWildcard(context, (WildcardType)mainType, typeBindings);
        }
        throw new IllegalArgumentException("Unrecognized type class: " + mainType.getClass().getName());
    }
    
    private ResolvedType _fromClass(ClassStack context, final Class<?> rawType, final TypeBindings typeBindings) {
        ResolvedType type = TypeResolver._primitiveTypes.get(new ClassKey(rawType));
        if (type != null) {
            return type;
        }
        if (context == null) {
            context = new ClassStack(rawType);
        }
        else {
            final ClassStack prev = context.find(rawType);
            if (prev != null) {
                final ResolvedRecursiveType selfRef = new ResolvedRecursiveType(rawType, typeBindings);
                prev.addSelfReference(selfRef);
                return selfRef;
            }
            context = context.child(rawType);
        }
        final ResolvedType[] typeParameters = typeBindings.typeParameterArray();
        final ResolvedTypeKey key = this._resolvedTypes.key(rawType, typeParameters);
        if (key == null) {
            type = this._constructType(context, rawType, typeBindings);
        }
        else {
            type = this._resolvedTypes.find(key);
            if (type == null) {
                type = this._constructType(context, rawType, typeBindings);
                this._resolvedTypes.put(key, type);
            }
        }
        context.resolveSelfReferences(type);
        return type;
    }
    
    private ResolvedType _fromGenericType(final ClassStack context, final GenericType<?> generic, final TypeBindings typeBindings) {
        final ResolvedType type = this._fromClass(context, generic.getClass(), typeBindings);
        final ResolvedType genType = type.findSupertype(GenericType.class);
        if (genType == null) {
            throw new IllegalArgumentException("Unparameterized GenericType instance (" + generic.getClass().getName() + ")");
        }
        final TypeBindings b = genType.getTypeBindings();
        final ResolvedType[] params = b.typeParameterArray();
        if (params.length == 0) {
            throw new IllegalArgumentException("Unparameterized GenericType instance (" + generic.getClass().getName() + ")");
        }
        return params[0];
    }
    
    private ResolvedType _constructType(final ClassStack context, final Class<?> rawType, TypeBindings typeBindings) {
        if (rawType.isArray()) {
            final ResolvedType elementType = this._fromAny(context, rawType.getComponentType(), typeBindings);
            return new ResolvedArrayType(rawType, typeBindings, elementType);
        }
        if (!typeBindings.isEmpty() && rawType.getTypeParameters().length == 0) {
            typeBindings = TypeBindings.emptyBindings();
        }
        if (rawType.isInterface()) {
            return new ResolvedInterfaceType(rawType, typeBindings, this._resolveSuperInterfaces(context, rawType, typeBindings));
        }
        return new ResolvedObjectType(rawType, typeBindings, this._resolveSuperClass(context, rawType, typeBindings), this._resolveSuperInterfaces(context, rawType, typeBindings));
    }
    
    private ResolvedType[] _resolveSuperInterfaces(final ClassStack context, final Class<?> rawType, final TypeBindings typeBindings) {
        final Type[] types = rawType.getGenericInterfaces();
        if (types == null || types.length == 0) {
            return TypeResolver.NO_TYPES;
        }
        final int len = types.length;
        final ResolvedType[] resolved = new ResolvedType[len];
        for (int i = 0; i < len; ++i) {
            resolved[i] = this._fromAny(context, types[i], typeBindings);
        }
        return resolved;
    }
    
    private ResolvedType _resolveSuperClass(final ClassStack context, final Class<?> rawType, final TypeBindings typeBindings) {
        final Type parent = rawType.getGenericSuperclass();
        if (parent == null) {
            return null;
        }
        return this._fromAny(context, parent, typeBindings);
    }
    
    private ResolvedType _fromParamType(final ClassStack context, final ParameterizedType ptype, final TypeBindings parentBindings) {
        final Class<?> rawType = (Class<?>)ptype.getRawType();
        final Type[] params = ptype.getActualTypeArguments();
        final int len = params.length;
        final ResolvedType[] types = new ResolvedType[len];
        for (int i = 0; i < len; ++i) {
            types[i] = this._fromAny(context, params[i], parentBindings);
        }
        final TypeBindings newBindings = TypeBindings.create(rawType, types);
        return this._fromClass(context, rawType, newBindings);
    }
    
    private ResolvedType _fromArrayType(final ClassStack context, final GenericArrayType arrayType, final TypeBindings typeBindings) {
        final ResolvedType elementType = this._fromAny(context, arrayType.getGenericComponentType(), typeBindings);
        final Object emptyArray = Array.newInstance(elementType.getErasedType(), 0);
        return new ResolvedArrayType(emptyArray.getClass(), typeBindings, elementType);
    }
    
    private ResolvedType _fromWildcard(final ClassStack context, final WildcardType wildType, final TypeBindings typeBindings) {
        return this._fromAny(context, wildType.getUpperBounds()[0], typeBindings);
    }
    
    private ResolvedType _fromVariable(final ClassStack context, final TypeVariable<?> variable, TypeBindings typeBindings) {
        final String name = variable.getName();
        final ResolvedType type = typeBindings.findBoundType(name);
        if (type != null) {
            return type;
        }
        if (typeBindings.hasUnbound(name)) {
            return TypeResolver.sJavaLangObject;
        }
        typeBindings = typeBindings.withUnboundVariable(name);
        final Type[] bounds = variable.getBounds();
        return this._fromAny(context, bounds[0], typeBindings);
    }
    
    private void _resolveTypePlaceholders(final ResolvedType sourceType, final ResolvedType actualType) throws IllegalArgumentException {
        final List<ResolvedType> expectedTypes = sourceType.getTypeParameters();
        final List<ResolvedType> actualTypes = actualType.getTypeParameters();
        for (int i = 0, len = expectedTypes.size(); i < len; ++i) {
            final ResolvedType exp = expectedTypes.get(i);
            final ResolvedType act = actualTypes.get(i);
            if (!this._verifyAndResolve(exp, act)) {
                throw new IllegalArgumentException("Type parameter #" + (i + 1) + "/" + len + " differs; expected " + exp.getBriefDescription() + ", got " + act.getBriefDescription());
            }
        }
    }
    
    private boolean _verifyAndResolve(final ResolvedType exp, final ResolvedType act) {
        if (act instanceof TypePlaceHolder) {
            ((TypePlaceHolder)act).actualType(exp);
            return true;
        }
        if (exp.getErasedType() != act.getErasedType()) {
            return false;
        }
        final List<ResolvedType> expectedTypes = exp.getTypeParameters();
        final List<ResolvedType> actualTypes = act.getTypeParameters();
        for (int i = 0, len = expectedTypes.size(); i < len; ++i) {
            final ResolvedType exp2 = expectedTypes.get(i);
            final ResolvedType act2 = actualTypes.get(i);
            if (!this._verifyAndResolve(exp2, act2)) {
                return false;
            }
        }
        return true;
    }
    
    static {
        NO_TYPES = new ResolvedType[0];
        sJavaLangObject = ResolvedObjectType.create(Object.class, null, null, null);
        _primitiveTypes = new HashMap<ClassKey, ResolvedType>(16);
        for (final ResolvedPrimitiveType type : ResolvedPrimitiveType.all()) {
            TypeResolver._primitiveTypes.put(new ClassKey(type.getErasedType()), type);
        }
        TypeResolver._primitiveTypes.put(new ClassKey(Void.TYPE), ResolvedPrimitiveType.voidType());
        TypeResolver._primitiveTypes.put(new ClassKey(Object.class), TypeResolver.sJavaLangObject);
    }
}
