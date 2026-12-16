// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.spigot;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import java.util.function.Consumer;
import java.util.Objects;
import org.bukkit.plugin.Plugin;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import eu.nononitas.plhidepro.PlHidePro;
import eu.nononitas.plhidepro.spigot.a.b;
import eu.nononitas.plhidepro.spigot.c.c;
import eu.nononitas.plhidepro.spigot.b.e;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

public class a implements CommandExecutor, TabCompleter
{
    public boolean onCommand(final CommandSender commandSender, final Command command, final String s, final String[] array) {
        if (array.length == 0) {
            commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§9Author §8|§7 Nononitas");
            commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§9Version §8|§7 " + PlHideProSpigot.e().getDescription().getVersion());
            commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§9/plhide reload §8|§7 Reloads the config");
            commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§9/plhide updatecheck §8|§7 Checks if there is a newer version");
            commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§9/plhide check <Player> §8|§7 Retrieves information about the player");
            commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§9/plhide updategroup <Player> §8|§7 Updates the group for the player");
            return true;
        }
        final String s2 = array[0];
        switch (s2) {
            case "reload":
            case "rl": {
                if (commandSender.hasPermission("plhide.reload")) {
                    Bukkit.getScheduler().runTaskAsynchronously((Plugin)PlHideProSpigot.e(), () -> {
                        PlHideProSpigot.e().g();
                        PlHideProSpigot.e().reloadConfig();
                        PlHideProSpigot.e().i();
                        PlHideProSpigot.e().getConfig();
                        final FileConfiguration fileConfiguration;
                        e.a = fileConfiguration.getStringList("allowed-operators");
                        c.b();
                        if (fileConfiguration.getBoolean("bungee-mode")) {
                            PlHideProSpigot.a(true);
                            c.a(fileConfiguration.getString("ip"), fileConfiguration.getInt("port"));
                            c.a().c();
                        }
                        else {
                            PlHideProSpigot.a(false);
                        }
                        PlHideProSpigot.c().a(PlHideProSpigot.e().getConfig().getBoolean("debug"));
                        if (b.a()) {
                            Bukkit.getOnlinePlayers().forEach(player3 -> {
                                PlHidePro.a().a((PlHidePlayer)new eu.nononitas.plhidepro.spigot.a.a(player3));
                                if (!PlHideProSpigot.d()) {
                                    player3.updateCommands();
                                }
                                return;
                            });
                            commandSender2.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§9reloading complete");
                        }
                        else {
                            commandSender2.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§9reloading complete. §cAttention your config contains errors, check the console for details");
                        }
                        return;
                    });
                    break;
                }
                break;
            }
            case "help": {
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§9Author §8|§7 Nononitas");
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§9Version §8|§7 " + PlHideProSpigot.e().getDescription().getVersion());
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§9/plhide reload §8|§7 Reloads the config");
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§9/plhide updatecheck §8|§7 Checks if there is a newer version");
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§9/plhide check <Player> §8|§7 Retrieves information about the player");
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§9/plhide updategroup <Player> §8|§7 Updates the group for the player");
                break;
            }
            case "updatecheck": {
                if (commandSender.hasPermission("plhide.reload")) {
                    Bukkit.getScheduler().runTaskAsynchronously((Plugin)PlHideProSpigot.e(), () -> {
                        eu.nononitas.plhidepro.c.c.a(true);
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
                    final Player player = Bukkit.getPlayer(array[1]);
                    if (player == null) {
                        commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§cPlayer not found");
                    }
                    else {
                        final PlHidePlayer plHidePlayer = PlHidePro.a().getPlHidePlayer(player);
                        commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§aPlayer §7" + player.getName() + " §aGroup §7" + plHidePlayer.getGroup().getGroupNames() + " §aGroup mode commands §7" + plHidePlayer.getGroupModeCommands() + " §aGroup mode tabcomplete §7" + plHidePlayer.getGroupModeTabcomplete() + " §aInherited groups §7" + plHidePlayer.getGroup().getInheritedGroups() + " §aUnblock pl-named-commands execution §7" + plHidePlayer.unblockPluginNamedCommandsExecution() + " §aUnblock pl-named-commands tabcomplete §7" + plHidePlayer.unblockPluginNamedCommandsTabcomplete());
                    }
                    break;
                }
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§cWrong command");
                break;
            }
            case "updategroup": {
                if (array.length > 1) {
                    final Player player2 = Bukkit.getPlayer(array[1]);
                    if (player2 == null) {
                        commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§cPlayer not found");
                    }
                    else {
                        PlHidePro.a().getPlHidePlayer(player2).updateGroup();
                        commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§aGroup updated");
                    }
                    break;
                }
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§cPlease specify a player");
                break;
            }
            default: {
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§cWrong Command");
                commandSender.sendMessage("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§9/plhide help");
                break;
            }
        }
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender commandSender, final Command command, final String s, final String[] array) {
        if (array.length == 1) {
            final ArrayList list = new ArrayList();
            if (commandSender.hasPermission("plhide.reload")) {
                list.add("rl");
                list.add("reload");
                list.add("updatecheck");
                list.add("updategroup");
                list.add("check");
                list.add("help");
            }
            list.removeIf(s2 -> {
                if (array2[array2.length - 1].isEmpty()) {
                    return false;
                }
                else {
                    return !s2.toLowerCase().startsWith(array2[array2.length - 1].toLowerCase());
                }
            });
            return list;
        }
        return null;
    }
}
