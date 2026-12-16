// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.commands.subcommands.kmadmin;

import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import net.diecode.killermoney.enums.SenderType;
import net.diecode.killermoney.enums.KMCommandType;
import java.util.ArrayList;
import net.diecode.killermoney.objects.KMSubCommand;

public class HelpCommand extends KMSubCommand
{
    public HelpCommand(final String command) {
        super(new ArrayList<KMCommandType>() {
            {
                this.add(KMCommandType.KM_ADMIN);
            }
        }, command);
        this.minArgs = 0;
        this.senderType = SenderType.ANYONE;
    }
    
    @Override
    public void run(final CommandSender cs, final String[] args) {
        showHelp(cs);
    }
    
    public static void showHelp(final CommandSender sender) {
        sender.sendMessage(String.valueOf(ChatColor.GREEN) + "[ " + String.valueOf(ChatColor.GRAY) + "KillerMoney Admin - help" + String.valueOf(ChatColor.GREEN) + " ]");
        sender.sendMessage(String.valueOf(ChatColor.GREEN) + "/kmadmin help" + String.valueOf(ChatColor.GRAY) + " | These help messages");
        sender.sendMessage(String.valueOf(ChatColor.GREEN) + "/kmadmin info" + String.valueOf(ChatColor.GRAY) + " | Show general info about KillerMoney");
        sender.sendMessage(String.valueOf(ChatColor.GREEN) + "/kmadmin reload" + String.valueOf(ChatColor.GRAY) + " | Reload configs");
        sender.sendMessage(String.valueOf(ChatColor.GREEN) + "/kmadmin limit" + String.valueOf(ChatColor.GRAY) + " | Reset limits");
        sender.sendMessage(String.valueOf(ChatColor.GREEN) + "/kmadmin multiplier <function> [value]" + String.valueOf(ChatColor.GRAY) + " | Set a custom multiplier for given amount of time");
    }
}
