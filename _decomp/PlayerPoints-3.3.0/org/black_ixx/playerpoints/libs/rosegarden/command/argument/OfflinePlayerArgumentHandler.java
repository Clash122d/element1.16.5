// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.argument;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.entity.Player;
import java.util.List;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import org.bukkit.Bukkit;
import org.black_ixx.playerpoints.libs.rosegarden.utils.NMSUtil;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.InputIterator;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.Argument;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.bukkit.OfflinePlayer;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentHandler;

public class OfflinePlayerArgumentHandler extends ArgumentHandler<OfflinePlayer>
{
    protected OfflinePlayerArgumentHandler() {
        super(OfflinePlayer.class);
    }
    
    @Override
    public OfflinePlayer handle(final CommandContext context, final Argument argument, final InputIterator inputIterator) throws HandledArgumentException {
        final String input = inputIterator.next();
        OfflinePlayer offlinePlayer;
        if (NMSUtil.isPaper()) {
            offlinePlayer = Bukkit.getOfflinePlayerIfCached(input);
        }
        else {
            offlinePlayer = Bukkit.getOfflinePlayer(input);
        }
        if (offlinePlayer == null || !offlinePlayer.hasPlayedBefore()) {
            throw new HandledArgumentException("argument-handler-player", StringPlaceholders.of("input", input));
        }
        return offlinePlayer;
    }
    
    @Override
    public List<String> suggest(final CommandContext context, final Argument argument, final String[] args) {
        return Bukkit.getOnlinePlayers().stream().map((Function<? super Object, ?>)Player::getName).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
}
