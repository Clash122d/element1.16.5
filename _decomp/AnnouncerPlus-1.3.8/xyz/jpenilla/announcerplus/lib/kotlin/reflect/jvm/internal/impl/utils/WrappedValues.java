// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public class WrappedValues
{
    private static final Object NULL_VALUE;
    public static volatile boolean throwWrappedProcessCanceledException;
    
    @Nullable
    public static <V> V unescapeNull(@NotNull final Object value) {
        if (value == null) {
            $$$reportNull$$$0(0);
        }
        if (value == WrappedValues.NULL_VALUE) {
            return null;
        }
        return (V)value;
    }
    
    @NotNull
    public static <V> Object escapeNull(@Nullable final V value) {
        if (value == null) {
            final Object null_VALUE = WrappedValues.NULL_VALUE;
            if (null_VALUE == null) {
                $$$reportNull$$$0(1);
            }
            return null_VALUE;
        }
        if (value == null) {
            $$$reportNull$$$0(2);
        }
        return value;
    }
    
    @NotNull
    public static Object escapeThrowable(@NotNull final Throwable throwable) {
        if (throwable == null) {
            $$$reportNull$$$0(3);
        }
        return new ThrowableWrapper(throwable);
    }
    
    @Nullable
    public static <V> V unescapeExceptionOrNull(@NotNull final Object value) {
        if (value == null) {
            $$$reportNull$$$0(4);
        }
        return (V)unescapeNull(unescapeThrowable(value));
    }
    
    @Nullable
    public static <V> V unescapeThrowable(@Nullable final Object value) {
        if (!(value instanceof ThrowableWrapper)) {
            return (V)value;
        }
        final Throwable originThrowable = ((ThrowableWrapper)value).getThrowable();
        if (WrappedValues.throwWrappedProcessCanceledException && ExceptionUtilsKt.isProcessCanceledException(originThrowable)) {
            throw new WrappedProcessCanceledException(originThrowable);
        }
        throw ExceptionUtilsKt.rethrow(originThrowable);
    }
    
    static {
        NULL_VALUE = new Object() {
            @Override
            public String toString() {
                return "NULL_VALUE";
            }
        };
        WrappedValues.throwWrappedProcessCanceledException = false;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 1,  2 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "value";
                break;
            }
            case 1:
            case 2: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
                break;
            }
            case 3: {
                args[0] = "throwable";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
                break;
            }
            case 1:
            case 2: {
                args[1] = "escapeNull";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "unescapeNull";
                break;
            }
            case 1:
            case 2: {
                break;
            }
            case 3: {
                args[2] = "escapeThrowable";
                break;
            }
            case 4: {
                args[2] = "unescapeExceptionOrNull";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 1,  2 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 1,  2 -> new IllegalStateException(format2);
        };
    }
    
    private static final class ThrowableWrapper
    {
        private final Throwable throwable;
        
        private ThrowableWrapper(@NotNull final Throwable throwable) {
            if (throwable == null) {
                $$$reportNull$$$0(0);
            }
            this.throwable = throwable;
        }
        
        @NotNull
        public Throwable getThrowable() {
            final Throwable throwable = this.throwable;
            if (throwable == null) {
                $$$reportNull$$$0(1);
            }
            return throwable;
        }
        
        @Override
        public String toString() {
            return this.throwable.toString();
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] args = new Object[switch (n) {
                default -> 3;
                case 1 -> 2;
            }];
            switch (n) {
                default: {
                    args[0] = "throwable";
                    break;
                }
                case 1: {
                    args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
                    break;
                }
                case 1: {
                    args[1] = "getThrowable";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[2] = "<init>";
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
    }
    
    public static class WrappedProcessCanceledException extends RuntimeException
    {
        public WrappedProcessCanceledException(final Throwable cause) {
            super("Rethrow stored exception", cause);
        }
    }
}
