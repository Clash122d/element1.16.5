// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.argument;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.List;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import org.bukkit.entity.Entity;
import org.bukkit.Bukkit;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.InputIterator;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.Argument;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.bukkit.entity.Player;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentHandler;

public class SelectorPlayerArgumentHandler extends ArgumentHandler<Player>
{
    protected SelectorPlayerArgumentHandler() {
        super(Player.class);
    }
    
    @Override
    public Player handle(final CommandContext context, final Argument argument, final InputIterator inputIterator) throws HandledArgumentException {
        final String input = inputIterator.next();
        if (input.startsWith("@")) {
            List<Entity> entities;
            try {
                entities = Bukkit.selectEntities(context.getSender(), input);
            }
            catch (final Exception e) {
                throw new HandledArgumentException("argument-handler-player-selector-syntax");
            }
            if (entities.isEmpty()) {
                throw new HandledArgumentException("argument-handler-player-selector-none");
            }
            if (entities.size() > 1) {
                throw new HandledArgumentException("argument-handler-player-selector-multiple");
            }
            final Entity selected = entities.get(0);
            if (!(selected instanceof Player)) {
                throw new HandledArgumentException("argument-handler-player-selector-entity");
            }
            return (Player)selected;
        }
        else {
            final Player player = Bukkit.getPlayer(input);
            if (player == null) {
                throw new HandledArgumentException("argument-handler-player", StringPlaceholders.of("input", input));
            }
            return player;
        }
    }
    
    @Override
    public List<String> suggest(final CommandContext context, final Argument argument, final String[] args) {
        return Stream.concat((Stream<?>)Stream.of((T[])new String[] { "@p", "@r" }), Bukkit.getOnlinePlayers().stream().map((Function<? super Object, ?>)Player::getName)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
}
