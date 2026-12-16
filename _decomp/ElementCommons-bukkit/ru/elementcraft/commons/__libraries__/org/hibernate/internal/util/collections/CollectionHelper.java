// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections;

import java.util.Arrays;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.Properties;
import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;
import java.util.Iterator;
import java.util.Collections;
import java.util.Collection;
import java.util.function.Function;
import java.util.Map;
import java.util.LinkedHashSet;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.HashMap;

public final class CollectionHelper
{
    public static final int DEFAULT_LIST_CAPACITY = 10;
    public static final int MINIMUM_INITIAL_CAPACITY = 16;
    public static final float LOAD_FACTOR = 0.75f;
    
    private CollectionHelper() {
    }
    
    public static <K, V> HashMap<K, V> mapOfSize(final int size) {
        return new HashMap<K, V>(determineProperSizing(size), 0.75f);
    }
    
    public static <K, V> LinkedHashMap<K, V> linkedMapOfSize(final int size) {
        return new LinkedHashMap<K, V>(determineProperSizing(size), 0.75f);
    }
    
    public static <K, V> HashMap<K, V> map() {
        return new HashMap<K, V>();
    }
    
    public static <K, V> LinkedHashMap<K, V> linkedMap() {
        return new LinkedHashMap<K, V>();
    }
    
    public static <K> HashSet<K> setOfSize(final int size) {
        return new HashSet<K>(determineProperSizing(size), 0.75f);
    }
    
    public static <K> HashSet<K> set() {
        return new HashSet<K>();
    }
    
    public static <K> LinkedHashSet<K> linkedSetOfSize(final int size) {
        return new LinkedHashSet<K>(determineProperSizing(size), 0.75f);
    }
    
    public static <K> LinkedHashSet<K> linkedSet() {
        return new LinkedHashSet<K>();
    }
    
    public static int determineProperSizing(final Map original) {
        return determineProperSizing(original.size());
    }
    
    public static <X, Y> Map<X, Y> makeCopy(final Map<X, Y> map) {
        final Map<X, Y> copy = (Map<X, Y>)mapOfSize(map.size() + 1);
        copy.putAll((Map<? extends X, ? extends Y>)map);
        return copy;
    }
    
    public static <K, V> HashMap<K, V> makeCopy(final Map<K, V> original, final Function<K, K> keyTransformer, final Function<V, V> valueTransformer) {
        if (original == null) {
            return null;
        }
        final HashMap<K, V> copy = new HashMap<K, V>(determineProperSizing(original));
        original.forEach((key, value) -> copy.put(keyTransformer.apply(key), valueTransformer.apply(value)));
        return copy;
    }
    
    public static <K, V> Map<K, V> makeMap(final Collection<V> collection, final Function<V, K> keyProducer) {
        return makeMap(collection, keyProducer, v -> v);
    }
    
    public static <K, V, E> Map<K, V> makeMap(final Collection<E> collection, final Function<E, K> keyProducer, final Function<E, V> valueProducer) {
        if (isEmpty(collection)) {
            return Collections.emptyMap();
        }
        final Map<K, V> map = new HashMap<K, V>(determineProperSizing(collection.size()));
        for (final E element : collection) {
            map.put(keyProducer.apply(element), valueProducer.apply(element));
        }
        return map;
    }
    
    public static int determineProperSizing(final Set original) {
        return determineProperSizing(original.size());
    }
    
    public static int determineProperSizing(final int numberOfElements) {
        final int actual = (int)(numberOfElements / 0.75f) + 1;
        return Math.max(actual, 16);
    }
    
    public static <K, V> ConcurrentHashMap<K, V> concurrentMap(final int expectedNumberOfElements) {
        return concurrentMap(expectedNumberOfElements, 0.75f);
    }
    
    public static <K, V> ConcurrentHashMap<K, V> concurrentMap(final int expectedNumberOfElements, final float loadFactor) {
        return new ConcurrentHashMap<K, V>(expectedNumberOfElements, loadFactor);
    }
    
    public static <T> ArrayList<T> arrayList(final int expectedNumberOfElements) {
        return new ArrayList<T>(Math.max(expectedNumberOfElements + 1, 10));
    }
    
    public static <T> Set<T> makeCopy(final Set<T> source) {
        if (source == null) {
            return null;
        }
        final int size = source.size();
        final Set<T> copy = (Set<T>)setOfSize(size + 1);
        copy.addAll((Collection<? extends T>)source);
        return copy;
    }
    
    public static boolean isEmpty(final Collection collection) {
        return collection == null || collection.isEmpty();
    }
    
    public static boolean isEmpty(final Map map) {
        return map == null || map.isEmpty();
    }
    
    public static boolean isNotEmpty(final Collection collection) {
        return !isEmpty(collection);
    }
    
    public static boolean isNotEmpty(final Map map) {
        return !isEmpty(map);
    }
    
    public static boolean isEmpty(final Object[] objects) {
        return objects == null || objects.length == 0;
    }
    
    public static boolean isNotEmpty(final Object[] objects) {
        return objects != null && objects.length > 0;
    }
    
    public static <T> List<T> listOf(final T value1) {
        final List<T> list = new ArrayList<T>(1);
        list.add(value1);
        return list;
    }
    
    public static <T> List<T> listOf(final T... values) {
        final List<T> list = new ArrayList<T>(values.length);
        Collections.addAll(list, values);
        return list;
    }
    
    public static <T> Set<T> setOf(final T... values) {
        final HashSet<T> set = new HashSet<T>(determineProperSizing(values.length));
        Collections.addAll(set, values);
        return set;
    }
    
