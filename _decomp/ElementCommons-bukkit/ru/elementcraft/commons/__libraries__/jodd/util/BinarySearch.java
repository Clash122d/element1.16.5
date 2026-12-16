// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.util.Comparator;
import java.util.List;

public abstract class BinarySearch<E>
{
    public static <T extends Comparable> BinarySearch<T> on(final List<T> list) {
        return new BinarySearch<T>() {
            @Override
            protected int compare(final int index, final T element) {
                return list.get(index).compareTo(element);
            }
            
            @Override
            protected int getLastIndex() {
                return list.size() - 1;
            }
        };
    }
    
    public static <T> BinarySearch<T> on(final List<T> list, final Comparator<T> comparator) {
        return new BinarySearch<T>() {
            @Override
            protected int compare(final int index, final T element) {
                return comparator.compare(list.get(index), element);
            }
            
            @Override
            protected int getLastIndex() {
                return list.size() - 1;
            }
        };
    }
    
    public static <T extends Comparable> BinarySearch<T> on(final T[] array) {
        return new BinarySearch<T>() {
            @Override
            protected int compare(final int index, final T element) {
                return array[index].compareTo(element);
            }
            
            @Override
            protected int getLastIndex() {
                return array.length - 1;
            }
        };
    }
    
    public static <T> BinarySearch<T> on(final T[] array, final Comparator<T> comparator) {
        return new BinarySearch<T>() {
            @Override
            protected int compare(final int index, final T element) {
                return comparator.compare(array[index], element);
            }
            
            @Override
            protected int getLastIndex() {
                return array.length - 1;
            }
        };
    }
    
    protected abstract int compare(final int p0, final E p1);
    
    protected abstract int getLastIndex();
    
    public int find(final E element) {
        return this.find(element, 0, this.getLastIndex());
    }
    
    public int find(final E element, int low, int high) {
        while (low <= high) {
            final int mid = low + high >>> 1;
            final int delta = this.compare(mid, element);
            if (delta < 0) {
                low = mid + 1;
            }
            else {
                if (delta <= 0) {
                    return mid;
                }
                high = mid - 1;
            }
        }
        return -(low + 1);
    }
    
    public int findFirst(final E o) {
        return this.findFirst(o, 0, this.getLastIndex());
    }
    
    public int findFirst(final E o, int low, int high) {
        int ndx = -1;
        while (low <= high) {
            final int mid = low + high >>> 1;
            final int delta = this.compare(mid, o);
            if (delta < 0) {
                low = mid + 1;
            }
            else {
                if (delta == 0) {
                    ndx = mid;
                }
                high = mid - 1;
            }
        }
        if (ndx == -1) {
            return -(low + 1);
        }
        return ndx;
    }
    
    public int findLast(final E o) {
        return this.findLast(o, 0, this.getLastIndex());
    }
    
    public int findLast(final E o, int low, int high) {
        int ndx = -1;
        while (low <= high) {
            final int mid = low + high >>> 1;
            final int delta = this.compare(mid, o);
            if (delta > 0) {
                high = mid - 1;
            }
            else {
                if (delta == 0) {
                    ndx = mid;
                }
                low = mid + 1;
            }
        }
        if (ndx == -1) {
            return -(low + 1);
        }
        return ndx;
    }
}
