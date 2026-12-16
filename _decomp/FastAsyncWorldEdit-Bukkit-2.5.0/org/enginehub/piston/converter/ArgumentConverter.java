// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.converter;

import java.util.Collections;
import java.util.List;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.util.formatting.text.Component;

public interface ArgumentConverter<T> extends Converter<T>, SuggestionProvider
{
    Component describeAcceptableArguments();
    
    default List<String> getSuggestions(final String input, final InjectedValueAccess context) {
        return Collections.emptyList();
    }
}
