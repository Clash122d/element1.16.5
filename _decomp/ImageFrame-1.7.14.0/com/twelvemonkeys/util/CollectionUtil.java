// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

import java.util.NoSuchElementException;
import java.util.Comparator;
import java.util.Map;
import java.util.ListIterator;
import java.util.Collection;
import java.util.Enumeration;
import com.twelvemonkeys.lang.Validate;
import java.lang.reflect.Array;
import java.util.List;
import java.util.Iterator;
import java.util.Arrays;

public final class CollectionUtil
{
    public static void main(final String[] array) {
        int int1 = 1000;
        if (array.length > 0) {
            int1 = Integer.parseInt(array[0]);
        }
        final String[] array2 = { "zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine" };
        final String[] a = { "zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen" };
        System.out.println("\nFilterIterators:\n");
        final List<String> list = Arrays.asList(a);
        final FilterIterator filterIterator = new FilterIterator((Iterator<Object>)list.iterator(), new FilterIterator.Filter() {
            @Override
            public boolean accept(final Object o) {
                return ((String)o).length() > 5;
            }
        });
        while (filterIterator.hasNext()) {
            System.out.println((String)filterIterator.next() + " has more than 5 letters!");
        }
        final FilterIterator filterIterator2 = new FilterIterator((Iterator<Object>)list.iterator(), new FilterIterator.Filter() {
            @Override
            public boolean accept(final Object o) {
                return ((String)o).length() <= 5;
            }
        });
        while (filterIterator2.hasNext()) {
            System.out.println((String)filterIterator2.next() + " has less than, or exactly 5 letters!");
        }
        System.currentTimeMillis();
        for (int i = 0; i < int1; ++i) {
            final FilterIterator filterIterator3 = new FilterIterator((Iterator<Object>)list.iterator(), new FilterIterator.Filter() {
                @Override
                public boolean accept(final Object o) {
                    return ((String)o).length() <= 5;
                }
            });
            while (filterIterator3.hasNext()) {
                filterIterator3.next();
                System.out.print("");
            }
        }
    }
    
    private CollectionUtil() {
    }
    
    public static Object mergeArrays(final Object o, final Object o2) {
        return mergeArrays(o, 0, Array.getLength(o), o2, 0, Array.getLength(o2));
    }
    
    public static Object mergeArrays(final Object o, final int n, final int n2, final Object o2, final int n3, final int n4) {
        final Object instance = Array.newInstance(o.getClass().getComponentType(), n2 + n4);
        System.arraycopy(o, n, instance, 0, n2);
        System.arraycopy(o2, n3, instance, n2, n4);
        return instance;
    }
    
    public static Object subArray(final Object o, final int n) {
        return subArray(o, n, -1);
    }
    
    public static <T> T[] subArray(final T[] array, final int n) {
        return subArray(array, n, -1);
    }
    
