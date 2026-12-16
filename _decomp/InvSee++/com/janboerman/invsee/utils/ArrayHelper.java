// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.utils;

public final class ArrayHelper
{
    private ArrayHelper() {
    }
    
    public static char[] concat(final char[] one, final char[] two) {
        final char[] result = new char[one.length + two.length];
        System.arraycopy(one, 0, result, 0, one.length);
        System.arraycopy(two, 0, result, one.length, two.length);
        return result;
    }
}
