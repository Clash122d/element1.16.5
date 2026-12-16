// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help;

import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public interface HelpQuery<C>
{
    default <C> HelpQuery<C> of(final C sender, final String query) {
        return HelpQueryImpl.of(sender, query);
    }
    
    C sender();
    
    String query();
}
