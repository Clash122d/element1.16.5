// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.WrappedValues;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.ExceptionUtilsKt;
import java.util.List;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import java.util.concurrent.ConcurrentMap;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public class LockBasedStorageManager implements StorageManager
{
    private static final String PACKAGE_NAME;
    public static final StorageManager NO_LOCKS;
    protected final SimpleLock lock;
    private final ExceptionHandlingStrategy exceptionHandlingStrategy;
    private final String debugText;
    
    private LockBasedStorageManager(@NotNull final String debugText, @NotNull final ExceptionHandlingStrategy exceptionHandlingStrategy, @NotNull final SimpleLock lock) {
        if (debugText == null) {
            $$$reportNull$$$0(4);
        }
        if (exceptionHandlingStrategy == null) {
            $$$reportNull$$$0(5);
        }
        if (lock == null) {
            $$$reportNull$$$0(6);
        }
        this.lock = lock;
        this.exceptionHandlingStrategy = exceptionHandlingStrategy;
        this.debugText = debugText;
    }
    
    public LockBasedStorageManager(final String debugText) {
        this(debugText, null, (Function1<InterruptedException, Unit>)null);
    }
    
    public LockBasedStorageManager(final String debugText, @Nullable final Runnable checkCancelled, @Nullable final Function1<InterruptedException, Unit> interruptedExceptionHandler) {
        this(debugText, ExceptionHandlingStrategy.THROW, SimpleLock.Companion.simpleLock(checkCancelled, interruptedExceptionHandler));
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "@" + Integer.toHexString(this.hashCode()) + " (" + this.debugText + ")";
    }
    
    @NotNull
    @Override
    public <K, V> MemoizedFunctionToNotNull<K, V> createMemoizedFunction(@NotNull final Function1<? super K, ? extends V> compute) {
        if (compute == null) {
            $$$reportNull$$$0(9);
        }
        final MemoizedFunctionToNotNull<Object, Object> memoizedFunction = (MemoizedFunctionToNotNull<Object, Object>)this.createMemoizedFunction(compute, createConcurrentHashMap());
        if (memoizedFunction == null) {
            $$$reportNull$$$0(10);
        }
        return (MemoizedFunctionToNotNull<K, V>)memoizedFunction;
    }
    
    @NotNull
    public <K, V> MemoizedFunctionToNotNull<K, V> createMemoizedFunction(@NotNull final Function1<? super K, ? extends V> compute, @NotNull final ConcurrentMap<K, Object> map) {
        if (compute == null) {
            $$$reportNull$$$0(14);
        }
        if (map == null) {
            $$$reportNull$$$0(15);
        }
        return new MapBasedMemoizedFunctionToNotNull<K, V>(this, map, compute);
    }
    
    @NotNull
    @Override
    public <K, V> MemoizedFunctionToNullable<K, V> createMemoizedFunctionWithNullableValues(@NotNull final Function1<? super K, ? extends V> compute) {
        if (compute == null) {
            $$$reportNull$$$0(19);
        }
        final MemoizedFunctionToNullable<Object, Object> memoizedFunctionWithNullableValues = (MemoizedFunctionToNullable<Object, Object>)this.createMemoizedFunctionWithNullableValues(compute, createConcurrentHashMap());
        if (memoizedFunctionWithNullableValues == null) {
            $$$reportNull$$$0(20);
        }
        return (MemoizedFunctionToNullable<K, V>)memoizedFunctionWithNullableValues;
    }
    
    @NotNull
    public <K, V> MemoizedFunctionToNullable<K, V> createMemoizedFunctionWithNullableValues(@NotNull final Function1<? super K, ? extends V> compute, @NotNull final ConcurrentMap<K, Object> map) {
        if (compute == null) {
            $$$reportNull$$$0(21);
        }
        if (map == null) {
            $$$reportNull$$$0(22);
        }
        return new MapBasedMemoizedFunction<K, V>(this, map, compute);
    }
    
    @NotNull
    @Override
    public <T> NotNullLazyValue<T> createLazyValue(@NotNull final Function0<? extends T> computable) {
        if (computable == null) {
            $$$reportNull$$$0(23);
        }
        return new LockBasedNotNullLazyValue<T>(this, computable);
    }
    
    @NotNull
    @Override
    public <T> NotNullLazyValue<T> createRecursionTolerantLazyValue(@NotNull final Function0<? extends T> computable, @NotNull final T onRecursiveCall) {
        if (computable == null) {
            $$$reportNull$$$0(26);
        }
        if (onRecursiveCall == null) {
            $$$reportNull$$$0(27);
        }
        return new LockBasedNotNullLazyValue<T>(this, computable) {
            @NotNull
            @Override
            protected RecursionDetectedResult<T> recursionDetected(final boolean firstTime) {
                final RecursionDetectedResult<Object> value = (RecursionDetectedResult<Object>)RecursionDetectedResult.value(onRecursiveCall);
                if (value == null) {
                    $$$reportNull$$$0(0);
                }
                return (RecursionDetectedResult<T>)value;
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4", "recursionDetected"));
            }
        };
    }
    
    @NotNull
    @Override
    public <T> NotNullLazyValue<T> createLazyValueWithPostCompute(@NotNull final Function0<? extends T> computable, final Function1<? super Boolean, ? extends T> onRecursiveCall, @NotNull final Function1<? super T, Unit> postCompute) {
        if (computable == null) {
            $$$reportNull$$$0(28);
        }
        if (postCompute == null) {
            $$$reportNull$$$0(29);
        }
        return new LockBasedNotNullLazyValueWithPostCompute<T>(this, computable) {
            @NotNull
            @Override
            protected RecursionDetectedResult<T> recursionDetected(final boolean firstTime) {
                if (onRecursiveCall == null) {
                    final RecursionDetectedResult<T> recursionDetected = super.recursionDetected(firstTime);
                    if (recursionDetected == null) {
                        $$$reportNull$$$0(0);
                    }
                    return recursionDetected;
                }
                final RecursionDetectedResult<Object> value = (RecursionDetectedResult<Object>)RecursionDetectedResult.value(onRecursiveCall.invoke(firstTime));
                if (value == null) {
                    $$$reportNull$$$0(1);
                }
                return (RecursionDetectedResult<T>)value;
            }
            
            @Override
            protected void doPostCompute(@NotNull final T value) {
                if (value == null) {
                    $$$reportNull$$$0(2);
                }
                postCompute.invoke(value);
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final Object[] args = new Object[switch (n) {
                    default -> 2;
                    case 2 -> 3;
                }];
                switch (n) {
                    default: {
                        args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
                        break;
                    }
                    case 2: {
                        args[0] = "value";
                        break;
                    }
                }
                switch (n) {
                    default: {
                        args[1] = "recursionDetected";
                        break;
                    }
                    case 2: {
                        args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
                        break;
                    }
                }
                switch (n) {
                    case 2: {
                        args[2] = "doPostCompute";
                        break;
                    }
                }
                final String format2 = String.format(switch (n) {
                    default -> "@NotNull method %s.%s must not return null";
                    case 2 -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                }, args);
                throw switch (n) {
                    default -> new IllegalStateException(format2);
                    case 2 -> new IllegalArgumentException(format2);
                };
            }
        };
    }
    
    @NotNull
    @Override
    public <T> NullableLazyValue<T> createNullableLazyValue(@NotNull final Function0<? extends T> computable) {
        if (computable == null) {
            $$$reportNull$$$0(30);
        }
        return new LockBasedLazyValue<T>(this, computable);
    }
    
    @Override
    public <T> T compute(@NotNull final Function0<? extends T> computable) {
        if (computable == null) {
            $$$reportNull$$$0(34);
        }
        this.lock.lock();
        try {
            return (T)computable.invoke();
        }
        catch (final Throwable throwable) {
            throw this.exceptionHandlingStrategy.handleException(throwable);
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @NotNull
    private static <K> ConcurrentMap<K, Object> createConcurrentHashMap() {
        return new ConcurrentHashMap<K, Object>(3, 1.0f, 2);
    }
    
    @NotNull
    protected <K, V> RecursionDetectedResult<V> recursionDetectedDefault(@NotNull final String source, final K input) {
        if (source == null) {
            $$$reportNull$$$0(35);
        }
        throw sanitizeStackTrace(new AssertionError((Object)("Recursion detected " + source + ((input == null) ? "" : ("on input: " + input)) + " under " + this)));
    }
    
    @NotNull
    private static <T extends Throwable> T sanitizeStackTrace(@NotNull final T throwable) {
        if (throwable == null) {
            $$$reportNull$$$0(36);
        }
        final StackTraceElement[] stackTrace = throwable.getStackTrace();
        final int size = stackTrace.length;
        int firstNonStorage = -1;
        for (int i = 0; i < size; ++i) {
            if (!stackTrace[i].getClassName().startsWith(LockBasedStorageManager.PACKAGE_NAME)) {
                firstNonStorage = i;
                break;
            }
        }
        assert firstNonStorage >= 0 : "This method should only be called on exceptions created in LockBasedStorageManager";
        final List<StackTraceElement> list = Arrays.asList(stackTrace).subList(firstNonStorage, size);
        throwable.setStackTrace(list.toArray(new StackTraceElement[list.size()]));
        if (throwable == null) {
            $$$reportNull$$$0(37);
        }
        return throwable;
    }
    
    @NotNull
    @Override
    public <K, V> CacheWithNullableValues<K, V> createCacheWithNullableValues() {
        return new CacheWithNullableValuesBasedOnMemoizedFunction<K, V>(this, (ConcurrentMap)createConcurrentHashMap());
    }
    
    @NotNull
    @Override
    public <K, V> CacheWithNotNullValues<K, V> createCacheWithNotNullValues() {
        return new CacheWithNotNullValuesBasedOnMemoizedFunction<K, V>(this, (ConcurrentMap)createConcurrentHashMap());
    }
    
    static {
        PACKAGE_NAME = StringsKt__StringsKt.substringBeforeLast(LockBasedStorageManager.class.getCanonicalName(), ".", "");
        NO_LOCKS = new LockBasedStorageManager("NO_LOCKS", ExceptionHandlingStrategy.THROW, EmptySimpleLock.INSTANCE) {
            @NotNull
            @Override
            protected <K, V> RecursionDetectedResult<V> recursionDetectedDefault(@NotNull final String source, final K input) {
                if (source == null) {
                    $$$reportNull$$$0(0);
                }
                final RecursionDetectedResult<Object> fallThrough = (RecursionDetectedResult<Object>)RecursionDetectedResult.fallThrough();
                if (fallThrough == null) {
                    $$$reportNull$$$0(1);
                }
                return (RecursionDetectedResult<V>)fallThrough;
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final Object[] args = new Object[switch (n) {
                    default -> 3;
                    case 1 -> 2;
                }];
                switch (n) {
                    default: {
                        args[0] = "source";
                        break;
                    }
                    case 1: {
                        args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
                        break;
                    }
                }
                switch (n) {
                    default: {
                        args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
                        break;
                    }
                    case 1: {
                        args[1] = "recursionDetectedDefault";
                        break;
                    }
                }
                switch (n) {
                    default: {
                        args[2] = "recursionDetectedDefault";
                        break;
                    }
                    case 1: {
                        break;
                    }
                }
                final String format2 = String.format(switch (n) {
                    default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    case 1 -> "@NotNull method %s.%s must not return null";
                }, args);
                throw switch (n) {
                    default -> new IllegalArgumentException(format2);
                    case 1 -> new IllegalStateException(format2);
                };
            }
        };
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 10,  13,  20,  37 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "debugText";
                break;
            }
            case 1:
            case 3:
            case 5:
            case 8: {
                args[0] = "exceptionHandlingStrategy";
                break;
            }
            case 6: {
                args[0] = "lock";
                break;
            }
            case 9:
            case 11:
            case 14:
            case 16:
            case 19:
            case 21: {
                args[0] = "compute";
                break;
            }
            case 10:
            case 13:
            case 20:
            case 37: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                break;
            }
            case 12:
            case 17:
            case 25:
            case 27: {
                args[0] = "onRecursiveCall";
                break;
            }
            case 15:
            case 18:
            case 22: {
                args[0] = "map";
                break;
            }
            case 23:
            case 24:
            case 26:
            case 28:
            case 30:
            case 31:
            case 32:
            case 34: {
                args[0] = "computable";
                break;
            }
            case 29:
            case 33: {
                args[0] = "postCompute";
                break;
            }
            case 35: {
                args[0] = "source";
                break;
            }
            case 36: {
                args[0] = "throwable";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                break;
            }
            case 10:
            case 13: {
                args[1] = "createMemoizedFunction";
                break;
            }
            case 20: {
                args[1] = "createMemoizedFunctionWithNullableValues";
                break;
            }
            case 37: {
                args[1] = "sanitizeStackTrace";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "createWithExceptionHandling";
                break;
            }
            case 4:
            case 5:
            case 6: {
                args[2] = "<init>";
                break;
            }
            case 7:
            case 8: {
                args[2] = "replaceExceptionHandling";
                break;
            }
            case 9:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18: {
                args[2] = "createMemoizedFunction";
                break;
            }
            case 10:
            case 13:
            case 20:
            case 37: {
                break;
            }
            case 19:
            case 21:
            case 22: {
                args[2] = "createMemoizedFunctionWithNullableValues";
                break;
            }
            case 23:
            case 24:
            case 25: {
                args[2] = "createLazyValue";
                break;
            }
            case 26:
            case 27: {
                args[2] = "createRecursionTolerantLazyValue";
                break;
            }
            case 28:
            case 29: {
                args[2] = "createLazyValueWithPostCompute";
                break;
            }
            case 30: {
                args[2] = "createNullableLazyValue";
                break;
            }
            case 31: {
                args[2] = "createRecursionTolerantNullableLazyValue";
                break;
            }
            case 32:
            case 33: {
                args[2] = "createNullableLazyValueWithPostCompute";
                break;
            }
            case 34: {
                args[2] = "compute";
                break;
            }
            case 35: {
                args[2] = "recursionDetectedDefault";
                break;
            }
            case 36: {
                args[2] = "sanitizeStackTrace";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 10,  13,  20,  37 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 10,  13,  20,  37 -> new IllegalStateException(format2);
        };
    }
    
    public interface ExceptionHandlingStrategy
    {
        public static final ExceptionHandlingStrategy THROW = new ExceptionHandlingStrategy() {
            @NotNull
            @Override
            public RuntimeException handleException(@NotNull final Throwable throwable) {
                if (throwable == null) {
                    $$$reportNull$$$0(0);
                }
                throw ExceptionUtilsKt.rethrow(throwable);
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "throwable", "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$ExceptionHandlingStrategy$1", "handleException"));
            }
        };
        
        @NotNull
        RuntimeException handleException(@NotNull final Throwable p0);
    }
    
    private static class RecursionDetectedResult<T>
    {
        private final T value;
        private final boolean fallThrough;
        
        @NotNull
        public static <T> RecursionDetectedResult<T> value(final T value) {
            return new RecursionDetectedResult<T>(value, false);
        }
        
        @NotNull
        public static <T> RecursionDetectedResult<T> fallThrough() {
            return new RecursionDetectedResult<T>(null, true);
        }
        
        private RecursionDetectedResult(final T value, final boolean fallThrough) {
            this.value = value;
            this.fallThrough = fallThrough;
        }
        
        public T getValue() {
            assert !this.fallThrough : "A value requested from FALL_THROUGH in " + this;
            return this.value;
        }
        
        public boolean isFallThrough() {
            return this.fallThrough;
        }
        
        @Override
        public String toString() {
            return this.isFallThrough() ? "FALL_THROUGH" : String.valueOf(this.value);
        }
    }
    
    private enum NotValue
    {
        NOT_COMPUTED, 
        COMPUTING, 
        RECURSION_WAS_DETECTED;
    }
    
    private static class LockBasedLazyValue<T> implements NullableLazyValue<T>
    {
        private final LockBasedStorageManager storageManager;
        private final Function0<? extends T> computable;
        @Nullable
        private volatile Object value;
        
        public LockBasedLazyValue(@NotNull final LockBasedStorageManager storageManager, @NotNull final Function0<? extends T> computable) {
            if (storageManager == null) {
                $$$reportNull$$$0(0);
            }
            if (computable == null) {
                $$$reportNull$$$0(1);
            }
            this.value = NotValue.NOT_COMPUTED;
            this.storageManager = storageManager;
            this.computable = computable;
        }
        
        public boolean isComputed() {
            return this.value != NotValue.NOT_COMPUTED && this.value != NotValue.COMPUTING;
        }
        
        @Override
        public T invoke() {
            Object _value = this.value;
            if (!(_value instanceof NotValue)) {
                return WrappedValues.unescapeThrowable(_value);
            }
            this.storageManager.lock.lock();
            try {
                _value = this.value;
                if (!(_value instanceof NotValue)) {
                    return WrappedValues.unescapeThrowable(_value);
                }
                if (_value == NotValue.COMPUTING) {
                    this.value = NotValue.RECURSION_WAS_DETECTED;
                    final RecursionDetectedResult<T> result = this.recursionDetected(true);
                    if (!result.isFallThrough()) {
                        return result.getValue();
                    }
                }
                if (_value == NotValue.RECURSION_WAS_DETECTED) {
                    final RecursionDetectedResult<T> result = this.recursionDetected(false);
                    if (!result.isFallThrough()) {
                        return result.getValue();
                    }
                }
                this.value = NotValue.COMPUTING;
                try {
                    final T typedValue = (T)this.computable.invoke();
                    this.postCompute(typedValue);
                    return (T)(this.value = typedValue);
                }
                catch (final Throwable throwable) {
                    if (ExceptionUtilsKt.isProcessCanceledException(throwable)) {
                        this.value = NotValue.NOT_COMPUTED;
                        throw (RuntimeException)throwable;
                    }
                    if (this.value == NotValue.COMPUTING) {
                        this.value = WrappedValues.escapeThrowable(throwable);
                    }
                    throw this.storageManager.exceptionHandlingStrategy.handleException(throwable);
                }
            }
            finally {
                this.storageManager.lock.unlock();
            }
        }
        
        @NotNull
        protected RecursionDetectedResult<T> recursionDetected(final boolean firstTime) {
            final RecursionDetectedResult<Object> recursionDetectedDefault = (RecursionDetectedResult<Object>)this.storageManager.recursionDetectedDefault("in a lazy value", (Object)null);
            if (recursionDetectedDefault == null) {
                $$$reportNull$$$0(2);
            }
            return (RecursionDetectedResult<T>)recursionDetectedDefault;
        }
        
        protected void postCompute(final T value) {
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] args = new Object[switch (n) {
                default -> 3;
                case 2,  3 -> 2;
            }];
            switch (n) {
                default: {
                    args[0] = "storageManager";
                    break;
                }
                case 1: {
                    args[0] = "computable";
                    break;
                }
                case 2:
                case 3: {
                    args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
                    break;
                }
                case 2: {
                    args[1] = "recursionDetected";
                    break;
                }
                case 3: {
                    args[1] = "renderDebugInformation";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[2] = "<init>";
                    break;
                }
                case 2:
                case 3: {
                    break;
                }
            }
            final String format2 = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 2,  3 -> "@NotNull method %s.%s must not return null";
            }, args);
            throw switch (n) {
                default -> new IllegalArgumentException(format2);
                case 2,  3 -> new IllegalStateException(format2);
            };
        }
    }
    
    private abstract static class LockBasedLazyValueWithPostCompute<T> extends LockBasedLazyValue<T>
    {
        @Nullable
        private volatile SingleThreadValue<T> valuePostCompute;
        
        public LockBasedLazyValueWithPostCompute(@NotNull final LockBasedStorageManager storageManager, @NotNull final Function0<? extends T> computable) {
            if (storageManager == null) {
                $$$reportNull$$$0(0);
            }
            if (computable == null) {
                $$$reportNull$$$0(1);
            }
            super(storageManager, computable);
            this.valuePostCompute = null;
        }
        
        @Override
        public T invoke() {
            final SingleThreadValue<T> postComputeCache = this.valuePostCompute;
            if (postComputeCache != null && postComputeCache.hasValue()) {
                return postComputeCache.getValue();
            }
            return super.invoke();
        }
        
        @Override
        protected final void postCompute(final T value) {
            this.valuePostCompute = new SingleThreadValue<T>(value);
            try {
                this.doPostCompute(value);
            }
            finally {
                this.valuePostCompute = null;
            }
        }
        
        protected abstract void doPostCompute(final T p0);
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            final Object[] args = new Object[3];
            switch (n) {
                default: {
                    args[0] = "storageManager";
                    break;
                }
                case 1: {
                    args[0] = "computable";
                    break;
                }
            }
            args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValueWithPostCompute";
            args[2] = "<init>";
            throw new IllegalArgumentException(String.format(format, args));
        }
    }
    
    private abstract static class LockBasedNotNullLazyValueWithPostCompute<T> extends LockBasedLazyValueWithPostCompute<T> implements NotNullLazyValue<T>
    {
        public LockBasedNotNullLazyValueWithPostCompute(@NotNull final LockBasedStorageManager storageManager, @NotNull final Function0<? extends T> computable) {
            if (storageManager == null) {
                $$$reportNull$$$0(0);
            }
            if (computable == null) {
                $$$reportNull$$$0(1);
            }
            super(storageManager, computable);
        }
        
        @NotNull
        @Override
        public T invoke() {
            final T result = super.invoke();
            assert result != null : "compute() returned null";
            final T t = result;
            if (t == null) {
                $$$reportNull$$$0(2);
            }
            return t;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] args = new Object[switch (n) {
                default -> 3;
                case 2 -> 2;
            }];
            switch (n) {
                default: {
                    args[0] = "storageManager";
                    break;
                }
                case 1: {
                    args[0] = "computable";
                    break;
                }
                case 2: {
                    args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
                    break;
                }
                case 2: {
                    args[1] = "invoke";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[2] = "<init>";
                    break;
                }
                case 2: {
                    break;
                }
            }
            final String format2 = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 2 -> "@NotNull method %s.%s must not return null";
            }, args);
            throw switch (n) {
                default -> new IllegalArgumentException(format2);
                case 2 -> new IllegalStateException(format2);
            };
        }
    }
    
    private static class LockBasedNotNullLazyValue<T> extends LockBasedLazyValue<T> implements NotNullLazyValue<T>
    {
        public LockBasedNotNullLazyValue(@NotNull final LockBasedStorageManager storageManager, @NotNull final Function0<? extends T> computable) {
            if (storageManager == null) {
                $$$reportNull$$$0(0);
            }
            if (computable == null) {
                $$$reportNull$$$0(1);
            }
            super(storageManager, computable);
        }
        
        @NotNull
        @Override
        public T invoke() {
            final T result = super.invoke();
            assert result != null : "compute() returned null";
            final T t = result;
            if (t == null) {
                $$$reportNull$$$0(2);
            }
            return t;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] args = new Object[switch (n) {
                default -> 3;
                case 2 -> 2;
            }];
            switch (n) {
                default: {
                    args[0] = "storageManager";
                    break;
                }
                case 1: {
                    args[0] = "computable";
                    break;
                }
                case 2: {
                    args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
                    break;
                }
                case 2: {
                    args[1] = "invoke";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[2] = "<init>";
                    break;
                }
                case 2: {
                    break;
                }
            }
            final String format2 = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 2 -> "@NotNull method %s.%s must not return null";
            }, args);
            throw switch (n) {
                default -> new IllegalArgumentException(format2);
                case 2 -> new IllegalStateException(format2);
            };
        }
    }
    
    private static class MapBasedMemoizedFunction<K, V> implements MemoizedFunctionToNullable<K, V>
    {
        private final LockBasedStorageManager storageManager;
        private final ConcurrentMap<K, Object> cache;
        private final Function1<? super K, ? extends V> compute;
        
        public MapBasedMemoizedFunction(@NotNull final LockBasedStorageManager storageManager, @NotNull final ConcurrentMap<K, Object> map, @NotNull final Function1<? super K, ? extends V> compute) {
            if (storageManager == null) {
                $$$reportNull$$$0(0);
            }
            if (map == null) {
                $$$reportNull$$$0(1);
            }
            if (compute == null) {
                $$$reportNull$$$0(2);
            }
            this.storageManager = storageManager;
            this.cache = map;
            this.compute = compute;
        }
        
        @Nullable
        @Override
        public V invoke(final K input) {
            Object value = this.cache.get(input);
            if (value != null && value != NotValue.COMPUTING) {
                return WrappedValues.unescapeExceptionOrNull(value);
            }
            this.storageManager.lock.lock();
            try {
                value = this.cache.get(input);
                if (value == NotValue.COMPUTING) {
                    value = NotValue.RECURSION_WAS_DETECTED;
                    final RecursionDetectedResult<V> result = this.recursionDetected(input, true);
                    if (!result.isFallThrough()) {
                        return result.getValue();
                    }
                }
                if (value == NotValue.RECURSION_WAS_DETECTED) {
                    final RecursionDetectedResult<V> result = this.recursionDetected(input, false);
                    if (!result.isFallThrough()) {
                        return result.getValue();
                    }
                }
                if (value != null) {
                    return WrappedValues.unescapeExceptionOrNull(value);
                }
                AssertionError error = null;
                try {
                    this.cache.put(input, NotValue.COMPUTING);
                    final V typedValue = (V)this.compute.invoke(input);
                    final Object oldValue = this.cache.put(input, WrappedValues.escapeNull(typedValue));
                    if (oldValue != NotValue.COMPUTING) {
                        error = this.raceCondition(input, oldValue);
                        throw error;
                    }
                    return typedValue;
                }
                catch (final Throwable throwable) {
                    if (ExceptionUtilsKt.isProcessCanceledException(throwable)) {
                        Object remove;
                        try {
                            remove = this.cache.remove(input);
                        }
                        catch (final Throwable e) {
                            throw this.unableToRemoveKey(input, e);
                        }
                        if (remove != NotValue.COMPUTING) {
                            throw this.inconsistentComputingKey(input, remove);
                        }
                        throw (RuntimeException)throwable;
                    }
                    else {
                        if (throwable == error) {
                            try {
                                this.cache.remove(input);
                            }
                            catch (final Throwable e2) {
                                throw this.unableToRemoveKey(input, e2);
                            }
                            throw this.storageManager.exceptionHandlingStrategy.handleException(throwable);
                        }
                        final Object oldValue = this.cache.put(input, WrappedValues.escapeThrowable(throwable));
                        if (oldValue != NotValue.COMPUTING) {
                            throw this.raceCondition(input, oldValue);
                        }
                        throw this.storageManager.exceptionHandlingStrategy.handleException(throwable);
                    }
                }
            }
            finally {
                this.storageManager.lock.unlock();
            }
        }
        
        @NotNull
        protected RecursionDetectedResult<V> recursionDetected(final K input, final boolean firstTime) {
            final RecursionDetectedResult<Object> recursionDetectedDefault = (RecursionDetectedResult<Object>)this.storageManager.recursionDetectedDefault("", input);
            if (recursionDetectedDefault == null) {
                $$$reportNull$$$0(3);
            }
            return (RecursionDetectedResult<V>)recursionDetectedDefault;
        }
        
        @NotNull
        private AssertionError raceCondition(final K input, final Object oldValue) {
            final AssertionError assertionError = (AssertionError)sanitizeStackTrace(new AssertionError((Object)("Race condition detected on input " + input + ". Old value is " + oldValue + " under " + this.storageManager)));
            if (assertionError == null) {
                $$$reportNull$$$0(4);
            }
            return assertionError;
        }
        
        private AssertionError inconsistentComputingKey(final K input, final Object oldValue) {
            return (AssertionError)sanitizeStackTrace(new AssertionError((Object)("Inconsistent key detected. " + NotValue.COMPUTING + " is expected, was: " + oldValue + ", most probably race condition detected on input " + input + " under " + this.storageManager)));
        }
        
        private AssertionError unableToRemoveKey(final K input, final Throwable throwable) {
            return (AssertionError)sanitizeStackTrace(new AssertionError("Unable to remove " + input + " under " + this.storageManager, throwable));
        }
        
        @Override
        public boolean isComputed(final K key) {
            final Object value = this.cache.get(key);
            return value != null && value != NotValue.COMPUTING;
        }
        
        protected LockBasedStorageManager getStorageManager() {
            return this.storageManager;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] args = new Object[switch (n) {
                default -> 3;
                case 3,  4 -> 2;
            }];
            switch (n) {
                default: {
                    args[0] = "storageManager";
                    break;
                }
                case 1: {
                    args[0] = "map";
                    break;
                }
                case 2: {
                    args[0] = "compute";
                    break;
                }
                case 3:
                case 4: {
                    args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
                    break;
                }
                case 3: {
                    args[1] = "recursionDetected";
                    break;
                }
                case 4: {
                    args[1] = "raceCondition";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[2] = "<init>";
                    break;
                }
                case 3:
                case 4: {
                    break;
                }
            }
            final String format2 = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 3,  4 -> "@NotNull method %s.%s must not return null";
            }, args);
            throw switch (n) {
                default -> new IllegalArgumentException(format2);
                case 3,  4 -> new IllegalStateException(format2);
            };
        }
    }
    
    private static class MapBasedMemoizedFunctionToNotNull<K, V> extends MapBasedMemoizedFunction<K, V> implements MemoizedFunctionToNotNull<K, V>
    {
        public MapBasedMemoizedFunctionToNotNull(@NotNull final LockBasedStorageManager storageManager, @NotNull final ConcurrentMap<K, Object> map, @NotNull final Function1<? super K, ? extends V> compute) {
            if (storageManager == null) {
                $$$reportNull$$$0(0);
            }
            if (map == null) {
                $$$reportNull$$$0(1);
            }
            if (compute == null) {
                $$$reportNull$$$0(2);
            }
            super(storageManager, map, compute);
        }
        
        @NotNull
        @Override
        public V invoke(final K input) {
            final V result = super.invoke(input);
            assert result != null : "compute() returned null under " + this.getStorageManager();
            final V v = result;
            if (v == null) {
                $$$reportNull$$$0(3);
            }
            return v;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] args = new Object[switch (n) {
                default -> 3;
                case 3 -> 2;
            }];
            switch (n) {
                default: {
                    args[0] = "storageManager";
                    break;
                }
                case 1: {
                    args[0] = "map";
                    break;
                }
                case 2: {
                    args[0] = "compute";
                    break;
                }
                case 3: {
                    args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
                    break;
                }
                case 3: {
                    args[1] = "invoke";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[2] = "<init>";
                    break;
                }
                case 3: {
                    break;
                }
            }
            final String format2 = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 3 -> "@NotNull method %s.%s must not return null";
            }, args);
            throw switch (n) {
                default -> new IllegalArgumentException(format2);
                case 3 -> new IllegalStateException(format2);
            };
        }
    }
    
    private static class CacheWithNullableValuesBasedOnMemoizedFunction<K, V> extends MapBasedMemoizedFunction<KeyWithComputation<K, V>, V> implements CacheWithNullableValues<K, V>
    {
        private CacheWithNullableValuesBasedOnMemoizedFunction(@NotNull final LockBasedStorageManager storageManager, @NotNull final ConcurrentMap<KeyWithComputation<K, V>, Object> map) {
            if (storageManager == null) {
                $$$reportNull$$$0(0);
            }
            if (map == null) {
                $$$reportNull$$$0(1);
            }
            super(storageManager, map, new Function1<KeyWithComputation<K, V>, V>() {
                @Override
                public V invoke(final KeyWithComputation<K, V> computation) {
                    return ((KeyWithComputation<Object, Object>)computation).computation.invoke();
                }
            });
        }
        
        @Nullable
        public V computeIfAbsent(final K key, @NotNull final Function0<? extends V> computation) {
            if (computation == null) {
                $$$reportNull$$$0(2);
            }
            return this.invoke(new KeyWithComputation<K, V>(key, computation));
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            final Object[] args = new Object[3];
            switch (n) {
                default: {
                    args[0] = "storageManager";
                    break;
                }
                case 1: {
                    args[0] = "map";
                    break;
                }
                case 2: {
                    args[0] = "computation";
                    break;
                }
            }
            args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
            switch (n) {
                default: {
                    args[2] = "<init>";
                    break;
                }
                case 2: {
                    args[2] = "computeIfAbsent";
                    break;
                }
            }
            throw new IllegalArgumentException(String.format(format, args));
        }
    }
    
    private static class CacheWithNotNullValuesBasedOnMemoizedFunction<K, V> extends CacheWithNullableValuesBasedOnMemoizedFunction<K, V> implements CacheWithNotNullValues<K, V>
    {
        private CacheWithNotNullValuesBasedOnMemoizedFunction(@NotNull final LockBasedStorageManager storageManager, @NotNull final ConcurrentMap<KeyWithComputation<K, V>, Object> map) {
            if (storageManager == null) {
                $$$reportNull$$$0(0);
            }
            if (map == null) {
                $$$reportNull$$$0(1);
            }
            super(storageManager, (ConcurrentMap)map);
        }
        
        @NotNull
        @Override
        public V computeIfAbsent(final K key, @NotNull final Function0<? extends V> computation) {
            if (computation == null) {
                $$$reportNull$$$0(2);
            }
            final V result = super.computeIfAbsent(key, computation);
            assert result != null : "computeIfAbsent() returned null under " + this.getStorageManager();
            final V v = result;
            if (v == null) {
                $$$reportNull$$$0(3);
            }
            return v;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] args = new Object[switch (n) {
                default -> 3;
                case 3 -> 2;
            }];
            switch (n) {
                default: {
                    args[0] = "storageManager";
                    break;
                }
                case 1: {
                    args[0] = "map";
                    break;
                }
                case 2: {
                    args[0] = "computation";
                    break;
                }
                case 3: {
                    args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
                    break;
                }
                case 3: {
                    args[1] = "computeIfAbsent";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[2] = "<init>";
                    break;
                }
                case 2: {
                    args[2] = "computeIfAbsent";
                    break;
                }
                case 3: {
                    break;
                }
            }
            final String format2 = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 3 -> "@NotNull method %s.%s must not return null";
            }, args);
            throw switch (n) {
                default -> new IllegalArgumentException(format2);
                case 3 -> new IllegalStateException(format2);
            };
        }
    }
    
    private static class KeyWithComputation<K, V>
    {
        private final K key;
        private final Function0<? extends V> computation;
        
        public KeyWithComputation(final K key, final Function0<? extends V> computation) {
            this.key = key;
            this.computation = computation;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final KeyWithComputation<?, ?> that = (KeyWithComputation<?, ?>)o;
            return this.key.equals(that.key);
        }
        
        @Override
        public int hashCode() {
            return this.key.hashCode();
        }
    }
}
