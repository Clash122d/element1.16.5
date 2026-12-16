// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.converter;

import java.util.List;
import org.enginehub.piston.inject.InjectedValueAccess;

@FunctionalInterface
public interface SuggestionProvider
{
    List<String> getSuggestions(final String p0, final InjectedValueAccess p1);
}
