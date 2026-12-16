// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import ru.elementcraft.commons.__libraries__.com.google.common.collect.Sets;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ObjectArrays;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.Future;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.lang.reflect.Proxy;
import java.util.concurrent.Callable;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import java.lang.reflect.Method;
import java.util.Set;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import java.util.concurrent.ExecutorService;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.J2ktIncompatible;

@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public final class SimpleTimeLimiter implements TimeLimiter
{
    private final ExecutorService executor;
    
    private SimpleTimeLimiter(final ExecutorService executor) {
        this.executor = Preconditions.checkNotNull(executor);
    }
    
    public static SimpleTimeLimiter create(final ExecutorService executor) {
        return new SimpleTimeLimiter(executor);
    }
    
    @Override
    public <T> T newProxy(final T target, final Class<T> interfaceType, final long timeoutDuration, final TimeUnit timeoutUnit) {
        Preconditions.checkNotNull(target);
        Preconditions.checkNotNull(interfaceType);
        Preconditions.checkNotNull(timeoutUnit);
        checkPositiveTimeout(timeoutDuration);
        Preconditions.checkArgument(interfaceType.isInterface(), (Object)"interfaceType must be an interface type");
        final Set<Method> interruptibleMethods = findInterruptibleMethods(interfaceType);
        final InvocationHandler handler = new InvocationHandler() {
            @CheckForNull
            @Override
            public Object invoke(final Object obj, final Method method, @CheckForNull final Object[] args) throws Throwable {
                final Callable<Object> callable = () -> {
                    final Object val$target = target;
                    try {
                        return method.invoke(target, args);
                    }
                    catch (final InvocationTargetException e) {
                        throw throwCause(e, false);
                    }
                };
                return SimpleTimeLimiter.this.callWithTimeout(callable, timeoutDuration, timeoutUnit, interruptibleMethods.contains(method));
            }
        };
        return newProxy(interfaceType, handler);
    }
    
    private static <T> T newProxy(final Class<T> interfaceType, final InvocationHandler handler) {
        final Object object = Proxy.newProxyInstance(interfaceType.getClassLoader(), new Class[] { interfaceType }, handler);
        return interfaceType.cast(object);
    }
    
    @ParametricNullness
    private <T> T callWithTimeout(final Callable<T> callable, final long timeoutDuration, final TimeUnit timeoutUnit, final boolean amInterruptible) throws Exception {
        Preconditions.checkNotNull(callable);
        Preconditions.checkNotNull(timeoutUnit);
        checkPositiveTimeout(timeoutDuration);
        final Future<T> future = this.executor.submit(callable);
        try {
            return amInterruptible ? future.get(timeoutDuration, timeoutUnit) : Uninterruptibles.getUninterruptibly(future, timeoutDuration, timeoutUnit);
        }
        catch (final InterruptedException e) {
            future.cancel(true);
            throw e;
        }
        catch (final ExecutionException e2) {
            throw throwCause(e2, true);
        }
        catch (final TimeoutException e3) {
            future.cancel(true);
            throw new UncheckedTimeoutException(e3);
        }
    }
    
    @ParametricNullness
    @CanIgnoreReturnValue
    @Override
    public <T> T callWithTimeout(final Callable<T> callable, final long timeoutDuration, final TimeUnit timeoutUnit) throws TimeoutException, InterruptedException, ExecutionException {
        Preconditions.checkNotNull(callable);
        Preconditions.checkNotNull(timeoutUnit);
        checkPositiveTimeout(timeoutDuration);
        final Future<T> future = this.executor.submit(callable);
        try {
            return future.get(timeoutDuration, timeoutUnit);
        }
        catch (final InterruptedException | TimeoutException e) {
            future.cancel(true);
            throw e;
        }
        catch (final ExecutionException e2) {
            this.wrapAndThrowExecutionExceptionOrError(e2.getCause());
            throw new AssertionError();
        }
    }
    
    @ParametricNullness
    @CanIgnoreReturnValue
    @Override
    public <T> T callUninterruptiblyWithTimeout(final Callable<T> callable, final long timeoutDuration, final TimeUnit timeoutUnit) throws TimeoutException, ExecutionException {
        Preconditions.checkNotNull(callable);
        Preconditions.checkNotNull(timeoutUnit);
        checkPositiveTimeout(timeoutDuration);
        final Future<T> future = this.executor.submit(callable);
        try {
            return Uninterruptibles.getUninterruptibly(future, timeoutDuration, timeoutUnit);
        }
        catch (final TimeoutException e) {
            future.cancel(true);
            throw e;
        }
        catch (final ExecutionException e2) {
            this.wrapAndThrowExecutionExceptionOrError(e2.getCause());
            throw new AssertionError();
        }
    }
    
    @Override
    public void runWithTimeout(final Runnable runnable, final long timeoutDuration, final TimeUnit timeoutUnit) throws TimeoutException, InterruptedException {
        Preconditions.checkNotNull(runnable);
        Preconditions.checkNotNull(timeoutUnit);
        checkPositiveTimeout(timeoutDuration);
        final Future<?> future = this.executor.submit(runnable);
        try {
            future.get(timeoutDuration, timeoutUnit);
        }
        catch (final InterruptedException | TimeoutException e) {
            future.cancel(true);
            throw e;
        }
        catch (final ExecutionException e2) {
            this.wrapAndThrowRuntimeExecutionExceptionOrError(e2.getCause());
            throw new AssertionError();
        }
    }
    
    @Override
    public void runUninterruptiblyWithTimeout(final Runnable runnable, final long timeoutDuration, final TimeUnit timeoutUnit) throws TimeoutException {
        Preconditions.checkNotNull(runnable);
        Preconditions.checkNotNull(timeoutUnit);
        checkPositiveTimeout(timeoutDuration);
        final Future<?> future = this.executor.submit(runnable);
        try {
            Uninterruptibles.getUninterruptibly(future, timeoutDuration, timeoutUnit);
        }
        catch (final TimeoutException e) {
            future.cancel(true);
            throw e;
        }
        catch (final ExecutionException e2) {
            this.wrapAndThrowRuntimeExecutionExceptionOrError(e2.getCause());
            throw new AssertionError();
        }
    }
    
    private static Exception throwCause(final Exception e, final boolean combineStackTraces) throws Exception {
        final Throwable cause = e.getCause();
        if (cause == null) {
            throw e;
        }
        if (combineStackTraces) {
            final StackTraceElement[] combined = ObjectArrays.concat(cause.getStackTrace(), e.getStackTrace(), StackTraceElement.class);
            cause.setStackTrace(combined);
        }
        if (cause instanceof Exception) {
            throw (Exception)cause;
        }
        if (cause instanceof Error) {
            throw (Error)cause;
        }
        throw e;
    }
    
    private static Set<Method> findInterruptibleMethods(final Class<?> interfaceType) {
        final Set<Method> set = (Set<Method>)Sets.newHashSet();
        for (final Method m : interfaceType.getMethods()) {
            if (declaresInterruptedEx(m)) {
                set.add(m);
            }
        }
        return set;
    }
    
    private static boolean declaresInterruptedEx(final Method method) {
        for (final Class<?> exType : method.getExceptionTypes()) {
            if (exType == InterruptedException.class) {
                return true;
            }
        }
        return false;
    }
    
    private void wrapAndThrowExecutionExceptionOrError(final Throwable cause) throws ExecutionException {
        if (cause instanceof Error) {
            throw new ExecutionError((Error)cause);
        }
        if (cause instanceof RuntimeException) {
            throw new UncheckedExecutionException(cause);
        }
        throw new ExecutionException(cause);
    }
    
    private void wrapAndThrowRuntimeExecutionExceptionOrError(final Throwable cause) {
        if (cause instanceof Error) {
            throw new ExecutionError((Error)cause);
        }
        throw new UncheckedExecutionException(cause);
    }
    
    private static void checkPositiveTimeout(final long timeoutDuration) {
        Preconditions.checkArgument(timeoutDuration > 0L, "timeout must be positive: %s", timeoutDuration);
    }
}
