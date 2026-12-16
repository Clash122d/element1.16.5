// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion;

import java.util.Objects;

final class SimpleSuggestion implements Suggestion
{
    private final String suggestion;
    
    SimpleSuggestion(final String suggestion) {
        this.suggestion = suggestion;
    }
    
    @Override
    public String suggestion() {
        return this.suggestion;
    }
    
    @Override
    public Suggestion withSuggestion(final String suggestion) {
        return new SimpleSuggestion(suggestion);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SimpleSuggestion that = (SimpleSuggestion)o;
        return Objects.equals(this.suggestion, that.suggestion);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.suggestion);
    }
    
    @Override
    public String toString() {
        return this.suggestion;
    }
}
