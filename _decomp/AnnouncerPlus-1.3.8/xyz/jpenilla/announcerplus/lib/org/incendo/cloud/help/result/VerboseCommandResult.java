// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.HelpQuery;
import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public interface VerboseCommandResult<C> extends HelpQueryResult<C>
{
    default <C> VerboseCommandResult<C> of(final HelpQuery<C> query, final CommandEntry<C> entry) {
        return VerboseCommandResultImpl.of(query, entry);
    }
    
    HelpQuery<C> query();
    
    CommandEntry<C> entry();
}
