// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result;

import java.util.Iterator;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.HelpQuery;
import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public interface IndexCommandResult<C> extends HelpQueryResult<C>, Iterable<CommandEntry<C>>
{
    default <C> IndexCommandResult<C> of(final HelpQuery<C> query, final List<CommandEntry<C>> entries) {
        return IndexCommandResultImpl.of(query, entries);
    }
    
    HelpQuery<C> query();
    
    List<CommandEntry<C>> entries();
    
    @Value.Parameter(false)
    default boolean isEmpty() {
        return this.entries().isEmpty();
    }
    
    @Value.Parameter(false)
    default Iterator<CommandEntry<C>> iterator() {
        return this.entries().iterator();
    }
}
