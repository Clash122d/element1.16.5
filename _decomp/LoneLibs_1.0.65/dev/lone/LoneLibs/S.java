// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs;

import lonelibs.org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.Map;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.BiFunction;
import java.util.HashMap;

public class S
{
    public static <K> void increase(final HashMap<K, Integer> map, final K key) {
        map.merge(key, 1, Integer::sum);
    }
    
    public static <A, X, Y> Y mapData(final HashMap<A, HashMap<X, Y>> map, final A mainKey, final X secondKey, final Function<X, Y> addLogic) {
        return map.computeIfAbsent(mainKey, k -> new HashMap()).computeIfAbsent(secondKey, (Function<? super X, ? extends Y>)addLogic);
    }
    
    public static String[] arr(final String... str) {
        return str;
    }
    
    @SafeVarargs
    public static <T> List<T> finalList(final T... str) {
        return Arrays.asList(str);
    }
    
    @SafeVarargs
    public static <T> List<T> list(final T... str) {
        return new ArrayList<T>((Collection<? extends T>)Arrays.asList(str));
    }
    
    public static <T> List<T> allocListByTrueBools(final boolean... bools) {
        return new ArrayList<T>(count(bools));
    }
    
    @SafeVarargs
    public static <T> List<T> list(final boolean ignoreNull, final T... str) {
        final List<T> list = new ArrayList<T>();
        for (final T t : str) {
            if (t != null) {
                list.add(t);
            }
        }
        return list;
    }
    
    public static <T> List<T> add(List<T> list, final T val) {
        if (list == null) {
            list = new ArrayList<T>();
        }
        list.add(val);
        return list;
    }
    
    public static <T> boolean has(final List<T> list, final T val) {
        return list != null && list.contains(val);
    }
    
    @Nullable
    public static <K, V> K findKey(final Map<K, V> map, final V value) {
        for (final Map.Entry<K, V> entry : map.entrySet()) {
            if (entry.getValue().equals(value)) {
                return entry.getKey();
            }
        }
        return null;
    }
    
    public static <Q, T> boolean opt(final Q qq, final PropFunc<Boolean, Q> cons) {
        return qq != null && cons.call(qq);
    }
    
    public static <Q, T> T opt(final Q qq, final PropFunc<T, Q> cons, final T def) {
        if (qq != null) {
            return cons.call(qq);
        }
        return def;
    }
    
    public static int count(final boolean... bools) {
        int count = 0;
        for (final boolean bool : bools) {
            if (bool) {
                ++count;
            }
        }
        return count;
    }
    
    @FunctionalInterface
    public interface PropFunc<V, Q>
    {
        V call(final Q p0);
    }
}
