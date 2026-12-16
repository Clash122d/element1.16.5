// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result.IndexCommandResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result.HelpQueryResult;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface HelpHandler<C>
{
    HelpQueryResult<C> query(final HelpQuery<C> query);
    
    default IndexCommandResult<C> queryRootIndex(final C sender) {
        return (IndexCommandResult)this.query(HelpQuery.of(sender, ""));
    }
}
