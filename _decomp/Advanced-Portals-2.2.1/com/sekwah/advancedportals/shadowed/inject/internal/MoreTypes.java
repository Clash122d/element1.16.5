// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import java.io.Serializable;
import java.lang.reflect.GenericDeclaration;
import java.util.NoSuchElementException;
import java.util.Arrays;
import com.sekwah.advancedportals.shadowed.guava.base.Objects;
import java.lang.reflect.Array;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.lang.reflect.WildcardType;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.TypeVariable;
import com.sekwah.advancedportals.shadowed.inject.util.Types;
import java.lang.reflect.ParameterizedType;
import com.sekwah.advancedportals.shadowed.javax.inject.Provider;
import com.sekwah.advancedportals.shadowed.inject.spi.Message;
import com.sekwah.advancedportals.shadowed.inject.ConfigurationException;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableMap;
import java.lang.reflect.Type;

public class MoreTypes
{
    public static final Type[] EMPTY_TYPE_ARRAY;
    private static final ImmutableMap<TypeLiteral<?>, TypeLiteral<?>> PRIMITIVE_TO_WRAPPER;
    
    private MoreTypes() {
    }
    
    public static <T> Key<T> canonicalizeKey(final Key<T> key) {
        if (key.getClass() == Key.class) {
            return key;
        }
        return key.ofType(key.getTypeLiteral());
    }
    
    public static <T> TypeLiteral<T> canonicalizeForKey(final TypeLiteral<T> typeLiteral) {
        final Type type = typeLiteral.getType();
        if (!isFullySpecified(type)) {
            final Errors errors = new Errors().keyNotFullySpecified(typeLiteral);
            throw new ConfigurationException(errors.getMessages());
        }
        if (typeLiteral.getRawType() == Provider.class) {
            final ParameterizedType parameterizedType = (ParameterizedType)type;
            final TypeLiteral<T> guiceProviderType = (TypeLiteral<T>)TypeLiteral.get(Types.providerOf(getSharedTypeArguments(parameterizedType)[0]));
            return guiceProviderType;
        }
        final TypeLiteral<T> wrappedPrimitives = (TypeLiteral<T>)MoreTypes.PRIMITIVE_TO_WRAPPER.get(typeLiteral);
        if (wrappedPrimitives != null) {
            return wrappedPrimitives;
        }
        if (typeLiteral.getClass() == TypeLiteral.class) {
            return typeLiteral;
        }
        final TypeLiteral<T> recreated = (TypeLiteral<T>)TypeLiteral.get(typeLiteral.getType());
        return recreated;
    }
    
    private static boolean isFullySpecified(final Type type) {
        if (type instanceof Class) {
            return true;
        }
        if (type instanceof CompositeType) {
            return ((CompositeType)type).isFullySpecified();
        }
        return !(type instanceof TypeVariable) && ((CompositeType)canonicalize(type)).isFullySpecified();
    }
    
    public static Type canonicalize(final Type type) {
        if (type instanceof Class) {
            final Class<?> c = (Class<?>)type;
            return (Type)(c.isArray() ? new GenericArrayTypeImpl(canonicalize(c.getComponentType())) : c);
        }
        if (type instanceof CompositeType) {
            return type;
        }
        if (type instanceof ParameterizedType) {
            final ParameterizedType p = (ParameterizedType)type;
            return new ParameterizedTypeImpl(p.getOwnerType(), p.getRawType(), getSharedTypeArguments(p));
        }
        if (type instanceof GenericArrayType) {
            final GenericArrayType g = (GenericArrayType)type;
            return new GenericArrayTypeImpl(g.getGenericComponentType());
        }
        if (type instanceof WildcardType) {
            final WildcardType w = (WildcardType)type;
            return new WildcardTypeImpl(w.getUpperBounds(), w.getLowerBounds());
        }
        return type;
    }
    
    public static Class<?> getRawType(final Type type) {
        if (type instanceof Class) {
            return (Class)type;
        }
        if (type instanceof ParameterizedType) {
            final ParameterizedType parameterizedType = (ParameterizedType)type;
            final Type rawType = parameterizedType.getRawType();
            Preconditions.checkArgument(rawType instanceof Class, "Expected a Class, but <%s> is of type %s", type, type.getClass().getName());
            return (Class)rawType;
        }
        if (type instanceof GenericArrayType) {
            final Type componentType = ((GenericArrayType)type).getGenericComponentType();
            return Array.newInstance(getRawType(componentType), 0).getClass();
        }
        if (type instanceof TypeVariable || type instanceof WildcardType) {
            return Object.class;
        }
        final String value = String.valueOf(type);
        final String name = type.getClass().getName();
        throw new IllegalArgumentException(new StringBuilder(76 + String.valueOf(value).length() + String.valueOf(name).length()).append("Expected a Class, ParameterizedType, or GenericArrayType, but <").append(value).append("> is of type ").append(name).toString());
    }
    
