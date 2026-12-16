// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.function;

import java.util.function.Function;

public abstract class Tuples implements Function
{
    static final Tuples empty;
    
    public static Tuple2 fromArray(final Object[] list) {
        if (list == null || list.length < 2) {
            throw new IllegalArgumentException("null or too small array, need between 2 and 8 values");
        }
        switch (list.length) {
            case 2: {
                return of(list[0], list[1]);
            }
            case 3: {
                return of(list[0], list[1], list[2]);
            }
            case 4: {
                return of(list[0], list[1], list[2], list[3]);
            }
            case 5: {
                return of(list[0], list[1], list[2], list[3], list[4]);
            }
            case 6: {
                return of(list[0], list[1], list[2], list[3], list[4], list[5]);
            }
            case 7: {
                return of(list[0], list[1], list[2], list[3], list[4], list[5], list[6]);
            }
            case 8: {
                return of(list[0], list[1], list[2], list[3], list[4], list[5], list[6], list[7]);
            }
            default: {
                throw new IllegalArgumentException("too many arguments (" + list.length + "), need between 2 and 8 values");
            }
        }
    }
    
    public static <T1, T2> Tuple2<T1, T2> of(final T1 t1, final T2 t2) {
        return new Tuple2<T1, T2>(t1, t2);
    }
    
    public static <T1, T2, T3> Tuple3<T1, T2, T3> of(final T1 t1, final T2 t2, final T3 t3) {
        return new Tuple3<T1, T2, T3>(t1, t2, t3);
    }
    
    public static <T1, T2, T3, T4> Tuple4<T1, T2, T3, T4> of(final T1 t1, final T2 t2, final T3 t3, final T4 t4) {
        return new Tuple4<T1, T2, T3, T4>(t1, t2, t3, t4);
    }
    
    public static <T1, T2, T3, T4, T5> Tuple5<T1, T2, T3, T4, T5> of(final T1 t1, final T2 t2, final T3 t3, final T4 t4, final T5 t5) {
        return new Tuple5<T1, T2, T3, T4, T5>(t1, t2, t3, t4, t5);
    }
    
    public static <T1, T2, T3, T4, T5, T6> Tuple6<T1, T2, T3, T4, T5, T6> of(final T1 t1, final T2 t2, final T3 t3, final T4 t4, final T5 t5, final T6 t6) {
        return new Tuple6<T1, T2, T3, T4, T5, T6>(t1, t2, t3, t4, t5, t6);
    }
    
    public static <T1, T2, T3, T4, T5, T6, T7> Tuple7<T1, T2, T3, T4, T5, T6, T7> of(final T1 t1, final T2 t2, final T3 t3, final T4 t4, final T5 t5, final T6 t6, final T7 t7) {
        return new Tuple7<T1, T2, T3, T4, T5, T6, T7>(t1, t2, t3, t4, t5, t6, t7);
    }
    
    public static <T1, T2, T3, T4, T5, T6, T7, T8> Tuple8<T1, T2, T3, T4, T5, T6, T7, T8> of(final T1 t1, final T2 t2, final T3 t3, final T4 t4, final T5 t5, final T6 t6, final T7 t7, final T8 t8) {
        return new Tuple8<T1, T2, T3, T4, T5, T6, T7, T8>(t1, t2, t3, t4, t5, t6, t7, t8);
    }
    
    public static Function<Object[], Tuple2> fnAny() {
        return Tuples.empty;
    }
    
    public static <R> Function<Object[], R> fnAny(final Function<Tuple2, R> delegate) {
        return (Function<Object[], R>)(objects -> delegate.apply(fnAny().apply(objects)));
    }
    
    public static <T1, T2> Function<Object[], Tuple2<T1, T2>> fn2() {
        return Tuples.empty;
    }
    
    public static <T1, T2, T3> Function<Object[], Tuple3<T1, T2, T3>> fn3() {
        return Tuples.empty;
    }
    
    public static <T1, T2, T3, R> Function<Object[], R> fn3(final Function<Tuple3<T1, T2, T3>, R> delegate) {
        return (Function<Object[], R>)(objects -> delegate.apply(fn3().apply(objects)));
    }
    
    public static <T1, T2, T3, T4> Function<Object[], Tuple4<T1, T2, T3, T4>> fn4() {
        return Tuples.empty;
    }
    
    public static <T1, T2, T3, T4, R> Function<Object[], R> fn4(final Function<Tuple4<T1, T2, T3, T4>, R> delegate) {
        return (Function<Object[], R>)(objects -> delegate.apply(fn4().apply(objects)));
    }
    
    public static <T1, T2, T3, T4, T5> Function<Object[], Tuple5<T1, T2, T3, T4, T5>> fn5() {
        return Tuples.empty;
    }
    
    public static <T1, T2, T3, T4, T5, R> Function<Object[], R> fn5(final Function<Tuple5<T1, T2, T3, T4, T5>, R> delegate) {
        return (Function<Object[], R>)(objects -> delegate.apply(fn5().apply(objects)));
    }
    
    public static <T1, T2, T3, T4, T5, T6> Function<Object[], Tuple6<T1, T2, T3, T4, T5, T6>> fn6() {
        return Tuples.empty;
    }
    
    public static <T1, T2, T3, T4, T5, T6, R> Function<Object[], R> fn6(final Function<Tuple6<T1, T2, T3, T4, T5, T6>, R> delegate) {
        return (Function<Object[], R>)(objects -> delegate.apply(fn6().apply(objects)));
    }
    
    public static <T1, T2, T3, T4, T5, T6, T7> Function<Object[], Tuple7<T1, T2, T3, T4, T5, T6, T7>> fn7() {
        return Tuples.empty;
    }
    
    public static <T1, T2, T3, T4, T5, T6, T7, R> Function<Object[], R> fn7(final Function<Tuple7<T1, T2, T3, T4, T5, T6, T7>, R> delegate) {
        return (Function<Object[], R>)(objects -> delegate.apply(fn7().apply(objects)));
    }
    
    public static <T1, T2, T3, T4, T5, T6, T7, T8> Function<Object[], Tuple8<T1, T2, T3, T4, T5, T6, T7, T8>> fn8() {
        return Tuples.empty;
    }
    
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Function<Object[], R> fn8(final Function<Tuple8<T1, T2, T3, T4, T5, T6, T7, T8>, R> delegate) {
        return (Function<Object[], R>)(objects -> delegate.apply(fn8().apply(objects)));
    }
    
    @Override
    public Tuple2 apply(final Object o) {
        return fromArray((Object[])o);
    }
    
    static StringBuilder tupleStringRepresentation(final Object... values) {
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.length; ++i) {
            final Object t = values[i];
            if (i != 0) {
                sb.append(',');
            }
            if (t != null) {
                sb.append(t);
            }
        }
        return sb;
    }
    
    Tuples() {
    }
    
    static {
        empty = new Tuples() {};
    }
}
