// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.similarity;

import java.util.function.BiFunction;

public interface ObjectSimilarityScore<T, R> extends BiFunction<T, T, R>
{
    R apply(final T p0, final T p1);
}
