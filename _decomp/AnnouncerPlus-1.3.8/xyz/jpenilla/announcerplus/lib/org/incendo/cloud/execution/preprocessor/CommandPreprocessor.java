// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor;

import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.type.ConsumerService;

@API(status = API.Status.STABLE)
public interface CommandPreprocessor<C> extends ConsumerService<CommandPreprocessingContext<C>>
{
}
