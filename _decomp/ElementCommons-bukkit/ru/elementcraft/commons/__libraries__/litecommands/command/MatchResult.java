// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command;

import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Optional;
import org.jetbrains.annotations.Nullable;
import java.util.List;

public class MatchResult
{
    private final boolean matched;
    private final List<Object> results;
    @Nullable
    private final Object noMatchedResult;
    private final int consumed;
    
    private MatchResult(final boolean matched, final List<Object> results, @Nullable final Object noMatchedResult, final int consumed) {
        this.matched = matched;
        this.results = results;
        this.noMatchedResult = noMatchedResult;
        this.consumed = consumed;
    }
    
    public boolean isMatched() {
        return this.matched;
    }
    
    public boolean isNotMatched() {
        return !this.matched;
    }
    
    public List<Object> getResults() {
        return this.results;
    }
    
    public Optional<Object> getNoMatchedResult() {
        return Optional.ofNullable(this.noMatchedResult);
    }
    
    public int getConsumed() {
        return this.consumed;
    }
    
    public static MatchResult matched(final List<Object> results, final int consumed) {
        return new MatchResult(true, new ArrayList<Object>(results), null, consumed);
    }
    
    public static MatchResult matched(final Object result, final int consumed) {
        return new MatchResult(true, Collections.singletonList(result), null, consumed);
    }
    
    public static MatchResult matchedSingle(final Object result) {
        return new MatchResult(true, Collections.singletonList(result), null, 1);
    }
    
    public static MatchResult notMatched() {
        return new MatchResult(false, Collections.emptyList(), null, 0);
    }
    
    public static MatchResult notMatched(final Object noMatchedResult) {
        return new MatchResult(false, Collections.emptyList(), noMatchedResult, 0);
    }
}
