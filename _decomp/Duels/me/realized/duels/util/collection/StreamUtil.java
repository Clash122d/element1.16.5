// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.collection;

import java.util.stream.StreamSupport;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.Iterator;
import java.util.stream.Stream;

public class StreamUtil
{
    public static <T> Stream<T> asStream(final Iterable<T> iterable) {
        return asStream(iterable.spliterator());
    }
    
    public static <T> Stream<T> asStream(final Iterator<T> iterator) {
        return asStream(Spliterators.spliteratorUnknownSize((Iterator<? extends T>)iterator, 0));
    }
    
    public static <T> Stream<T> asStream(final Spliterator<T> spliterator) {
        return StreamSupport.stream(spliterator, false);
    }
}
