// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier;

import org.apiguardian.api.API;

@API(status = API.Status.STABLE, since = "2.0.0")
public interface BrigadierManagerHolder<C, S>
{
    @API(status = API.Status.STABLE, since = "2.0.0")
    boolean hasBrigadierManager();
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    CloudBrigadierManager<C, ? extends S> brigadierManager();
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static final class BrigadierManagerNotPresent extends RuntimeException
    {
        public BrigadierManagerNotPresent(final String message) {
            super(message);
        }
    }
}
