// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.similarity;

import java.util.Objects;

final class SimilarityCharacterInput implements SimilarityInput<Character>
{
    private final CharSequence cs;
    
    SimilarityCharacterInput(final CharSequence cs) {
        if (cs == null) {
            throw new IllegalArgumentException("CharSequence");
        }
        this.cs = cs;
    }
    
    @Override
    public Character at(final int index) {
        return this.cs.charAt(index);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final SimilarityCharacterInput other = (SimilarityCharacterInput)obj;
        return Objects.equals(this.cs, other.cs);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.cs);
    }
    
    @Override
    public int length() {
        return this.cs.length();
    }
    
    @Override
    public String toString() {
        return this.cs.toString();
    }
}
