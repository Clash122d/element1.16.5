// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.bungee;

import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import eu.nononitas.plhidepro.PlHidePro;
import net.md_5.bungee.api.plugin.Plugin;
import java.util.function.Consumer;
import java.util.Objects;
import eu.nononitas.plhidepro.c.c;
import net.md_5.bungee.api.ProxyServer;
import eu.nononitas.plhidepro.bungee.c.d;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.TabExecutor;
import net.md_5.bungee.api.plugin.Command;

public class a extends Command implements TabExecutor
{
    public a() {
        super("plhide-bungee");
    }
    
    public void execute(final CommandSender commandSender, final String[] array) {
        if (array.length == 0) {
            commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§9Author §8|§7 Nononitas");
            commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§9Version §8|§7 " + PlHideProBungee.f().getDescription().getVersion());
            commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§9/plhide-bungee reload §8|§7 Reloads the config");
            commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§9/plhide-bungee updatecheck §8|§7 Checks if there is a newer version");
            commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§9/plhide-bungee check <Player> §8|§7 Retrieves information about the player");
            commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§9/plhide-bungee updategroup <Player> §8|§7 Updates the group for the player");
            return;
        }
        final String lowerCase = array[0].toLowerCase();
        switch (lowerCase) {
            case "reload":
            case "rl": {
                if (!commandSender.hasPermission("plhide.reload")) {
                    break;
                }
                PlHideProBungee.a();
                PlHideProBungee.e().e();
                PlHideProBungee.b().a(PlHideProBungee.c().getBoolean("debug"));
                d.b();
                PlHideProBungee.g();
                if (PlHideProBungee.h()) {
                    commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§9reloading complete. Players maybe have to rejoin to apply some changes");
                    break;
                }
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§9reloading complete. §cAttention your config contains errors, check the console for details");
                break;
            }
            case "help": {
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§9Author §8|§7 Nononitas");
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§9Version §8|§7 " + PlHideProBungee.f().getDescription().getVersion());
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§9/plhide-bungee reload §8|§7 Reloads the config");
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§9/plhide-bungee updatecheck §8|§7 Checks if there is a newer version");
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§9/plhide-bungee check <Player> §8|§7 Retrieves information about the player");
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§9/plhide-bungee updategroup <Player> §8|§7 Updates the group for the player");
                break;
            }
            case "updatecheck": {
                if (commandSender.hasPermission("plhide.reload")) {
                    ProxyServer.getInstance().getScheduler().runAsync((Plugin)PlHideProBungee.f(), () -> {
                        c.a(true);
                        Objects.requireNonNull(obj);
                        final Iterable<Object> iterable;
                        iterable.forEach((Consumer<? super Object>)obj::sendMessage);
                        return;
                    });
                    break;
                }
                break;
            }
            case "check": {
                if (array.length > 1) {
                    final ProxiedPlayer player = ProxyServer.getInstance().getPlayer(array[1]);
                    if (player == null) {
                        commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§cPlayer not found");
                    }
                    else {
                        final PlHidePlayer plHidePlayer = PlHidePro.a().getPlHidePlayer(player);
                        commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§aPlayer §7" + player.getName() + " §aServer §7" + player.getServer().getInfo().getName() + " §aGroup §7" + plHidePlayer.getGroup().getGroupNames() + " §aGroup mode commands §7" + plHidePlayer.getGroupModeCommands() + " §aGroup mode tabcomplete §7" + plHidePlayer.getGroupModeTabcomplete() + " §aInherited groups §7" + plHidePlayer.getGroup().getInheritedGroups() + " §aUnblock pl-named-commands execution §7" + plHidePlayer.unblockPluginNamedCommandsExecution() + " §aUnblock pl-named-commands tabcomplete §7" + plHidePlayer.unblockPluginNamedCommandsTabcomplete());
                    }
                    break;
                }
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§cWrong command");
                break;
            }
            case "updategroup": {
                if (array.length > 1) {
                    final ProxiedPlayer player2 = ProxyServer.getInstance().getPlayer(array[1]);
                    if (player2 == null) {
                        commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§cPlayer not found");
                    }
                    else {
                        PlHidePro.a().getPlHidePlayer(player2).updateGroup();
                        commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§aGroup updated");
                    }
                    break;
                }
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§cPlease specify a player");
                break;
            }
            default: {
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§cWrong command");
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§9/plhide-bungee help");
                break;
            }
        }
    }
    
    public Iterable<String> onTabComplete(final CommandSender commandSender, final String[] array) {
        final ArrayList list = new ArrayList();
        if (commandSender.hasPermission("plhide.reload")) {
            if (array.length == 1) {
                list.add("rl");
                list.add("reload");
                list.add("updatecheck");
                list.add("updategroup");
                list.add("help");
                list.add("check");
            }
            else if (array.length == 2 && (array[0].equalsIgnoreCase("check") || array[0].toLowerCase().equals("updategroup"))) {
                final Iterator iterator = ProxyServer.getInstance().getPlayers().iterator();
                while (iterator.hasNext()) {
                    list.add(((ProxiedPlayer)iterator.next()).getName());
                }
            }
        }
        list.removeIf(s -> {
            if (array2[array2.length - 1].isEmpty()) {
                return false;
            }
            else {
                return !s.toLowerCase().startsWith(array2[array2.length - 1].toLowerCase());
            }
        });
        return list;
    }
}
