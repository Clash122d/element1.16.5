// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion;

import java.util.Objects;
import org.apiguardian.api.API;

@FunctionalInterface
@API(status = API.Status.STABLE)
public interface SuggestionMapper<S extends Suggestion>
{
    default SuggestionMapper<Suggestion> identity() {
        return suggestion -> suggestion;
    }
    
    S map(final Suggestion suggestion);
    
    default <S1 extends Suggestion> SuggestionMapper<S1> then(final SuggestionMapper<S1> mapper) {
        Objects.requireNonNull(mapper, "mapper");
        return (SuggestionMapper<S1>)(suggestion -> mapper.map(this.map(suggestion)));
    }
}
