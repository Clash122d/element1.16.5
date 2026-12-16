// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.util.Iterator;

public final class ObjectIterables
{
    private ObjectIterables() {
    }
    
    public static <K> long size(final Iterable<K> iterable) {
        long c = 0L;
        for (final K dummy : iterable) {
            ++c;
        }
        return c;
    }
}
