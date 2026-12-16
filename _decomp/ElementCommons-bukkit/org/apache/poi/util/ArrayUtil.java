// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.util;

import java.util.Arrays;

@Internal
public final class ArrayUtil
{
    private ArrayUtil() {
    }
    
    public static void arrayMoveWithin(final Object[] array, final int moveFrom, final int moveTo, final int numToMove) {
        if (numToMove <= 0) {
            return;
        }
        if (moveFrom == moveTo) {
            return;
        }
        if (moveFrom < 0 || moveFrom >= array.length) {
            throw new IllegalArgumentException("The moveFrom must be a valid array index");
        }
        if (moveTo < 0 || moveTo >= array.length) {
            throw new IllegalArgumentException("The moveTo must be a valid array index");
        }
        if (moveFrom + numToMove > array.length) {
            throw new IllegalArgumentException("Asked to move more entries than the array has");
        }
        if (moveTo + numToMove > array.length) {
            throw new IllegalArgumentException("Asked to move to a position that doesn't have enough space");
        }
        final Object[] toMove = Arrays.copyOfRange(array, moveFrom, moveFrom + numToMove);
        Object[] toShift;
        int shiftTo;
        if (moveFrom > moveTo) {
            toShift = Arrays.copyOfRange(array, moveTo, moveFrom);
            shiftTo = moveTo + numToMove;
        }
        else {
            toShift = Arrays.copyOfRange(array, moveFrom + numToMove, moveTo + numToMove);
            shiftTo = moveFrom;
        }
        System.arraycopy(toMove, 0, array, moveTo, toMove.length);
        System.arraycopy(toShift, 0, array, shiftTo, toShift.length);
    }
}
