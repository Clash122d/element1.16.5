// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.plugin.commands;

import eu.decentsoftware.holograms.api.actions.Action;
import eu.decentsoftware.holograms.api.utils.message.Message;
import eu.decentsoftware.holograms.api.actions.ClickType;
import org.bukkit.Bukkit;
import java.util.stream.IntStream;
import eu.decentsoftware.holograms.api.utils.entity.DecentEntityType;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.function.Predicate;
import eu.decentsoftware.holograms.api.utils.items.DecentMaterial;
import java.util.Arrays;
import org.bukkit.Material;
import java.util.Collection;
import eu.decentsoftware.holograms.api.holograms.HologramPage;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import eu.decentsoftware.holograms.api.holograms.HologramLine;
import org.bukkit.entity.Player;
import eu.decentsoftware.holograms.api.Settings;
import eu.decentsoftware.holograms.plugin.Validator;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import eu.decentsoftware.holograms.api.utils.Common;
import eu.decentsoftware.holograms.api.commands.DecentCommandException;
import org.bukkit.command.CommandSender;
import eu.decentsoftware.holograms.api.commands.TabCompleteHandler;
import eu.decentsoftware.holograms.api.Lang;
import eu.decentsoftware.holograms.api.commands.CommandHandler;
import eu.decentsoftware.holograms.api.commands.CommandBase;
import eu.decentsoftware.holograms.api.commands.CommandInfo;
import eu.decentsoftware.holograms.api.commands.DecentCommand;

@CommandInfo(permissions = { "dh.command.pages" }, usage = "/dh pages help", description = "All commands for editing hologram pages.", aliases = { "page", "p" })
public class PageSubCommand extends DecentCommand
{
    public PageSubCommand() {
        super("pages");
        this.addSubCommand(new PageHelpSub());
        this.addSubCommand(new PageAddSub());
        this.addSubCommand(new PageInsertSub());
        this.addSubCommand(new PageRemoveSub());
        this.addSubCommand(new PageSwapSub());
        this.addSubCommand(new PageSwitchSub());
        this.addSubCommand(new PageAddActionSub());
        this.addSubCommand(new PageRemoveActionSub());
        this.addSubCommand(new PageClearActionsSub());
        this.addSubCommand(new PageActionsSub());
    }
    
    public CommandHandler getCommandHandler() {
        return (sender, args) -> {
            if (args.length == 0) {
                Lang.USE_HELP.send(sender);
                return true;
            }
            else {
                Lang.UNKNOWN_SUB_COMMAND.send(sender);
                Lang.USE_HELP.send(sender);
                return true;
            }
        };
    }
    
    public TabCompleteHandler getTabCompleteHandler() {
        return null;
    }
    
