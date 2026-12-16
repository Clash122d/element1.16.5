// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.aggregate;

import java.util.concurrent.CompletableFuture;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Pair;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.TypedCommandComponent;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;

public final class AggregateParserPairBuilder<C, U, V, O>
{
    private final Mapper<C, U, V, O> mapper;
    private final TypeToken<O> outType;
    private final TypedCommandComponent<C, U> first;
    private final TypedCommandComponent<C, V> second;
    
    public static <C, U, V> Mapper<C, U, V, Pair<U, V>> defaultMapper() {
        return (ctx, u, v) -> ArgumentParseResult.successFuture(Pair.of(u, v));
    }
    
    public AggregateParserPairBuilder(final TypedCommandComponent<C, U> first, final TypedCommandComponent<C, V> second, final Mapper<C, U, V, O> mapper, final TypeToken<O> outType) {
        this.mapper = mapper;
        this.outType = outType;
        this.first = first;
        this.second = second;
    }
    
    public <O1> AggregateParserPairBuilder<C, U, V, O1> withMapper(final TypeToken<O1> outType, final Mapper<C, U, V, O1> mapper) {
        return new AggregateParserPairBuilder<C, U, V, O1>(this.first, this.second, mapper, outType);
    }
    
    public <O1> AggregateParserPairBuilder<C, U, V, O1> withDirectMapper(final TypeToken<O1> outType, final Mapper.DirectSuccessMapper<C, U, V, O1> mapper) {
        return this.withMapper(outType, mapper);
    }
    
    public AggregateParser<C, O> build() {
        return new AggregateParserBuilder<C>((List<? extends CommandComponent<C>>)Arrays.asList(this.first, this.second)).withMapper(this.outType, (commandContext, aggregateContext) -> {
            final U firstResult = (U)aggregateContext.get(this.first.name());
            final V secondResult = (V)aggregateContext.get(this.second.name());
            return (CompletableFuture<ArgumentParseResult<Object>>)this.mapper.map(commandContext, firstResult, secondResult);
        }).build();
    }
    
    public static <C, U, V, O> Mapper<C, U, V, O> directMapper(final Mapper.DirectSuccessMapper<C, U, V, O> mapper) {
        return Objects.requireNonNull(mapper, "mapper");
    }
    
    public interface Mapper<C, U, V, O>
    {
        CompletableFuture<ArgumentParseResult<O>> map(final CommandContext<C> commandContext, final U firstResult, final V secondResult);
        
        public interface DirectSuccessMapper<C, U, V, O> extends Mapper<C, U, V, O>
        {
            O mapSuccess(final CommandContext<C> commandContext, final U firstResult, final V secondResult);
            
            default CompletableFuture<ArgumentParseResult<O>> map(final CommandContext<C> commandContext, final U firstResult, final V secondResult) {
                return ArgumentParseResult.successFuture(this.mapSuccess(commandContext, firstResult, secondResult));
            }
        }
    }
}
