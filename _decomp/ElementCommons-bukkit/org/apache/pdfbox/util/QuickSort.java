// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.util;

import java.util.Deque;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Comparator;

public final class QuickSort
{
    private static final Comparator<? extends Comparable> OBJCOMP;
    
    private QuickSort() {
    }
    
    public static <T> void sort(final List<T> list, final Comparator<T> cmp) {
        final int size = list.size();
        if (size < 2) {
            return;
        }
        quicksort((List<Object>)list, (Comparator<Object>)cmp);
    }
    
    public static <T extends Comparable> void sort(final List<T> list) {
        sort((List<Comparable>)list, (Comparator<Comparable>)QuickSort.OBJCOMP);
    }
    
    private static <T> void quicksort(final List<T> list, final Comparator<T> cmp) {
        final Deque<Integer> stack = new ArrayDeque<Integer>();
        stack.push(0);
        stack.push(list.size());
        while (!stack.isEmpty()) {
            final int right = stack.pop();
            final int left = stack.pop();
            if (right - left < 2) {
                continue;
            }
            int p = left + (right - left) / 2;
            p = partition(list, cmp, p, left, right);
            stack.push(p + 1);
            stack.push(right);
            stack.push(left);
            stack.push(p);
        }
    }
    
    private static <T> int partition(final List<T> list, final Comparator<T> cmp, final int p, final int start, final int end) {
        int l = start;
        int h = end - 2;
        final T piv = list.get(p);
        swap(list, p, end - 1);
        while (l < h) {
            if (cmp.compare(list.get(l), piv) <= 0) {
                ++l;
            }
            else if (cmp.compare(piv, list.get(h)) <= 0) {
                --h;
            }
            else {
                swap(list, l, h);
            }
        }
        int idx = h;
        if (cmp.compare(list.get(h), piv) < 0) {
            ++idx;
        }
        swap(list, end - 1, idx);
        return idx;
    }
    
    private static <T> void swap(final List<T> list, final int i, final int j) {
        final T tmp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, tmp);
    }
    
    static {
        OBJCOMP = new Comparator<Comparable>() {
            @Override
            public int compare(final Comparable object1, final Comparable object2) {
                return object1.compareTo(object2);
            }
        };
    }
}
