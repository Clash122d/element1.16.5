// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion;

import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface Suggestion
{
    default Suggestion suggestion(final String suggestion) {
        return new SimpleSuggestion(suggestion);
    }
    
    String suggestion();
    
    Suggestion withSuggestion(final String suggestion);
}
