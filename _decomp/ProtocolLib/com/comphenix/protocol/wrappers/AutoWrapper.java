// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import com.google.common.base.Defaults;
import java.lang.reflect.Field;
import com.comphenix.protocol.reflect.accessors.Accessors;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import com.google.common.base.Preconditions;
import java.util.Objects;
import com.comphenix.protocol.utility.MinecraftReflection;
import java.util.HashMap;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;
import java.util.function.Function;
import java.util.Map;
import com.comphenix.protocol.reflect.EquivalentConverter;

public class AutoWrapper<T> implements EquivalentConverter<T>
{
    private static final Object[] NO_ARGS;
    private Map<Integer, Function<Object, Object>> wrappers;
    private Map<Integer, Function<Object, Object>> unwrappers;
    private FieldAccessor[] nmsAccessors;
    private FieldAccessor[] wrapperAccessors;
    private Object[] nmsDefaultArgs;
    private ConstructorAccessor nmsInstanceCreator;
    private Class<T> wrapperClass;
    private Class<?> nmsClass;
    
    private AutoWrapper(final Class<T> wrapperClass, final Class<?> nmsClass) {
        this.wrappers = new HashMap<Integer, Function<Object, Object>>();
        this.unwrappers = new HashMap<Integer, Function<Object, Object>>();
        this.wrapperClass = wrapperClass;
        this.nmsClass = nmsClass;
    }
    
    public static <T> AutoWrapper<T> wrap(final Class<T> wrapperClass, final Class<?> nmsClass) {
        return new AutoWrapper<T>(wrapperClass, nmsClass);
    }
    
    public static <T> AutoWrapper<T> wrap(final Class<T> wrapperClass, final String nmsClassName) {
        return wrap(wrapperClass, MinecraftReflection.getMinecraftClass(nmsClassName));
    }
    
    public static <T> AutoWrapper<T> wrap(final Class<T> wrapperClass, final String nmsClassName, final String... aliases) {
        return wrap(wrapperClass, MinecraftReflection.getMinecraftClass(nmsClassName, aliases));
    }
    
    public AutoWrapper<T> field(final int index, final Function<Object, Object> wrapper, final Function<Object, Object> unwrapper) {
        this.wrappers.put(index, wrapper);
        this.unwrappers.put(index, unwrapper);
        return this;
    }
    
    public AutoWrapper<T> field(final int index, final EquivalentConverter converter) {
        Objects.requireNonNull(converter);
        return this.field(index, converter::getSpecific, specific -> converter.getGeneric(specific));
    }
    
    public T wrap(final Object nmsObject) {
        Preconditions.checkNotNull(nmsObject);
        T instance;
        try {
            instance = this.wrapperClass.newInstance();
        }
        catch (final ReflectiveOperationException ex) {
            throw new InvalidWrapperException(this.wrapperClass.getSimpleName() + " is not accessible!", (Throwable)ex);
        }
        this.computeFieldAccessors();
        for (int i = 0; i < this.wrapperAccessors.length; ++i) {
            final FieldAccessor source = this.nmsAccessors[i];
            final FieldAccessor target = this.wrapperAccessors[i];
            Object value = source.get(nmsObject);
            if (this.wrappers.containsKey(i)) {
                value = this.wrappers.get(i).apply(value);
            }
            target.set(instance, value);
        }
        return instance;
    }
    
    public Object unwrap(final Object wrapper) {
        Preconditions.checkNotNull(wrapper);
        this.computeFieldAccessors();
        this.computeNmsConstructorAccess();
        final Object instance = this.nmsInstanceCreator.invoke(this.nmsDefaultArgs);
        for (int i = 0; i < this.wrapperAccessors.length; ++i) {
            final FieldAccessor source = this.wrapperAccessors[i];
            final FieldAccessor target = this.nmsAccessors[i];
            Object value = source.get(wrapper);
            if (this.unwrappers.containsKey(i)) {
                value = this.unwrappers.get(i).apply(value);
            }
            target.set(instance, value);
        }
        return instance;
    }
    
    private void computeFieldAccessors() {
        if (this.nmsAccessors == null) {
            this.nmsAccessors = Arrays.stream(this.nmsClass.getDeclaredFields()).filter(field -> !Modifier.isStatic(field.getModifiers())).map((Function<? super Field, ?>)Accessors::getFieldAccessor).toArray(FieldAccessor[]::new);
        }
        if (this.wrapperAccessors == null) {
            this.wrapperAccessors = Arrays.stream(this.wrapperClass.getDeclaredFields()).filter(field -> !Modifier.isStatic(field.getModifiers())).map((Function<? super Field, ?>)Accessors::getFieldAccessor).toArray(FieldAccessor[]::new);
        }
    }
    
    private void computeNmsConstructorAccess() {
        if (this.nmsInstanceCreator == null) {
            final ConstructorAccessor noArgs = Accessors.getConstructorAccessorOrNull(this.nmsClass, (Class<?>[])new Class[0]);
            if (noArgs != null) {
                this.nmsInstanceCreator = noArgs;
                this.nmsDefaultArgs = AutoWrapper.NO_ARGS;
            }
            else {
                this.nmsInstanceCreator = Accessors.getConstructorAccessor(this.nmsClass.getDeclaredConstructors()[0]);
                this.nmsDefaultArgs = Arrays.stream(this.nmsInstanceCreator.getConstructor().getParameterTypes()).map(type -> type.isPrimitive() ? Defaults.defaultValue(type) : null).toArray(Object[]::new);
            }
        }
    }
    
    @Override
    public T getSpecific(final Object generic) {
        return this.wrap(generic);
    }
    
    @Override
    public Object getGeneric(final Object specific) {
        return this.unwrap(specific);
    }
    
    @Override
    public Class<T> getSpecificType() {
        return this.wrapperClass;
    }
    
    static {
        NO_ARGS = new Object[0];
    }
    
    public static class InvalidWrapperException extends RuntimeException
    {
        private InvalidWrapperException(final String message, final Throwable cause) {
            super(message, cause);
        }
    }
}
