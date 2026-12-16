// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.argument;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import org.bukkit.Bukkit;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.InputIterator;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.Argument;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import java.util.function.Predicate;
import org.bukkit.entity.Player;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentHandler;

public class FilteredPlayerArgumentHandler extends ArgumentHandler<Player>
{
    private final Predicate<Player> filter;
    
    protected FilteredPlayerArgumentHandler(final Predicate<Player> filter) {
        super(Player.class);
        this.filter = filter;
    }
    
    @Override
    public Player handle(final CommandContext context, final Argument argument, final InputIterator inputIterator) throws HandledArgumentException {
        final String input = inputIterator.next();
        final Player player = Bukkit.getPlayer(input);
        if (player == null) {
            throw new HandledArgumentException("argument-handler-player", StringPlaceholders.of("input", input));
        }
        return player;
    }
    
    @Override
    public List<String> suggest(final CommandContext context, final Argument argument, final String[] args) {
        return Bukkit.getOnlinePlayers().stream().filter((Predicate<? super Object>)this.filter).map((Function<? super Object, ?>)Player::getName).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
}
