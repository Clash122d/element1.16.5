// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.plugin.commands;

import org.bukkit.Location;
import java.util.Iterator;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import eu.decentsoftware.holograms.api.utils.message.Message;
import eu.decentsoftware.holograms.api.utils.Common;
import eu.decentsoftware.holograms.api.holograms.HologramLine;
import eu.decentsoftware.holograms.api.Settings;
import java.util.function.Predicate;
import eu.decentsoftware.holograms.api.utils.items.DecentMaterial;
import org.bukkit.Material;
import eu.decentsoftware.holograms.api.commands.DecentCommandException;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import java.util.Arrays;
import eu.decentsoftware.holograms.api.holograms.enums.EnumFlag;
import eu.decentsoftware.holograms.api.holograms.HologramPage;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import java.util.function.Function;
import java.util.stream.IntStream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import eu.decentsoftware.holograms.api.utils.entity.DecentEntityType;
import java.util.Locale;
import java.util.Collection;
import java.util.Collections;
import eu.decentsoftware.holograms.plugin.Validator;
import eu.decentsoftware.holograms.api.commands.TabCompleteHandler;
import eu.decentsoftware.holograms.api.Lang;
import eu.decentsoftware.holograms.api.commands.CommandHandler;
import eu.decentsoftware.holograms.api.commands.CommandBase;
import java.util.List;
import eu.decentsoftware.holograms.api.commands.CommandInfo;
import eu.decentsoftware.holograms.api.commands.DecentCommand;

@CommandInfo(permissions = { "dh.command.lines" }, usage = "/dh lines help", description = "All commands for editing hologram lines.", aliases = { "line", "l" })
public class LineSubCommand extends DecentCommand
{
    private static final List<String> items;
    
    public LineSubCommand() {
        super("lines");
        this.addSubCommand(new LineHelpSub());
        this.addSubCommand(new LineAddSub());
        this.addSubCommand(new LineInsertSub());
        this.addSubCommand(new LineSetSub());
        this.addSubCommand(new LineEditSub());
        this.addSubCommand(new LineRemoveSub());
        this.addSubCommand(new LineInfoSub());
        this.addSubCommand(new LineSwapSub());
        this.addSubCommand(new LineAlignSub());
        this.addSubCommand(new LineHeightSub());
        this.addSubCommand(new LineOffsetXSub());
        this.addSubCommand(new LineOffsetZSub());
        this.addSubCommand(new LineFlagAddSub());
        this.addSubCommand(new LineFlagRemoveSub());
        this.addSubCommand(new LinePermissionSub());
        this.addSubCommand(new LineFacingSub());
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
    
    protected static List<String> handleCommonArgs(final String[] args) {
        if (args.length == 1) {
            return getHologramNames(args[0]);
        }
        if (args.length == 2) {
            return getPages(args[0], args[1]);
        }
        if (args.length == 3) {
            return getLines(args[0], Validator.getInteger(args[1]), args[2]);
        }
        return Collections.emptyList();
    }
    
    protected static List<String> getHologramNames(final String token) {
        return TabCompleteHandler.getPartialMatches(token, LineSubCommand.PLUGIN.getHologramManager().getHologramNames());
    }
    
    protected static List<String> getContent(final String[] args) {
        if (args.length == 1 && args[0].startsWith("#")) {
            return TabCompleteHandler.getPartialMatches(args[0], "#ICON: ", "#HEAD: ", "#SMALLHEAD: ", "#ENTITY: ");
        }
        if (args.length == 2) {
            final String upperCase = args[0].toUpperCase(Locale.ROOT);
            switch (upperCase) {
                case "#ICON:":
                case "#HEAD:":
                case "#SMALLHEAD:": {
                    return TabCompleteHandler.getPartialMatches(args[1], LineSubCommand.items);
                }
                case "#ENTITY:": {
                    return TabCompleteHandler.getPartialMatches(args[1], DecentEntityType.getAllowedEntityTypeNames());
                }
            }
        }
        else if (args.length >= 3) {
            final String item = args[1].toUpperCase(Locale.ROOT);
            if (args[2].startsWith("(") && (item.contains("HEAD") || item.contains("SKULL"))) {
                final List<String> names = Bukkit.getOnlinePlayers().stream().map(player -> "(" + player.getName() + ")").collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
                if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
                    names.add("(%player_name%)");
                }
                if (Bukkit.getPluginManager().isPluginEnabled("HeadDatabase")) {
                    names.add("(HEADDATABASE_<id>)");
                }
                return TabCompleteHandler.getPartialMatches(args[args.length - 1], names);
            }
            final String lastArg = args[args.length - 1];
            if ("!ENCHANTED".regionMatches(true, 0, lastArg, 0, lastArg.length()) && args[0].toUpperCase(Locale.ROOT).startsWith("#ICON:")) {
                return Collections.singletonList("!ENCHANTED");
            }
        }
        return Collections.emptyList();
    }
    
