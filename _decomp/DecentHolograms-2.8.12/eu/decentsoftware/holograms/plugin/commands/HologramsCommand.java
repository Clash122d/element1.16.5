// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.plugin.commands;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import eu.decentsoftware.holograms.plugin.convertors.ConvertorResult;
import eu.decentsoftware.holograms.api.convertor.IConvertor;
import java.io.File;
import eu.decentsoftware.holograms.plugin.convertors.ConvertorType;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import org.bukkit.Location;
import java.util.function.Function;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import java.util.List;
import eu.decentsoftware.holograms.api.utils.message.Message;
import org.bukkit.entity.Player;
import eu.decentsoftware.holograms.plugin.Validator;
import eu.decentsoftware.holograms.api.utils.Common;
import com.google.common.collect.Lists;
import eu.decentsoftware.holograms.api.utils.scheduler.S;
import eu.decentsoftware.holograms.api.commands.DecentCommandException;
import org.bukkit.command.CommandSender;
import eu.decentsoftware.holograms.api.commands.TabCompleteHandler;
import eu.decentsoftware.holograms.api.Lang;
import eu.decentsoftware.holograms.api.commands.CommandHandler;
import eu.decentsoftware.holograms.api.commands.CommandBase;
import eu.decentsoftware.holograms.api.commands.CommandInfo;
import eu.decentsoftware.holograms.api.commands.DecentCommand;

@CommandInfo(aliases = { "holograms", "hologram", "dh", "holo" }, permissions = { "dh.default", "dh.command.decentholograms" }, usage = "/dh <args>", description = "The main DecentHolograms Command.")
public class HologramsCommand extends DecentCommand
{
    public HologramsCommand() {
        super("decentholograms");
        this.addSubCommand(new HelpSubCommand());
        this.addSubCommand(new ReloadSubCommand());
        this.addSubCommand(new ListSubCommand());
        this.addSubCommand(new HologramSubCommand());
        this.addSubCommand(new LineSubCommand());
        this.addSubCommand(new FeatureSubCommand());
        this.addSubCommand(new PageSubCommand());
        this.addSubCommand(new ConvertSubCommand());
        this.addSubCommand(new VersionSubCommand());
        this.addSubCommand(new HologramSubCommand.HologramCreateSub());
        this.addSubCommand(new HologramSubCommand.HologramDeleteSub());
        this.addSubCommand(new HologramSubCommand.HologramCloneSub());
        this.addSubCommand(new HologramSubCommand.HologramEnableSub());
        this.addSubCommand(new HologramSubCommand.HologramDisableSub());
        this.addSubCommand(new HologramSubCommand.HologramAlignSub());
        this.addSubCommand(new HologramSubCommand.HologramCenterSub());
        this.addSubCommand(new HologramSubCommand.HologramInfoSub());
        this.addSubCommand(new HologramSubCommand.HologramNearSub());
        this.addSubCommand(new HologramSubCommand.HologramTeleportSub());
        this.addSubCommand(new HologramSubCommand.HologramMoveSub());
        this.addSubCommand(new HologramSubCommand.HologramMovehereSub());
    }
    
    public CommandHandler getCommandHandler() {
        return (sender, args) -> {
            if (sender.hasPermission("dh.admin")) {
                if (args.length == 0) {
                    Lang.USE_HELP.send(sender);
                    return true;
                }
                else {
                    Lang.UNKNOWN_SUB_COMMAND.send(sender);
                    Lang.USE_HELP.send(sender);
                }
            }
            else {
                Lang.sendVersionMessage(sender);
            }
            return true;
        };
    }
    
    public TabCompleteHandler getTabCompleteHandler() {
        return null;
    }
    
    @CommandInfo(permissions = { "dh.command.test" }, usage = "/dh test", playerOnly = true, minArgs = 1, description = "Test command.")
    public static class TestSubCommand extends DecentCommand
    {
        public TestSubCommand() {
            super("test");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> true;
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return null;
        }
    }
    
