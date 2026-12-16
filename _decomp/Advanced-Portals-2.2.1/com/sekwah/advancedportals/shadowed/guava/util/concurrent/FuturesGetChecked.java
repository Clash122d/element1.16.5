// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.util.concurrent;

import java.util.concurrent.CopyOnWriteArraySet;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.Comparator;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Arrays;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.TimeUnit;
import com.sekwah.advancedportals.shadowed.guava.annotations.VisibleForTesting;
import java.util.concurrent.ExecutionException;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.Future;
import java.lang.reflect.Constructor;
import java.util.List;
import com.sekwah.advancedportals.shadowed.guava.collect.Ordering;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtIncompatible;
import com.sekwah.advancedportals.shadowed.guava.annotations.J2ktIncompatible;

@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
final class FuturesGetChecked
{
    private static final Ordering<List<Class<?>>> ORDERING_BY_CONSTRUCTOR_PARAMETER_LIST;
    private static final Ordering<Constructor<?>> WITH_STRING_PARAM_THEN_WITH_THROWABLE_PARAM;
    
    @ParametricNullness
    @CanIgnoreReturnValue
    static <V, X extends Exception> V getChecked(final Future<V> future, final Class<X> exceptionClass) throws X, Exception {
        return getChecked(bestGetCheckedTypeValidator(), future, exceptionClass);
    }
    
