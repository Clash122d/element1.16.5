// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard;

import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.GenericTypeReflector;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.StandardCaptionKeys;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.parsing.ParserException;
import java.util.concurrent.CompletionStage;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import java.util.List;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestion;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeFactory;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.Either;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

@API(status = API.Status.STABLE)
public final class EitherParser<C, U, V> implements ArgumentParser.FutureArgumentParser<C, Either<U, V>>, SuggestionProvider<C>
{
    private final ParserDescriptor<C, U> primary;
    private final ParserDescriptor<C, V> fallback;
    
    public static <C, U, V> ParserDescriptor<C, Either<U, V>> eitherParser(final ParserDescriptor<C, U> primary, final ParserDescriptor<C, V> fallback) {
        return ParserDescriptor.of((ArgumentParser<C, Either<U, V>>)new EitherParser<C, U, V>(primary, fallback), TypeToken.get(TypeFactory.parameterizedClass(Either.class, primary.valueType().getType(), fallback.valueType().getType())));
    }
    
    public EitherParser(final ParserDescriptor<C, U> primary, final ParserDescriptor<C, V> fallback) {
        this.primary = Objects.requireNonNull(primary, "primary");
        this.fallback = Objects.requireNonNull(fallback, "fallback");
    }
    
    public ParserDescriptor<C, U> primary() {
        return this.primary;
    }
    
    public ParserDescriptor<C, V> fallback() {
        return this.fallback;
    }
    
    @Override
    public CompletableFuture<ArgumentParseResult<Either<U, V>>> parseFuture(final CommandContext<C> commandContext, final CommandInput commandInput) {
        final String input = commandInput.peekString();
        final int originalCursor = commandInput.cursor();
        return this.primary.parser().parseFuture(commandContext, commandInput).thenCompose(primaryResult -> {
            if (primaryResult.parsedValue().isPresent()) {
                return ArgumentParseResult.successFuture(Either.ofPrimary((Object)primaryResult.parsedValue().get()));
            }
            else {
                commandInput.cursor(originalCursor);
                return this.fallback.parser().parseFuture(commandContext, commandInput).thenApply(fallbackResult -> {
                    if (fallbackResult.parsedValue().isPresent()) {
                        return ArgumentParseResult.success(Either.ofFallback((Object)fallbackResult.parsedValue().get()));
                    }
                    else {
                        return ArgumentParseResult.failure(new EitherParseException((Throwable)primaryResult.failure().get(), (Throwable)fallbackResult.failure().get(), (TypeToken)this.primary.valueType(), (TypeToken)this.fallback.valueType(), commandContext, input));
                    }
                });
            }
        });
    }
    
    @Override
    public CompletableFuture<? extends Iterable<? extends Suggestion>> suggestionsFuture(final CommandContext<C> context, final CommandInput input) {
        if (!(this.primary.parser() instanceof SuggestionProvider)) {
            if (!(this.fallback.parser() instanceof SuggestionProvider)) {
                return CompletableFuture.completedFuture(Collections.emptyList());
            }
            return ((SuggestionProvider)this.fallback.parser()).suggestionsFuture(context, input);
        }
        else {
            if (!(this.fallback.parser() instanceof SuggestionProvider)) {
                return ((SuggestionProvider)this.primary.parser()).suggestionsFuture(context, input);
            }
            final CompletableFuture<Iterable<Suggestion>>[] suggestionFutures = { ((SuggestionProvider)this.primary.parser()).suggestionsFuture(context, input.copy()), ((SuggestionProvider)this.fallback.parser()).suggestionsFuture(context, input) };
            return CompletableFuture.allOf((CompletableFuture<?>[])suggestionFutures).thenApply(ignored -> Stream.concat((Stream<?>)StreamSupport.stream(suggestionFutures[0].getNow(Collections.emptyList()).spliterator(), false), (Stream<?>)StreamSupport.stream(suggestionFutures[1].getNow(Collections.emptyList()).spliterator(), false)).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        }
    }
    
    public static final class EitherParseException extends ParserException
    {
        private final Throwable primaryFailure;
        private final Throwable fallbackFailure;
        private final TypeToken<?> primaryType;
        private final TypeToken<?> fallbackType;
        
        private EitherParseException(final Throwable primaryFailure, final Throwable fallbackFailure, final TypeToken<?> primaryType, final TypeToken<?> fallbackType, final CommandContext<?> context, final String input) {
            super(fallbackFailure, EitherParser.class, context, StandardCaptionKeys.ARGUMENT_PARSE_FAILURE_EITHER, new CaptionVariable[] { CaptionVariable.of("input", input), CaptionVariable.of("primary", GenericTypeReflector.erase(primaryType.getType()).getSimpleName()), CaptionVariable.of("fallback", GenericTypeReflector.erase(fallbackType.getType()).getSimpleName()) });
            this.primaryFailure = primaryFailure;
            this.fallbackFailure = fallbackFailure;
            this.primaryType = primaryType;
            this.fallbackType = fallbackType;
        }
        
        public Throwable primaryFailure() {
            return this.primaryFailure;
        }
        
        public Throwable fallbackFailure() {
            return this.fallbackFailure;
        }
        
        public TypeToken<?> primaryType() {
            return this.primaryType;
        }
        
        public TypeToken<?> fallbackType() {
            return this.fallbackType;
        }
    }
}
