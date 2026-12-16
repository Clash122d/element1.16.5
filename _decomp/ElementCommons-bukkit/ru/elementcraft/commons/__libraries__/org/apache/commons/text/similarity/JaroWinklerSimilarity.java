// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.similarity;

import java.util.Objects;
import java.util.Arrays;

public class JaroWinklerSimilarity implements SimilarityScore<Double>
{
    static final JaroWinklerSimilarity INSTANCE;
    
    protected static int[] matches(final CharSequence first, final CharSequence second) {
        return matches(SimilarityInput.input(first), SimilarityInput.input(second));
    }
    
    protected static <E> int[] matches(final SimilarityInput<E> first, final SimilarityInput<E> second) {
        SimilarityInput<E> max;
        SimilarityInput<E> min;
        if (first.length() > second.length()) {
            max = first;
            min = second;
        }
        else {
            max = second;
            min = first;
        }
        final int range = Math.max(max.length() / 2 - 1, 0);
        final int[] matchIndexes = new int[min.length()];
        Arrays.fill(matchIndexes, -1);
        final boolean[] matchFlags = new boolean[max.length()];
        int matches = 0;
        for (int mi = 0; mi < min.length(); ++mi) {
            final E c1 = min.at(mi);
            for (int xi = Math.max(mi - range, 0), xn = Math.min(mi + range + 1, max.length()); xi < xn; ++xi) {
                if (!matchFlags[xi] && c1.equals(max.at(xi))) {
                    matchFlags[matchIndexes[mi] = xi] = true;
                    ++matches;
                    break;
                }
            }
        }
        final Object[] ms1 = new Object[matches];
        final Object[] ms2 = new Object[matches];
        int i = 0;
        int si = 0;
        while (i < min.length()) {
            if (matchIndexes[i] != -1) {
                ms1[si] = min.at(i);
                ++si;
            }
            ++i;
        }
        i = 0;
        si = 0;
        while (i < max.length()) {
            if (matchFlags[i]) {
                ms2[si] = max.at(i);
                ++si;
            }
            ++i;
        }
        int halfTranspositions = 0;
        for (int mi2 = 0; mi2 < ms1.length; ++mi2) {
            if (!ms1[mi2].equals(ms2[mi2])) {
                ++halfTranspositions;
            }
        }
        int prefix = 0;
        for (int mi3 = 0; mi3 < Math.min(4, min.length()) && first.at(mi3).equals(second.at(mi3)); ++mi3) {
            ++prefix;
        }
        return new int[] { matches, halfTranspositions, prefix };
    }
    
    @Override
    public Double apply(final CharSequence left, final CharSequence right) {
        return this.apply(SimilarityInput.input(left), SimilarityInput.input(right));
    }
    
    public <E> Double apply(final SimilarityInput<E> left, final SimilarityInput<E> right) {
        final double defaultScalingFactor = 0.1;
        if (left == null || right == null) {
            throw new IllegalArgumentException("CharSequences must not be null");
        }
        if (Objects.equals(left, right)) {
            return 1.0;
        }
        final int[] mtp = matches(left, right);
        final double m = mtp[0];
        if (m == 0.0) {
            return 0.0;
        }
        final double j = (m / left.length() + m / right.length() + (m - mtp[1] / 2.0) / m) / 3.0;
        return (j < 0.7) ? j : (j + 0.1 * mtp[2] * (1.0 - j));
    }
    
    static {
        INSTANCE = new JaroWinklerSimilarity();
    }
}
