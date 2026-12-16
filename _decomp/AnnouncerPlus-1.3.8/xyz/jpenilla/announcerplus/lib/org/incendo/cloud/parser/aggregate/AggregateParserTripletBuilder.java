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
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Triplet;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.TypedCommandComponent;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;

public final class AggregateParserTripletBuilder<C, U, V, Z, O>
{
    private final Mapper<C, U, V, Z, O> mapper;
    private final TypeToken<O> outType;
    private final TypedCommandComponent<C, U> first;
    private final TypedCommandComponent<C, V> second;
    private final TypedCommandComponent<C, Z> third;
    
    public static <C, U, V, Z> Mapper<C, U, V, Z, Triplet<U, V, Z>> defaultMapper() {
        return (ctx, u, v, z) -> ArgumentParseResult.successFuture(Triplet.of(u, v, z));
    }
    
    public AggregateParserTripletBuilder(final TypedCommandComponent<C, U> first, final TypedCommandComponent<C, V> second, final TypedCommandComponent<C, Z> third, final Mapper<C, U, V, Z, O> mapper, final TypeToken<O> outType) {
        this.mapper = mapper;
        this.outType = outType;
        this.first = first;
        this.second = second;
        this.third = third;
    }
    
    public <O1> AggregateParserTripletBuilder<C, U, V, Z, O1> withMapper(final TypeToken<O1> outType, final Mapper<C, U, V, Z, O1> mapper) {
        return new AggregateParserTripletBuilder<C, U, V, Z, O1>(this.first, this.second, this.third, mapper, outType);
    }
    
    public <O1> AggregateParserTripletBuilder<C, U, V, Z, O1> withDirectMapper(final TypeToken<O1> outType, final Mapper.DirectSuccessMapper<C, U, V, Z, O1> mapper) {
        return this.withMapper(outType, mapper);
    }
    
    public AggregateParser<C, O> build() {
        return new AggregateParserBuilder<C>((List<? extends CommandComponent<C>>)Arrays.asList(this.first, this.second, this.third)).withMapper(this.outType, (commandContext, aggregateContext) -> {
            final U firstResult = (U)aggregateContext.get(this.first.name());
            final V secondResult = (V)aggregateContext.get(this.second.name());
            final Z thirdResult = (Z)aggregateContext.get(this.third.name());
            return (CompletableFuture<ArgumentParseResult<Object>>)this.mapper.map(commandContext, firstResult, secondResult, thirdResult);
        }).build();
    }
    
    public static <C, U, V, Z, O> Mapper<C, U, V, Z, O> directMapper(final Mapper.DirectSuccessMapper<C, U, V, Z, O> mapper) {
        return Objects.requireNonNull(mapper, "mapper");
    }
    
    public interface Mapper<C, U, V, Z, O>
    {
        CompletableFuture<ArgumentParseResult<O>> map(final CommandContext<C> commandContext, final U firstResult, final V secondResult, final Z thirdResult);
        
        public interface DirectSuccessMapper<C, U, V, Z, O> extends Mapper<C, U, V, Z, O>
        {
            O mapSuccess(final CommandContext<C> commandContext, final U firstResult, final V secondResult, final Z thirdResult);
            
            default CompletableFuture<ArgumentParseResult<O>> map(final CommandContext<C> commandContext, final U firstResult, final V secondResult, final Z thirdResult) {
                return ArgumentParseResult.successFuture(this.mapSuccess(commandContext, firstResult, secondResult, thirdResult));
            }
        }
    }
}
