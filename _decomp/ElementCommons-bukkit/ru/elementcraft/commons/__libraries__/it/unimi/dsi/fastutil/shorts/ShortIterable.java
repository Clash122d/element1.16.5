// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntSpliterators;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntSpliterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntIterators;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntIterator;

public interface ShortIterable extends Iterable<Short>
{
    ShortIterator iterator();
    
    default IntIterator intIterator() {
        return IntIterators.wrap(this.iterator());
    }
    
    default ShortSpliterator spliterator() {
        return ShortSpliterators.asSpliteratorUnknownSize(this.iterator(), 0);
    }
    
    default IntSpliterator intSpliterator() {
        return IntSpliterators.wrap(this.spliterator());
    }
    
    default void forEach(final ShortConsumer action) {
        Objects.requireNonNull(action);
        this.iterator().forEachRemaining(action);
    }
    
    default void forEach(final IntConsumer action) {
        Objects.requireNonNull(action);
        ShortConsumer action2;
        if (action instanceof ShortConsumer) {
            action2 = (ShortConsumer)action;
        }
        else {
            Objects.requireNonNull(action);
            action2 = action::accept;
        }
        this.forEach(action2);
    }
    
    @Deprecated
    default void forEach(final Consumer<? super Short> action) {
        Objects.requireNonNull(action);
        ShortConsumer action2;
        if (action instanceof ShortConsumer) {
            action2 = (ShortConsumer)action;
        }
        else {
            Objects.requireNonNull(action);
            action2 = action::accept;
        }
        this.forEach(action2);
    }
}
