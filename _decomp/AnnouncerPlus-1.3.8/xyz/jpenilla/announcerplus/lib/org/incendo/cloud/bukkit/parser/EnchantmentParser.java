// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.BukkitCaptionKeys;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.parsing.ParserException;
import java.util.List;
import java.util.ArrayList;
import org.bukkit.NamespacedKey;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.BlockingSuggestionProvider;
import org.bukkit.enchantments.Enchantment;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

public final class EnchantmentParser<C> implements ArgumentParser<C, Enchantment>, BlockingSuggestionProvider.Strings<C>
{
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, Enchantment> enchantmentParser() {
        return ParserDescriptor.of((ArgumentParser<C, Enchantment>)new EnchantmentParser<C>(), Enchantment.class);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> CommandComponent.Builder<C, Enchantment> enchantmentComponent() {
        return CommandComponent.builder().parser(enchantmentParser());
    }
    
    @Override
    public ArgumentParseResult<Enchantment> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        final String input = commandInput.peekString();
        NamespacedKey key;
        try {
            if (input.contains(":")) {
                key = new NamespacedKey(commandInput.readUntilAndSkip(':'), commandInput.readString());
            }
            else {
                key = NamespacedKey.minecraft(commandInput.readString());
            }
        }
        catch (final Exception ex) {
            return ArgumentParseResult.failure(new EnchantmentParseException(input, commandContext));
        }
        final Enchantment enchantment = Enchantment.getByKey(key);
        if (enchantment == null) {
            return ArgumentParseResult.failure(new EnchantmentParseException(input, commandContext));
        }
        return ArgumentParseResult.success(enchantment);
    }
    
    @Override
    public Iterable<String> stringSuggestions(final CommandContext<C> commandContext, final CommandInput input) {
        final List<String> completions = new ArrayList<String>();
        for (final Enchantment value : Enchantment.values()) {
            if (value.getKey().getNamespace().equals("minecraft")) {
                completions.add(value.getKey().getKey());
            }
            else {
                completions.add(value.getKey().toString());
            }
        }
        return completions;
    }
    
    public static final class EnchantmentParseException extends ParserException
    {
        private final String input;
        
        public EnchantmentParseException(final String input, final CommandContext<?> context) {
            super(EnchantmentParser.class, context, BukkitCaptionKeys.ARGUMENT_PARSE_FAILURE_ENCHANTMENT, new CaptionVariable[] { CaptionVariable.of("input", input) });
            this.input = input;
        }
        
        public String input() {
            return this.input;
        }
    }
}
