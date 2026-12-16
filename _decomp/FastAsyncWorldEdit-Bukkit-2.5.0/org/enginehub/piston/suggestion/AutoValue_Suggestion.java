// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.suggestion;

final class AutoValue_Suggestion extends Suggestion
{
    private final String suggestion;
    private final int replacedArgument;
    
    private AutoValue_Suggestion(final String suggestion, final int replacedArgument) {
        this.suggestion = suggestion;
        this.replacedArgument = replacedArgument;
    }
    
    @Override
    public String getSuggestion() {
        return this.suggestion;
    }
    
    @Override
    public int getReplacedArgument() {
        return this.replacedArgument;
    }
    
    @Override
    public String toString() {
        return "Suggestion{suggestion=" + this.suggestion + ", replacedArgument=" + this.replacedArgument + "}";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof Suggestion) {
            final Suggestion that = (Suggestion)o;
            return this.suggestion.equals(that.getSuggestion()) && this.replacedArgument == that.getReplacedArgument();
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int h$ = 1;
        h$ *= 1000003;
        h$ ^= this.suggestion.hashCode();
        h$ *= 1000003;
        h$ ^= this.replacedArgument;
        return h$;
    }
    
    @Override
    public Suggestion.Builder toBuilder() {
        return new Builder((Suggestion)this);
    }
    
    static final class Builder implements Suggestion.Builder
    {
        private String suggestion;
        private Integer replacedArgument;
        
        Builder() {
        }
        
        private Builder(final Suggestion source) {
            this.suggestion = source.getSuggestion();
            this.replacedArgument = source.getReplacedArgument();
        }
        
        @Override
        public Suggestion.Builder suggestion(final String suggestion) {
            if (suggestion == null) {
                throw new NullPointerException("Null suggestion");
            }
            this.suggestion = suggestion;
            return this;
        }
        
        @Override
        public Suggestion.Builder replacedArgument(final int replacedArgument) {
            this.replacedArgument = replacedArgument;
            return this;
        }
        
        @Override
        public Suggestion build() {
            String missing = "";
            if (this.suggestion == null) {
                missing += " suggestion";
            }
            if (this.replacedArgument == null) {
                missing += " replacedArgument";
            }
            if (!missing.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + missing);
            }
            return new AutoValue_Suggestion(this.suggestion, this.replacedArgument, null);
        }
    }
}
