// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.type;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.Objects;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.ChunkedRequestContext;

public interface PartialResultService<Context, Result, Chunked extends ChunkedRequestContext<Context, Result>> extends Service<Chunked, Map<Context, Result>>
{
    default Map<Context, Result> handle(final Chunked context) {
        if (!context.isCompleted()) {
            final Map<Context, Result> handleRequests = this.handleRequests(((ChunkedRequestContext<Context, Result>)context).remaining());
            Objects.requireNonNull(context);
            handleRequests.forEach(context::storeResult);
        }
        if (context.isCompleted()) {
            return context.availableResults();
        }
        return null;
    }
    
    Map<Context, Result> handleRequests(final List<Context> requests);
}
