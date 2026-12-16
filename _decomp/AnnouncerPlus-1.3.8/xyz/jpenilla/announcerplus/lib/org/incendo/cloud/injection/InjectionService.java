// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.injection;

import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.type.Service;

@FunctionalInterface
@API(status = API.Status.STABLE)
public interface InjectionService<C> extends Service<InjectionRequest<C>, Object>
{
}
