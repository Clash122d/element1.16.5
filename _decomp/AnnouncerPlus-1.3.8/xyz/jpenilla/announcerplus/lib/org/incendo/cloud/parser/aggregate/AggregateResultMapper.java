// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.aggregate;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface AggregateResultMapper<C, O>
{
    CompletableFuture<ArgumentParseResult<O>> map(final CommandContext<C> commandContext, final AggregateParsingContext<C> context);
    
    @API(status = API.Status.STABLE)
    public interface DirectSuccessMapper<C, O> extends AggregateResultMapper<C, O>
    {
        O mapSuccess(final CommandContext<C> commandContext, final AggregateParsingContext<C> context);
        
        default CompletableFuture<ArgumentParseResult<O>> map(final CommandContext<C> commandContext, final AggregateParsingContext<C> context) {
            return ArgumentParseResult.successFuture(this.mapSuccess(commandContext, context));
        }
    }
}
