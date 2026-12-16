// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.suggestion;

public class SuggesterResult
{
    private final UniformSuggestionStack suggestions;
    private final boolean success;
    
    public SuggesterResult(final UniformSuggestionStack suggestions, final boolean success) {
        this.suggestions = suggestions;
        this.success = success;
    }
    
    public UniformSuggestionStack getSuggestions() {
        return this.suggestions;
    }
    
    public boolean isSuccess() {
        return this.success;
    }
    
    public boolean isFailure() {
        return !this.success;
    }
}
