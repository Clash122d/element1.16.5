// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.random;

import java.util.Iterator;
import java.util.Collection;
import java.util.Random;
import java.util.List;

public class WeightedItemSelector<T>
{
    private final List<? extends WeightedItem<T>> items;
    private final Random random;
    private final double totalWeight;
    
    public WeightedItemSelector(final List<? extends WeightedItem<T>> items) {
        this(items, new Random());
    }
    
    public WeightedItemSelector(final List<? extends WeightedItem<T>> items, final Random random) {
        this.items = List.copyOf((Collection<? extends WeightedItem<T>>)items);
        this.random = random;
        this.totalWeight = this.items.stream().mapToDouble(WeightedItem::weight).sum();
    }
    
    public T getRandomItem() {
        final double randomValue = this.random.nextDouble() * this.totalWeight;
        double cumulativeWeight = 0.0;
        for (final WeightedItem<T> item : this.items) {
            cumulativeWeight += item.weight();
            if (randomValue < cumulativeWeight) {
                return item.value();
            }
        }
        throw new IllegalStateException("No items to select from.");
    }
}
