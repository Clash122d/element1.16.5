// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.suggestion;

import com.google.auto.value.AutoValue;

@AutoValue
public abstract class Suggestion
{
    public static Builder builder() {
        return new AutoValue_Suggestion.Builder();
    }
    
    Suggestion() {
    }
    
    public abstract String getSuggestion();
    
    public abstract int getReplacedArgument();
    
    public abstract Builder toBuilder();
    
    @AutoValue.Builder
    public interface Builder
    {
        Builder suggestion(final String p0);
        
        Builder replacedArgument(final int p0);
        
        Suggestion build();
    }
}
