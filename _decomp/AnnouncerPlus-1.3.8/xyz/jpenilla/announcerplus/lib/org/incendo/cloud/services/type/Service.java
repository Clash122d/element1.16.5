// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.type;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.ExecutionOrder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.PipelineException;
import java.util.function.Function;

@FunctionalInterface
public interface Service<Context, Result> extends Function<Context, Result>
{
    Result handle(final Context context) throws Exception;
    
    default Result apply(final Context context) {
        try {
            return this.handle(context);
        }
        catch (final Exception exception) {
            throw new PipelineException(exception);
        }
    }
    
    default ExecutionOrder order() {
        return null;
    }
}
