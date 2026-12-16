// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.aggregate;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.StandardCaptionKeys;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.parsing.ParserException;
import java.util.concurrent.CompletionStage;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Triplet;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeFactory;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.GenericTypeReflector;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Pair;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

@API(status = API.Status.STABLE)
public interface AggregateParser<C, O> extends ArgumentParser.FutureArgumentParser<C, O>, ParserDescriptor<C, O>
{
    default <C> AggregateParserBuilder<C> builder() {
        return new AggregateParserBuilder<C>();
    }
    
    default <C, U, V> AggregateParserPairBuilder<C, U, V, Pair<U, V>> pairBuilder(final String firstName, final ParserDescriptor<C, U> firstParser, final String secondName, final ParserDescriptor<C, V> secondParser) {
        return new AggregateParserPairBuilder<C, U, V, Pair<U, V>>(CommandComponent.builder(firstName, (ParserDescriptor<? super C, U>)firstParser).build(), CommandComponent.builder(secondName, (ParserDescriptor<? super C, V>)secondParser).build(), AggregateParserPairBuilder.defaultMapper(), (TypeToken<Pair<U, V>>)TypeToken.get(TypeFactory.parameterizedClass(Pair.class, GenericTypeReflector.box(firstParser.valueType().getType()), GenericTypeReflector.box(secondParser.valueType().getType()))));
    }
    
    default <C, U, V, Z> AggregateParserTripletBuilder<C, U, V, Z, Triplet<U, V, Z>> tripletBuilder(final String firstName, final ParserDescriptor<C, U> firstParser, final String secondName, final ParserDescriptor<C, V> secondParser, final String thirdName, final ParserDescriptor<C, Z> thirdParser) {
        return new AggregateParserTripletBuilder<C, U, V, Z, Triplet<U, V, Z>>(CommandComponent.builder(firstName, (ParserDescriptor<? super C, U>)firstParser).build(), CommandComponent.builder(secondName, (ParserDescriptor<? super C, V>)secondParser).build(), CommandComponent.builder(thirdName, (ParserDescriptor<? super C, Z>)thirdParser).build(), AggregateParserTripletBuilder.defaultMapper(), (TypeToken<Triplet<U, V, Z>>)TypeToken.get(TypeFactory.parameterizedClass(Triplet.class, GenericTypeReflector.box(firstParser.valueType().getType()), GenericTypeReflector.box(secondParser.valueType().getType()), GenericTypeReflector.box(thirdParser.valueType().getType()))));
    }
    
    List<CommandComponent<C>> components();
    
    AggregateResultMapper<C, O> mapper();
    
    default CompletableFuture<ArgumentParseResult<O>> parseFuture(final CommandContext<C> commandContext, final CommandInput commandInput) {
        final AggregateParsingContext<C> aggregateParsingContext = AggregateParsingContext.argumentContext((AggregateParser<C, ?>)this);
        CompletableFuture<ArgumentParseResult<Object>> future = CompletableFuture.completedFuture((ArgumentParseResult<Object>)null);
        for (final CommandComponent<C> component : this.components()) {
            future = future.thenCompose(result -> {
                if (result != null && result.failure().isPresent()) {
                    return ArgumentParseResult.failureFuture((Throwable)result.failure().get());
                }
                else {
                    commandInput.skipWhitespace(1);
                    if (commandInput.isEmpty()) {
                        return ArgumentParseResult.failureFuture(new AggregateParseException(commandContext, component));
                    }
                    else {
                        return component.parser().parseFuture(commandContext, commandInput).thenApply(value -> {
                            if (value.parsedValue().isPresent()) {
                                final CloudKey key = CloudKey.of(component.name(), component.valueType());
                                aggregateParsingContext.store(key, value.parsedValue().get());
                            }
                            else if (value.failure().isPresent()) {
                                return ArgumentParseResult.failure(new AggregateParseException(commandContext, "", component, (Throwable)value.failure().get()));
                            }
                            return value;
                        });
                    }
                }
            });
        }
        return future.thenCompose(result -> {
            if (result != null && result.failure().isPresent()) {
                return result.asFuture();
            }
            else {
                return this.mapper().map(commandContext, aggregateParsingContext);
            }
        });
    }
    
    default SuggestionProvider<C> suggestionProvider() {
        return new AggregateSuggestionProvider<C>(this);
    }
    
    default ArgumentParser<C, O> parser() {
        return this;
    }
    
    @API(status = API.Status.STABLE)
    public static final class AggregateParseException extends ParserException
    {
        private AggregateParseException(final CommandContext<?> context, final String input, final CommandComponent<?> component, final Throwable cause) {
            super(cause, AggregateParser.class, context, StandardCaptionKeys.ARGUMENT_PARSE_FAILURE_AGGREGATE_COMPONENT_FAILURE, new CaptionVariable[] { CaptionVariable.of("input", input), CaptionVariable.of("component", component.name()), CaptionVariable.of("failure", cause.getMessage()) });
        }
        
        private AggregateParseException(final CommandContext<?> context, final CommandComponent<?> component) {
            super(AggregateParser.class, context, StandardCaptionKeys.ARGUMENT_PARSE_FAILURE_AGGREGATE_MISSING_INPUT, new CaptionVariable[] { CaptionVariable.of("component", component.name()) });
        }
    }
}
