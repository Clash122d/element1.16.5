// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow;

import java.lang.reflect.Array;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
public @interface ShadowingStrategy {
    Class<? extends Wrapper> wrapper() default Wrapper.class;
    
    Class<? extends Unwrapper> unwrapper() default Unwrapper.class;
    
    public interface Unwrapper
    {
        Object unwrap(final Object p0, final Class<?> p1, final ShadowFactory p2) throws Exception;
        
        Class<?> unwrap(final Class<?> p0, final ShadowFactory p1);
        
        default Object[] unwrapAll(final Object[] wrapped, final Class<?>[] expectedTypes, final ShadowFactory shadowFactory) throws Exception {
            if (wrapped.length != expectedTypes.length) {
                throw new IllegalStateException("wrapped.length != expectedTypes.length");
            }
            final Object[] unwrapped = new Object[wrapped.length];
            for (int i = 0; i < wrapped.length; ++i) {
                unwrapped[i] = this.unwrap(wrapped[i], expectedTypes[i], shadowFactory);
            }
            return unwrapped;
        }
        
        default Class<?>[] unwrapAll(final Class<?>[] wrapped, final ShadowFactory shadowFactory) throws Exception {
            final Class<?>[] unwrapped = new Class[wrapped.length];
            for (int i = 0; i < wrapped.length; ++i) {
                unwrapped[i] = this.unwrap(wrapped[i], shadowFactory);
            }
            return unwrapped;
        }
    }
    
    public enum None implements Wrapper, Unwrapper
    {
        INSTANCE;
        
        @Override
        public Object wrap(final Object unwrapped, final Class<?> expectedType, final ShadowFactory shadowFactory) {
            return unwrapped;
        }
        
        @Override
        public Object unwrap(final Object wrapped, final Class<?> expectedType, final ShadowFactory shadowFactory) {
            return wrapped;
        }
        
        @Override
        public Class<?> unwrap(final Class<?> wrappedClass, final ShadowFactory shadowFactory) {
            return wrappedClass;
        }
    }
    
    public enum ForShadows implements Wrapper, Unwrapper
    {
        INSTANCE;
        
        @Override
        public Object wrap(final Object unwrapped, final Class<?> expectedType, final ShadowFactory shadowFactory) {
            if (unwrapped == null) {
                return null;
            }
            if (Shadow.class.isAssignableFrom(expectedType)) {
                return shadowFactory.shadow(expectedType, unwrapped);
            }
            return unwrapped;
        }
        
        @Override
        public Object unwrap(final Object wrapped, final Class<?> expectedType, final ShadowFactory shadowFactory) {
            if (wrapped == null) {
                return null;
            }
            if (wrapped instanceof Shadow) {
                final Shadow shadow = (Shadow)wrapped;
                return shadow.getShadowTarget();
            }
            return wrapped;
        }
        
        @Override
        public Class<?> unwrap(final Class<?> wrappedClass, final ShadowFactory shadowFactory) {
            return shadowFactory.getTargetClass(wrappedClass);
        }
    }
    
    public enum ForShadowArrays implements Wrapper, Unwrapper
    {
        INSTANCE;
        
        @Override
        public Object wrap(final Object unwrapped, final Class<?> expectedType, final ShadowFactory shadowFactory) {
            if (unwrapped == null) {
                return null;
            }
            final Class<?> unwrappedType = unwrapped.getClass();
            if (!unwrappedType.isArray()) {
                throw new RuntimeException("Object to be wrapped is not an array: " + unwrappedType);
            }
            if (!expectedType.isArray()) {
                throw new RuntimeException("Expected type is not an array: " + expectedType);
            }
            final Class<?> wrappedArrayComponentType = expectedType.getComponentType();
            if (!Shadow.class.isAssignableFrom(wrappedArrayComponentType)) {
                throw new RuntimeException("Expected type is not an array of shadow components: " + wrappedArrayComponentType);
            }
            final Object[] unwrappedArray = (Object[])unwrapped;
            final Object[] wrappedArray = (Object[])Array.newInstance(wrappedArrayComponentType, unwrappedArray.length);
            for (int i = 0; i < unwrappedArray.length; ++i) {
                final Object o = unwrappedArray[i];
                if (o != null) {
                    wrappedArray[i] = shadowFactory.shadow(wrappedArrayComponentType, o);
                }
            }
            return wrappedArray;
        }
        
        @Override
        public Object unwrap(final Object wrapped, final Class<?> expectedType, final ShadowFactory shadowFactory) throws Exception {
            if (wrapped == null) {
                return null;
            }
            final Class<?> wrappedType = wrapped.getClass();
            if (!wrappedType.isArray()) {
                throw new RuntimeException("Object to be unwrapped is not an array: " + wrappedType);
            }
            if (!expectedType.isArray()) {
                throw new RuntimeException("Expected type is not an array: " + expectedType);
            }
            final Class<?> wrappedArrayComponentType = wrappedType.getComponentType();
            if (!Shadow.class.isAssignableFrom(wrappedArrayComponentType)) {
                throw new RuntimeException("Wrapped type is not an array of shadow components: " + wrappedArrayComponentType);
            }
            final Object[] wrappedArray = (Object[])wrapped;
            final Object[] unwrappedArray = (Object[])Array.newInstance(expectedType.getComponentType(), wrappedArray.length);
            for (int i = 0; i < wrappedArray.length; ++i) {
                final Object o = wrappedArray[i];
                if (o != null) {
                    unwrappedArray[i] = ((Shadow)o).getShadowTarget();
                }
            }
            return unwrappedArray;
        }
        
        @Override
        public Class<?> unwrap(final Class<?> wrappedClass, final ShadowFactory shadowFactory) {
            if (!wrappedClass.isArray()) {
                throw new RuntimeException("Object to be unwrapped is not an array: " + wrappedClass);
            }
            final Class<?> unwrappedComponentType = shadowFactory.getTargetClass(wrappedClass.getComponentType());
            return Array.newInstance(unwrappedComponentType, 0).getClass();
        }
    }
    
    @FunctionalInterface
    public interface Wrapper
    {
        Object wrap(final Object p0, final Class<?> p1, final ShadowFactory p2) throws Exception;
    }
}
