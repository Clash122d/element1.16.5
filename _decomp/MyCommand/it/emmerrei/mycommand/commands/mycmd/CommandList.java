// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands.mycmd;

import it.emmerrei.mycommand.utilities.enums.DefaultFontInfo;
import it.emmerrei.mycommand.utilities.enums.CommandsType;
import java.util.Iterator;
import it.emmerrei.mycommand.execute.types.RawText;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import it.emmerrei.mycommand.Main;
import it.emmerrei.mycommand.MyCommand;
import it.emmerrei.mycommand.LoadCommands;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class CommandList
{
    public static boolean ShowPage0(final CommandSender sender, final String[] args) {
        Player player = null;
        boolean isPlayer = false;
        if (sender instanceof Player) {
            player = (Player)sender;
            isPlayer = true;
        }
        sender.sendMessage("§8§l*  §b§lCommand(s) list §3§l>> §dViewing the page §5§l1 §b§l: §8§l*");
        int indice = 1;
        for (final MyCommand mycmd : LoadCommands.Plugin_Commands) {
            if (Main.RUNNING_ON_SPIGOT && player != null) {
                RawText.sendRaw(player, "$RUN_COMMAND$" + ShowCommands(mycmd, "-", isPlayer) + ";&0[&e*&0]&bCommand name : &7" + mycmd.getName() + "\n - &bSource : &7" + mycmd.getFileName() + "\n$random_color - (Click for more info);/mycmd check " + mycmd.getName(), ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
            }
            else {
                sender.sendMessage(ShowCommands(mycmd, "-", isPlayer));
            }
            if (++indice > 18) {
                break;
            }
        }
        if (Main.RUNNING_ON_SPIGOT && player != null) {
            if (Main.FIX_113) {
                RawText.sendRaw(player, "$RUN_COMMAND$§d§l<< §8§l(§bBack to /mycmd §8§l);§bClick here to return\n&bto the main men\u00f9\n§d§l/mycmd;/mycmd<and>$RUN_COMMAND$      §8§l(§bForward to page §52§8§l) §d§l>>;§bClick here to go\n&bto the next page\n§d§l/mycmd list 2 §5(-n);/mycmd list 2", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
            }
            else {
                RawText.sendRaw(player, "$RUN_COMMAND$§d§l<< §8§l(§bBack to /mycmd §8§l);§bClick here to return\n&bto the main men\u00f9\n§d§l/mycmd;/mycmd<and>$RUN_COMMAND$      §8§l                 (§bForward to page §52§8§l) §d§l>>;§bClick here to go\n&bto the next page\n§d§l/mycmd list 2 §5(-n);/mycmd list 2", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
            }
        }
        else {
            sender.sendMessage("§bType §d/mycmd list 2 §5(-n / -f) §bto show the next page");
        }
        return true;
    }
    
    public static boolean Run(final CommandSender sender, final String[] args) {
        Player player = null;
        boolean isPlayer = false;
        if (sender instanceof Player) {
            player = (Player)sender;
            isPlayer = true;
        }
        boolean pageempty = true;
        int valoreint = 0;
        int valoreintiniziale = 0;
        int valoreintfinale = 0;
        int valorepag = 1;
        int displayed_commands = 0;
        try {
            valoreint = Integer.valueOf(args[1]);
            valoreintfinale = valoreint * 18;
            valoreintiniziale = valoreintfinale - 18;
            valorepag = valoreint + 1;
        }
        catch (final NumberFormatException e) {
            sender.sendMessage("§cPlease insert a number as input");
            sender.sendMessage("§bUsage: §d/mycmd list 2");
            return false;
        }
        sender.sendMessage("§8§l*  §b§lCommand(s) list §3§l>> §dViewing the page §5§l" + args[1] + " §b§l: §8§l*");
        int indice = 1;
        for (final MyCommand mycmd : LoadCommands.Plugin_Commands) {
            if (indice > valoreintiniziale) {
                if (pageempty) {
                    pageempty = false;
                }
                if (args.length > 2 && args[2].equalsIgnoreCase("-n")) {
                    sender.sendMessage(ShowCommands(mycmd, "-n", isPlayer));
                    ++displayed_commands;
                }
                else if (args.length > 3 && args[2].equalsIgnoreCase("-f")) {
                    final String filename = args[3];
                    if (mycmd.getFileName().equals(filename)) {
                        if (Main.RUNNING_ON_SPIGOT && player != null) {
                            RawText.sendRaw(player, "$RUN_COMMAND$" + ShowCommands(mycmd, "-", isPlayer) + ";&0[&e*&0]&bCommand name : &7" + mycmd.getName() + "\n §e* §bSource : §7" + mycmd.getFileName() + "\n §b(§7Click for more info§b);/mycmd check " + mycmd.getName(), ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                        }
                        else {
                            sender.sendMessage(ShowCommands(mycmd, "-", isPlayer));
                        }
                        ++displayed_commands;
                    }
                }
                else {
                    if (args.length > 2 && args[2].equalsIgnoreCase("-f")) {
                        sender.sendMessage("§ePut the file name after §6(-f)");
                        sender.sendMessage("§eExample : /mycmd list 2 -f commands.yml");
                        break;
                    }
                    if (Main.RUNNING_ON_SPIGOT && player != null) {
                        RawText.sendRaw(player, "$RUN_COMMAND$" + ShowCommands(mycmd, "-", isPlayer) + ";&0[&e*&0]&bCommand name : &7" + mycmd.getName() + "\n §e* §bSource : §7" + mycmd.getFileName() + "\n §b(§7Click for more info§b);/mycmd check " + mycmd.getName(), ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                        ++displayed_commands;
                    }
                    else {
                        sender.sendMessage(ShowCommands(mycmd, "-", isPlayer));
                        ++displayed_commands;
                    }
                }
            }
            if (++indice > valoreintfinale) {
                break;
            }
        }
        if (pageempty) {
            sender.sendMessage("");
            sender.sendMessage("§cNo more results to show.");
            sender.sendMessage("");
            if (Main.RUNNING_ON_SPIGOT && player != null) {
                if (valorepag - 2 < 1) {
                    if (Main.FIX_113) {
                        RawText.sendRaw(player, "$RUN_COMMAND$§d§l<< §8§l(§bBack to /mycmd §8§l);§bClick here to return\n&bto the main men\u00f9\n§d§l/mycmd;/mycmd<and>$RUN_COMMAND$    §8§l(§bForward to page §52§8§l) §d§l>>;§bClick here to go\n&bto the next page\n§d§l/mycmd list 2 §5(-n);/mycmd list 2", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    }
                    else {
                        RawText.sendRaw(player, "$RUN_COMMAND$§d§l<< §8§l(§bBack to /mycmd §8§l);§bClick here to return\n&bto the main men\u00f9\n§d§l/mycmd;/mycmd<and>$RUN_COMMAND$    §8§l                 (§bForward to page §52§8§l) §d§l>>;§bClick here to go\n&bto the next page\n§d§l/mycmd list 2 §5(-n);/mycmd list 2", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    }
                }
                else if (Main.FIX_113) {
                    RawText.sendRaw(player, "$RUN_COMMAND$§d§l<< §8§l(§bBack to page §3" + (valorepag - 2) + "§8§l);§bClick here to return\n&bto the previous page\n§d§l/mycmd list " + (valorepag - 2) + ";/mycmd list " + (valorepag - 2), ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                }
                else {
                    RawText.sendRaw(player, "$RUN_COMMAND$§d§l<< §8§l(§bBack to page §3" + (valorepag - 2) + "§8§l);§bClick here to return\n&bto the previous page\n§d§l/mycmd list " + (valorepag - 2) + ";/mycmd list " + (valorepag - 2), ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                }
            }
        }
        else if (Main.RUNNING_ON_SPIGOT && player != null) {
            while (displayed_commands < 18) {
                sender.sendMessage("§7XX§8:");
                ++displayed_commands;
            }
            if (valorepag - 2 < 1) {
                if (Main.FIX_113) {
                    RawText.sendRaw(player, "$RUN_COMMAND$§d§l<< §8§l(§bBack to /mycmd §8§l);§bClick here to return\n&bto the main men\u00f9\n§d§l/mycmd;/mycmd<and>$RUN_COMMAND$    §8§l(§bForward to page §52§8§l) §d§l>>;§bClick here to go\n&bto the next page\n§d§l/mycmd list 2 §5(-n);/mycmd list 2", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                }
                else {
                    RawText.sendRaw(player, "$RUN_COMMAND$§d§l<< §8§l(§bBack to /mycmd §8§l);§bClick here to return\n&bto the main men\u00f9\n§d§l/mycmd;/mycmd<and>$RUN_COMMAND$    §8§l                 (§bForward to page §52§8§l) §d§l>>;§bClick here to go\n&bto the next page\n§d§l/mycmd list 2 §5(-n);/mycmd list 2", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                }
            }
            else if (Main.FIX_113) {
                RawText.sendRaw(player, "$RUN_COMMAND$§d§l<< §8§l(§bBack to page §3" + (valorepag - 2) + "§8§l);§bClick here to return\n&bto the previous page\n§d§l/mycmd list " + (valorepag - 2) + ";/mycmd list " + (valorepag - 2) + "<and>$RUN_COMMAND$     §8§l(§bForward to page §5" + valorepag + "§8§l) §d§l>>;§bClick here to go\n&bto the next page\n§d§l/mycmd list " + valorepag + " §5(-n);/mycmd list " + valorepag, ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
            }
            else {
                RawText.sendRaw(player, "$RUN_COMMAND$§d§l<< §8§l(§bBack to page §3" + (valorepag - 2) + "§8§l);§bClick here to return\n&bto the previous page\n§d§l/mycmd list " + (valorepag - 2) + ";/mycmd list " + (valorepag - 2) + "<and>$RUN_COMMAND$     §8§l                 (§bForward to page §5" + valorepag + "§8§l) §d§l>>;§bClick here to go\n&bto the next page\n§d§l/mycmd list " + valorepag + " §5(-n);/mycmd list " + valorepag, ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
            }
        }
        else {
            sender.sendMessage("§bType §d/mycmd list " + valorepag + " §5(-n / -f) §bto show the next page");
        }
        return true;
    }
    
    public static String ShowCommands(final MyCommand command, final String mode, final boolean isPlayer) {
        String CommandName = "";
        if (command.getCommand() == null) {
            CommandName = "§4COMMAND_NOT_FOUND";
        }
        else {
            CommandName = command.getCommand();
        }
        if (mode.equalsIgnoreCase("-n")) {
            CommandName = String.valueOf(CommandName) + "§d(" + command.getName() + ")§r";
        }
        String CommandType = "";
        String text = "";
        if (command.getTypes() == null) {
            CommandType = "§4INVALID";
        }
        else if (command.getTypes().size() > 2) {
            CommandType = "§2" + command.getTypes().size() + " &aTYPES";
        }
        else if (command.getTypes().size() == 2) {
            final String t1 = command.getTypes().get(0).toString();
            final String t2 = command.getTypes().get(1).toString();
            CommandType = "§2" + t1 + ", §3" + t2;
        }
        else if (command.getTypes().get(0).equals(CommandsType.TEXT)) {
            CommandType = "§e" + command.getTypes().get(0).toString();
        }
        else if (command.getTypes().get(0).equals(CommandsType.RUN_COMMAND)) {
            CommandType = "§6" + command.getTypes().get(0).toString();
        }
        else if (command.getTypes().get(0).equals(CommandsType.ICON_MENU)) {
            CommandType = "§b" + command.getTypes().get(0).toString();
        }
        else if (command.getTypes().get(0).equals(CommandsType.SCOREBOARD)) {
            CommandType = "§c" + command.getTypes().get(0).toString();
        }
        else if (command.getTypes().get(0).equals(CommandsType.BROADCAST_TEXT)) {
            CommandType = "§1" + command.getTypes().get(0).toString();
        }
        else if (command.getTypes().get(0).equals(CommandsType.BUNGEE_TP)) {
            CommandType = "§2" + command.getTypes().get(0).toString();
        }
        else if (command.getTypes().get(0).equals(CommandsType.RUN_AS_OPERATOR)) {
            CommandType = "§4" + command.getTypes().get(0).toString();
        }
        else if (command.getTypes().get(0).equals(CommandsType.RUN_CONSOLE)) {
            CommandType = "§5" + command.getTypes().get(0).toString();
        }
        else if (command.getTypes().get(0).equals(CommandsType.WARMUP)) {
            CommandType = "§7" + command.getTypes().get(0).toString();
        }
        else if (command.getTypes().get(0).equals(CommandsType.COOLDOWN)) {
            CommandType = "§8" + command.getTypes().get(0).toString();
        }
        else if (command.getTypes().get(0).equals(CommandsType.INVALID_TYPE)) {
            CommandType = "§9" + command.getTypes().get(0).toString();
        }
        else if (command.getTypes().get(0).equals(CommandsType.HOLOGRAPHIC_TEXT)) {
            CommandType = "§a" + command.getTypes().get(0).toString();
        }
        else if (command.getTypes().get(0).equals(CommandsType.ALIAS)) {
            CommandType = "§f" + command.getTypes().get(0).toString();
        }
        else {
            CommandType = "§d" + command.getTypes().get(0).toString();
        }
        String cmdcolor = "§a";
        if (command.isRegistered()) {
            cmdcolor = "§2";
        }
        final String type = "§7[" + CommandType + "§7]";
        if (command.getPosition() <= 9) {
            text = "§70" + command.getPosition() + "§8: " + cmdcolor + CommandName;
        }
        else {
            text = "§7" + command.getPosition() + "§8: " + cmdcolor + CommandName;
        }
        if (isPlayer) {
            int messagePxSize = 0;
            boolean previousCode = false;
            boolean isBold = false;
            char[] charArray;
            for (int length = (charArray = text.toCharArray()).length, j = 0; j < length; ++j) {
                final char c = charArray[j];
                if (c == '§') {
                    previousCode = true;
                }
                else if (previousCode) {
                    previousCode = false;
                    isBold = (c == 'l' || c == 'L');
                }
                else {
                    final DefaultFontInfo dFI = DefaultFontInfo.getDefaultFontInfo(c);
                    messagePxSize += (isBold ? dFI.getBoldLength() : dFI.getLength());
                    ++messagePxSize;
                }
            }
            final int space_size = 190 - messagePxSize;
            for (int numberofspaces = space_size / 4, i = 0; i <= numberofspaces; ++i) {
                text = String.valueOf(text) + " ";
            }
            text = String.valueOf(text) + type;
        }
        else {
            final int textsize = text.length() + type.length();
            if (textsize <= 65) {
                int fill = 65 - textsize;
                String spacer = "";
                while (fill > 0) {
                    spacer = String.valueOf(spacer) + " ";
                    --fill;
                }
                text = String.valueOf(text) + spacer + type;
            }
        }
        return text;
    }
}
