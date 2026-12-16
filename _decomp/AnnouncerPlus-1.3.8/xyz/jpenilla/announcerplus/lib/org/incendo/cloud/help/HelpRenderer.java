// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result.HelpQueryResult;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface HelpRenderer<C>
{
    void render(final HelpQueryResult<C> result);
}
