// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import java.util.Comparator;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.Spliterator;

public interface BooleanSpliterator extends Spliterator.OfPrimitive<Boolean, BooleanConsumer, BooleanSpliterator>
{
    @Deprecated
    default boolean tryAdvance(final Consumer<? super Boolean> action) {
        BooleanConsumer booleanConsumer;
        if (action instanceof BooleanConsumer) {
            booleanConsumer = (BooleanConsumer)action;
        }
        else {
            Objects.requireNonNull(action);
            booleanConsumer = action::accept;
        }
        return ((Spliterator.OfPrimitive<T, BooleanConsumer, T_SPLITR>)this).tryAdvance(booleanConsumer);
    }
    
    @Deprecated
    default void forEachRemaining(final Consumer<? super Boolean> action) {
        BooleanConsumer action2;
        if (action instanceof BooleanConsumer) {
            action2 = (BooleanConsumer)action;
        }
        else {
            Objects.requireNonNull(action);
            action2 = action::accept;
        }
        ((Spliterator.OfPrimitive<T, BooleanConsumer, T_SPLITR>)this).forEachRemaining(action2);
    }
    
    default long skip(final long n) {
        if (n < 0L) {
            throw new IllegalArgumentException("Argument must be nonnegative: " + n);
        }
        long i = n;
        while (i-- != 0L && ((Spliterator.OfPrimitive<T, BooleanConsumer, T_SPLITR>)this).tryAdvance(unused -> {})) {}
        return n - i - 1L;
    }
    
    BooleanSpliterator trySplit();
    
    default BooleanComparator getComparator() {
        throw new IllegalStateException();
    }
}
