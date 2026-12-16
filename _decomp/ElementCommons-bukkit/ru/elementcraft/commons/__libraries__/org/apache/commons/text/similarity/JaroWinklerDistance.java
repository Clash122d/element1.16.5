// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.similarity;

public class JaroWinklerDistance implements EditDistance<Double>
{
    @Deprecated
    public static final int INDEX_NOT_FOUND = -1;
    
    @Deprecated
    protected static int[] matches(final CharSequence first, final CharSequence second) {
        return JaroWinklerSimilarity.matches(first, second);
    }
    
    @Override
    public Double apply(final CharSequence left, final CharSequence right) {
        return this.apply(SimilarityInput.input(left), SimilarityInput.input(right));
    }
    
    public <E> Double apply(final SimilarityInput<E> left, final SimilarityInput<E> right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("CharSequences must not be null");
        }
        return 1.0 - JaroWinklerSimilarity.INSTANCE.apply(left, right);
    }
}
