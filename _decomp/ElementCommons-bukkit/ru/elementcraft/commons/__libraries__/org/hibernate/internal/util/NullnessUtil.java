// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

public final class NullnessUtil
{
    private NullnessUtil() {
        throw new AssertionError((Object)"shouldn't be instantiated");
    }
    
    @EnsuresNonNull({ "#1" })
    public static <T> T castNonNull(final T ref) {
        assert ref != null : "Misuse of castNonNull: called with a null argument";
        return ref;
    }
    
    @EnsuresNonNull({ "#1" })
    public static <T> T castNonNull(final T ref, final String message) {
        assert ref != null : "Misuse of castNonNull: called with a null argument: " + message;
        return ref;
    }
    
    @EnsuresNonNull({ "#1" })
    public static <T> T[] castNonNullDeep(final T[] arr) {
        return castNonNullArray(arr, null);
    }
    
    @EnsuresNonNull({ "#1" })
    public static <T> T[] castNonNullDeep(final T[] arr, final String message) {
        return (T[])castNonNullArray((Object[])arr, message);
    }
    
    @EnsuresNonNull({ "#1" })
    public static <T> T[][] castNonNullDeep(final T[][] arr) {
        return castNonNullArray(arr, null);
    }
    
    @EnsuresNonNull({ "#1" })
    public static <T> T[][] castNonNullDeep(final T[][] arr, final String message) {
        return castNonNullArray(arr, message);
    }
    
    @EnsuresNonNull({ "#1" })
    public static <T> T[][][] castNonNullDeep(final T[][][] arr) {
        return castNonNullArray(arr, null);
    }
    
    @EnsuresNonNull({ "#1" })
    public static <T> T[][][] castNonNullDeep(final T[][][] arr, final String message) {
        return castNonNullArray(arr, message);
    }
    
    @EnsuresNonNull({ "#1" })
    public static <T> T[][][][] castNonNullDeep(final T[][][][] arr) {
        return castNonNullArray(arr, null);
    }
    
    @EnsuresNonNull({ "#1" })
    public static <T> T[][][][] castNonNullDeep(final T[][][][] arr, final String message) {
        return castNonNullArray(arr, message);
    }
    
    @EnsuresNonNull({ "#1" })
    public static <T> T[][][][][] castNonNullDeep(final T[][][][][] arr) {
        return castNonNullArray(arr, null);
    }
    
    @EnsuresNonNull({ "#1" })
    public static <T> T[][][][][] castNonNullDeep(final T[][][][][] arr, final String message) {
        return castNonNullArray(arr, message);
    }
    
    private static <T> T[] castNonNullArray(final T[] arr, final String message) {
        assert arr != null : "Misuse of castNonNullArray: called with a null array argument" + ((message == null) ? "" : (": " + message));
        for (int i = 0; i < arr.length; ++i) {
            assert arr[i] != null : "Misuse of castNonNull: called with a null array element" + ((message == null) ? "" : (": " + message));
            checkIfArray(arr[i], message);
        }
        return arr;
    }
    
    private static void checkIfArray(final Object ref, final String message) {
        assert ref != null : "Misuse of checkIfArray: called with a null argument" + ((message == null) ? "" : (": " + message));
        final Class<?> comp = ref.getClass().getComponentType();
        if (comp != null) {
            if (!comp.isPrimitive()) {
                castNonNullArray((Object[])ref, message);
            }
        }
    }
}