    protected static List<String> getPages(final String hologramName, final String token) {
        final Hologram hologram = LineSubCommand.PLUGIN.getHologramManager().getHologram(hologramName);
        if (hologram != null) {
            return TabCompleteHandler.getPartialMatches(token, (Collection<String>)IntStream.rangeClosed(1, hologram.size()).boxed().map((Function<? super Integer, ?>)String::valueOf).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        }
        return Collections.emptyList();
    }
    
    protected static List<String> getLines(final String hologramName, final int pageIndex, final String token) {
        final Hologram hologram = LineSubCommand.PLUGIN.getHologramManager().getHologram(hologramName);
        if (hologram == null) {
            return Collections.emptyList();
        }
        final HologramPage page = hologram.getPage(pageIndex - 1);
        if (page != null) {
            return TabCompleteHandler.getPartialMatches(token, (Collection<String>)IntStream.rangeClosed(1, page.size()).boxed().map((Function<? super Integer, ?>)String::valueOf).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        }
        return Collections.emptyList();
    }
    
    protected static List<String> getFlags(final String token) {
        return TabCompleteHandler.getPartialMatches(token, (Collection<String>)Arrays.stream(EnumFlag.values()).map((Function<? super EnumFlag, ?>)Enum::name).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
    }
    
    static {
        items = Arrays.stream(Material.values()).filter(DecentMaterial::isItem).map((Function<? super Material, ?>)Enum::name).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    @CommandInfo(permissions = { "dh.command.lines.add" }, usage = "/dh line add <hologram> <page> [content]", description = "Add a line to Hologram.", aliases = { "append" }, minArgs = 2)
    static class LineAddSub extends DecentCommand
    {
        public LineAddSub() {
            super("add");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final HologramPage page = Validator.getHologramPage(hologram, args[1], Lang.PAGE_DOES_NOT_EXIST.getValue());
                final String content = (args.length > 2) ? ((sender instanceof Player) ? Validator.getLineContent((Player)sender, args, 2) : Validator.getLineContent(args, 2)) : Settings.DEFAULT_TEXT;
                final HologramLine line = new HologramLine(page, page.getNextLineLocation(), content);
                if (page.addLine(line)) {
                    hologram.save();
                    Lang.LINE_ADDED.send(sender);
                }
                else {
                    Lang.LINE_ADD_FAILED.send(sender);
                }
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length <= 2) {
                    return LineSubCommand.handleCommonArgs(args);
                }
                else {
                    return LineSubCommand.getContent(Arrays.copyOfRange(args, 2, args.length));
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.lines.align" }, usage = "/dh line align <hologram> <page> <line1> <line2> <X|Z|XZ|FACE>", description = "Align two lines in hologram on a specified axis or its facing angle.", minArgs = 5)
    static class LineAlignSub extends DecentCommand
    {
        public LineAlignSub() {
            super("align");
        }
        
        public CommandHandler getCommandHandler() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     5: areturn        
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException: Cannot invoke "com.strobel.assembler.metadata.TypeReference.getSimpleType()" because the return value of "com.strobel.decompiler.ast.Variable.getType()" is null
            //     at com.strobel.decompiler.languages.java.ast.NameVariables.generateNameForVariable(NameVariables.java:252)
            //     at com.strobel.decompiler.languages.java.ast.NameVariables.assignNamesToVariables(NameVariables.java:185)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.nameVariables(AstMethodBodyBuilder.java:1482)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.populateVariables(AstMethodBodyBuilder.java:1411)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:210)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
            //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
            //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
            //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length <= 3) {
                    return LineSubCommand.handleCommonArgs(args);
                }
                else if (args.length == 4) {
                    return LineSubCommand.getLines(args[0], Validator.getInteger(args[1]), args[3]);
                }
                else if (args.length == 5) {
                    return TabCompleteHandler.getPartialMatches(args[4], "X", "Z", "XZ");
                }
                else {
                    return Collections.emptyList();
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.lines.edit" }, usage = "/dh line edit <hologram> <page> <line>", description = "Edit a line.", aliases = { "e" }, playerOnly = true, minArgs = 3)
    static class LineEditSub extends DecentCommand
    {
        public LineEditSub() {
            super("edit");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final HologramPage page = Validator.getHologramPage(hologram, args[1], Lang.PAGE_DOES_NOT_EXIST.getValue());
                final HologramLine line = Validator.getHologramLine(page, Validator.getInteger(args[2], Lang.LINE_DOES_NOT_EXIST.getValue()));
                final String suggest = String.format("/dh l set %s %s %s %s", args[0], args[1], args[2], line.getContent());
                final String message = Common.colorize(Lang.LINE_EDIT.getValue().replace("{prefix}", Common.PREFIX));
                final String hoverFormat = Common.colorize(Lang.LINE_EDIT_HOVER.getValue().replace("{prefix}", Common.PREFIX));
                final String hover = String.format(hoverFormat, suggest);
                sender.sendMessage("");
                Message.sendHoverSuggest((Player)sender, message, hover, suggest);
                sender.sendMessage("");
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> LineSubCommand.handleCommonArgs(args);
        }
    }
    
    @CommandInfo(permissions = { "dh.command.lines.addflag" }, usage = "/dh line addflag <hologram> <page> <line> <flag>", description = "Add a flag to line.", minArgs = 4)
    static class LineFlagAddSub extends DecentCommand
    {
        public LineFlagAddSub() {
            super("addflag");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final HologramPage page = Validator.getHologramPage(hologram, args[1], Lang.PAGE_DOES_NOT_EXIST.getValue());
                final HologramLine line = Validator.getHologramLine(page, Validator.getInteger(args[2], Lang.LINE_DOES_NOT_EXIST.getValue()));
                final EnumFlag flag = Validator.getFlag(args[3], String.format("%s&cFlag \"%s\" wasn't found.", Common.PREFIX, args[2]));
                if (line != null) {
                    line.addFlags(flag);
                    hologram.save();
                    Lang.LINE_FLAG_ADDED.send(sender, flag.name());
                }
                else {
                    Lang.LINE_DOES_NOT_EXIST.send(sender);
                }
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length <= 3) {
                    return LineSubCommand.handleCommonArgs(args);
                }
                else {
                    return LineSubCommand.getFlags(args[3]);
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.lines.removeflag" }, usage = "/dh line removeflag <hologram> <page> <line> <flag>", description = "Remove a flag from line.", minArgs = 4)
    static class LineFlagRemoveSub extends DecentCommand
    {
        public LineFlagRemoveSub() {
            super("removeflag");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final HologramPage page = Validator.getHologramPage(hologram, args[1], Lang.PAGE_DOES_NOT_EXIST.getValue());
                final HologramLine line = Validator.getHologramLine(page, Validator.getInteger(args[2], Lang.LINE_DOES_NOT_EXIST.getValue()));
                final EnumFlag flag = Validator.getFlag(args[3], String.format("%s&cFlag \"%s\" wasn't found.", Common.PREFIX, args[2]));
                if (line != null) {
                    line.removeFlags(flag);
                    hologram.save();
                    Lang.LINE_FLAG_REMOVED.send(sender, flag.name());
                }
                else {
                    Lang.LINE_DOES_NOT_EXIST.send(sender);
                }
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length <= 3) {
                    return LineSubCommand.handleCommonArgs(args);
                }
                else {
                    return LineSubCommand.getFlags(args[3]);
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.lines.height" }, usage = "/dh line height <hologram> <page> <line> <height>", description = "Set height of a line.", aliases = { "setheight" }, minArgs = 4)
    static class LineHeightSub extends DecentCommand
    {
        public LineHeightSub() {
            super("height");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final HologramPage page = Validator.getHologramPage(hologram, args[1], Lang.PAGE_DOES_NOT_EXIST.getValue());
                final HologramLine line = Validator.getHologramLine(page, Validator.getInteger(args[2], Lang.LINE_DOES_NOT_EXIST.getValue()));
                if (line != null) {
                    line.setHeight(Validator.getDouble(args[3], 0.0, 2.5, String.format("Height must be a valid number in range. (Min: %.2f, Max: %.2f)", 0.0, 2.5)));
                    hologram.realignLines();
                    hologram.save();
                    Lang.LINE_HEIGHT_SET.send(sender);
                }
                else {
                    Lang.LINE_DOES_NOT_EXIST.send(sender);
                }
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length <= 3) {
                    return LineSubCommand.handleCommonArgs(args);
                }
                else {
                    return Collections.emptyList();
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.lines.help" }, usage = "/dh line help", description = "Show help for lines.", aliases = { "?" })
    static class LineHelpSub extends DecentCommand
    {
        public LineHelpSub() {
            super("help");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                sender.sendMessage("");
                Common.tell(sender, " &3&lDECENT HOLOGRAMS HELP (LINES)");
                Common.tell(sender, " All commands for editing hologram lines.");
                sender.sendMessage("");
                final CommandBase command = LineHelpSub.PLUGIN.getCommandManager().getMainCommand().getSubCommand("lines");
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
    
    @CommandInfo(permissions = { "dh.command.lines.info" }, usage = "/dh line info <hologram> <page> <line>", description = "Show info about line.", minArgs = 3)
    static class LineInfoSub extends DecentCommand
    {
        public LineInfoSub() {
            super("info");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final HologramPage page = Validator.getHologramPage(hologram, args[1], Lang.PAGE_DOES_NOT_EXIST.getValue());
                final int index = Validator.getInteger(args[2], Lang.LINE_DOES_NOT_EXIST.getValue());
                final HologramLine line = Validator.getHologramLine(page, index);
                final Location loc = line.getLocation();
                sender.sendMessage("");
                Common.tell(sender, " &3&lHOLOGRAM LINE INFO");
                Common.tell(sender, " General information about a line");
                sender.sendMessage("");
                Common.tell(sender, " &8\u2022 &7Hologram: &b%s", hologram.getName());
                Common.tell(sender, " &8\u2022 &7Index: &b%d", index);
                Common.tell(sender, " &8\u2022 &7Location: &b%s, %.2f, %.2f, %.2f", loc.getWorld().getName(), loc.getX(), loc.getY(), loc.getZ());
                sender.sendMessage(Common.colorize(" &8\u2022 &7Content: &b") + line.getContent());
                Common.tell(sender, " &8\u2022 &7Height: &b%f", line.getHeight());
                Common.tell(sender, " &8\u2022 &7OffsetX: &b%f", line.getOffsetX());
                Common.tell(sender, " &8\u2022 &7OffsetY: &b%f", line.getOffsetY());
                Common.tell(sender, " &8\u2022 &7OffsetZ: &b%f", line.getOffsetZ());
                sender.sendMessage("");
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> LineSubCommand.handleCommonArgs(args);
        }
    }
    
    @CommandInfo(permissions = { "dh.command.lines.insert" }, usage = "/dh line insert <hologram> <page> <line> [content]", description = "Insert a line into Hologram.", minArgs = 3)
    static class LineInsertSub extends DecentCommand
    {
        public LineInsertSub() {
            super("insert");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final HologramPage page = Validator.getHologramPage(hologram, args[1], Lang.PAGE_DOES_NOT_EXIST.getValue());
                final int index = Validator.getInteger(args[2], Lang.LINE_DOES_NOT_EXIST.getValue());
                final HologramLine prevLine = Validator.getHologramLine(page, index);
                final String content = (args.length > 3) ? ((sender instanceof Player) ? Validator.getLineContent((Player)sender, args, 3) : Validator.getLineContent(args, 3)) : Settings.DEFAULT_TEXT;
                final HologramLine line = new HologramLine(page, prevLine.getLocation(), content);
                if (page.insertLine(index - 1, line)) {
                    hologram.save();
                    Lang.LINE_INSERTED.send(sender);
                }
                else {
                    Lang.LINE_INSERT_FAILED.send(sender);
                }
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length <= 3) {
                    return LineSubCommand.handleCommonArgs(args);
                }
                else {
                    return LineSubCommand.getContent(Arrays.copyOfRange(args, 3, args.length));
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.lines.offsetx" }, usage = "/dh line offsetX <hologram> <page> <line> <offset>", description = "Set an X offset of a line.", aliases = { "xoffset", "offx", "xoff" }, minArgs = 4)
    static class LineOffsetXSub extends DecentCommand
    {
        public LineOffsetXSub() {
            super("offsetx");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final HologramPage page = Validator.getHologramPage(hologram, args[1], Lang.PAGE_DOES_NOT_EXIST.getValue());
                final HologramLine line = Validator.getHologramLine(page, Validator.getInteger(args[2], Lang.LINE_DOES_NOT_EXIST.getValue()));
                if (line != null) {
                    line.setOffsetX(Validator.getDouble(args[3], -2.5, 2.5, String.format("OffsetX must be a valid number in range. (Min: %.2f, Max: %.2f)", -2.5, 2.5)));
                    page.realignLines();
                    hologram.save();
                    Lang.LINE_OFFSETX_SET.send(sender);
                }
                else {
                    Lang.LINE_DOES_NOT_EXIST.send(sender);
                }
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> LineSubCommand.handleCommonArgs(args);
        }
    }
    
    @CommandInfo(permissions = { "dh.command.lines.offsetz" }, usage = "/dh line offsetZ <hologram> <page> <line> <offset>", description = "Set an Z offset of a line.", aliases = { "zoffset", "offz", "zoff" }, minArgs = 4)
    static class LineOffsetZSub extends DecentCommand
    {
        public LineOffsetZSub() {
            super("offsetz");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final HologramPage page = Validator.getHologramPage(hologram, args[1], Lang.PAGE_DOES_NOT_EXIST.getValue());
                final HologramLine line = Validator.getHologramLine(page, Validator.getInteger(args[2], Lang.LINE_DOES_NOT_EXIST.getValue()));
                if (line != null) {
                    line.setOffsetZ(Validator.getDouble(args[3], -2.5, 2.5, String.format("OffsetZ must be a valid number in range. (Min: %.2f, Max: %.2f)", -2.5, 2.5)));
                    page.realignLines();
                    hologram.save();
                    Lang.LINE_OFFSETZ_SET.send(sender);
                }
                else {
                    Lang.LINE_DOES_NOT_EXIST.send(sender);
                }
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> LineSubCommand.handleCommonArgs(args);
        }
    }
    
    @CommandInfo(permissions = { "dh.command.lines.setpermission" }, usage = "/dh line setpermission <hologram> <page> <line> [permission]", description = "Set line permission.", aliases = { "permission", "setperm", "perm" }, minArgs = 3)
    static class LinePermissionSub extends DecentCommand
    {
        public LinePermissionSub() {
            super("setpermission");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final HologramPage page = Validator.getHologramPage(hologram, args[1], Lang.PAGE_DOES_NOT_EXIST.getValue());
                final HologramLine line = Validator.getHologramLine(page, Validator.getInteger(args[2], Lang.LINE_DOES_NOT_EXIST.getValue()));
                if (line != null) {
                    if (args.length >= 4) {
                        line.setPermission(args[3]);
                        Lang.LINE_PERMISSION_SET.send(sender, args[3]);
                    }
                    else {
                        line.setPermission(null);
                        Lang.LINE_PERMISSION_REMOVED.send(sender);
                    }
                    hologram.save();
                }
                else {
                    Lang.LINE_DOES_NOT_EXIST.send(sender);
                }
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> LineSubCommand.handleCommonArgs(args);
        }
    }
    
    @CommandInfo(permissions = { "dh.command.lines.remove" }, usage = "/dh line remove <hologram> <page> <line>", description = "Remove a line from Hologram.", aliases = { "rm", "rem", "del", "delete" }, minArgs = 3)
    static class LineRemoveSub extends DecentCommand
    {
        public LineRemoveSub() {
            super("remove");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final int pageIndex = Validator.getInteger(args[1], 1, hologram.size(), Lang.PAGE_DOES_NOT_EXIST.getValue());
                final HologramPage page = Validator.getHologramPage(hologram, pageIndex, Lang.PAGE_DOES_NOT_EXIST.getValue());
                final int index = Validator.getInteger(args[2], Lang.LINE_DOES_NOT_EXIST.getValue());
                page.removeLine(index - 1);
                if (page.size() == 0) {
                    hologram.removePage(pageIndex - 1);
                    Lang.LINE_REMOVED.send(sender);
                    Lang.PAGE_DELETED.send(sender);
                }
                else {
                    hologram.save();
                    Lang.LINE_REMOVED.send(sender);
                }
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> LineSubCommand.handleCommonArgs(args);
        }
    }
    
    @CommandInfo(permissions = { "dh.command.lines.set" }, usage = "/dh line set <hologram> <page> <line> <content>", description = "Set a line in Hologram.", minArgs = 4)
    static class LineSetSub extends DecentCommand
    {
        public LineSetSub() {
            super("set");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final HologramPage page = Validator.getHologramPage(hologram, args[1], Lang.PAGE_DOES_NOT_EXIST.getValue());
                final int index = Validator.getInteger(args[2], Lang.LINE_DOES_NOT_EXIST.getValue());
                final String content = (sender instanceof Player) ? Validator.getLineContent((Player)sender, args, 3) : Validator.getLineContent(args, 3);
                if (page.setLine(index - 1, content)) {
                    hologram.save();
                    Lang.LINE_SET.send(sender);
                }
                else {
                    Lang.LINE_DOES_NOT_EXIST.send(sender, index);
                }
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length <= 3) {
                    return LineSubCommand.handleCommonArgs(args);
                }
                else {
                    return LineSubCommand.getContent(Arrays.copyOfRange(args, 3, args.length));
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.lines.swap" }, usage = "/dh line swap <hologram> <page> <line1> <line2>", description = "Swap two lines in a Hologram.", minArgs = 4)
    static class LineSwapSub extends DecentCommand
    {
        public LineSwapSub() {
            super("swap");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final int index1 = Validator.getInteger(args[2], Lang.LINE_DOES_NOT_EXIST.getValue());
                final int index2 = Validator.getInteger(args[3], Lang.LINE_DOES_NOT_EXIST.getValue());
                if (index1 == index2) {
                    Lang.LINE_SWAP_SELF.send(sender);
                    return true;
                }
                else {
                    final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                    final HologramPage page = Validator.getHologramPage(hologram, args[1], Lang.PAGE_DOES_NOT_EXIST.getValue());
                    if (page.swapLines(index1 - 1, index2 - 1)) {
                        hologram.save();
                        Lang.LINE_SWAPPED.send(sender);
                    }
                    else {
                        Lang.LINE_SWAP_FAILED.send(sender);
                    }
                    return true;
                }
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length <= 3) {
                    return LineSubCommand.handleCommonArgs(args);
                }
                else {
                    return LineSubCommand.getLines(args[0], Validator.getInteger(args[1]), args[3]);
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.lines.setfacing" }, usage = "/dh line setfacing <hologram> <page> <line> <facing>", description = "Set facing direction of a line.", aliases = { "facing", "setface", "face" }, minArgs = 4)
    public static class LineFacingSub extends DecentCommand
    {
        public LineFacingSub() {
            super("setfacing");
        }
        
        public CommandHandler getCommandHandler() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     5: areturn        
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException: Cannot invoke "com.strobel.assembler.metadata.TypeReference.getSimpleType()" because the return value of "com.strobel.decompiler.ast.Variable.getType()" is null
            //     at com.strobel.decompiler.languages.java.ast.NameVariables.generateNameForVariable(NameVariables.java:252)
            //     at com.strobel.decompiler.languages.java.ast.NameVariables.assignNamesToVariables(NameVariables.java:185)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.nameVariables(AstMethodBodyBuilder.java:1482)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.populateVariables(AstMethodBodyBuilder.java:1411)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:210)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
            //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
            //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
            //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length <= 3) {
                    return LineSubCommand.handleCommonArgs(args);
                }
                else {
                    return TabCompleteHandler.getPartialMatches(args[3], "NORTH", "EAST", "SOUTH", "WEST");
                }
            };
        }
    }
}
