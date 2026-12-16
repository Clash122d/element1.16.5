// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.random;

record WeightedItemImpl<T>(double weight, T value) implements WeightedItem<T> {
    public static <T> WeightedItemImpl<T> of(final double weight, final T value) {
        return new WeightedItemImpl<T>(weight, value);
    }
}