    public static Object subArray(final Object obj, final int i, final int a) {
        Validate.notNull(obj, "array");
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(i + " < 0");
        }
        final Class<?> componentType;
        if ((componentType = obj.getClass().getComponentType()) == null) {
            throw new IllegalArgumentException("Not an array: " + obj);
        }
        final int length = Array.getLength(obj);
        final int length2 = (a < 0) ? Math.max(0, length - i) : Math.min(a, Math.max(0, length - i));
        Object instance;
        if (length2 < length) {
            instance = Array.newInstance(componentType, length2);
            System.arraycopy(obj, i, instance, 0, length2);
        }
        else {
            instance = obj;
        }
        return instance;
    }
    
    public static <T> T[] subArray(final T[] array, final int n, final int n2) {
        return (T[])subArray((Object)array, n, n2);
    }
    
    public static <T> Iterator<T> iterator(final Enumeration<T> enumeration) {
        Validate.notNull(enumeration, "enumeration");
        return new Iterator<T>() {
            @Override
            public boolean hasNext() {
                return enumeration.hasMoreElements();
            }
            
            @Override
            public T next() {
                return enumeration.nextElement();
            }
            
            @Override
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }
    
    public static <E> void addAll(final Collection<E> collection, final Iterator<? extends E> iterator) {
        while (iterator.hasNext()) {
            collection.add(iterator.next());
        }
    }
    
    public static <E> ListIterator<E> iterator(final E[] array) {
        return iterator(array, 0, Validate.notNull(array).length);
    }
    
    public static <E> ListIterator<E> iterator(final E[] array, final int n, final int n2) {
        return new ArrayIterator<E>(array, n, n2);
    }
    
    public static <K, V> Map<V, K> invert(final Map<K, V> map) {
        return invert(map, null, null);
    }
    
    public static <K, V> Map<V, K> invert(final Map<K, V> map, final Map<V, K> map2, final DuplicateHandler<K> duplicateHandler) {
        if (map == null) {
            throw new IllegalArgumentException("source == null");
        }
        Map<V, K> map3 = map2;
        if (map3 == null) {
            try {
                map3 = (Map)map.getClass().newInstance();
            }
            catch (final InstantiationException ex) {}
            catch (final IllegalAccessException ex2) {}
            if (map3 == null) {
                throw new IllegalArgumentException("result == null and source class " + map.getClass() + " cannot be instantiated.");
            }
        }
        for (final Map.Entry entry : map.entrySet()) {
            final Object value = entry.getValue();
            Object o = entry.getKey();
            if (map3.containsKey(value)) {
                if (duplicateHandler == null) {
                    throw new IllegalArgumentException("Result would include duplicate keys, but no DuplicateHandler specified.");
                }
                o = duplicateHandler.resolve(map3.get(value), (K)o);
            }
            map3.put((V)value, (K)o);
        }
        return map3;
    }
    
    public static <T> Comparator<T> reverseOrder(final Comparator<T> comparator) {
        return new ReverseComparator<T>(comparator);
    }
    
    static <T extends Iterator<? super E>, E> T generify(final Iterator<?> iterator, final Class<E> clazz) {
        return (T)iterator;
    }
    
    static <T extends Collection<? super E>, E> T generify(final Collection<?> collection, final Class<E> clazz) {
        return (T)collection;
    }
    
    static <T extends Map<? super K, ? super V>, K, V> T generify(final Map<?, ?> map, final Class<K> clazz, final Class<V> clazz2) {
        return (T)map;
    }
    
    static <T extends Collection<? super E>, E> T generify2(final Collection<?> collection) {
        return (T)collection;
    }
    
    private static class ReverseComparator<T> implements Comparator<T>
    {
        private final Comparator<T> comparator;
        
        public ReverseComparator(final Comparator<T> comparator) {
            this.comparator = Validate.notNull(comparator);
        }
        
        @Override
        public int compare(final T t, final T t2) {
            final int compare = this.comparator.compare(t, t2);
            return -(compare | compare >>> 1);
        }
    }
    
    private static class ArrayIterator<E> implements ListIterator<E>
    {
        private int next;
        private final int start;
        private final int length;
        private final E[] array;
        
        public ArrayIterator(final E[] array, final int i, final int j) {
            this.array = Validate.notNull(array, "array");
            this.start = Validate.isTrue(i >= 0, i, "start < 0: %d");
            this.length = Validate.isTrue(j <= array.length - i, j, "length > array.length - start: %d");
            this.next = this.start;
        }
        
        @Override
        public boolean hasNext() {
            return this.next < this.length + this.start;
        }
        
        @Override
        public E next() {
            if (!this.hasNext()) {
                throw new NoSuchElementException();
            }
            try {
                return this.array[this.next++];
            }
            catch (final ArrayIndexOutOfBoundsException cause) {
                final NoSuchElementException ex = new NoSuchElementException(cause.getMessage());
                ex.initCause(cause);
                throw ex;
            }
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void add(final E e) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean hasPrevious() {
            return this.next > this.start;
        }
        
        @Override
        public int nextIndex() {
            return this.next - this.start;
        }
        
        @Override
        public E previous() {
            if (!this.hasPrevious()) {
                throw new NoSuchElementException();
            }
            try {
                final E[] array = this.array;
                final int next = this.next - 1;
                this.next = next;
                return array[next];
            }
            catch (final ArrayIndexOutOfBoundsException cause) {
                final NoSuchElementException ex = new NoSuchElementException(cause.getMessage());
                ex.initCause(cause);
                throw ex;
            }
        }
        
        @Override
        public int previousIndex() {
            return this.nextIndex() - 1;
        }
        
        @Override
        public void set(final E e) {
            this.array[this.next - 1] = e;
        }
    }
}
