// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import java.util.Locale;
import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.OfflinePlayer;
import java.util.UUID;
import java.util.Random;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.by1337.blib.command.CommandSyntaxError;
import org.by1337.blib.lang.Lang;
import java.util.function.Supplier;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import org.bukkit.command.CommandSender;

public class ArgumentPlayer<T extends CommandSender> extends Argument<T>
{
    private static final Pattern UUID_REGEX;
    private List<String> exx;
    
    public ArgumentPlayer(final String name) {
        super(name);
        this.exx = new ArrayList<String>();
    }
    
    public ArgumentPlayer(final String name, final List<String> exx) {
        super(name);
        this.exx = exx;
    }
    
    public ArgumentPlayer(final String name, final Supplier<List<String>> exx) {
        super(name, exx);
    }
    
    @Override
    public Object process(final T sender, final String str) throws CommandSyntaxError {
        if (str.isEmpty()) {
            return null;
        }
        final Player player = this.getPlayer(sender, str);
        if (player == null) {
            throw new CommandSyntaxError(Lang.getMessage("unknown-player"), new Object[] { str });
        }
        return player;
    }
    
    private Player getPlayer(final T sender, final String str) {
        if (str.equals("@p")) {
            final Player orElse = PositionUtil.getWorldIfPlayer(sender).getNearbyEntities(PositionUtil.getLocationIfPlayer(sender), 1.0, 1.0, 1.0).stream().findFirst().orElse(null);
            Player player2;
            if (orElse instanceof Player) {
                final Player player = player2 = orElse;
            }
            else {
                player2 = null;
            }
            return player2;
        }
        if (str.equals("@r")) {
            return Bukkit.getOnlinePlayers().stream().toList().get(new Random().nextInt(Bukkit.getOnlinePlayers().size()));
        }
        if (str.equals("@s")) {
            Player player3;
            if (sender instanceof final Player player4) {
                final Player player = player3 = player4;
            }
            else {
                player3 = null;
            }
            return player3;
        }
        if (ArgumentPlayer.UUID_REGEX.matcher(str).matches()) {
            return Bukkit.getPlayer(UUID.fromString(str));
        }
        return Bukkit.getPlayerExact(str);
    }
    
    @Override
    public List<String> tabCompleter(final T sender, final String str) {
        final Player player = (sender instanceof Player) ? sender : null;
        final List<String> list = Bukkit.getOnlinePlayers().stream().filter(pl -> player == null || player.canSee(pl)).map((Function<? super Object, ?>)OfflinePlayer::getName).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        list.addAll(this.exx);
        if (str.isEmpty()) {
            return list;
        }
        final String input = str.toLowerCase(Locale.ENGLISH);
        return list.stream().filter(s -> s.toLowerCase(Locale.ENGLISH).startsWith(input)).toList();
    }
    
    @Override
    public boolean allowAsync() {
        return true;
    }
    
    static {
        UUID_REGEX = Pattern.compile("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$");
    }
}
