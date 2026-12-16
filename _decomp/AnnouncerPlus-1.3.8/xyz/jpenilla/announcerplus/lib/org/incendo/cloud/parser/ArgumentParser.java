// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.EitherParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.Either;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import java.util.function.BiFunction;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProviderHolder;

@FunctionalInterface
@API(status = API.Status.STABLE)
public interface ArgumentParser<C, T> extends SuggestionProviderHolder<C>
{
    ArgumentParseResult<T> parse(final CommandContext<C> commandContext, final CommandInput commandInput);
    
    @API(status = API.Status.STABLE)
    default CompletableFuture<ArgumentParseResult<T>> parseFuture(final CommandContext<C> commandContext, final CommandInput commandInput) {
        return CompletableFuture.completedFuture(this.parse(commandContext, commandInput));
    }
    
    @API(status = API.Status.STABLE)
    default <O> FutureArgumentParser<C, O> flatMap(final MappedArgumentParser.Mapper<C, T, O> mapper) {
        return new MappedArgumentParserImpl<C, Object, O>(this, Objects.requireNonNull(mapper, "mapper"));
    }
    
    @API(status = API.Status.STABLE)
    default <O> FutureArgumentParser<C, O> flatMapSuccess(final BiFunction<CommandContext<C>, T, CompletableFuture<ArgumentParseResult<O>>> mapper) {
        Objects.requireNonNull(mapper, "mapper");
        return this.flatMap((ctx, result) -> result.flatMapSuccessFuture(value -> mapper.apply(ctx, value)));
    }
    
    @API(status = API.Status.STABLE)
    default <O> FutureArgumentParser<C, O> mapSuccess(final BiFunction<CommandContext<C>, T, CompletableFuture<O>> mapper) {
        Objects.requireNonNull(mapper, "mapper");
        return this.flatMap((ctx, result) -> result.mapSuccessFuture(value -> mapper.apply(ctx, value)));
    }
    
    default SuggestionProvider<C> suggestionProvider() {
        if (this instanceof SuggestionProvider) {
            return (SuggestionProvider)this;
        }
        return SuggestionProvider.noSuggestions();
    }
    
    default <C, U, V> ParserDescriptor<C, Either<U, V>> firstOf(final ParserDescriptor<C, U> primary, final ParserDescriptor<C, V> fallback) {
        return EitherParser.eitherParser(primary, fallback);
    }
    
    @FunctionalInterface
    @API(status = API.Status.STABLE)
    public interface FutureArgumentParser<C, T> extends ArgumentParser<C, T>
    {
        default ArgumentParseResult<T> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
            throw new UnsupportedOperationException("parse should not be called on a FutureArgumentParser. Call parseFuture instead.");
        }
        
        CompletableFuture<ArgumentParseResult<T>> parseFuture(final CommandContext<C> commandContext, final CommandInput commandInput);
    }
}
