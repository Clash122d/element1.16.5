// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context;

import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface CommandContextFactory<C>
{
    @API(status = API.Status.STABLE)
    CommandContext<C> create(final boolean suggestions, final C sender);
}
