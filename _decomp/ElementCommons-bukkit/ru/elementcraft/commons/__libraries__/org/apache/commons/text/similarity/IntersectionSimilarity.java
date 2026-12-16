// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.similarity;

import java.util.HashMap;
import java.util.Objects;
import java.util.Map;
import java.util.Iterator;
import java.util.Set;
import java.util.Collection;
import java.util.function.Function;

public class IntersectionSimilarity<T> implements SimilarityScore<IntersectionResult>
{
    private final Function<CharSequence, Collection<T>> converter;
    
    private static <T> int getIntersection(final Set<T> setA, final Set<T> setB) {
        int intersection = 0;
        for (final T element : setA) {
            if (setB.contains(element)) {
                ++intersection;
            }
        }
        return intersection;
    }
    
    public IntersectionSimilarity(final Function<CharSequence, Collection<T>> converter) {
        if (converter == null) {
            throw new IllegalArgumentException("Converter must not be null");
        }
        this.converter = converter;
    }
    
    @Override
    public IntersectionResult apply(final CharSequence left, final CharSequence right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }
        final Collection<T> objectsA = this.converter.apply(left);
        final Collection<T> objectsB = this.converter.apply(right);
        final int sizeA = objectsA.size();
        final int sizeB = objectsB.size();
        if (Math.min(sizeA, sizeB) == 0) {
            return new IntersectionResult(sizeA, sizeB, 0);
        }
        int intersection;
        if (objectsA instanceof Set && objectsB instanceof Set) {
            intersection = ((sizeA < sizeB) ? getIntersection((Set)objectsA, (Set<Object>)(Set)objectsB) : getIntersection((Set)objectsB, (Set<Object>)(Set)objectsA));
        }
        else {
            final TinyBag bagA = this.toBag(objectsA);
            final TinyBag bagB = this.toBag(objectsB);
            intersection = ((bagA.uniqueElementSize() < bagB.uniqueElementSize()) ? this.getIntersection(bagA, bagB) : this.getIntersection(bagB, bagA));
        }
        return new IntersectionResult(sizeA, sizeB, intersection);
    }
    
    private int getIntersection(final TinyBag bagA, final TinyBag bagB) {
        int intersection = 0;
        for (final Map.Entry<T, BagCount> entry : bagA.entrySet()) {
            final T element = entry.getKey();
            final int count = entry.getValue().count;
            intersection += Math.min(count, bagB.getCount(element));
        }
        return intersection;
    }
    
    private TinyBag toBag(final Collection<T> objects) {
        final TinyBag bag = new TinyBag(objects.size());
        Objects.requireNonNull(bag);
        objects.forEach(x$0 -> rec$.add(x$0));
        return bag;
    }
    
    private static final class BagCount
    {
        private static final BagCount ZERO;
        private int count;
        
        private BagCount() {
            this.count = 0;
        }
        
        static {
            ZERO = new BagCount();
        }
    }
    
    private final class TinyBag
    {
        private final Map<T, BagCount> map;
        
        private TinyBag(final int initialCapacity) {
            this.map = new HashMap<T, BagCount>(initialCapacity);
        }
        
        private void add(final T object) {
            this.map.computeIfAbsent(object, k -> new BagCount()).count++;
        }
        
        private Set<Map.Entry<T, BagCount>> entrySet() {
            return this.map.entrySet();
        }
        
        private int getCount(final Object object) {
            return this.map.getOrDefault(object, BagCount.ZERO).count;
        }
        
        private int uniqueElementSize() {
            return this.map.size();
        }
    }
}
