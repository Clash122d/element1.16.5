// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiPredicate;

public final class ObjectHelper
{
    static final BiPredicate<Object, Object> EQUALS;
    
    private ObjectHelper() {
        throw new IllegalStateException("No instances!");
    }
    
    public static <T> BiPredicate<T, T> equalsPredicate() {
        return (BiPredicate<T, T>)ObjectHelper.EQUALS;
    }
    
    public static int verifyPositive(final int value, final String paramName) {
        if (value <= 0) {
            throw new IllegalArgumentException(paramName + " > 0 required but it was " + value);
        }
        return value;
    }
    
    public static long verifyPositive(final long value, final String paramName) {
        if (value <= 0L) {
            throw new IllegalArgumentException(paramName + " > 0 required but it was " + value);
        }
        return value;
    }
    
    static {
        EQUALS = new BiObjectPredicate();
    }
    
    static final class BiObjectPredicate implements BiPredicate<Object, Object>
    {
        @Override
        public boolean test(final Object o1, final Object o2) {
            return Objects.equals(o1, o2);
        }
    }
}
