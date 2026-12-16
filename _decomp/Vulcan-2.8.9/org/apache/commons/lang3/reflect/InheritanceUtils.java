// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.reflect;

import org.apache.commons.lang3.BooleanUtils;

public class InheritanceUtils
{
    public static int distance(final Class<?> clazz, final Class<?> obj) {
        if (clazz == null || obj == null) {
            return -1;
        }
        if (clazz.equals(obj)) {
            return 0;
        }
        final Class<?> superclass = clazz.getSuperclass();
        final int integer = BooleanUtils.toInteger(obj.equals(superclass));
        if (integer == 1) {
            return integer;
        }
        final int n = integer + distance(superclass, obj);
        return (n > 0) ? (n + 1) : -1;
    }
}
