// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.internal;

public final class AliasConstantsHelper
{
    private static final int MAX_POOL_SIZE = 40;
    private static final String[] pool;
    
    public static String get(final int i) {
        if (i < 40 && i >= 0) {
            return AliasConstantsHelper.pool[i];
        }
        return internalAlias(i);
    }
    
    private static String[] initPool(final int maxPoolSize) {
        final String[] pool = new String[maxPoolSize];
        for (int i = 0; i < maxPoolSize; ++i) {
            pool[i] = internalAlias(i);
        }
        return pool;
    }
    
    private static String internalAlias(final int i) {
        return Integer.toString(i);
    }
    
    static {
        pool = initPool(40);
    }
}
