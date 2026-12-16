// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.argument;

import ru.cwcode.commands.api.CommandsAPI;
import java.util.Iterator;
import java.util.Collection;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;
import ru.cwcode.commands.api.Sender;
import java.util.function.Function;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import ru.cwcode.commands.Argument;

public class NearPlayersArg extends Argument
{
    int radius;
    int limit;
    
    public NearPlayersArg(final int radius, final int limit) {
        this.radius = radius;
        this.limit = limit;
    }
    
    @Override
    public boolean valid(final String raw) {
        return Bukkit.getOnlinePlayers().stream().map(Player::getName).anyMatch(x -> x.equalsIgnoreCase(raw));
    }
    
    @Override
    public List<String> completions(final Sender sender) {
        List<Player> players = new ArrayList<Player>();
        if (sender instanceof Player) {
            final Player completeFor = (Player)sender;
            for (final Player player : Bukkit.getOnlinePlayers()) {
                if (this.radius <= 0 || (completeFor.getLocation().distance(player.getLocation()) < this.radius && !player.equals((Object)completeFor))) {
                    players.add(player);
                }
            }
            players.sort(Comparator.comparingDouble(x -> x.getLocation().distance(completeFor.getLocation())));
        }
        else {
            players = new ArrayList<Player>(Bukkit.getOnlinePlayers());
        }
        final List<String> list = new ArrayList<String>();
        long limit1 = (this.limit <= 0) ? 2147483647L : this.limit;
        for (final Player player2 : players) {
            if (limit1-- == 0L) {
                break;
            }
            list.add(player2.getName());
        }
        return list;
    }
    
    @Override
    public String argumentName() {
        return CommandsAPI.l10n.get("argument.nearPlayer.name", new Object[0]);
    }
    
    @Override
    public Object map() {
        return Bukkit.getPlayer(this.raw);
    }
}
