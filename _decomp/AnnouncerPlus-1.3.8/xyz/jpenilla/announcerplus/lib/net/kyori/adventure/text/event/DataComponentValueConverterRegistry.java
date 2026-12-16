// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event;

import org.jetbrains.annotations.Nullable;
import java.util.Collection;
import java.util.Arrays;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import org.jetbrains.annotations.Contract;
import java.util.Objects;
import java.util.function.BiFunction;
import org.jetbrains.annotations.ApiStatus;
import xyz.jpenilla.announcerplus.lib.net.kyori.examination.Examinable;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.util.Services;
import org.jetbrains.annotations.NotNull;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.key.Key;
import java.util.Set;

public final class DataComponentValueConverterRegistry
{
    private static final Set<Provider> PROVIDERS;
    
    private DataComponentValueConverterRegistry() {
    }
    
    public static Set<Key> knownProviders() {
        return Collections.unmodifiableSet((Set<? extends Key>)DataComponentValueConverterRegistry.PROVIDERS.stream().map((Function<? super Object, ?>)Provider::id).collect((Collector<? super Object, ?, Set<? extends T>>)Collectors.toSet()));
    }
    
    @NotNull
    public static <O extends DataComponentValue> O convert(@NotNull final Class<O> target, @NotNull final Key key, @NotNull final DataComponentValue in) {
        if (target.isInstance(in)) {
            return target.cast(in);
        }
        final RegisteredConversion converter = ConversionCache.converter(in.getClass(), target);
        if (converter == null) {
            throw new IllegalArgumentException("There is no data holder converter registered to convert from a " + in.getClass() + " instance to a " + target + " (on field " + key + ")");
        }
        try {
            return (O)converter.conversion.convert(key, in);
        }
        catch (final Exception ex) {
            throw new IllegalStateException("Failed to convert data component value of type " + in.getClass() + " to type " + target + " due to an error in a converter provided by " + converter.provider.asString() + "!", ex);
        }
    }
    
    static {
        PROVIDERS = Services.services((Class<? extends Provider>)Provider.class);
    }
    
    @ApiStatus.NonExtendable
    public interface Conversion<I, O> extends Examinable
    {
        @NotNull
        default <I1, O1> Conversion<I1, O1> convert(@NotNull final Class<I1> src, @NotNull final Class<O1> dst, @NotNull final BiFunction<Key, I1, O1> op) {
            return new DataComponentValueConversionImpl<I1, O1>(Objects.requireNonNull(src, "src"), Objects.requireNonNull(dst, "dst"), Objects.requireNonNull(op, "op"));
        }
        
        @Contract(pure = true)
        @NotNull
        Class<I> source();
        
        @Contract(pure = true)
        @NotNull
        Class<O> destination();
        
        @NotNull
        O convert(@NotNull final Key key, @NotNull final I input);
    }
    
    static final class ConversionCache
    {
        private static final ConcurrentMap<Class<?>, ConcurrentMap<Class<?>, RegisteredConversion>> CACHE;
        private static final Map<Class<?>, Set<RegisteredConversion>> CONVERSIONS;
        
        private static Map<Class<?>, Set<RegisteredConversion>> collectConversions() {
            final Map<Class<?>, Set<RegisteredConversion>> collected = new ConcurrentHashMap<Class<?>, Set<RegisteredConversion>>();
            for (final Provider provider : DataComponentValueConverterRegistry.PROVIDERS) {
                final Key id = Objects.requireNonNull(provider.id(), () -> "ID of provider " + provider + " is null");
                for (final Conversion<?, ?> conv : provider.conversions()) {
                    collected.computeIfAbsent(conv.source(), $ -> ConcurrentHashMap.newKeySet()).add(new RegisteredConversion(id, conv));
                }
            }
            for (final Map.Entry<Class<?>, Set<RegisteredConversion>> entry : collected.entrySet()) {
                entry.setValue(Collections.unmodifiableSet((Set<? extends RegisteredConversion>)entry.getValue()));
            }
            return new ConcurrentHashMap<Class<?>, Set<RegisteredConversion>>(collected);
        }
        
        static RegisteredConversion compute(final Class<?> src, final Class<?> dst) {
            final Deque<Class<?>> sourceTypes = new ArrayDeque<Class<?>>();
            sourceTypes.add(src);
            Class<?> sourcePtr;
            while ((sourcePtr = sourceTypes.poll()) != null) {
                final Set<RegisteredConversion> conversions = ConversionCache.CONVERSIONS.get(sourcePtr);
                if (conversions != null) {
                    RegisteredConversion nearest = null;
                    for (final RegisteredConversion potential : conversions) {
                        final Class<?> potentialDst = potential.conversion.destination();
                        if (dst.equals(potentialDst)) {
                            return potential;
                        }
                        if (!dst.isAssignableFrom(potentialDst)) {
                            continue;
                        }
                        if (nearest != null && !potentialDst.isAssignableFrom(nearest.conversion.destination())) {
                            continue;
                        }
                        nearest = potential;
                    }
                    if (nearest != null) {
                        return nearest;
                    }
                }
                addSupertypes(sourcePtr, sourceTypes);
            }
            return RegisteredConversion.NONE;
        }
        
        private static void addSupertypes(final Class<?> clazz, final Deque<Class<?>> queue) {
            if (clazz.getSuperclass() != null) {
                queue.add(clazz.getSuperclass());
            }
            queue.addAll(Arrays.asList(clazz.getInterfaces()));
        }
        
        @Nullable
        static RegisteredConversion converter(final Class<? extends DataComponentValue> src, final Class<? extends DataComponentValue> dst) {
            final RegisteredConversion result = (RegisteredConversion)ConversionCache.CACHE.computeIfAbsent(src, $ -> new ConcurrentHashMap()).computeIfAbsent((Object)dst, $$ -> compute(src, dst));
            if (result == RegisteredConversion.NONE) {
                return null;
            }
            return result;
        }
        
        static {
            CACHE = new ConcurrentHashMap<Class<?>, ConcurrentMap<Class<?>, RegisteredConversion>>();
            CONVERSIONS = collectConversions();
        }
    }
    
    static final class RegisteredConversion
    {
        static final RegisteredConversion NONE;
        final Key provider;
        final Conversion<?, ?> conversion;
        
        RegisteredConversion(final Key provider, final Conversion<?, ?> conversion) {
            this.provider = provider;
            this.conversion = conversion;
        }
        
        static {
            NONE = new RegisteredConversion(null, null);
        }
    }
    
    public interface Provider
    {
        @NotNull
        Key id();
        
        @NotNull
        Iterable<Conversion<?, ?>> conversions();
    }
}