    public static boolean equals(final Type a, final Type b) {
        if (a == b) {
            return true;
        }
        if (a instanceof Class) {
            return a.equals(b);
        }
        if (a instanceof ParameterizedType) {
            if (!(b instanceof ParameterizedType)) {
                return false;
            }
            final ParameterizedType pa = (ParameterizedType)a;
            final ParameterizedType pb = (ParameterizedType)b;
            return Objects.equal(pa.getOwnerType(), pb.getOwnerType()) && pa.getRawType().equals(pb.getRawType()) && Arrays.equals(getSharedTypeArguments(pa), getSharedTypeArguments(pb));
        }
        else if (a instanceof GenericArrayType) {
            if (!(b instanceof GenericArrayType)) {
                return false;
            }
            final GenericArrayType ga = (GenericArrayType)a;
            final GenericArrayType gb = (GenericArrayType)b;
            return equals(ga.getGenericComponentType(), gb.getGenericComponentType());
        }
        else if (a instanceof WildcardType) {
            if (!(b instanceof WildcardType)) {
                return false;
            }
            final WildcardType wa = (WildcardType)a;
            final WildcardType wb = (WildcardType)b;
            return Arrays.equals(wa.getUpperBounds(), wb.getUpperBounds()) && Arrays.equals(wa.getLowerBounds(), wb.getLowerBounds());
        }
        else {
            if (!(a instanceof TypeVariable)) {
                return false;
            }
            if (!(b instanceof TypeVariable)) {
                return false;
            }
            final TypeVariable<?> va = (TypeVariable<?>)a;
            final TypeVariable<?> vb = (TypeVariable<?>)b;
            return va.getGenericDeclaration().equals(vb.getGenericDeclaration()) && va.getName().equals(vb.getName());
        }
    }
    
    private static int hashCodeOrZero(final Object o) {
        return (o != null) ? o.hashCode() : 0;
    }
    
    public static String typeToString(final Type type) {
        return (type instanceof Class) ? ((Class)type).getName() : type.toString();
    }
    
    public static Type getGenericSupertype(final Type type, Class<?> rawType, final Class<?> toResolve) {
        if (toResolve == rawType) {
            return type;
        }
        if (toResolve.isInterface()) {
            final Class<?>[] interfaces = rawType.getInterfaces();
            for (int i = 0, length = interfaces.length; i < length; ++i) {
                if (interfaces[i] == toResolve) {
                    return rawType.getGenericInterfaces()[i];
                }
                if (toResolve.isAssignableFrom(interfaces[i])) {
                    return getGenericSupertype(rawType.getGenericInterfaces()[i], interfaces[i], toResolve);
                }
            }
        }
        if (!rawType.isInterface()) {
            while (rawType != Object.class) {
                final Class<?> rawSupertype = rawType.getSuperclass();
                if (rawSupertype == toResolve) {
                    return rawType.getGenericSuperclass();
                }
                if (toResolve.isAssignableFrom(rawSupertype)) {
                    return getGenericSupertype(rawType.getGenericSuperclass(), rawSupertype, toResolve);
                }
                rawType = rawSupertype;
            }
        }
        return toResolve;
    }
    
    public static Type resolveTypeVariable(final Type type, final Class<?> rawType, final TypeVariable<?> unknown) {
        final Class<?> declaredByRaw = declaringClassOf(unknown);
        if (declaredByRaw == null) {
            return unknown;
        }
        final Type declaredBy = getGenericSupertype(type, rawType, declaredByRaw);
        if (declaredBy instanceof ParameterizedType) {
            final int index = indexOf(declaredByRaw.getTypeParameters(), unknown);
            return getSharedTypeArguments((ParameterizedType)declaredBy)[index];
        }
        return unknown;
    }
    
    private static int indexOf(final Object[] array, final Object toFind) {
        for (int i = 0; i < array.length; ++i) {
            if (toFind.equals(array[i])) {
                return i;
            }
        }
        throw new NoSuchElementException();
    }
    
    private static Type[] getSharedTypeArguments(final ParameterizedType p) {
        if (p instanceof ParameterizedTypeImpl) {
            return ((ParameterizedTypeImpl)p).typeArguments;
        }
        return p.getActualTypeArguments();
    }
    
