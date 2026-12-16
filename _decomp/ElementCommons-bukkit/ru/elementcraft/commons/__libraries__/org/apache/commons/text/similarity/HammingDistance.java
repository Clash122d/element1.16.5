// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.similarity;

public class HammingDistance implements EditDistance<Integer>
{
    @Override
    public Integer apply(final CharSequence left, final CharSequence right) {
        return this.apply(SimilarityInput.input(left), SimilarityInput.input(right));
    }
    
    public <E> Integer apply(final SimilarityInput<E> left, final SimilarityInput<E> right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("SimilarityInput must not be null");
        }
        if (left.length() != right.length()) {
            throw new IllegalArgumentException("SimilarityInput must have the same length");
        }
        int distance = 0;
        for (int i = 0; i < left.length(); ++i) {
            if (!left.at(i).equals(right.at(i))) {
                ++distance;
            }
        }
        return distance;
    }
}
