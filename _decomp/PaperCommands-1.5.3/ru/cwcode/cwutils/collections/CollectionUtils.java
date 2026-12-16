// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.collections;

import org.jetbrains.annotations.NotNull;
import java.util.HashSet;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import ru.cwcode.cwutils.numbers.Rand;
import java.util.List;
import java.util.HashMap;
import java.util.Iterator;
import java.util.function.Supplier;
import java.util.function.Function;
import java.util.Map;

public class CollectionUtils
{
    public static <K, V, tK, tV, M extends Map<tK, tV>> M transformMap(final Map<K, V> map, final Function<K, tK> keyTransformer, final Function<V, tV> valueTransformer, final Supplier<M> mapCreator) {
        final M result = mapCreator.get();
        for (final Map.Entry<K, V> x : map.entrySet()) {
            result.put(keyTransformer.apply(x.getKey()), valueTransformer.apply(x.getValue()));
        }
        return result;
    }
    
    public static <K, V, tK, tV> HashMap<tK, tV> transformMap(final Map<K, V> map, final Function<K, tK> keyTransformer, final Function<V, tV> valueTransformer) {
        return transformMap(map, keyTransformer, valueTransformer, HashMap::new);
    }
    
    public static <K, V, tV> HashMap<K, tV> transformValue(final Map<K, V> map, final Function<V, tV> valueTransformer) {
        return transformMap(map, k -> k, valueTransformer, HashMap::new);
    }
    
    public static <K, V, tK> HashMap<tK, V> transformKey(final Map<K, V> map, final Function<K, tK> keyTransformer) {
        return transformMap(map, keyTransformer, v -> v, HashMap::new);
    }
    
    @Nullable
    public static <T> T getRandomListEntry(final List<T> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return null;
        }
        if (list.size() == 1) {
            return list.get(0);
        }
        return list.get(Rand.ofInt(list.size()));
    }
    
    @SafeVarargs
    public static <T> T getRandomArrayEntry(final T... values) {
        if (values.length == 0) {
            return null;
        }
        if (values.length == 1) {
            return values[0];
        }
        return values[Rand.ofInt(values.length)];
    }
    
    @Deprecated
    public static void shuffleArray(final int[] ar) {
        for (int i = ar.length - 1; i > 0; --i) {
            final int index = Rand.ofInt(i + 1);
            final int a = ar[index];
            ar[index] = ar[i];
            ar[i] = a;
        }
    }
    
    public static <T> T[] shuffleArray(final T[] array) {
        for (int i = array.length - 1; i > 0; --i) {
            final int index = Rand.ofInt(i + 1);
            final T a = array[index];
            array[index] = array[i];
            array[i] = a;
        }
        return array;
    }
    
    @SafeVarargs
    public static <T> Collection<T> combine(final Collection<T>... lists) {
        int size = 0;
        for (final Collection<T> list : lists) {
            size += list.size();
        }
        final List<T> combined = new ArrayList<T>(size);
        for (final Collection<T> list2 : lists) {
            combined.addAll((Collection<? extends T>)list2);
        }
        return combined;
    }
    
    public static <T> boolean containsAny(final Collection<T> one, final Collection<T> two) {
        for (final T t : one) {
            if (two.contains(t)) {
                return true;
            }
        }
        return false;
    }
    
    public static <T> boolean hasAllElements(final Collection<T> toCheck, final Collection<T> elements) {
        for (final T t : elements) {
            if (!toCheck.contains(t)) {
                return false;
            }
        }
        return true;
    }
    
    public static String toString(final Object[] values) {
        return getStringOfArray(values);
    }
    
    @Deprecated(forRemoval = true)
    public static String getStringOfArray(final Object[] values) {
        return toString(values, "\n - ", "", false);
    }
    
    public static String toString(final Object[] values, final String prefix, final String suffix, final boolean removeLastSuffix) {
        return toString((List<Object>)Arrays.asList((T[])values), prefix, suffix, removeLastSuffix);
    }
    
    public static <T> String toString(final List<T> values) {
        return toString((Iterable<T>)values, "", ", ", true);
    }
    
    public static <T> String toString(final Iterable<T> values) {
        return toString(values, "", ", ", true);
    }
    
    public static <T> String toString(final Collection<T> values) {
        return toString((Iterable<T>)values, "", ", ", true);
    }
    
    public static <T> String toString(final List<T> values, final String prefix, final String suffix, final boolean removeLastSuffix) {
        return toString((Iterable<T>)values, prefix, suffix, removeLastSuffix);
    }
    
    public static <T> String toString(final Collection<T> values, final String prefix, final String suffix, final boolean removeLastSuffix) {
        return toString((Iterable<T>)values, prefix, suffix, removeLastSuffix);
    }
    
    public static <T> String toString(final Iterable<T> values, final String prefix, final String suffix, final boolean removeLastSuffix) {
        final StringBuilder sb = new StringBuilder();
        for (final T value : values) {
            sb.append(prefix).append(value).append(suffix);
        }
        if (removeLastSuffix && sb.length() >= suffix.length()) {
            sb.setLength();
        }
        return sb.toString();
    }
    
    public static <T> int increment(final T item, final Map<T, Integer> map) {
        return add(item, 1, map);
    }
    
    public static <T> int add(final T item, final int toAdd, final Map<T, Integer> map) {
        final int newValue = map.getOrDefault(item, 0) + toAdd;
        map.put(item, newValue);
        return newValue;
    }
    
    public static <T> int decrement(final T item, final Map<T, Integer> map) {
        return add(item, -1, map);
    }
    
    public static <T> T getRandomWeightedElement(final Map<T, ? extends Number> map) {
        if (map.isEmpty()) {
            return null;
        }
        final double totalWeight = map.values().stream().mapToDouble(Number::doubleValue).sum();
        double randomWeight = Rand.ofDouble(totalWeight);
        for (final Map.Entry<T, ? extends Number> entry : map.entrySet()) {
            randomWeight -= ((Number)entry.getValue()).doubleValue();
            if (randomWeight < 0.0) {
                return entry.getKey();
            }
        }
        return null;
    }
    
    public static <T> T getRandomWeightedElement(final Collection<T> elements, final Function<T, ? extends Number> chanceExtractor) {
        if (elements == null || elements.isEmpty()) {
            return null;
        }
        return getRandomWeightedElement((Map<T, ? extends Number>)elements.stream().collect(Collectors.toMap(x -> x, (Function<? super T, ? extends Number>)chanceExtractor)));
    }
    
    public static int getFirstAvailableID(final Collection<Integer> ids, final int minID) {
        HashSet<Integer> idSet;
        int availableId;
        for (idSet = new HashSet<Integer>(ids), availableId = minID; idSet.contains(availableId); ++availableId) {}
        return availableId;
    }
    
    @NotNull
    public static List<String> toStringList(final Collection<?> collection) {
        final List<String> list = new ArrayList<String>();
        for (final Object entry : collection) {
            list.add(entry.toString());
        }
        return list;
    }
}
