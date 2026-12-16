// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.leangen.geantyref;

import java.lang.reflect.AnnotatedArrayType;
import java.lang.reflect.WildcardType;
import java.util.function.Function;
import java.lang.reflect.Type;
import java.lang.reflect.AnnotatedWildcardType;
import java.util.Arrays;
import java.lang.reflect.AnnotatedParameterizedType;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.lang.reflect.AnnotatedType;
import java.lang.reflect.AnnotatedTypeVariable;
import java.lang.reflect.TypeVariable;
import java.util.Map;

public abstract class TypeVisitor
{
    private final Map<TypeVariable, AnnotatedTypeVariable> varCache;
    private final Map<AnnotatedCaptureCacheKey, AnnotatedType> captureCache;
    
    public TypeVisitor() {
        this.varCache = new IdentityHashMap<TypeVariable, AnnotatedTypeVariable>();
        this.captureCache = new HashMap<AnnotatedCaptureCacheKey, AnnotatedType>();
    }
    
    protected AnnotatedType visitParameterizedType(final AnnotatedParameterizedType type) {
        final AnnotatedType[] params = Arrays.stream(type.getAnnotatedActualTypeArguments()).map(param -> GenericTypeReflector.transform(param, this)).toArray(AnnotatedType[]::new);
        return GenericTypeReflector.replaceParameters(type, params);
    }
    
    protected AnnotatedType visitWildcardType(final AnnotatedWildcardType type) {
        final AnnotatedType[] lowerBounds = Arrays.stream(type.getAnnotatedLowerBounds()).map(bound -> GenericTypeReflector.transform(bound, this)).toArray(AnnotatedType[]::new);
        final AnnotatedType[] upperBounds = Arrays.stream(type.getAnnotatedUpperBounds()).map(bound -> GenericTypeReflector.transform(bound, this)).toArray(AnnotatedType[]::new);
        final WildcardType inner = new WildcardTypeImpl((upperBounds.length > 0) ? Arrays.stream(upperBounds).map((Function<? super AnnotatedType, ?>)AnnotatedType::getType).toArray(Type[]::new) : new Type[] { Object.class }, Arrays.stream(lowerBounds).map((Function<? super AnnotatedType, ?>)AnnotatedType::getType).toArray(Type[]::new));
        return new AnnotatedWildcardTypeImpl(inner, type.getAnnotations(), lowerBounds, upperBounds);
    }
    
    protected AnnotatedType visitVariable(final AnnotatedTypeVariable type) {
        final TypeVariable var = (TypeVariable)type.getType();
        if (this.varCache.containsKey(var)) {
            return this.varCache.get(var);
        }
        final AnnotatedTypeVariableImpl variable = new AnnotatedTypeVariableImpl(var, type.getAnnotations());
        this.varCache.put(var, variable);
        final AnnotatedType[] bounds = Arrays.stream(type.getAnnotatedBounds()).map(bound -> GenericTypeReflector.transform(bound, this)).toArray(AnnotatedType[]::new);
        variable.init(bounds);
        return variable;
    }
    
    protected AnnotatedType visitArray(final AnnotatedArrayType type) {
        final AnnotatedType componentType = GenericTypeReflector.transform(type.getAnnotatedGenericComponentType(), this);
        return new AnnotatedArrayTypeImpl(GenericArrayTypeImpl.createArrayType(componentType.getType()), type.getAnnotations(), componentType);
    }
    
    protected AnnotatedType visitCaptureType(final AnnotatedCaptureType type) {
        final AnnotatedCaptureCacheKey key = new AnnotatedCaptureCacheKey(type);
        if (this.captureCache.containsKey(key)) {
            return this.captureCache.get(key);
        }
        AnnotatedType[] lowerBounds = type.getAnnotatedLowerBounds();
        if (lowerBounds != null) {
            lowerBounds = Arrays.stream(lowerBounds).map(bound -> GenericTypeReflector.transform(bound, this)).toArray(AnnotatedType[]::new);
        }
        final AnnotatedCaptureType annotatedCapture = new AnnotatedCaptureTypeImpl((CaptureType)type.getType(), type.getAnnotatedWildcardType(), type.getAnnotatedTypeVariable(), lowerBounds, null, type.getAnnotations());
        this.captureCache.put(key, annotatedCapture);
        final AnnotatedType[] upperBounds = Arrays.stream(type.getAnnotatedUpperBounds()).map(bound -> GenericTypeReflector.transform(bound, this)).toArray(AnnotatedType[]::new);
        annotatedCapture.setAnnotatedUpperBounds(upperBounds);
        return annotatedCapture;
    }
    
    protected AnnotatedType visitClass(final AnnotatedType type) {
        return type;
    }
    
    protected AnnotatedType visitUnmatched(final AnnotatedType type) {
        return type;
    }
    
    private static class AnnotatedCaptureCacheKey
    {
        AnnotatedCaptureType capture;
        CaptureType raw;
        
        AnnotatedCaptureCacheKey(final AnnotatedCaptureType capture) {
            this.capture = capture;
            this.raw = (CaptureType)capture.getType();
        }
        
        @Override
        public int hashCode() {
            return 127 * this.raw.getWildcardType().hashCode() ^ this.raw.getTypeVariable().hashCode() ^ GenericTypeReflector.hashCode(Arrays.stream(this.capture.getAnnotations()));
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AnnotatedCaptureCacheKey)) {
                return false;
            }
            final AnnotatedCaptureCacheKey that = (AnnotatedCaptureCacheKey)obj;
            return this.capture == that.capture || (new GenericTypeReflector.CaptureCacheKey(this.raw).equals(new GenericTypeReflector.CaptureCacheKey(that.raw)) && Arrays.equals(this.capture.getAnnotations(), that.capture.getAnnotations()));
        }
    }
}
