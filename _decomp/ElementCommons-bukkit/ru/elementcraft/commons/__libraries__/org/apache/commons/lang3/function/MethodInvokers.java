// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.exception.UncheckedIllegalAccessException;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandle;
import java.util.function.Supplier;
import java.lang.invoke.MethodHandleProxies;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.BiFunction;
import java.util.function.BiConsumer;
import java.lang.reflect.Method;

public final class MethodInvokers
{
    public static <T, U> BiConsumer<T, U> asBiConsumer(final Method method) {
        return asInterfaceInstance(BiConsumer.class, method);
    }
    
    public static <T, U, R> BiFunction<T, U, R> asBiFunction(final Method method) {
        return asInterfaceInstance(BiFunction.class, method);
    }
    
    public static <T, U> FailableBiConsumer<T, U, Throwable> asFailableBiConsumer(final Method method) {
        return asInterfaceInstance(FailableBiConsumer.class, method);
    }
    
    public static <T, U, R> FailableBiFunction<T, U, R, Throwable> asFailableBiFunction(final Method method) {
        return asInterfaceInstance(FailableBiFunction.class, method);
    }
    
    public static <T, R> FailableFunction<T, R, Throwable> asFailableFunction(final Method method) {
        return asInterfaceInstance(FailableFunction.class, method);
    }
    
    public static <R> FailableSupplier<R, Throwable> asFailableSupplier(final Method method) {
        return asInterfaceInstance(FailableSupplier.class, method);
    }
    
    public static <T, R> Function<T, R> asFunction(final Method method) {
        return asInterfaceInstance(Function.class, method);
    }
    
    public static <T> T asInterfaceInstance(final Class<T> interfaceClass, final Method method) {
        return MethodHandleProxies.asInterfaceInstance((Class<T>)Objects.requireNonNull((Class<T>)interfaceClass, "interfaceClass"), unreflectUnchecked(method));
    }
    
    public static <R> Supplier<R> asSupplier(final Method method) {
        return asInterfaceInstance(Supplier.class, method);
    }
    
    private static Method requireMethod(final Method method) {
        return Objects.requireNonNull(method, "method");
    }
    
    private static MethodHandle unreflect(final Method method) throws IllegalAccessException {
        return MethodHandles.lookup().unreflect(requireMethod(method));
    }
    
    private static MethodHandle unreflectUnchecked(final Method method) {
        try {
            return unreflect(method);
        }
        catch (final IllegalAccessException e) {
            throw new UncheckedIllegalAccessException(e);
        }
    }
    
    private MethodInvokers() {
    }
}
