// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.commands;

import net.diecode.killermoney.enums.KMCommandType;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import net.diecode.killermoney.commands.subcommands.kmadmin.ReloadCommand;
import net.diecode.killermoney.commands.subcommands.kmadmin.MultiplierCommand;
import net.diecode.killermoney.commands.subcommands.kmadmin.LimitCommand;
import net.diecode.killermoney.objects.KMSubCommand;
import net.diecode.killermoney.managers.CommandManager;
import net.diecode.killermoney.commands.subcommands.kmadmin.HelpCommand;
import org.bukkit.command.CommandExecutor;

public class KMAdminCommand implements CommandExecutor
{
    public KMAdminCommand() {
        CommandManager.registerSubCommand(new HelpCommand("help"));
        CommandManager.registerSubCommand(new LimitCommand("limit"));
        CommandManager.registerSubCommand(new MultiplierCommand("multiplier"));
        CommandManager.registerSubCommand(new ReloadCommand("reload"));
    }
    
    public boolean onCommand(final CommandSender cs, final Command cmd, final String s, final String[] tmpArgs) {
        if (tmpArgs.length == 0) {
            HelpCommand.showHelp(cs);
            return true;
        }
        CommandManager.onCommand(cs, cmd, s, tmpArgs, KMCommandType.KM_ADMIN);
        return true;
    }
}
