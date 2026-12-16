// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.listeners;

import org.jetbrains.annotations.Nullable;
import me.yic.xconomy.AdapterManager;
import java.util.Collections;
import java.util.Collection;
import org.bukkit.util.StringUtil;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.Command;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

public class TabList implements TabCompleter
{
    @Nullable
    public List<String> onTabComplete(@NotNull final CommandSender commandSender, @NotNull final Command command, @NotNull final String commandName, @NotNull final String[] args) {
        final List<String> completions = new ArrayList<String>();
        switch (commandName) {
            case "xconomy":
            case "xc": {
                if (args.length == 1) {
                    final List<String> COMMANDS_xc = new ArrayList<String>();
                    COMMANDS_xc.add("help");
                    if (commandSender.isOp()) {
                        COMMANDS_xc.add("reload");
                        COMMANDS_xc.add("deldata");
                    }
                    StringUtil.copyPartialMatches(args[0], (Iterable)COMMANDS_xc, (Collection)completions);
                }
                Collections.sort(completions);
                break;
            }
            case "paypermission":
            case "payperm": {
                if (commandSender.isOp() || commandSender.hasPermission("xconomy.admin.permission")) {
                    final List<String> COMMANDS_payperm = new ArrayList<String>();
                    if (args.length == 1) {
                        COMMANDS_payperm.add("set");
                        COMMANDS_payperm.add("remove");
                        StringUtil.copyPartialMatches(args[0], (Iterable)COMMANDS_payperm, (Collection)completions);
                    }
                    else if (args[0].equalsIgnoreCase("set") || args[0].equalsIgnoreCase("remove")) {
                        if (args.length == 2) {
                            StringUtil.copyPartialMatches(args[1], (Iterable)AdapterManager.Tab_PlayerList, (Collection)completions);
                        }
                        else if (args.length == 3 && args[0].equalsIgnoreCase("set")) {
                            COMMANDS_payperm.add("true");
                            COMMANDS_payperm.add("false");
                            StringUtil.copyPartialMatches(args[2], (Iterable)COMMANDS_payperm, (Collection)completions);
                        }
                    }
                }
                Collections.sort(completions);
                break;
            }
            case "paytoggle": {
                if ((commandSender.isOp() || commandSender.hasPermission("xconomy.admin.paytoggle")) && args.length == 1) {
                    StringUtil.copyPartialMatches(args[0], (Iterable)AdapterManager.Tab_PlayerList, (Collection)completions);
                }
                Collections.sort(completions);
                break;
            }
            case "baltop":
            case "balancetop": {
                if (args.length == 1) {
                    final List<String> COMMANDS_baltop = new ArrayList<String>();
                    if (commandSender.isOp() || commandSender.hasPermission("xconomy.admin.balancetop")) {
                        COMMANDS_baltop.add("hide");
                        COMMANDS_baltop.add("display");
                    }
                    StringUtil.copyPartialMatches(args[0], (Iterable)COMMANDS_baltop, (Collection)completions);
                }
                else if (args.length == 2) {
                    StringUtil.copyPartialMatches(args[1], (Iterable)AdapterManager.Tab_PlayerList, (Collection)completions);
                }
                Collections.sort(completions);
                break;
            }
            case "pay": {
                if (args.length == 1 && (commandSender.isOp() || commandSender.hasPermission("xconomy.user.pay"))) {
                    StringUtil.copyPartialMatches(args[0], (Iterable)AdapterManager.Tab_PlayerList, (Collection)completions);
                }
                Collections.sort(completions);
                break;
            }
            case "money":
            case "bal":
            case "balance":
            case "economy":
            case "eco": {
                if (args.length == 1) {
                    final List<String> COMMANDS_balance = new ArrayList<String>();
                    if (commandSender.isOp() || commandSender.hasPermission("xconomy.user.balance.other")) {
                        COMMANDS_balance.addAll(AdapterManager.Tab_PlayerList);
                    }
                    if (commandSender.isOp() || commandSender.hasPermission("xconomy.admin.give")) {
                        COMMANDS_balance.add("give");
                    }
                    if (commandSender.isOp() || commandSender.hasPermission("xconomy.admin.take")) {
                        COMMANDS_balance.add("take");
                    }
                    if (commandSender.isOp() || commandSender.hasPermission("xconomy.admin.set")) {
                        COMMANDS_balance.add("set");
                    }
                    StringUtil.copyPartialMatches(args[0], (Iterable)COMMANDS_balance, (Collection)completions);
                }
                else if (args.length == 2) {
                    if ((args[0].equalsIgnoreCase("give") || args[0].equalsIgnoreCase("take") || args[0].equalsIgnoreCase("set")) && (commandSender.isOp() || commandSender.hasPermission("xconomy.user.balance.other") || commandSender.hasPermission("xconomy.admin.give") || commandSender.hasPermission("xconomy.admin.take") || commandSender.hasPermission("xconomy.admin.set"))) {
                        StringUtil.copyPartialMatches(args[1], (Iterable)AdapterManager.Tab_PlayerList, (Collection)completions);
                    }
                }
                else if (args.length == 3 && args[1].equals("*") && (commandSender.isOp() || commandSender.hasPermission("xconomy.user.balance.other") || commandSender.hasPermission("xconomy.admin.give") || commandSender.hasPermission("xconomy.admin.take") || commandSender.hasPermission("xconomy.admin.set"))) {
                    final List<String> COMMANDS_balance_all = new ArrayList<String>();
                    COMMANDS_balance_all.add("all");
                    COMMANDS_balance_all.add("online");
                    StringUtil.copyPartialMatches(args[2], (Iterable)COMMANDS_balance_all, (Collection)completions);
                }
                Collections.sort(completions);
                break;
            }
        }
        return completions;
    }
}
