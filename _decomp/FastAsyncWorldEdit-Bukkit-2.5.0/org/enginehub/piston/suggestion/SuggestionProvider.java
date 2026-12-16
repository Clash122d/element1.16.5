// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.suggestion;

import com.google.common.collect.ImmutableSet;
import org.enginehub.piston.CommandParseResult;
import java.util.List;

public interface SuggestionProvider
{
    ImmutableSet<Suggestion> provideSuggestions(final List<String> p0, final CommandParseResult p1);
}