    private static Class<?> declaringClassOf(final TypeVariable<?> typeVariable) {
        final GenericDeclaration genericDeclaration = (GenericDeclaration)typeVariable.getGenericDeclaration();
        return (genericDeclaration instanceof Class) ? ((Class)genericDeclaration) : null;
    }
    
    private static void checkNotPrimitive(final Type type, final String use) {
        Preconditions.checkArgument(!(type instanceof Class) || !((Class)type).isPrimitive(), "Primitive types are not allowed in %s: %s", use, type);
    }
    
    static {
        EMPTY_TYPE_ARRAY = new Type[0];
        PRIMITIVE_TO_WRAPPER = new ImmutableMap.Builder<TypeLiteral<Boolean>, TypeLiteral<Boolean>>().put(TypeLiteral.get(Boolean.TYPE), TypeLiteral.get(Boolean.class)).put(TypeLiteral.get((Class<Boolean>)Byte.TYPE), TypeLiteral.get((Class<Boolean>)Byte.class)).put(TypeLiteral.get((Class<Boolean>)Short.TYPE), TypeLiteral.get((Class<Boolean>)Short.class)).put(TypeLiteral.get((Class<Boolean>)Integer.TYPE), TypeLiteral.get((Class<Boolean>)Integer.class)).put(TypeLiteral.get((Class<Boolean>)Long.TYPE), TypeLiteral.get((Class<Boolean>)Long.class)).put(TypeLiteral.get((Class<Boolean>)Float.TYPE), TypeLiteral.get((Class<Boolean>)Float.class)).put(TypeLiteral.get((Class<Boolean>)Double.TYPE), TypeLiteral.get((Class<Boolean>)Double.class)).put(TypeLiteral.get((Class<Boolean>)Character.TYPE), TypeLiteral.get((Class<Boolean>)Character.class)).put(TypeLiteral.get((Class<Boolean>)Void.TYPE), TypeLiteral.get((Class<Boolean>)Void.class)).build();
    }
    
    public static class ParameterizedTypeImpl implements ParameterizedType, Serializable, CompositeType
    {
        private final Type ownerType;
        private final Type rawType;
        final Type[] typeArguments;
        private static final long serialVersionUID = 0L;
        
        public ParameterizedTypeImpl(final Type ownerType, final Type rawType, final Type... typeArguments) {
            ensureOwnerType(ownerType, rawType);
            this.ownerType = ((ownerType == null) ? null : MoreTypes.canonicalize(ownerType));
            this.rawType = MoreTypes.canonicalize(rawType);
            final int providedArgumentLength = typeArguments.length;
            final Type[] clonedTypeArguments = typeArguments.clone();
            int validArgLength = providedArgumentLength;
            if (this.rawType instanceof Class) {
                final Class<?> klass = (Class<?>)this.rawType;
                final int classArgumentLength = klass.getTypeParameters().length;
                if (providedArgumentLength < classArgumentLength) {
                    final String name = klass.getName();
                    throw new IllegalArgumentException(new StringBuilder(168 + String.valueOf(name).length()).append("Length of provided type arguments is less than length of required parameters for class:").append(name).append(" provided type argument length:").append(providedArgumentLength).append(" length of class parameters:").append(classArgumentLength).toString());
                }
                if (providedArgumentLength > classArgumentLength) {
                    validArgLength = classArgumentLength;
                }
            }
            this.typeArguments = new Type[validArgLength];
            for (int t = 0; t < validArgLength; ++t) {
                Preconditions.checkNotNull(clonedTypeArguments[t], (Object)"type parameter");
                checkNotPrimitive(clonedTypeArguments[t], "type parameters");
                this.typeArguments[t] = MoreTypes.canonicalize(clonedTypeArguments[t]);
            }
        }
        
        @Override
        public Type[] getActualTypeArguments() {
            return this.typeArguments.clone();
        }
        
        @Override
        public Type getRawType() {
            return this.rawType;
        }
        
        @Override
        public Type getOwnerType() {
            return this.ownerType;
        }
        
        @Override
        public boolean isFullySpecified() {
            if (this.ownerType != null && !isFullySpecified(this.ownerType)) {
                return false;
            }
            if (!isFullySpecified(this.rawType)) {
                return false;
            }
            for (final Type type : this.typeArguments) {
                if (!isFullySpecified(type)) {
                    return false;
                }
            }
            return true;
        }
        
        @Override
        public boolean equals(final Object other) {
            return other instanceof ParameterizedType && MoreTypes.equals(this, (Type)other);
        }
        
        @Override
        public int hashCode() {
            return Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode() ^ hashCodeOrZero(this.ownerType);
        }
        
