// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.utils;

import com.google.common.collect.Lists;
import java.util.List;

public final class CollectionUtils
{
    @Deprecated
    public static <T> List<List<T>> divideIterable(final Iterable<T> source, final int subListSize) {
        return Lists.partition((List)Lists.newArrayList((Iterable)source), subListSize);
    }
    
    private CollectionUtils() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
}
