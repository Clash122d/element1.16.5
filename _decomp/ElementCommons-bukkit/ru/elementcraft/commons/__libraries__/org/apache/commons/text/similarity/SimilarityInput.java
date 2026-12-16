// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.similarity;

import java.util.Objects;

public interface SimilarityInput<E>
{
    default SimilarityInput<Character> input(final CharSequence cs) {
        return new SimilarityCharacterInput(cs);
    }
    
    default <T> SimilarityInput<T> input(final Object input) {
        if (input instanceof SimilarityInput) {
            return (SimilarityInput)input;
        }
        if (input instanceof CharSequence) {
            return (SimilarityInput<T>)input((CharSequence)input);
        }
        throw new IllegalArgumentException(Objects.requireNonNull(input, "input").getClass().getName());
    }
    
    E at(final int p0);
    
    int length();
}
