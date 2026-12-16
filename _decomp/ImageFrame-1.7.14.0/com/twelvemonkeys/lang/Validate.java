// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.lang;

import java.util.Iterator;
import java.util.Arrays;
import java.util.Map;
import java.util.Collection;

public final class Validate
{
    private static final String UNSPECIFIED_PARAM_NAME = "method parameter";
    
    private Validate() {
    }
    
    public static <T> T notNull(final T t) {
        return notNull(t, null);
    }
    
    public static <T> T notNull(final T t, final String s) {
        if (t == null) {
            throw new IllegalArgumentException(String.format("%s may not be null", (s == null) ? "method parameter" : s));
        }
        return t;
    }
    
    public static <T extends CharSequence> T notEmpty(final T t) {
        return notEmpty(t, null);
    }
    
    public static <T extends CharSequence> T notEmpty(final T t, final String s) {
        if (t == null || t.length() == 0 || isOnlyWhiteSpace(t)) {
            throw new IllegalArgumentException(String.format("%s may not be blank", (s == null) ? "method parameter" : s));
        }
        return t;
    }
    
    private static <T extends CharSequence> boolean isOnlyWhiteSpace(final T t) {
        for (int i = 0; i < t.length(); ++i) {
            if (!Character.isWhitespace(t.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    
    public static <T> T[] notEmpty(final T[] array) {
        return notEmpty(array, (String)null);
    }
    
    public static <T> T[] notEmpty(final T[] array, final String s) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException(String.format("%s may not be empty", (s == null) ? "method parameter" : s));
        }
        return array;
    }
    
    public static <T> Collection<T> notEmpty(final Collection<T> collection) {
        return notEmpty(collection, (String)null);
    }
    
    public static <T> Collection<T> notEmpty(final Collection<T> collection, final String s) {
        if (collection == null || collection.isEmpty()) {
            throw new IllegalArgumentException(String.format("%s may not be empty", (s == null) ? "method parameter" : s));
        }
        return collection;
    }
    
    public static <K, V> Map<K, V> notEmpty(final Map<K, V> map) {
        return notEmpty(map, (String)null);
    }
    
    public static <K, V> Map<K, V> notEmpty(final Map<K, V> map, final String s) {
        if (map == null || map.isEmpty()) {
            throw new IllegalArgumentException(String.format("%s may not be empty", (s == null) ? "method parameter" : s));
        }
        return map;
    }
    
    public static <T> T[] noNullElements(final T[] array) {
        return noNullElements(array, null);
    }
    
    public static <T> T[] noNullElements(final T[] a, final String s) {
        noNullElements((a == null) ? null : Arrays.asList(a), s);
        return a;
    }
    
    public static <T> Collection<T> noNullElements(final Collection<T> collection) {
        return noNullElements(collection, null);
    }
    
    public static <T> Collection<T> noNullElements(final Collection<T> collection, final String s) {
        notNull(collection, s);
        final Iterator<T> iterator = collection.iterator();
        while (iterator.hasNext()) {
            if (iterator.next() == null) {
                throw new IllegalArgumentException(String.format("%s may not contain null elements", (s == null) ? "method parameter" : s));
            }
        }
        return collection;
    }
    
    public static <K, V> Map<K, V> noNullValues(final Map<K, V> map) {
        return noNullValues(map, null);
    }
    
    public static <K, V> Map<K, V> noNullValues(final Map<K, V> map, final String s) {
        notNull(map, s);
        final Iterator<V> iterator = map.values().iterator();
        while (iterator.hasNext()) {
            if (iterator.next() == null) {
                throw new IllegalArgumentException(String.format("%s may not contain null values", (s == null) ? "method parameter" : s));
            }
        }
        return map;
    }
    
    public static <K, V> Map<K, V> noNullKeys(final Map<K, V> map) {
        return noNullKeys(map, null);
    }
    
    public static <K, V> Map<K, V> noNullKeys(final Map<K, V> map, final String s) {
        notNull(map, s);
        final Iterator<K> iterator = map.keySet().iterator();
        while (iterator.hasNext()) {
            if (iterator.next() == null) {
                throw new IllegalArgumentException(String.format("%s may not contain null keys", (s == null) ? "method parameter" : s));
            }
        }
        return map;
    }
    
    public static boolean isTrue(final boolean b, final String s) {
        return isTrue(b, b, s);
    }
    
    public static <T> T isTrue(final boolean b, final T t, final String s) {
        if (!b) {
            throw new IllegalArgumentException(String.format((s == null) ? "expression may not be %s" : s, t));
        }
        return t;
    }
}
