// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.similarity;

public interface SimilarityScore<R> extends ObjectSimilarityScore<CharSequence, R>
{
    R apply(final CharSequence p0, final CharSequence p1);
}
