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
import org.bukkit.OfflinePlayer;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.BukkitCommandContextKeys;
import org.bukkit.command.CommandSender;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestion;
import org.bukkit.Bukkit;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.BlockingSuggestionProvider;
import org.bukkit.entity.Player;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

public final class PlayerParser<C> implements ArgumentParser<C, Player>, BlockingSuggestionProvider<C>
{
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, Player> playerParser() {
        return ParserDescriptor.of((ArgumentParser<C, Player>)new PlayerParser<C>(), Player.class);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> CommandComponent.Builder<C, Player> playerComponent() {
        return CommandComponent.builder().parser(playerParser());
    }
    
    @Override
    public ArgumentParseResult<Player> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        final String input = commandInput.readString();
        final Player player = Bukkit.getPlayer(input);
        if (player == null) {
            return ArgumentParseResult.failure(new PlayerParseException(input, commandContext));
        }
        return ArgumentParseResult.success(player);
    }
    
    @Override
    public Iterable<Suggestion> suggestions(final CommandContext<C> commandContext, final CommandInput input) {
        final CommandSender bukkit = commandContext.get(BukkitCommandContextKeys.BUKKIT_COMMAND_SENDER);
        return Bukkit.getOnlinePlayers().stream().filter(player -> !(bukkit instanceof Player) || ((Player)bukkit).canSee(player)).map((Function<? super Object, ?>)OfflinePlayer::getName).map((Function<? super Object, ?>)Suggestion::suggestion).collect((Collector<? super Object, ?, Iterable<Suggestion>>)Collectors.toList());
    }
    
    public static final class PlayerParseException extends ParserException
    {
        private final String input;
        
        public PlayerParseException(final String input, final CommandContext<?> context) {
            super(PlayerParser.class, context, BukkitCaptionKeys.ARGUMENT_PARSE_FAILURE_PLAYER, new CaptionVariable[] { CaptionVariable.of("input", input) });
            this.input = input;
        }
        
        public String input() {
            return this.input;
        }
    }
}
