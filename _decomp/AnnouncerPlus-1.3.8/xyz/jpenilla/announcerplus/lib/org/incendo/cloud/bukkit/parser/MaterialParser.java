// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.BukkitCaptionKeys;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.parsing.ParserException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestion;
import java.util.Locale;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.BlockingSuggestionProvider;
import org.bukkit.Material;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

public final class MaterialParser<C> implements ArgumentParser<C, Material>, BlockingSuggestionProvider<C>
{
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, Material> materialParser() {
        return ParserDescriptor.of((ArgumentParser<C, Material>)new MaterialParser<C>(), Material.class);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> CommandComponent.Builder<C, Material> materialComponent() {
        return CommandComponent.builder().parser(materialParser());
    }
    
    @Override
    public ArgumentParseResult<Material> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        final String input = commandInput.readString();
        try {
            final Material material = Material.valueOf(input.toUpperCase(Locale.ROOT));
            return ArgumentParseResult.success(material);
        }
        catch (final IllegalArgumentException exception) {
            return ArgumentParseResult.failure(new MaterialParseException(input, commandContext));
        }
    }
    
    @Override
    public Iterable<Suggestion> suggestions(final CommandContext<C> commandContext, final CommandInput input) {
        return Arrays.stream(Material.values()).map((Function<? super Material, ?>)Enum::name).map((Function<? super Object, ?>)String::toLowerCase).map((Function<? super Object, ?>)Suggestion::suggestion).collect((Collector<? super Object, ?, Iterable<Suggestion>>)Collectors.toList());
    }
    
    public static final class MaterialParseException extends ParserException
    {
        private final String input;
        
        public MaterialParseException(final String input, final CommandContext<?> context) {
            super(MaterialParser.class, context, BukkitCaptionKeys.ARGUMENT_PARSE_FAILURE_MATERIAL, new CaptionVariable[] { CaptionVariable.of("input", input) });
            this.input = input;
        }
        
        public String input() {
            return this.input;
        }
    }
}
