// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services;

import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import java.util.function.Predicate;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.type.Service;

enum ServiceFilterHandler
{
    INSTANCE;
    
     <Context> boolean passes(final ServiceRepository.ServiceWrapper<? extends Service<Context, ?>> service, final Context context) {
        if (!service.isDefaultImplementation()) {
            for (final Predicate<Context> predicate : service.filters()) {
                try {
                    if (!predicate.test(context)) {
                        return false;
                    }
                    continue;
                }
                catch (final Exception e) {
                    throw new PipelineException(String.format("Failed to evaluate filter '%s' for '%s'", TypeToken.get(predicate.getClass()).getType().getTypeName(), service), e);
                }
            }
        }
        return true;
    }
}
