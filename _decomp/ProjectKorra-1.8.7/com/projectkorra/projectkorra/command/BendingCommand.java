// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import java.util.Iterator;
import org.bukkit.ChatColor;
import com.projectkorra.projectkorra.menu.ElementsMenu;
import org.bukkit.entity.Player;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import org.bukkit.command.Command;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;

public class BendingCommand implements CommandExecutor
{
    public boolean onCommand(@NotNull final CommandSender sender, @NotNull final Command command, final String label, final String[] args) {
        if (!Arrays.asList(Commands.commandaliases).contains(label.toLowerCase())) {
            return false;
        }
        if (args.length != 0) {
            final List<String> sendingArgs = Arrays.asList(args).subList(1, args.length);
            for (final PKCommand subCommand : PKCommand.instances.values()) {
                if (Arrays.asList(subCommand.getAliases()).contains(args[0].toLowerCase())) {
                    subCommand.execute(sender, sendingArgs);
                    return true;
                }
            }
            PKCommand.instances.get("help").execute(sender, new ArrayList<String>());
            return true;
        }
        if (sender instanceof final Player player) {
            ElementsMenu.openMenu(player);
            return true;
        }
        sender.sendMessage(String.valueOf(ChatColor.RED) + "\u041d\u0435\u043b\u044c\u0437\u044f \u0432\u044b\u0437\u0432\u0430\u0442\u044c \u0438\u0437 \u043a\u043e\u043d\u0441\u043e\u043b\u0438!");
        return true;
    }
}
