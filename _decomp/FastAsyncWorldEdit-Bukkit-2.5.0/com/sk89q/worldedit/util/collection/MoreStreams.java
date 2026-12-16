// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.collection;

import java.util.stream.StreamSupport;
import java.util.Objects;
import java.util.Spliterators;
import java.util.Spliterator;
import java.util.Iterator;
import com.google.common.collect.AbstractIterator;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class MoreStreams
{
    public static <T> Stream<T> takeWhile(final Stream<T> stream, final Predicate<T> predicate) {
        return (Stream<T>)takeUntil((Stream<Object>)stream, (Predicate<Object>)predicate.negate());
    }
    
    public static <T> Stream<T> takeUntil(final Stream<T> stream, final Predicate<T> predicate) {
        final Spliterator<T> spliterator = stream.spliterator();
        final Iterator<T> iter = (Iterator<T>)new AbstractIterator<T>() {
            private Iterator<T> source = Spliterators.iterator((Spliterator<? extends T>)spliterator);
            
            protected T computeNext() {
                final Iterator<T> src = Objects.requireNonNull(this.source);
                if (!src.hasNext()) {
                    return this.done();
                }
                final T next = src.next();
                if (predicate.test(next)) {
                    return this.done();
                }
                return next;
            }
            
            private T done() {
                this.source = null;
                return (T)this.endOfData();
            }
        };
        int chars = spliterator.characteristics();
        chars &= 0xFFFFBFBF;
        final Stream<Object> stream2 = StreamSupport.stream(Spliterators.spliterator((Iterator<?>)iter, spliterator.estimateSize(), chars), stream.isParallel());
        Objects.requireNonNull(stream);
        return (Stream<T>)stream2.onClose(stream::close);
    }
    
    private MoreStreams() {
    }
}
