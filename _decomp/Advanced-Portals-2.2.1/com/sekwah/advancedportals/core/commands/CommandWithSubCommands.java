// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.commands;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Iterator;
import java.util.Objects;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.core.connector.containers.HasPermission;
import com.sekwah.advancedportals.core.connector.containers.CommandSenderContainer;
import java.util.ArrayList;
import com.sekwah.advancedportals.core.permissions.PermissionBuilder;
import com.sekwah.advancedportals.core.AdvancedPortalsCore;
import com.sekwah.advancedportals.core.registry.SubCommandRegistry;

public class CommandWithSubCommands implements CommandTemplate
{
    private final SubCommandRegistry subCommandRegistry;
    private final int subCommandsPerPage = 6;
    private final AdvancedPortalsCore pluginCore;
    private final PermissionBuilder permission;
    
    public CommandWithSubCommands(final AdvancedPortalsCore advancedPortalsCore, final PermissionBuilder permission) {
        this.subCommandRegistry = new SubCommandRegistry();
        this.pluginCore = advancedPortalsCore;
        this.permission = permission;
    }
    
    public boolean registerSubCommand(final String arg, final SubCommand subCommand, final String... aliasArgs) {
        this.pluginCore.getModule().getInjector().injectMembers(subCommand);
        boolean hasRegistered = false;
        for (final String additionalArg : aliasArgs) {
            hasRegistered = (this.subCommandRegistry.registerSubCommand(additionalArg, subCommand) || hasRegistered);
        }
        final boolean result = this.subCommandRegistry.registerSubCommand(arg, subCommand) || hasRegistered;
        if (subCommand instanceof final SubCommand.SubCommandOnInit init) {
            init.registered();
        }
        return result;
    }
    
    public ArrayList<String> getSubCommands() {
        return this.subCommandRegistry.getSubCommands();
    }
    
    public boolean isArgRegistered(final String arg) {
        return this.subCommandRegistry.isArgRegistered(arg);
    }
    
    public SubCommand getSubCommand(final String arg) {
        return this.subCommandRegistry.getSubCommand(arg);
    }
    
    @Override
    public void onCommand(final CommandSenderContainer sender, final String commandExecuted, final String[] args) {
        if (!this.permission.hasPermission(sender)) {
            sender.sendMessage(Lang.getNegativePrefix() + Lang.translate("command.nopermission"));
            return;
        }
        if (args.length > 0) {
            if (args[0].equalsIgnoreCase("help")) {
                int helpPage = 1;
                final String[] subCommands = this.subCommandRegistry.getSubCommands().toArray(new String[0]);
                final float n = (float)subCommands.length;
                Objects.requireNonNull(this);
                final int pages = (int)Math.ceil(n / 6.0f);
                final String command = commandExecuted.substring(0, 1).toUpperCase() + commandExecuted.substring(1).toLowerCase();
                if (args.length > 1) {
                    try {
                        helpPage = Integer.parseInt(args[1]);
                        if (helpPage > pages) {
                            helpPage = pages;
                        }
                        if (helpPage <= 0) {
                            helpPage = 1;
                        }
                    }
                    catch (final NumberFormatException e) {
                        final String subCommand = args[1].toLowerCase();
                        if (this.subCommandRegistry.isArgRegistered(subCommand)) {
                            sender.sendMessage("");
                            final String helpTitle = Lang.centeredTitle(Lang.translateInsertVariables("command.help.subcommandheader", command, subCommand));
                            sender.sendMessage(helpTitle);
                            sender.sendMessage("§7" + this.getSubCommand(subCommand).getDetailedHelpText());
                        }
                        else {
                            sender.sendMessage(Lang.getNegativePrefix() + Lang.translateInsertVariables("command.help.invalidhelp", args[1]));
                        }
                        return;
                    }
                }
                sender.sendMessage("");
                final String helpTitle2 = Lang.centeredTitle(Lang.translateInsertVariables("command.help.header", command, helpPage, pages));
                sender.sendMessage(helpTitle2);
                sender.sendMessage("§a\u2588§7 = Permission §c\u2588§7 = No Permission");
                final int n2 = helpPage - 1;
                Objects.requireNonNull(this);
                final int n3;
                int subCommandOffset = n3 = n2 * 6;
                Objects.requireNonNull(this);
                int displayEnd = n3 + 6;
                if (displayEnd > subCommands.length) {
                    displayEnd = subCommands.length;
                }
                while (subCommandOffset < displayEnd) {
                    final SubCommand subCommand2 = this.getSubCommand(subCommands[subCommandOffset]);
                    final String colorCode = "§" + (subCommand2.hasPermission(sender) ? "a" : "c");
                    sender.sendMessage("§e/" + commandExecuted + " " + subCommands[subCommandOffset] + colorCode + " - " + subCommand2.getBasicHelpText());
                    ++subCommandOffset;
                }
            }
            else {
                for (String subCommandName : this.subCommandRegistry.getSubCommands()) {
                    if (subCommandName.equalsIgnoreCase(args[0])) {
                        final SubCommand subCommand3 = this.getSubCommand(subCommandName);
                        if (subCommand3.hasPermission(sender)) {
                            subCommand3.onCommand(sender, args);
                        }
                        else {
                            sender.sendMessage(Lang.getNegativePrefix() + Lang.translateInsertVariables("command.subcommand.nopermission", commandExecuted));
                        }
                        return;
                    }
                }
                sender.sendMessage(Lang.getNegativePrefix() + Lang.translate("command.subcommand.invalid"));
            }
        }
        else {
            sender.sendMessage(Lang.getNegativePrefix() + Lang.translateInsertVariables("command.noargs", commandExecuted));
        }
    }
    
    @Override
    public List<String> onTabComplete(final CommandSenderContainer sender, final String[] args) {
        if (args.length <= 1) {
            final List<String> allowedCommands = new ArrayList<String>();
            for (final String subCommandName : this.subCommandRegistry.getSubCommands()) {
                final SubCommand subCommand = this.getSubCommand(subCommandName);
                if (subCommand.hasPermission(sender)) {
                    allowedCommands.add(subCommandName);
                }
            }
            allowedCommands.add("help");
            Collections.sort(allowedCommands);
            return this.filterTabResults(allowedCommands, args[0]);
        }
        if (args[0].equalsIgnoreCase("help")) {
            final List<String> allowedCommands = new ArrayList<String>(this.subCommandRegistry.getSubCommands());
            final float n = (float)allowedCommands.size();
            Objects.requireNonNull(this);
            for (int pages = (int)Math.ceil(n / 6.0f), i = 1; i <= pages; ++i) {
                allowedCommands.add(String.valueOf(i));
            }
            Collections.sort(allowedCommands);
            return this.filterTabResults(allowedCommands, args[args.length - 1]);
        }
        for (final String subCommandName2 : this.subCommandRegistry.getSubCommands()) {
            if (subCommandName2.equalsIgnoreCase(args[0])) {
                final SubCommand subCommand2 = this.getSubCommand(subCommandName2);
                if (!subCommand2.hasPermission(sender)) {
                    return Collections.emptyList();
                }
                final List<String> tabComplete = this.filterTabResults(this.getSubCommand(subCommandName2).onTabComplete(sender, args), args[args.length - 1]);
                if (tabComplete != null) {
                    return tabComplete;
                }
                return Collections.emptyList();
            }
        }
        return null;
    }
    
    public List<String> filterTabResults(final List<String> tabList, final String lastArg) {
        if (tabList == null) {
            return null;
        }
        return tabList.stream().filter(arg -> arg.startsWith(lastArg)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
}
