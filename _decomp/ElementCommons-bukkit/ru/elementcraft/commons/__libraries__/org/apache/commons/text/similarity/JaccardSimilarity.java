// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.similarity;

import java.util.Set;
import java.util.Collection;
import java.util.HashSet;

public class JaccardSimilarity implements SimilarityScore<Double>
{
    static final JaccardSimilarity INSTANCE;
    
    @Override
    public Double apply(final CharSequence left, final CharSequence right) {
        return this.apply(SimilarityInput.input(left), SimilarityInput.input(right));
    }
    
    public <E> Double apply(final SimilarityInput<E> left, final SimilarityInput<E> right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }
        final int leftLength = left.length();
        final int rightLength = right.length();
        if (leftLength == 0 && rightLength == 0) {
            return 1.0;
        }
        if (leftLength == 0 || rightLength == 0) {
            return 0.0;
        }
        final Set<E> leftSet = new HashSet<E>();
        for (int i = 0; i < leftLength; ++i) {
            leftSet.add(left.at(i));
        }
        final Set<E> rightSet = new HashSet<E>();
        for (int j = 0; j < rightLength; ++j) {
            rightSet.add(right.at(j));
        }
        final Set<E> unionSet = new HashSet<E>((Collection<? extends E>)leftSet);
        unionSet.addAll((Collection<? extends E>)rightSet);
        final int intersectionSize = leftSet.size() + rightSet.size() - unionSet.size();
        return 1.0 * intersectionSize / unionSet.size();
    }
    
    static {
        INSTANCE = new JaccardSimilarity();
    }
}
