// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;

public class ReflectProperties
{
    @NotNull
    public static <T> LazySoftVal<T> lazySoft(@Nullable final T initialValue, @NotNull final Function0<T> initializer) {
        if (initializer == null) {
            $$$reportNull$$$0(0);
        }
        return new LazySoftVal<T>(initialValue, initializer);
    }
    
    @NotNull
    public static <T> LazySoftVal<T> lazySoft(@NotNull final Function0<T> initializer) {
        if (initializer == null) {
            $$$reportNull$$$0(1);
        }
        return lazySoft((T)null, initializer);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties", "lazySoft"));
    }
    
    public abstract static class Val<T>
    {
        private static final Object NULL_VALUE;
        
        public final T getValue(final Object instance, final Object metadata) {
            return this.invoke();
        }
        
        public abstract T invoke();
        
        protected Object escape(final T value) {
            return (value == null) ? Val.NULL_VALUE : value;
        }
        
        protected T unescape(final Object value) {
            return (T)((value == Val.NULL_VALUE) ? null : value);
        }
        
        static {
            NULL_VALUE = new Object() {};
        }
    }
    
    public static class LazySoftVal<T> extends Val<T> implements Function0<T>
    {
        private final Function0<T> initializer;
        private volatile SoftReference<Object> value;
        
        public LazySoftVal(@Nullable final T initialValue, @NotNull final Function0<T> initializer) {
            if (initializer == null) {
                $$$reportNull$$$0(0);
            }
            this.value = null;
            this.initializer = initializer;
            if (initialValue != null) {
                this.value = new SoftReference<Object>(this.escape(initialValue));
            }
        }
        
        @Override
        public T invoke() {
            final SoftReference<Object> cached = this.value;
            if (cached != null) {
                final Object result = cached.get();
                if (result != null) {
                    return this.unescape(result);
                }
            }
            final T result2 = this.initializer.invoke();
            this.value = new SoftReference<Object>(this.escape(result2));
            return result2;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"));
        }
    }
}
