// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.parser;

import com.mojang.brigadier.suggestion.Suggestions;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.suggestion.TooltipSuggestion;
import java.util.ArrayList;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.brigadier.RedirectModifier;
import java.util.List;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.Command;
import java.util.Map;
import com.mojang.brigadier.context.StringRange;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestion;
import java.util.concurrent.CompletableFuture;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.apiguardian.api.API;
import java.util.Objects;
import com.mojang.brigadier.arguments.ArgumentType;
import java.util.function.Supplier;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

public class WrappedBrigadierParser<C, T> implements ArgumentParser<C, T>, SuggestionProvider<C>
{
    public static final String COMMAND_CONTEXT_BRIGADIER_NATIVE_SENDER = "_cloud_brigadier_native_sender";
    private final Supplier<ArgumentType<T>> nativeType;
    private final ParseFunction<T> parse;
    
    public WrappedBrigadierParser(final ArgumentType<T> argumentType) {
        this(() -> argumentType);
    }
    
    public WrappedBrigadierParser(final Supplier<ArgumentType<T>> argumentTypeSupplier) {
        this(argumentTypeSupplier, null);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public WrappedBrigadierParser(final Supplier<ArgumentType<T>> argumentTypeSupplier, final ParseFunction<T> parse) {
        Objects.requireNonNull(argumentTypeSupplier, "brigadierType");
        this.nativeType = argumentTypeSupplier;
        this.parse = parse;
    }
    
    public final ArgumentType<T> nativeArgumentType() {
        return this.nativeType.get();
    }
    
    @Override
    public final ArgumentParseResult<T> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        final StringReader reader = CloudStringReader.of(commandInput);
        try {
            final T result = (T)((this.parse != null) ? this.parse.apply(this.nativeType.get(), reader) : this.nativeType.get().parse(reader));
            return ArgumentParseResult.success(result);
        }
        catch (final CommandSyntaxException ex) {
            return ArgumentParseResult.failure((Throwable)ex);
        }
    }
    
    @Override
    public final CompletableFuture<Iterable<Suggestion>> suggestionsFuture(final CommandContext<C> commandContext, final CommandInput input) {
        final com.mojang.brigadier.context.CommandContext<Object> reverseMappedContext = (com.mojang.brigadier.context.CommandContext<Object>)new com.mojang.brigadier.context.CommandContext((Object)commandContext.getOrDefault("_cloud_brigadier_native_sender", commandContext.sender()), input.input(), (Map)Collections.emptyMap(), (Command)null, (CommandNode)null, (List)Collections.emptyList(), StringRange.at(input.cursor()), (com.mojang.brigadier.context.CommandContext)null, (RedirectModifier)null, false);
        return this.nativeType.get().listSuggestions((com.mojang.brigadier.context.CommandContext)reverseMappedContext, new SuggestionsBuilder(input.input(), input.cursor())).thenApply(suggestions -> {
            final List<Suggestion> cloud = new ArrayList<Suggestion>();
            suggestions.getList().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final com.mojang.brigadier.suggestion.Suggestion suggestion = iterator.next();
                final String beforeSuggestion = input.input().substring(input.cursor(), suggestion.getRange().getStart());
                final String afterSuggestion = input.input().substring(suggestion.getRange().getEnd());
                if (beforeSuggestion.isEmpty() && afterSuggestion.isEmpty()) {
                    cloud.add(TooltipSuggestion.suggestion(suggestion.getText(), suggestion.getTooltip()));
                }
                else {
                    cloud.add(TooltipSuggestion.suggestion(beforeSuggestion + suggestion.getText() + afterSuggestion, suggestion.getTooltip()));
                }
            }
            return cloud;
        });
    }
    
    @API(status = API.Status.STABLE, since = "1.8.0")
    @FunctionalInterface
    public interface ParseFunction<T>
    {
        T apply(final ArgumentType<T> type, final StringReader reader) throws CommandSyntaxException;
    }
}
