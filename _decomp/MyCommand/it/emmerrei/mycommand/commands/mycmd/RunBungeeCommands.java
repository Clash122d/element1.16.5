// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands.mycmd;

import it.emmerrei.mycommand.listener.PluginMessageEvent;
import it.emmerrei.mycommand.Main;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class RunBungeeCommands
{
    public static boolean Run(final CommandSender sender, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (args.length > 2) {
            if (!Main.PLUGIN_MESSAGE_LISTENER) {
                sender.sendMessage("PLUGIN_MESSAGE_LISTENER is false. Turn it on in config.yml and restart the server.");
                sender.sendMessage("It Also require MyCommand for BungeeCord installed on the proxy side.");
                return false;
            }
            if (args[1].equalsIgnoreCase("execute") || args[1].equalsIgnoreCase("runasproxy") || args[1].equalsIgnoreCase("chat") || args[1].equalsIgnoreCase("message") || args[1].equalsIgnoreCase("broadcast_message") || args[1].equalsIgnoreCase("requestplaceholder")) {
                if (args[1].equalsIgnoreCase("requestplaceholder")) {
                    final String server_name = args[2];
                    final String placeholder = args[3];
                    String message_to_bungee = "";
                    message_to_bungee = String.valueOf(args[1]) + "<split>" + server_name + "<split>" + placeholder;
                    PluginMessageEvent.instance.send(player, message_to_bungee);
                }
                else {
                    String message = args[2];
                    for (int x = 3; x < args.length; ++x) {
                        message = String.valueOf(message) + " " + args[x];
                    }
                    String final_message = "";
                    String name = "";
                    if (player == null) {
                        name = "CONSOLE";
                    }
                    else {
                        if (!player.isOp()) {
                            sender.sendMessage("§cThis command can be performed only from an operator.");
                            return false;
                        }
                        name = player.getName();
                    }
                    if (args[1].equalsIgnoreCase("broadcast_message")) {
                        final_message = String.valueOf(args[1]) + "<split>" + message;
                    }
                    else {
                        final_message = String.valueOf(args[1]) + "<split>" + name + "<split>" + message;
                    }
                    PluginMessageEvent.instance.send(player, final_message);
                }
            }
            else {
                sender.sendMessage("§cInvalid parameter");
            }
        }
        else {
            sender.sendMessage("§bBungeeCord Tools.");
            sender.sendMessage("§b | Those commands required MyCommand for BungeeCord installed on the proxy side.");
            sender.sendMessage("§3/§bmycmd bungee §3execute <args>");
            sender.sendMessage("§3/§bmycmd bungee §3runasproxy <args>");
            sender.sendMessage("§3/§bmycmd bungee §3chat <args>");
            sender.sendMessage("§3/§bmycmd bungee §3message <args>");
            sender.sendMessage("§3/§bmycmd bungee §3broadcast_message <args>");
        }
        return true;
    }
}
