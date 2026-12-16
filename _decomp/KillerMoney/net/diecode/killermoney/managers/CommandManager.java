// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.managers;

import java.util.Iterator;
import net.diecode.killermoney.enums.KMPermission;
import org.bukkit.command.ConsoleCommandSender;
import net.diecode.killermoney.enums.LanguageString;
import org.bukkit.entity.Player;
import net.diecode.killermoney.enums.SenderType;
import net.diecode.killermoney.enums.KMCommandType;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import net.diecode.killermoney.objects.KMSubCommand;
import java.util.ArrayList;

public class CommandManager
{
    private static final ArrayList<KMSubCommand> subCommands;
    
    public static void onCommand(final CommandSender cs, final Command cmd, final String s, final String[] tmpArgs, final KMCommandType type) {
        KMSubCommand cm = null;
        if (tmpArgs.length > 0) {
            cm = getSubCommand(type, tmpArgs[0]);
        }
        if (cm == null) {
            cm = getSubCommand(type, "help");
        }
        if (cm != null) {
            if (cm.getSenderType() == SenderType.PLAYER && !(cs instanceof Player)) {
                LanguageManager.send(cs, LanguageString.COMMANDS_SHARED_THIS_COMMAND_ONLY_USABLE_BY_PLAYER, new Object[0]);
                return;
            }
            if (cm.getSenderType() == SenderType.CONSOLE && !(cs instanceof ConsoleCommandSender)) {
                LanguageManager.send(cs, LanguageString.COMMANDS_SHARED_THIS_COMMAND_ONLY_USABLE_BY_CONSOLE, new Object[0]);
                return;
            }
            if (cm.getPermission() != null && !cs.hasPermission(cm.getPermission().get()) && !cs.hasPermission(KMPermission.ADMIN.get())) {
                LanguageManager.send(cs, LanguageString.COMMANDS_SHARED_YOU_HAVE_NOT_ENOUGH_PERMISSION, cm.getPermission().get());
                return;
            }
            if (tmpArgs.length <= cm.getMinArgs()) {
                if (cm.getUsage() != null) {
                    cs.sendMessage(cm.getUsage());
                }
                return;
            }
            final String[] args = new String[tmpArgs.length - 1];
            System.arraycopy(tmpArgs, 1, args, 0, args.length);
            cm.run(cs, args);
        }
    }
    
    public static void registerSubCommand(final KMSubCommand sc) {
        if (getSubCommand(sc.getUsable().get(0), sc.getCommand()) == null) {
            CommandManager.subCommands.add(sc);
        }
    }
    
    public static KMSubCommand getSubCommand(final KMCommandType type, final String command) {
        for (final KMSubCommand kms : CommandManager.subCommands) {
            if (!kms.getUsable().contains(type)) {
                continue;
            }
            if (kms.getCommand().equalsIgnoreCase(command)) {
                return kms;
            }
            if (kms.getAliases() == null) {
                continue;
            }
            if (kms.getAliases().isEmpty()) {
                continue;
            }
            for (final String alias : kms.getAliases()) {
                if (alias.equalsIgnoreCase(command)) {
                    return kms;
                }
            }
        }
        return null;
    }
    
    public static ArrayList<KMSubCommand> getSubCommands() {
        return CommandManager.subCommands;
    }
    
    static {
        subCommands = new ArrayList<KMSubCommand>();
    }
}
