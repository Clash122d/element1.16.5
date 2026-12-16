// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import java.util.Comparator;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.Spliterator;

public interface ShortSpliterator extends Spliterator.OfPrimitive<Short, ShortConsumer, ShortSpliterator>
{
    @Deprecated
    default boolean tryAdvance(final Consumer<? super Short> action) {
        ShortConsumer shortConsumer;
        if (action instanceof ShortConsumer) {
            shortConsumer = (ShortConsumer)action;
        }
        else {
            Objects.requireNonNull(action);
            shortConsumer = action::accept;
        }
        return ((Spliterator.OfPrimitive<T, ShortConsumer, T_SPLITR>)this).tryAdvance(shortConsumer);
    }
    
    @Deprecated
    default void forEachRemaining(final Consumer<? super Short> action) {
        ShortConsumer action2;
        if (action instanceof ShortConsumer) {
            action2 = (ShortConsumer)action;
        }
        else {
            Objects.requireNonNull(action);
            action2 = action::accept;
        }
        ((Spliterator.OfPrimitive<T, ShortConsumer, T_SPLITR>)this).forEachRemaining(action2);
    }
    
    default long skip(final long n) {
        if (n < 0L) {
            throw new IllegalArgumentException("Argument must be nonnegative: " + n);
        }
        long i = n;
        while (i-- != 0L && ((Spliterator.OfPrimitive<T, ShortConsumer, T_SPLITR>)this).tryAdvance(unused -> {})) {}
        return n - i - 1L;
    }
    
    ShortSpliterator trySplit();
    
    default ShortComparator getComparator() {
        throw new IllegalStateException();
    }
}
