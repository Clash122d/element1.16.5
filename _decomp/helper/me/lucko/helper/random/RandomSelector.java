// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.random;

import java.util.stream.Stream;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Random;
import java.util.Collection;

public interface RandomSelector<E>
{
    default <E> RandomSelector<E> uniform(final Collection<E> elements) {
        return RandomSelectorImpl.uniform(elements);
    }
    
    default <E extends Weighted> RandomSelector<E> weighted(final Collection<E> elements) {
        return weighted(elements, Weighted.WEIGHER);
    }
    
    default <E> RandomSelector<E> weighted(final Collection<E> elements, final Weigher<? super E> weigher) {
        return RandomSelectorImpl.weighted(elements, weigher);
    }
    
    E pick(final Random p0);
    
    default E pick() {
        return this.pick(ThreadLocalRandom.current());
    }
    
    Stream<E> stream(final Random p0);
    
    default Stream<E> stream() {
        return this.stream(ThreadLocalRandom.current());
    }
}
