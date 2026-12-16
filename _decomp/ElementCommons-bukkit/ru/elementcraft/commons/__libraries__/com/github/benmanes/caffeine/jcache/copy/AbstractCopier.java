// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.copy;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.LocalDate;
import java.net.InetSocketAddress;
import java.net.Inet6Address;
import java.net.Inet4Address;
import java.util.regex.Pattern;
import java.net.URI;
import java.net.URL;
import java.util.UUID;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.GregorianCalendar;
import java.lang.reflect.Array;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.Map;

public abstract class AbstractCopier<A> implements Copier
{
    private static final Map<Class<?>, Function<Object, Object>> JAVA_DEEP_COPY;
    private static final Set<Class<?>> JAVA_IMMUTABLE;
    private final Set<Class<?>> immutableClasses;
    private final Map<Class<?>, Function<Object, Object>> deepCopyStrategies;
    
    protected AbstractCopier() {
        this(javaImmutableClasses(), javaDeepCopyStrategies());
    }
    
    protected AbstractCopier(final Set<Class<?>> immutableClasses, final Map<Class<?>, Function<Object, Object>> deepCopyStrategies) {
        this.immutableClasses = Objects.requireNonNull(immutableClasses);
        this.deepCopyStrategies = Objects.requireNonNull(deepCopyStrategies);
    }
    
    public static Set<Class<?>> javaImmutableClasses() {
        return AbstractCopier.JAVA_IMMUTABLE;
    }
    
    public static Map<Class<?>, Function<Object, Object>> javaDeepCopyStrategies() {
        return AbstractCopier.JAVA_DEEP_COPY;
    }
    
    @Override
    public <T> T copy(final T object, final ClassLoader classLoader) {
        Objects.requireNonNull(object);
        Objects.requireNonNull(classLoader);
        if (this.isImmutable(object.getClass())) {
            return object;
        }
        if (this.isArrayOfImmutableTypes(object.getClass())) {
            return arrayCopy(object);
        }
        final Function<Object, Object> deeplyCopyStrategy = this.deepCopyStrategies.get(object.getClass());
        if (deeplyCopyStrategy != null) {
            final T copy = (T)deeplyCopyStrategy.apply(object);
            return copy;
        }
        return (T)this.roundtrip((Object)object, classLoader);
    }
    
    protected boolean isImmutable(final Class<?> clazz) {
        return this.immutableClasses.contains(clazz) || clazz.isEnum();
    }
    
    protected boolean canDeeplyCopy(final Class<?> clazz) {
        return this.deepCopyStrategies.containsKey(clazz);
    }
    
    private boolean isArrayOfImmutableTypes(final Class<?> clazz) {
        if (!clazz.isArray()) {
            return false;
        }
        final Class<?> component = clazz.getComponentType();
        return component.isPrimitive() || this.isImmutable(component);
    }
    
    private static <T> T arrayCopy(final T object) {
        final int length = Array.getLength(object);
        final T copy = (T)Array.newInstance(object.getClass().getComponentType(), length);
        System.arraycopy(object, 0, copy, 0, length);
        return copy;
    }
    
    protected <T> T roundtrip(final T object, final ClassLoader classLoader) {
        final A data = this.serialize(object);
        final T copy = (T)this.deserialize(data, classLoader);
        return copy;
    }
    
    protected abstract A serialize(final Object p0);
    
    protected abstract Object deserialize(final A p0, final ClassLoader p1);
    
    static {
        JAVA_DEEP_COPY = Map.of(Date.class, o -> ((Date)o).clone(), (Class<Date>)GregorianCalendar.class, o -> ((GregorianCalendar)o).clone());
        JAVA_IMMUTABLE = Set.of((Class[])new Class[] { Boolean.class, Byte.class, Character.class, Double.class, Float.class, Short.class, Integer.class, Long.class, BigInteger.class, BigDecimal.class, String.class, Class.class, UUID.class, URL.class, URI.class, Pattern.class, Inet4Address.class, Inet6Address.class, InetSocketAddress.class, LocalDate.class, LocalTime.class, LocalDateTime.class, Instant.class, Duration.class });
    }
}
