// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser;

import java.util.concurrent.CompletionStage;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL)
public final class MappedArgumentParserImpl<C, I, O> implements MappedArgumentParser<C, I, O>, ArgumentParser.FutureArgumentParser<C, O>
{
    private final ArgumentParser<C, I> base;
    private final Mapper<C, I, O> mapper;
    
    MappedArgumentParserImpl(final ArgumentParser<C, I> base, final Mapper<C, I, O> mapper) {
        this.base = base;
        this.mapper = mapper;
    }
    
    @Override
    public ArgumentParser<C, I> baseParser() {
        return this.base;
    }
    
    @Override
    public CompletableFuture<ArgumentParseResult<O>> parseFuture(final CommandContext<C> commandContext, final CommandInput commandInput) {
        return this.base.parseFuture(commandContext, commandInput).thenCompose(result -> this.mapper.map(commandContext, result));
    }
    
    @Override
    public SuggestionProvider<C> suggestionProvider() {
        return this.base.suggestionProvider();
    }
    
    @Override
    public <O1> ArgumentParser.FutureArgumentParser<C, O1> flatMap(final Mapper<C, O, O1> mapper) {
        Objects.requireNonNull(mapper, "mapper");
        return new MappedArgumentParserImpl<C, Object, O1>(this.base, (ctx, orig) -> this.mapper.map(ctx, orig).thenCompose(mapped -> mapper.map(ctx, mapped)));
    }
    
    @Override
    public int hashCode() {
        return 31 + this.base.hashCode() + 7 * this.mapper.hashCode();
    }
    
    @Override
    public boolean equals(final Object other) {
        if (!(other instanceof MappedArgumentParserImpl)) {
            return false;
        }
        final MappedArgumentParserImpl<?, ?, ?> that = (MappedArgumentParserImpl<?, ?, ?>)other;
        return this.base.equals(that.base) && this.mapper.equals(that.mapper);
    }
    
    @Override
    public String toString() {
        return "MappedArgumentParserImpl{base=" + this.base + ',' + "mapper=" + this.mapper + '}';
    }
}