    @CommandInfo(permissions = { "dh.command.pages.help" }, usage = "/dh page help", description = "All commands for editing pages.", aliases = { "?" })
    static class PageHelpSub extends DecentCommand
    {
        public PageHelpSub() {
            super("help");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                sender.sendMessage("");
                Common.tell(sender, " &3&lHOLOGRAM PAGES HELP");
                Common.tell(sender, " All page commands.");
                sender.sendMessage("");
                final CommandBase command = PageHelpSub.PLUGIN.getCommandManager().getMainCommand().getSubCommand("pages");
                final ArrayList subCommands = Lists.newArrayList((Iterable)command.getSubCommands());
                subCommands.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final CommandBase subCommand = iterator.next();
                    Common.tell(sender, " &8\u2022 &b%s &8- &7%s", subCommand.getUsage(), subCommand.getDescription());
                }
                sender.sendMessage("");
                final Object[] args = { command.getName(), null };
                String string;
                if (command.getAliases().size() > 1) {
                    string = ", " + String.join(", ", command.getAliases());
                }
                else {
                    string = "";
                }
                final Object o;
                args[o] = string;
                final Object message;
                Common.tell(sender, (String)message, args);
                sender.sendMessage("");
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return null;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.pages.add" }, usage = "/dh page add <hologram> [content]", description = "Add a page to Hologram.", aliases = { "append" }, minArgs = 1)
    static class PageAddSub extends DecentCommand
    {
        public PageAddSub() {
            super("add");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final HologramPage page = hologram.addPage();
                if (page != null) {
                    String content = Settings.DEFAULT_TEXT;
                    if (args.length > 1) {
                        content = ((sender instanceof Player) ? Validator.getLineContent((Player)sender, args, 1) : Validator.getLineContent(args, 1));
                    }
                    page.addLine(new HologramLine(page, page.getNextLineLocation(), content));
                    hologram.save();
                    Lang.PAGE_ADDED.send(sender);
                }
                else {
                    Lang.PAGE_ADD_FAILED.send(sender);
                }
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length == 1) {
                    return TabCompleteHandler.getPartialMatches(args[0], PageAddSub.PLUGIN.getHologramManager().getHologramNames());
                }
                else if (args.length == 3 && (args[1].startsWith("#ICON:") || args[1].startsWith("#HEAD:") || args[1].startsWith("#SMALLHEAD:"))) {
                    return TabCompleteHandler.getPartialMatches(args[2], (Collection<String>)Arrays.stream(Material.values()).filter(DecentMaterial::isItem).map((Function<? super Material, ?>)Enum::name).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                }
                else if (args.length == 3 && args[1].startsWith("#ENTITY:")) {
                    return TabCompleteHandler.getPartialMatches(args[2], DecentEntityType.getAllowedEntityTypeNames());
                }
                else {
                    return null;
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.pages.insert" }, usage = "/dh page insert <hologram> <page> [content]", description = "Insert a page into Hologram.", minArgs = 2)
    static class PageInsertSub extends DecentCommand
    {
        public PageInsertSub() {
            super("insert");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final HologramPage page = hologram.insertPage(Validator.getInteger(args[1], Lang.PAGE_DOES_NOT_EXIST.getValue()) - 1);
                if (page != null) {
                    String content = Settings.DEFAULT_TEXT;
                    if (args.length > 2) {
                        content = Validator.getLineContent(args, 2);
                    }
                    page.addLine(new HologramLine(page, page.getNextLineLocation(), content));
                    hologram.save();
                    Lang.PAGE_INSERTED.send(sender);
                }
                else {
                    Lang.PAGE_INSERT_FAILED.send(sender);
                }
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length == 1) {
                    return TabCompleteHandler.getPartialMatches(args[0], PageInsertSub.PLUGIN.getHologramManager().getHologramNames());
                }
                else {
                    if (args.length == 2) {
                        final Hologram hologram = PageInsertSub.PLUGIN.getHologramManager().getHologram(args[0]);
                        if (hologram != null) {
                            return TabCompleteHandler.getPartialMatches(args[1], (Collection<String>)IntStream.rangeClosed(1, hologram.size()).boxed().map((Function<? super Integer, ?>)String::valueOf).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                        }
                    }
                    else if (args.length == 4 && (args[2].startsWith("#ICON:") || args[2].startsWith("#HEAD:") || args[2].startsWith("#SMALLHEAD:"))) {
                        return TabCompleteHandler.getPartialMatches(args[2], (Collection<String>)Arrays.stream(Material.values()).filter(DecentMaterial::isItem).map((Function<? super Material, ?>)Enum::name).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                    }
                    else if (args.length == 4 && args[2].startsWith("#ENTITY:")) {
                        TabCompleteHandler.getPartialMatches(args[3], DecentEntityType.getAllowedEntityTypeNames());
                    }
                    return null;
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.pages.remove" }, usage = "/dh page remove <hologram> <page>", description = "Remove a page from Hologram.", aliases = { "rm", "rem", "del", "delete" }, minArgs = 2)
    static class PageRemoveSub extends DecentCommand
    {
        public PageRemoveSub() {
            super("remove");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                hologram.removePage(Validator.getInteger(args[1], Lang.PAGE_DOES_NOT_EXIST.getValue()) - 1);
                if (hologram.size() == 0) {
                    hologram.delete();
                    Lang.PAGE_DELETED.send(sender);
                    Lang.HOLOGRAM_DELETED.send(sender);
                }
                else {
                    hologram.save();
                    Lang.PAGE_DELETED.send(sender);
                }
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_PAGES;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.pages.swap" }, usage = "/dh page swap <hologram> <page1> <page2>", description = "Swap two pages in a Hologram.", minArgs = 3)
    static class PageSwapSub extends DecentCommand
    {
        public PageSwapSub() {
            super("swap");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final int index1 = Validator.getInteger(args[1], Lang.PAGE_DOES_NOT_EXIST.getValue());
                final int index2 = Validator.getInteger(args[2], Lang.PAGE_DOES_NOT_EXIST.getValue());
                if (index1 == index2) {
                    Lang.PAGE_SWAP_SELF.send(sender);
                    return true;
                }
                else {
                    final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                    if (hologram.swapPages(index1 - 1, index2 - 1)) {
                        hologram.save();
                        Lang.PAGE_SWAPPED.send(sender);
                    }
                    else {
                        Lang.PAGE_SWAP_FAILED.send(sender);
                    }
                    return true;
                }
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length == 1) {
                    return TabCompleteHandler.getPartialMatches(args[0], PageSwapSub.PLUGIN.getHologramManager().getHologramNames());
                }
                else {
                    if (args.length == 2 || args.length == 3) {
                        final Hologram hologram = PageSwapSub.PLUGIN.getHologramManager().getHologram(args[0]);
                        if (hologram != null) {
                            return TabCompleteHandler.getPartialMatches(args[1], (Collection<String>)IntStream.rangeClosed(1, hologram.size()).boxed().map((Function<? super Integer, ?>)String::valueOf).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                        }
                    }
                    return null;
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.pages.switch" }, usage = "/dh page switch <hologram> <page> [player]", description = "Switch to a page in hologram.", aliases = { "go", "view" }, minArgs = 2)
    static class PageSwitchSub extends DecentCommand
    {
        public PageSwitchSub() {
            super("switch");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final int index = Validator.getInteger(args[1], Lang.PAGE_DOES_NOT_EXIST.getValue()) - 1;
                if (hologram.getPage(index) == null) {
                    Lang.PAGE_DOES_NOT_EXIST.send(sender);
                    return true;
                }
                else {
                    if (args.length > 2 && sender.hasPermission("dh.admin")) {
                        final Player player = Bukkit.getPlayer(args[2]);
                        if (player != null && player.isOnline()) {
                            hologram.show(player, index);
                            return true;
                        }
                    }
                    hologram.show((Player)sender, index);
                    return true;
                }
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_PAGES;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.pages.actions" }, usage = "/dh page actions <hologram> <page> <clickType> [listPage]", description = "List of click actions.", playerOnly = true, minArgs = 3)
    static class PageActionsSub extends DecentCommand
    {
        public PageActionsSub() {
            super("actions");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final HologramPage page = hologram.getPage(Validator.getInteger(args[1], Lang.PAGE_DOES_NOT_EXIST.getValue()) - 1);
                if (page == null) {
                    Lang.PAGE_DOES_NOT_EXIST.send(sender);
                    return true;
                }
                else {
                    final ClickType clickType = ClickType.fromString(args[2]);
                    if (clickType == null) {
                        Lang.CLICK_TYPE_DOES_NOT_EXIST.send(sender, args[2]);
                        return true;
                    }
                    else {
                        final List<Action> actions = page.getActions(clickType);
                        if (actions == null || actions.isEmpty()) {
                            Lang.ACTION_NO_ACTIONS.send(sender);
                            return true;
                        }
                        else {
                            final int currentPage = (args.length >= 4) ? (Validator.getInteger(args[3], "Page must be a valid integer.") - 1) : 0;
                            final ArrayList header = Lists.newArrayList((Object[])new String[] { "", " &3&lACTIONS LIST - #{page}", " &fList of all actions on a page.", "" });
                            final Function<Object, String> parseItem = action -> String.format(" &8\u2022 &b%s", action.toString());
                            final String commandFormat = "/dh actions " + args[0] + " " + args[1] + " " + args[2] + " %d";
                            Message.sendPaginatedMessage((Player)sender, currentPage, commandFormat, 15, header, null, actions, (Function<Action, String>)parseItem);
                            return true;
                        }
                    }
                }
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_PAGES_CLICK_TYPES;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.pages.clearactions" }, usage = "/dh page clearactions <hologram> <page> <clickType>", description = "Clear all click actions.", minArgs = 3)
    static class PageClearActionsSub extends DecentCommand
    {
        public PageClearActionsSub() {
            super("clearactions");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final HologramPage page = hologram.getPage(Validator.getInteger(args[1], Lang.PAGE_DOES_NOT_EXIST.getValue()) - 1);
                if (page == null) {
                    Lang.PAGE_DOES_NOT_EXIST.send(sender);
                    return true;
                }
                else {
                    final ClickType clickType = ClickType.fromString(args[2]);
                    if (clickType == null) {
                        Lang.CLICK_TYPE_DOES_NOT_EXIST.send(sender, args[2]);
                        return true;
                    }
                    else {
                        final List<Action> actions = page.getActions(clickType);
                        if (actions == null || actions.isEmpty()) {
                            Lang.ACTION_NO_ACTIONS.send(sender);
                            return true;
                        }
                        else {
                            page.clearActions(clickType);
                            hologram.save();
                            Lang.ACTION_CLEARED.send(sender);
                            return true;
                        }
                    }
                }
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_PAGES_CLICK_TYPES;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.pages.addactions" }, usage = "/dh page addaction <hologram> <page> <clickType> <action>", description = "Add a click action.", minArgs = 4)
    static class PageAddActionSub extends DecentCommand
    {
        public PageAddActionSub() {
            super("addaction");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final HologramPage page = hologram.getPage(Validator.getInteger(args[1], Lang.PAGE_DOES_NOT_EXIST.getValue()) - 1);
                if (page == null) {
                    Lang.PAGE_DOES_NOT_EXIST.send(sender);
                    return true;
                }
                else {
                    final ClickType clickType = ClickType.fromString(args[2]);
                    if (clickType == null) {
                        Lang.CLICK_TYPE_DOES_NOT_EXIST.send(sender, args[2]);
                        return true;
                    }
                    else {
                        final String actionString = String.join(" ", (CharSequence[])Arrays.copyOfRange(args, 3, args.length));
                        try {
                            final Action action = new Action(actionString);
                            page.addAction(clickType, action);
                        }
                        catch (final IllegalArgumentException e) {
                            Lang.ACTION_DOES_NOT_EXIST.send(sender);
                            return true;
                        }
                        hologram.save();
                        Lang.ACTION_ADDED.send(sender);
                        return true;
                    }
                }
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_PAGES_ACTIONS;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.pages.removeaction" }, usage = "/dh page removeaction <hologram> <page> <clickType> <index>", description = "Remove a click action.", aliases = { "remaction" }, minArgs = 4)
    static class PageRemoveActionSub extends DecentCommand
    {
        public PageRemoveActionSub() {
            super("removeaction");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final HologramPage page = hologram.getPage(Validator.getInteger(args[1], Lang.PAGE_DOES_NOT_EXIST.getValue()) - 1);
                if (page == null) {
                    Lang.PAGE_DOES_NOT_EXIST.send(sender);
                    return true;
                }
                else {
                    final ClickType clickType = ClickType.fromString(args[2]);
                    if (clickType == null) {
                        Lang.CLICK_TYPE_DOES_NOT_EXIST.send(sender, args[2]);
                        return true;
                    }
                    else {
                        final int index = Validator.getInteger(args[3], 1, page.getActions(clickType).size(), Lang.ACTION_DOES_NOT_EXIST.getValue());
                        page.removeAction(clickType, index - 1);
                        hologram.save();
                        Lang.ACTION_REMOVED.send(sender);
                        return true;
                    }
                }
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_PAGES_ACTION_INDEXES;
        }
    }
}
