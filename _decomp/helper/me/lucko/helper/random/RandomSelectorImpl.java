// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.random;

import java.util.stream.Stream;
import java.util.Random;
import com.google.common.base.Preconditions;
import java.util.Objects;
import java.util.Collection;

final class RandomSelectorImpl<E> implements RandomSelector<E>
{
    private final E[] elements;
    private final IndexSelector selection;
    
    static <E> RandomSelector<E> uniform(final Collection<E> elements) {
        Objects.requireNonNull(elements, "elements must not be null");
        Preconditions.checkArgument(!elements.isEmpty(), (Object)"elements must not be empty");
        final int size = elements.size();
        final E[] array = elements.toArray(new Object[size]);
        return new RandomSelectorImpl<E>(array, new BoundedRandomSelector(size));
    }
    
    static <E> RandomSelector<E> weighted(final Collection<E> elements, final Weigher<? super E> weigher) {
        Objects.requireNonNull(elements, "elements must not be null");
        Objects.requireNonNull(weigher, "weigher must not be null");
        Preconditions.checkArgument(!elements.isEmpty(), (Object)"elements must not be empty");
        final int size = elements.size();
        final E[] elementArray = elements.toArray(new Object[size]);
        double totalWeight = 0.0;
        final double[] probabilities = new double[size];
        for (int i = 0; i < size; ++i) {
            final double weight = weigher.weigh(elementArray[i]);
            Preconditions.checkArgument(weight > 0.0, (Object)"weigher returned a negative number");
            probabilities[i] = weight;
            totalWeight += weight;
        }
        for (int i = 0; i < size; ++i) {
            final double[] array = probabilities;
            final int n = i;
            array[n] /= totalWeight;
        }
        return new RandomSelectorImpl<E>(elementArray, new WeightedSelector(probabilities));
    }
    
    private RandomSelectorImpl(final E[] elements, final IndexSelector selection) {
        this.elements = elements;
        this.selection = selection;
    }
    
    @Override
    public E pick(final Random random) {
        return this.elements[this.selection.pickIndex(random)];
    }
    
    @Override
    public Stream<E> stream(final Random random) {
        Objects.requireNonNull(random, "random must not be null");
        return Stream.generate(() -> this.pick(random));
    }
    
    private static final class BoundedRandomSelector implements IndexSelector
    {
        private final int bound;
        
        private BoundedRandomSelector(final int bound) {
            this.bound = bound;
        }
        
        @Override
        public int pickIndex(final Random random) {
            return random.nextInt(this.bound);
        }
    }
    
    private static final class WeightedSelector implements IndexSelector
    {
        private final double[] probabilities;
        private final int[] alias;
        
        WeightedSelector(final double[] probabilities) {
            final int size = probabilities.length;
            final double average = 1.0 / size;
            final int[] small = new int[size];
            int smallSize = 0;
            final int[] large = new int[size];
            int largeSize = 0;
            for (int i = 0; i < size; ++i) {
                if (probabilities[i] < average) {
                    small[smallSize++] = i;
                }
                else {
                    large[largeSize++] = i;
                }
            }
            final double[] pr = new double[size];
            final int[] al = new int[size];
            this.probabilities = pr;
            this.alias = al;
            while (largeSize != 0 && smallSize != 0) {
                final int less = small[--smallSize];
                final int more = large[--largeSize];
                pr[less] = probabilities[less] * size;
                al[less] = more;
                final int n = more;
                probabilities[n] += probabilities[less] - average;
                if (probabilities[more] < average) {
                    small[smallSize++] = more;
                }
                else {
                    large[largeSize++] = more;
                }
            }
            while (smallSize != 0) {
                pr[small[--smallSize]] = 1.0;
            }
            while (largeSize != 0) {
                pr[large[--largeSize]] = 1.0;
            }
        }
        
        @Override
        public int pickIndex(final Random random) {
            final int column = random.nextInt(this.probabilities.length);
            return (random.nextDouble() < this.probabilities[column]) ? column : this.alias[column];
        }
    }
    
    private interface IndexSelector
    {
        int pickIndex(final Random p0);
    }
}