        @Override
        public String toString() {
            final StringBuilder stringBuilder = new StringBuilder(30 * (this.typeArguments.length + 1));
            stringBuilder.append(MoreTypes.typeToString(this.rawType));
            if (this.typeArguments.length == 0) {
                return stringBuilder.toString();
            }
            stringBuilder.append("<").append(MoreTypes.typeToString(this.typeArguments[0]));
            for (int i = 1; i < this.typeArguments.length; ++i) {
                stringBuilder.append(", ").append(MoreTypes.typeToString(this.typeArguments[i]));
            }
            return stringBuilder.append(">").toString();
        }
        
        private static void ensureOwnerType(final Type ownerType, final Type rawType) {
            if (rawType instanceof Class) {
                final Class<?> rawTypeAsClass = (Class<?>)rawType;
                Preconditions.checkArgument(ownerType != null || rawTypeAsClass.getEnclosingClass() == null, "No owner type for enclosed %s", rawType);
                Preconditions.checkArgument(ownerType == null || rawTypeAsClass.getEnclosingClass() != null, "Owner type for unenclosed %s", rawType);
            }
        }
    }
    
    public static class GenericArrayTypeImpl implements GenericArrayType, Serializable, CompositeType
    {
        private final Type componentType;
        private static final long serialVersionUID = 0L;
        
        public GenericArrayTypeImpl(final Type componentType) {
            this.componentType = MoreTypes.canonicalize(componentType);
        }
        
        @Override
        public Type getGenericComponentType() {
            return this.componentType;
        }
        
        @Override
        public boolean isFullySpecified() {
            return isFullySpecified(this.componentType);
        }
        
        @Override
        public boolean equals(final Object o) {
            return o instanceof GenericArrayType && MoreTypes.equals(this, (Type)o);
        }
        
        @Override
        public int hashCode() {
            return this.componentType.hashCode();
        }
        
        @Override
        public String toString() {
            return String.valueOf(MoreTypes.typeToString(this.componentType)).concat("[]");
        }
    }
    
    public static class WildcardTypeImpl implements WildcardType, Serializable, CompositeType
    {
        private final Type upperBound;
        private final Type lowerBound;
        private static final long serialVersionUID = 0L;
        
        public WildcardTypeImpl(final Type[] upperBounds, final Type[] lowerBounds) {
            Preconditions.checkArgument(lowerBounds.length <= 1, (Object)"Must have at most one lower bound.");
            Preconditions.checkArgument(upperBounds.length == 1, (Object)"Must have exactly one upper bound.");
            if (lowerBounds.length == 1) {
                Preconditions.checkNotNull(lowerBounds[0], (Object)"lowerBound");
                checkNotPrimitive(lowerBounds[0], "wildcard bounds");
                Preconditions.checkArgument(upperBounds[0] == Object.class, (Object)"bounded both ways");
                this.lowerBound = MoreTypes.canonicalize(lowerBounds[0]);
                this.upperBound = Object.class;
            }
            else {
                Preconditions.checkNotNull(upperBounds[0], (Object)"upperBound");
                checkNotPrimitive(upperBounds[0], "wildcard bounds");
                this.lowerBound = null;
                this.upperBound = MoreTypes.canonicalize(upperBounds[0]);
            }
        }
        
        @Override
        public Type[] getUpperBounds() {
            return new Type[] { this.upperBound };
        }
        
        @Override
        public Type[] getLowerBounds() {
            return (this.lowerBound != null) ? new Type[] { this.lowerBound } : MoreTypes.EMPTY_TYPE_ARRAY;
        }
        
        @Override
        public boolean isFullySpecified() {
            return isFullySpecified(this.upperBound) && (this.lowerBound == null || isFullySpecified(this.lowerBound));
        }
        
        @Override
        public boolean equals(final Object other) {
            return other instanceof WildcardType && MoreTypes.equals(this, (Type)other);
        }
        
        @Override
        public int hashCode() {
            return ((this.lowerBound != null) ? (31 + this.lowerBound.hashCode()) : 1) ^ 31 + this.upperBound.hashCode();
        }
        
        @Override
        public String toString() {
            if (this.lowerBound != null) {
                final String original = "? super ";
                final String value = String.valueOf(MoreTypes.typeToString(this.lowerBound));
                return (value.length() != 0) ? original.concat(value) : new String(original);
            }
            if (this.upperBound == Object.class) {
                return "?";
            }
            final String original2 = "? extends ";
            final String value2 = String.valueOf(MoreTypes.typeToString(this.upperBound));
            return (value2.length() != 0) ? original2.concat(value2) : new String(original2);
        }
    }
    
    private interface CompositeType
    {
        boolean isFullySpecified();
    }
}
