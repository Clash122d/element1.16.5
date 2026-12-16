// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.HelpRenderer;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.HelpQuery;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface HelpQueryResult<C>
{
    HelpQuery<C> query();
    
    default void render(final HelpRenderer<C> renderer) {
        renderer.render(this);
    }
}