    @CommandInfo(permissions = { "dh.default", "dh.command.version" }, usage = "/dh version", aliases = { "ver", "about" }, description = "Shows some info about your current DecentHolograms version.")
    public static class VersionSubCommand extends DecentCommand
    {
        public VersionSubCommand() {
            super("version");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                Lang.sendVersionMessage(sender);
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return null;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.reload" }, usage = "/dh reload", description = "Reload the plugin.")
    public static class ReloadSubCommand extends DecentCommand
    {
        public ReloadSubCommand() {
            super("reload");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                S.async(() -> {
                    final long start = System.currentTimeMillis();
                    ReloadSubCommand.PLUGIN.reload();
                    final long end = System.currentTimeMillis();
                    Lang.RELOADED.send(sender, end - start);
                    return;
                });
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return null;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.list" }, usage = "/dh list [page]", description = "Show list of all Holograms.", playerOnly = true)
    public static class ListSubCommand extends DecentCommand
    {
        public ListSubCommand() {
            super("list");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final ArrayList holograms = Lists.newArrayList((Iterable)ListSubCommand.PLUGIN.getHologramManager().getHolograms());
                if (holograms.isEmpty()) {
                    Common.tell(sender, "%sThere are currently no holograms.", Common.PREFIX);
                    return true;
                }
                else {
                    final int currentPage = (args.length >= 1) ? (Validator.getInteger(args[0], "Page must be a valid integer.") - 1) : 0;
                    final ArrayList header = Lists.newArrayList((Object[])new String[] { "", " &3&lHOLOGRAM LIST - #" + (currentPage + 1), " &fList of all existing holograms.", "" });
                    final Function<Object, String> parseItem = hologram -> {
                        final Location l = hologram.getLocation();
                        final String name = (hologram.isEnabled() ? "" : "&c") + hologram.getName();
                        return String.format(" &8\u2022 &b%s &8| &7%s, %.2f, %.2f, %.2f", name, l.getWorld().getName(), l.getX(), l.getY(), l.getZ());
                    };
                    Message.sendPaginatedMessage((Player)sender, currentPage, "/dh list %d", 15, header, null, holograms, (Function<Hologram, String>)parseItem);
                    return true;
                }
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length != 1) {
                    return null;
                }
                else {
                    int holograms = ListSubCommand.PLUGIN.getHologramManager().getHolograms().size();
                    if (holograms == 0) {
                        return null;
                    }
                    else {
                        final ArrayList<String> pages = new ArrayList<String>();
                        int page = 0;
                        while (holograms > 0) {
                            ++page;
                            pages.add(String.valueOf(page));
                            holograms -= 15;
                        }
                        return TabCompleteHandler.getPartialMatches(args[0], pages);
                    }
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.help" }, usage = "/dh help", description = "Show general help.", aliases = { "?" })
    public static class HelpSubCommand extends DecentCommand
    {
        public HelpSubCommand() {
            super("help");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                sender.sendMessage("");
                Common.tell(sender, " &3&lDECENT HOLOGRAMS HELP");
                Common.tell(sender, " All general commands.");
                sender.sendMessage("");
                final CommandBase command = HelpSubCommand.PLUGIN.getCommandManager().getMainCommand();
                final ArrayList subCommands = Lists.newArrayList((Iterable)command.getSubCommands());
                subCommands.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final CommandBase subCommand = iterator.next();
                    if (subCommand.getClass().toString().contains("HologramSubCommand")) {
                        continue;
                    }
                    else {
                        Common.tell(sender, " &8\u2022 &b%s &8- &7%s", subCommand.getUsage(), subCommand.getDescription());
                    }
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
    
    @CommandInfo(permissions = { "dh.command.convert" }, usage = "/dh convert <plugin> [file]", description = "Convert holograms from given plugin.", minArgs = 1)
    public static class ConvertSubCommand extends DecentCommand
    {
        public ConvertSubCommand() {
            super("convert");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final ConvertorType convertorType = ConvertorType.fromString(args[0]);
                final String path = (args.length >= 2) ? args[0] : null;
                if (convertorType == null) {
                    Common.tell(sender, "%s&cCannot convert Holograms! Unknown plugin '%s' provided", Common.PREFIX, args[0]);
                    return true;
                }
                else {
                    final long startTime = System.currentTimeMillis();
                    final IConvertor convertor = convertorType.getConvertor();
                    if (convertor == null) {
                        Common.tell(sender, "%s&cCannot convert Holograms! Unknown plugin '%s' provided", Common.PREFIX, args[0]);
                        return true;
                    }
                    else {
                        Common.tell(sender, "%sConverting holograms from %s...", Common.PREFIX, convertorType.getName());
                        if (convertorType.isLimited()) {
                            Common.tell(sender, "%s&6NOTE: %s support is limited!", Common.PREFIX, convertorType.getName());
                        }
                        ConvertorResult result;
                        if (path != null) {
                            final File file = new File(path);
                            result = convertor.convert(file);
                        }
                        else {
                            result = convertor.convert();
                        }
                        this.sendResult(sender, startTime, result);
                        return true;
                    }
                }
            };
        }
        
        public void sendResult(final CommandSender sender, final long startTime, final ConvertorResult result) {
            Common.tell(sender, "%sConverted %d hologram(s) in %s ms!", Common.PREFIX, result.getTotalCount(), System.currentTimeMillis() - startTime);
            Common.tell(sender, "%s- &a%d successful", Common.PREFIX, result.getSuccessCount());
            Common.tell(sender, "%s- &e%d skipped", Common.PREFIX, result.getSkippedCount());
            Common.tell(sender, "%s- &c%d failed", Common.PREFIX, result.getFailedCount());
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length == 1) {
                    return TabCompleteHandler.getPartialMatches(args[0], (Collection<String>)Arrays.stream(ConvertorType.values()).map((Function<? super ConvertorType, ?>)ConvertorType::getName).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                }
                else {
                    return null;
                }
            };
        }
    }
}
