// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.comparators;

import java.util.function.BiPredicate;
import java.util.function.Function;

record Similarity<T, E>(Function<T, E> extractor, BiPredicate<E, E> predicate) {
    public boolean isSimilar(final T one, final T two) {
        if (one == two) {
            return true;
        }
        if (one == null || two == null) {
            return false;
        }
        final E oneE = this.extractor.apply(one);
        final E twoE = this.extractor.apply(two);
        return oneE == twoE || (oneE != null && twoE != null && this.predicate.test(oneE, twoE));
    }
}