    @ParametricNullness
    @CanIgnoreReturnValue
    @VisibleForTesting
    static <V, X extends Exception> V getChecked(final GetCheckedTypeValidator validator, final Future<V> future, final Class<X> exceptionClass) throws X, Exception {
        validator.validateClass(exceptionClass);
        try {
            return future.get();
        }
        catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
            throw newWithCause(exceptionClass, e);
        }
        catch (final ExecutionException e2) {
            wrapAndThrowExceptionOrError(e2.getCause(), exceptionClass);
            throw new AssertionError();
        }
    }
    
    @ParametricNullness
    @CanIgnoreReturnValue
    static <V, X extends Exception> V getChecked(final Future<V> future, final Class<X> exceptionClass, final long timeout, final TimeUnit unit) throws X, Exception {
        bestGetCheckedTypeValidator().validateClass(exceptionClass);
        try {
            return future.get(timeout, unit);
        }
        catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
            throw newWithCause(exceptionClass, e);
        }
        catch (final TimeoutException e2) {
            throw newWithCause(exceptionClass, e2);
        }
        catch (final ExecutionException e3) {
            wrapAndThrowExceptionOrError(e3.getCause(), exceptionClass);
            throw new AssertionError();
        }
    }
    
    private static GetCheckedTypeValidator bestGetCheckedTypeValidator() {
        return GetCheckedTypeValidatorHolder.BEST_VALIDATOR;
    }
    
    @VisibleForTesting
    static GetCheckedTypeValidator weakSetValidator() {
        return GetCheckedTypeValidatorHolder.WeakSetValidator.INSTANCE;
    }
    
    @VisibleForTesting
    static GetCheckedTypeValidator classValueValidator() {
        return GetCheckedTypeValidatorHolder.ClassValueValidator.INSTANCE;
    }
    
    private static <X extends Exception> void wrapAndThrowExceptionOrError(final Throwable cause, final Class<X> exceptionClass) throws X, Exception {
        if (cause instanceof Error) {
            throw new ExecutionError((Error)cause);
        }
        if (cause instanceof RuntimeException) {
            throw new UncheckedExecutionException(cause);
        }
        throw newWithCause(exceptionClass, cause);
    }
    
    private static boolean hasConstructorUsableByGetChecked(final Class<? extends Exception> exceptionClass) {
        try {
            final Exception unused = newWithCause(exceptionClass, new Exception());
            return true;
        }
        catch (final Throwable t) {
            return false;
        }
    }
    
    private static <X extends Exception> X newWithCause(final Class<X> exceptionClass, final Throwable cause) {
        final List<Constructor<X>> constructors = Arrays.asList((Constructor<X>[])exceptionClass.getConstructors());
        for (final Constructor<X> constructor : preferringStringsThenThrowables(constructors)) {
            final X instance = newFromConstructor(constructor, cause);
            if (instance != null) {
                if (instance.getCause() == null) {
                    instance.initCause(cause);
                }
                return instance;
            }
        }
        throw new IllegalArgumentException("No appropriate constructor for exception of type " + exceptionClass + " in response to chained exception", cause);
    }
    
    private static <X extends Exception> List<Constructor<X>> preferringStringsThenThrowables(final List<Constructor<X>> constructors) {
        return FuturesGetChecked.WITH_STRING_PARAM_THEN_WITH_THROWABLE_PARAM.sortedCopy(constructors);
    }
    
    @CheckForNull
    private static <X> X newFromConstructor(final Constructor<X> constructor, final Throwable cause) {
        final Class<?>[] paramTypes = constructor.getParameterTypes();
        final Object[] params = new Object[paramTypes.length];
        for (int i = 0; i < paramTypes.length; ++i) {
            final Class<?> paramType = paramTypes[i];
            if (paramType.equals(String.class)) {
                params[i] = cause.toString();
            }
            else {
                if (!paramType.equals(Throwable.class)) {
                    return null;
                }
                params[i] = cause;
            }
        }
        try {
            return constructor.newInstance(params);
        }
        catch (final IllegalArgumentException | InstantiationException | IllegalAccessException | InvocationTargetException e) {
            return null;
        }
    }
    
    @VisibleForTesting
    static boolean isCheckedException(final Class<? extends Exception> type) {
        return !RuntimeException.class.isAssignableFrom(type);
    }
    
    @VisibleForTesting
    static void checkExceptionClassValidity(final Class<? extends Exception> exceptionClass) {
        Preconditions.checkArgument(isCheckedException(exceptionClass), "Futures.getChecked exception type (%s) must not be a RuntimeException", exceptionClass);
        Preconditions.checkArgument(hasConstructorUsableByGetChecked(exceptionClass), "Futures.getChecked exception type (%s) must be an accessible class with an accessible constructor whose parameters (if any) must be of type String and/or Throwable", exceptionClass);
    }
    
    private FuturesGetChecked() {
    }
    
    static {
        ORDERING_BY_CONSTRUCTOR_PARAMETER_LIST = Ordering.natural().onResultOf(params -> params.contains(String.class)).compound((Comparator<? super Object>)Ordering.natural().onResultOf(params -> params.contains(Throwable.class))).reverse();
        WITH_STRING_PARAM_THEN_WITH_THROWABLE_PARAM = FuturesGetChecked.ORDERING_BY_CONSTRUCTOR_PARAMETER_LIST.onResultOf(constructor -> Arrays.asList(constructor.getParameterTypes()));
    }
    
    @VisibleForTesting
    static class GetCheckedTypeValidatorHolder
    {
        static final String CLASS_VALUE_VALIDATOR_NAME;
        static final GetCheckedTypeValidator BEST_VALIDATOR;
        
        static GetCheckedTypeValidator getBestValidator() {
            try {
                final Class<? extends Enum> theClass = Class.forName(GetCheckedTypeValidatorHolder.CLASS_VALUE_VALIDATOR_NAME).asSubclass(Enum.class);
                return (GetCheckedTypeValidator)((Enum[])theClass.getEnumConstants())[0];
            }
            catch (final ClassNotFoundException | RuntimeException | Error t) {
                return FuturesGetChecked.weakSetValidator();
            }
        }
        
        static {
            CLASS_VALUE_VALIDATOR_NAME = GetCheckedTypeValidatorHolder.class.getName() + "$ClassValueValidator";
            BEST_VALIDATOR = getBestValidator();
        }
        
        enum ClassValueValidator implements GetCheckedTypeValidator
        {
            INSTANCE;
            
            private static final ClassValue<Boolean> isValidClass;
            
            @Override
            public void validateClass(final Class<? extends Exception> exceptionClass) {
                ClassValueValidator.isValidClass.get(exceptionClass);
            }
            
            static {
                isValidClass = new ClassValue<Boolean>() {
                    @Override
                    protected Boolean computeValue(final Class<?> type) {
                        FuturesGetChecked.checkExceptionClassValidity(type.asSubclass(Exception.class));
                        return true;
                    }
                };
            }
        }
        
        enum WeakSetValidator implements GetCheckedTypeValidator
        {
            INSTANCE;
            
            private static final Set<WeakReference<Class<? extends Exception>>> validClasses;
            
            @Override
            public void validateClass(final Class<? extends Exception> exceptionClass) {
                for (final WeakReference<Class<? extends Exception>> knownGood : WeakSetValidator.validClasses) {
                    if (exceptionClass.equals(knownGood.get())) {
                        return;
                    }
                }
                FuturesGetChecked.checkExceptionClassValidity(exceptionClass);
                if (WeakSetValidator.validClasses.size() > 1000) {
                    WeakSetValidator.validClasses.clear();
                }
                WeakSetValidator.validClasses.add(new WeakReference<Class<? extends Exception>>(exceptionClass));
            }
            
            static {
                validClasses = new CopyOnWriteArraySet<WeakReference<Class<? extends Exception>>>();
            }
        }
    }
    
    @VisibleForTesting
    interface GetCheckedTypeValidator
    {
        void validateClass(final Class<? extends Exception> exceptionClass);
    }
}
