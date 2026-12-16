// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser;

import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.parsing.ParserException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserParameters;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.BukkitParserParameters;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import java.util.List;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.Caption;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.BukkitCaptionKeys;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.BlockingSuggestionProvider;
import org.bukkit.NamespacedKey;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

public final class NamespacedKeyParser<C> implements ArgumentParser<C, NamespacedKey>, BlockingSuggestionProvider.Strings<C>
{
    private final boolean requireExplicitNamespace;
    private final String defaultNamespace;
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, NamespacedKey> namespacedKeyParser() {
        return namespacedKeyParser(false);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, NamespacedKey> namespacedKeyParser(final boolean requireExplicitNamespace) {
        return namespacedKeyParser(requireExplicitNamespace, "minecraft");
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, NamespacedKey> namespacedKeyParser(final boolean requireExplicitNamespace, final String defaultNamespace) {
        return ParserDescriptor.of((ArgumentParser<C, NamespacedKey>)new NamespacedKeyParser<C>(requireExplicitNamespace, defaultNamespace), NamespacedKey.class);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> CommandComponent.Builder<C, NamespacedKey> namespacedKeyComponent() {
        return CommandComponent.builder().parser(namespacedKeyParser());
    }
    
    public NamespacedKeyParser(final boolean requireExplicitNamespace, final String defaultNamespace) {
        this.requireExplicitNamespace = requireExplicitNamespace;
        this.defaultNamespace = defaultNamespace;
    }
    
    @Override
    public ArgumentParseResult<NamespacedKey> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        final String input = commandInput.peekString();
        final String[] split = input.split(":");
        final int maxSemi = (split.length > 1) ? 1 : 0;
        if (input.length() - input.replace(":", "").length() > maxSemi) {
            return ArgumentParseResult.failure(new NamespacedKeyParseException(BukkitCaptionKeys.ARGUMENT_PARSE_FAILURE_NAMESPACED_KEY_KEY, input, commandContext));
        }
        try {
            NamespacedKey ret;
            if (split.length == 1) {
                if (this.requireExplicitNamespace) {
                    return ArgumentParseResult.failure(new NamespacedKeyParseException(BukkitCaptionKeys.ARGUMENT_PARSE_FAILURE_NAMESPACED_KEY_NEED_NAMESPACE, input, commandContext));
                }
                ret = new NamespacedKey(this.defaultNamespace, commandInput.readString());
            }
            else {
                if (split.length != 2) {
                    return ArgumentParseResult.failure(new NamespacedKeyParseException(BukkitCaptionKeys.ARGUMENT_PARSE_FAILURE_NAMESPACED_KEY_KEY, input, commandContext));
                }
                ret = new NamespacedKey(commandInput.readUntilAndSkip(':'), commandInput.readString());
            }
            return ArgumentParseResult.success(ret);
        }
        catch (final IllegalArgumentException ex) {
            final Caption caption = ex.getMessage().contains("namespace") ? BukkitCaptionKeys.ARGUMENT_PARSE_FAILURE_NAMESPACED_KEY_NAMESPACE : BukkitCaptionKeys.ARGUMENT_PARSE_FAILURE_NAMESPACED_KEY_KEY;
            return ArgumentParseResult.failure(new NamespacedKeyParseException(caption, input, commandContext));
        }
    }
    
    @Override
    public Iterable<String> stringSuggestions(final CommandContext<C> commandContext, final CommandInput input) {
        final List<String> ret = new ArrayList<String>();
        ret.add(this.defaultNamespace + ":");
        final String token = input.peekString();
        if (!token.contains(":") && !token.isEmpty()) {
            ret.add(token + ":");
        }
        return ret;
    }
    
    private static <C> void registerParserSupplier(final CommandManager<C> commandManager) {
        commandManager.parserRegistry().registerParserSupplier((TypeToken<Object>)TypeToken.get((Class<T>)NamespacedKey.class), params -> new NamespacedKeyParser(params.has(BukkitParserParameters.REQUIRE_EXPLICIT_NAMESPACE), params.get(BukkitParserParameters.DEFAULT_NAMESPACE, "minecraft")));
    }
    
    public static final class NamespacedKeyParseException extends ParserException
    {
        private final String input;
        
        public NamespacedKeyParseException(final Caption caption, final String input, final CommandContext<?> context) {
            super(NamespacedKeyParser.class, context, caption, new CaptionVariable[] { CaptionVariable.of("input", input) });
            this.input = input;
        }
        
        public String input() {
            return this.input;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final NamespacedKeyParseException that = (NamespacedKeyParseException)o;
            return this.input.equals(that.input) && this.errorCaption().equals(that.errorCaption());
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.input, this.errorCaption());
        }
    }
}