    public static Properties asProperties(final Map<?, ?> map) {
        if (map instanceof Properties) {
            return (Properties)map;
        }
        final Properties properties = new Properties();
        if (isNotEmpty(map)) {
            properties.putAll(map);
        }
        return properties;
    }
    
    public static <T> Set<T> toSmallSet(final Set<T> set) {
        switch (set.size()) {
            case 0: {
                return Collections.EMPTY_SET;
            }
            case 1: {
                return Collections.singleton(set.iterator().next());
            }
            default: {
                return set;
            }
        }
    }
    
    public static <K, V> Map<K, V> toSmallMap(final Map<K, V> map) {
        switch (map.size()) {
            case 0: {
                return Collections.EMPTY_MAP;
            }
            case 1: {
                final Map.Entry<K, V> entry = map.entrySet().iterator().next();
                return Collections.singletonMap(entry.getKey(), entry.getValue());
            }
            default: {
                return map;
            }
        }
    }
    
    public static <V> List<V> toSmallList(final ArrayList<V> arrayList) {
        switch (arrayList.size()) {
            case 0: {
                return Collections.EMPTY_LIST;
            }
            case 1: {
                return Collections.singletonList(arrayList.get(0));
            }
            default: {
                arrayList.trimToSize();
                return arrayList;
            }
        }
    }
    
    public static <K, V> void collectMapEntries(final BiConsumer<K, V> mapEntryConsumer, final Object[] mappings) {
        assert mappings.length % 2 == 0;
        for (int i = 0; i < mappings.length; i += 2) {
            mapEntryConsumer.accept((K)mappings[i], (V)mappings[i + 1]);
        }
    }
    
    public static <K, S> Map<K, S> asMap(final Object[] elements) {
        assert elements != null;
        assert elements.length % 2 == 0;
        final HashMap obj;
        final HashMap<K, S> map = obj = new HashMap();
        Objects.requireNonNull(obj);
        collectMapEntries(obj::put, elements);
        for (int i = 0; i < elements.length; i += 2) {
            map.put((K)elements[i], (S)elements[i + 1]);
        }
        return map;
    }
    
    public static Map<String, String> toMap(final String... pairs) {
        assert pairs.length % 2 == 0;
        if (pairs.length == 2) {
            return Collections.singletonMap(pairs[0], pairs[1]);
        }
        final Map<String, String> result = new HashMap<String, String>();
        applyToMap(result, pairs);
        return result;
    }
    
    private static void applyToMap(final Map<String, String> map, final String... pairs) {
        assert pairs.length % 2 == 0;
        for (int i = 0; i < pairs.length; i += 2) {
            map.put(pairs[i], pairs[i + 1]);
        }
    }
    
    public static Map<String, ?> toMap(final Object... pairs) {
        assert pairs.length % 2 == 0;
        if (pairs.length == 2) {
            return Collections.singletonMap(pairs[0], pairs[1]);
        }
        final Map<String, String> result = new HashMap<String, String>();
        applyToMap((Map<String, ?>)result, pairs);
        return result;
    }
    
    public static Map<String, Object> toSettingsMap(final Object... pairs) {
        assert pairs.length % 2 == 0;
        if (pairs.length == 2) {
            return Collections.singletonMap(pairs[0], pairs[1]);
        }
        final Map<String, Object> result = new HashMap<String, Object>();
        applyToMap(result, pairs);
        return result;
    }
    
    private static void applyToMap(final Map<String, ?> map, final Object... pairs) {
        assert pairs.length % 2 == 0;
        for (int i = 0; i < pairs.length; i += 2) {
            map.put((String)pairs[i], pairs[i + 1]);
        }
    }
    
    public static String[] asPairs(final Map<String, String> map) {
        final String[] pairs = new String[map.size() * 2];
        int i = 0;
        for (final Map.Entry<String, String> entry : map.entrySet()) {
            pairs[i++] = entry.getKey();
            pairs[i++] = entry.getValue();
        }
        return pairs;
    }
    
    public static Properties toProperties(final Object... pairs) {
        final Properties properties = new Properties();
        if (pairs.length > 0) {
            assert pairs.length % 2 == 0;
            for (int i = 0; i < pairs.length; i += 2) {
                properties.put(pairs[i], pairs[i + 1]);
            }
        }
        return properties;
    }
    
    public static void applyToProperties(final Properties properties, final Object... pairs) {
        assert pairs.length % 2 == 0;
        for (int i = 0; i < pairs.length; i += 2) {
            properties.put(pairs[i], pairs[i + 1]);
        }
    }
    
    public static <O> List<O> combine(final List<O> list1, final List<O> list2) {
        final ArrayList<O> combined = arrayList(list1.size() + list2.size());
        combined.addAll((Collection<? extends O>)list1);
        combined.addAll((Collection<? extends O>)list2);
        return combined;
    }
    
    public static <O> List<O> combine(final List<O>... lists) {
        final ArrayList<O> combined = new ArrayList<O>();
        for (int i = 0; i < lists.length; ++i) {
            combined.addAll((Collection<? extends O>)lists[i]);
        }
        return combined;
    }
    
    public static int size(final List<?> values) {
        return (values == null) ? 0 : values.size();
    }
    
    public static int size(final Collection<?> values) {
        return (values == null) ? 0 : values.size();
    }
    
    public static int size(final Map<?, ?> values) {
        return (values == null) ? 0 : values.size();
    }
    
    public static <X> Set<X> toSet(final X... values) {
        final HashSet<X> result = new HashSet<X>();
        if (isNotEmpty(values)) {
            result.addAll((Collection<?>)Arrays.asList(values));
        }
        return result;
    }
}
