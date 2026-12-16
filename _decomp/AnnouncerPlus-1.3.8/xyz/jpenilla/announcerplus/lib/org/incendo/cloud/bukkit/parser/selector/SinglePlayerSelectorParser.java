// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.selector;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.PlayerParser;
import org.bukkit.Bukkit;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.bukkit.entity.Player;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.data.SinglePlayerSelector;

public final class SinglePlayerSelectorParser<C> extends SelectorUtils.PlayerSelectorParser<C, SinglePlayerSelector>
{
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, SinglePlayerSelector> singlePlayerSelectorParser() {
        return ParserDescriptor.of((ArgumentParser<C, SinglePlayerSelector>)new SinglePlayerSelectorParser(), SinglePlayerSelector.class);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> CommandComponent.Builder<C, SinglePlayerSelector> singlePlayerSelectorComponent() {
        return CommandComponent.builder().parser(singlePlayerSelectorParser());
    }
    
    public SinglePlayerSelectorParser() {
        super(true);
    }
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    @Override
    public SinglePlayerSelector mapResult(final String input, final SelectorUtils.EntitySelectorWrapper wrapper) {
        final Player player = wrapper.singlePlayer();
        return new SinglePlayerSelector() {
            @Override
            public Player single() {
                return player;
            }
            
            @Override
            public String inputString() {
                return input;
            }
        };
    }
    
    @Override
    protected CompletableFuture<ArgumentParseResult<SinglePlayerSelector>> legacyParse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        final String input = commandInput.peekString();
        final Player player = Bukkit.getPlayer(input);
        if (player == null) {
            return CompletableFuture.completedFuture(ArgumentParseResult.failure(new PlayerParser.PlayerParseException(input, commandContext)));
        }
        final String pop = commandInput.readString();
        return (CompletableFuture<ArgumentParseResult<SinglePlayerSelector>>)ArgumentParseResult.successFuture(new SinglePlayerSelector() {
            @Override
            public Player single() {
                return player;
            }
            
            @Override
            public String inputString() {
                return pop;
            }
        });
    }
}
