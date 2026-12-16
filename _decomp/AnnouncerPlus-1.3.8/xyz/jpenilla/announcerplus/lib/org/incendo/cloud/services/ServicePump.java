// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.type.Service;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;

public final class ServicePump<Context>
{
    private final ServicePipeline servicePipeline;
    private final Context context;
    
    ServicePump(final ServicePipeline servicePipeline, final Context context) {
        this.servicePipeline = servicePipeline;
        this.context = context;
    }
    
    public <Result> ServiceSpigot<Context, Result> through(final TypeToken<? extends Service<Context, Result>> type) {
        return new ServiceSpigot<Context, Result>(this.servicePipeline, this.context, type);
    }
    
    public <Result> ServiceSpigot<Context, Result> through(final Class<? extends Service<Context, Result>> clazz) {
        return this.through((TypeToken<? extends Service<Context, Result>>)TypeToken.get((Class<? extends Service<Context, Result>>)clazz));
    }
}
