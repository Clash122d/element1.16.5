// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result;

import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.HelpQuery;
import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public interface MultipleCommandResult<C> extends HelpQueryResult<C>
{
    default <C> MultipleCommandResult<C> of(final HelpQuery<C> query, final String longestPath, final List<String> childSuggestions) {
        return MultipleCommandResultImpl.of(query, longestPath, childSuggestions);
    }
    
    HelpQuery<C> query();
    
    String longestPath();
    
    List<String> childSuggestions();
}
