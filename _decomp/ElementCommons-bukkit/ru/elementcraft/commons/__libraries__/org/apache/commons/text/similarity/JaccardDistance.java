// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.similarity;

public class JaccardDistance implements EditDistance<Double>
{
    @Override
    public Double apply(final CharSequence left, final CharSequence right) {
        return this.apply(SimilarityInput.input(left), SimilarityInput.input(right));
    }
    
    public <E> Double apply(final SimilarityInput<E> left, final SimilarityInput<E> right) {
        return 1.0 - JaccardSimilarity.INSTANCE.apply(left, right);
    }
}
