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
import java.util.Collections;
import org.bukkit.entity.Player;
import java.util.Collection;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.data.MultiplePlayerSelector;

public final class MultiplePlayerSelectorParser<C> extends SelectorUtils.PlayerSelectorParser<C, MultiplePlayerSelector>
{
    private final boolean allowEmpty;
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, MultiplePlayerSelector> multiplePlayerSelectorParser() {
        return multiplePlayerSelectorParser(true);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, MultiplePlayerSelector> multiplePlayerSelectorParser(final boolean allowEmpty) {
        return ParserDescriptor.of((ArgumentParser<C, MultiplePlayerSelector>)new MultiplePlayerSelectorParser(allowEmpty), MultiplePlayerSelector.class);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> CommandComponent.Builder<C, MultiplePlayerSelector> multiplePlayerSelectorComponent() {
        return CommandComponent.builder().parser(multiplePlayerSelectorParser());
    }
    
    @API(status = API.Status.STABLE, since = "1.8.0")
    public MultiplePlayerSelectorParser(final boolean allowEmpty) {
        super(false);
        this.allowEmpty = allowEmpty;
    }
    
    public MultiplePlayerSelectorParser() {
        this(true);
    }
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    @Override
    public MultiplePlayerSelector mapResult(final String input, final SelectorUtils.EntitySelectorWrapper wrapper) {
        final List<Player> players = wrapper.players();
        if (players.isEmpty() && !this.allowEmpty) {
            new Thrower(MultiplePlayerSelectorParser.NO_PLAYERS_EXCEPTION_TYPE.get()).throwIt();
        }
        return new MultiplePlayerSelector() {
            @Override
            public String inputString() {
                return input;
            }
            
            @Override
            public Collection<Player> values() {
                return Collections.unmodifiableCollection((Collection<? extends Player>)players);
            }
        };
    }
    
    @Override
    protected CompletableFuture<ArgumentParseResult<MultiplePlayerSelector>> legacyParse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        final String input = commandInput.peekString();
        final Player player = Bukkit.getPlayer(input);
        if (player == null) {
            return CompletableFuture.completedFuture(ArgumentParseResult.failure(new PlayerParser.PlayerParseException(input, commandContext)));
        }
        final String pop = commandInput.readString();
        return (CompletableFuture<ArgumentParseResult<MultiplePlayerSelector>>)ArgumentParseResult.successFuture(new MultiplePlayerSelector() {
            @Override
            public String inputString() {
                return pop;
            }
            
            @Override
            public Collection<Player> values() {
                return Collections.singletonList(player);
            }
        });
    }
}
