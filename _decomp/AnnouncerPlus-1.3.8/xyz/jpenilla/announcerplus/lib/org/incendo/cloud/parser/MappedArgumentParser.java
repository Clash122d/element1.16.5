// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser;

import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface MappedArgumentParser<C, I, O> extends ArgumentParser<C, O>
{
    ArgumentParser<C, I> baseParser();
    
    @FunctionalInterface
    public interface Mapper<C, I, O>
    {
        CompletableFuture<ArgumentParseResult<O>> map(final CommandContext<C> context, final ArgumentParseResult<I> input);
    }
}
