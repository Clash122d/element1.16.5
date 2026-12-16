// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import java.util.Arrays;

public final class ArrayUtil
{
    public static <T> T[] add(final T[] array, final T element) {
        final int length = array.length;
        final T[] newArray = Arrays.copyOf(array, length + 1);
        newArray[length] = element;
        return newArray;
    }
    
    @SafeVarargs
    public static <T> T[] add(final T[] array, final T... elements) {
        final int length = array.length;
        final T[] newArray = Arrays.copyOf(array, length + elements.length);
        System.arraycopy(elements, 0, newArray, length, elements.length);
        return newArray;
    }
    
    public static <T> T[] remove(final T[] array, final int index) {
        final T[] newArray = Arrays.copyOf(array, array.length - 1);
        System.arraycopy(array, index + 1, newArray, index, newArray.length - index);
        return newArray;
    }
}
