// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.function;

import java.util.Collection;
import javax.annotation.Nullable;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.function.Function;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public final class Predicates
{
    public static <A, B> Predicate<A> compose(final Function<A, ? extends B> function, final Predicate<B> predicate) {
        Objects.requireNonNull(function, "function");
        Objects.requireNonNull(predicate, "predicate");
        return input -> predicate.test(function.apply(input));
    }
    
    public static <T> Predicate<T> alwaysTrue() {
        return ObjectPredicate.ALWAYS_TRUE.cast();
    }
    
    public static <T> Predicate<T> alwaysFalse() {
        return ObjectPredicate.ALWAYS_FALSE.cast();
    }
    
    public static <T> Predicate<T> isNull() {
        return ObjectPredicate.IS_NULL.cast();
    }
    
    public static <A, B> Predicate<A> isNull(final Function<A, ? extends B> composeFunction) {
        return compose(composeFunction, isNull());
    }
    
    public static <T> Predicate<T> notNull() {
        return ObjectPredicate.NOT_NULL.cast();
    }
    
    public static <A, B> Predicate<A> notNull(final Function<A, ? extends B> composeFunction) {
        return compose(composeFunction, notNull());
    }
    
    public static <T> Predicate<T> equalTo(@Nullable final Object target) {
        Predicate<T> predicate;
        if (target == null) {
            predicate = Objects::isNull;
        }
        else {
            Objects.requireNonNull(target);
            predicate = target::equals;
        }
        return predicate;
    }
    
    public static <A, B> Predicate<A> equalTo(final Function<A, ? extends B> composeFunction, @Nullable final Object target) {
        return compose(composeFunction, equalTo(target));
    }
    
    public static <T> Predicate<T> in(final Collection<? extends T> collection) {
        Objects.requireNonNull(collection);
        return collection::contains;
    }
    
    public static <A, B> Predicate<A> in(final Function<A, ? extends B> composeFunction, final Collection<? extends B> collection) {
        return compose(composeFunction, in((Collection<?>)collection));
    }
    
    @SafeVarargs
    public static <T> Predicate<T> in(final T... args) {
        return input -> {
            if (input == null) {
                final int length = args.length;
                int i = 0;
                while (i < length) {
                    final Object t = args[i];
                    if (t == null) {
                        return true;
                    }
                    else {
                        ++i;
                    }
                }
            }
            else {
                final int length2 = args.length;
                int j = 0;
                while (j < length2) {
                    final Object t2 = args[j];
                    if (input.equals(t2)) {
                        return true;
                    }
                    else {
                        ++j;
                    }
                }
            }
            return false;
        };
    }
    
    @SafeVarargs
    public static <A, B> Predicate<A> in(final Function<A, ? extends B> composeFunction, final B... args) {
        return compose(composeFunction, (Predicate<Object>)in((B[])args));
    }
    
    public static <T> Predicate<T> instanceOf(final Class<?> clazz) {
        Objects.requireNonNull(clazz);
        return clazz::isInstance;
    }
    
    public static <A, B> Predicate<A> instanceOf(final Function<A, ? extends B> composeFunction, final Class<?> clazz) {
        return compose(composeFunction, instanceOf(clazz));
    }
    
    private Predicates() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
    
    private enum ObjectPredicate implements Predicate<Object>
    {
        ALWAYS_TRUE {
            @Override
            public boolean test(final Object o) {
                return true;
            }
            
            @Override
            public Predicate<? super Object> and(final Predicate<? super Object> other) {
                return other;
            }
            
            @Override
            public Predicate<? super Object> or(final Predicate<? super Object> other) {
                return this;
            }
            
            @Override
            public Predicate<? super Object> negate() {
                return Predicates$ObjectPredicate$1.ALWAYS_FALSE;
            }
        }, 
        ALWAYS_FALSE {
            @Override
            public boolean test(final Object o) {
                return false;
            }
            
            @Override
            public Predicate<? super Object> and(final Predicate<? super Object> other) {
                return this;
            }
            
            @Override
            public Predicate<? super Object> or(final Predicate<? super Object> other) {
                return other;
            }
            
            @Override
            public Predicate<? super Object> negate() {
                return Predicates$ObjectPredicate$2.ALWAYS_TRUE;
            }
        }, 
        IS_NULL {
            @Override
            public boolean test(final Object o) {
                return o == null;
            }
            
            @Override
            public Predicate<? super Object> negate() {
                return Predicates$ObjectPredicate$3.NOT_NULL;
            }
        }, 
        NOT_NULL {
            @Override
            public boolean test(final Object o) {
                return o != null;
            }
            
            @Override
            public Predicate<? super Object> negate() {
                return Predicates$ObjectPredicate$4.IS_NULL;
            }
        };
        
         <T> Predicate<T> cast() {
            return (Predicate<T>)this;
        }
    }
}
