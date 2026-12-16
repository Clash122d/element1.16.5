// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.plugin.commands;

import eu.decentsoftware.holograms.api.utils.message.Message;
import java.util.Iterator;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import eu.decentsoftware.holograms.api.utils.Common;
import eu.decentsoftware.holograms.api.holograms.enums.EnumFlag;
import eu.decentsoftware.holograms.api.holograms.DisableCause;
import eu.decentsoftware.holograms.api.utils.entity.DecentEntityType;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.function.Predicate;
import eu.decentsoftware.holograms.api.utils.items.DecentMaterial;
import java.util.Arrays;
import org.bukkit.Material;
import eu.decentsoftware.holograms.api.holograms.HologramPage;
import eu.decentsoftware.holograms.api.holograms.HologramLine;
import eu.decentsoftware.holograms.api.Settings;
import org.bukkit.entity.Player;
import eu.decentsoftware.holograms.api.utils.location.LocationUtils;
import org.bukkit.Location;
import java.util.List;
import java.util.Collection;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import eu.decentsoftware.holograms.plugin.Validator;
import eu.decentsoftware.holograms.api.commands.DecentCommandException;
import org.bukkit.command.CommandSender;
import eu.decentsoftware.holograms.api.commands.TabCompleteHandler;
import eu.decentsoftware.holograms.api.Lang;
import eu.decentsoftware.holograms.api.commands.CommandHandler;
import eu.decentsoftware.holograms.api.commands.CommandBase;
import eu.decentsoftware.holograms.api.commands.CommandInfo;
import eu.decentsoftware.holograms.api.commands.DecentCommand;

@CommandInfo(permissions = { "dh.command.holograms" }, usage = "/dh holograms help", description = "All commands for editing holograms.", aliases = { "hologram", "holo", "h" })
public class HologramSubCommand extends DecentCommand
{
    public HologramSubCommand() {
        super("holograms");
        this.addSubCommand(new HologramHelpSub());
        this.addSubCommand(new HologramEnableSub());
        this.addSubCommand(new HologramDisableSub());
        this.addSubCommand(new HologramCreateSub());
        this.addSubCommand(new HologramUpdateSub());
        this.addSubCommand(new HologramCloneSub());
        this.addSubCommand(new HologramDeleteSub());
        this.addSubCommand(new HologramInfoSub());
        this.addSubCommand(new HologramLinesSub());
        this.addSubCommand(new HologramTeleportSub());
        this.addSubCommand(new HologramMovehereSub());
        this.addSubCommand(new HologramMoveSub());
        this.addSubCommand(new HologramCenterSub());
        this.addSubCommand(new HologramAlignSub());
        this.addSubCommand(new HologramNearSub());
        this.addSubCommand(new HologramDownOriginSub());
        this.addSubCommand(new HologramFacingSub());
        this.addSubCommand(new HologramFlagAddSub());
        this.addSubCommand(new HologramFlagRemoveSub());
        this.addSubCommand(new HologramPermissionSub());
        this.addSubCommand(new HologramDisplayRangeSub());
        this.addSubCommand(new HologramUpdateRangeSub());
        this.addSubCommand(new HologramUpdateIntervalSub());
        this.addSubCommand(new HologramRenameSub());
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
    
    @CommandInfo(permissions = { "dh.command.holograms.update" }, usage = "/dh hologram update <hologram>", description = "Update a Hologram.", minArgs = 1)
    public static class HologramUpdateSub extends DecentCommand
    {
        public HologramUpdateSub() {
            super("update");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                if (hologram.isEnabled()) {
                    hologram.hideAll();
                    hologram.showAll();
                }
                Lang.HOLOGRAM_UPDATED.send(sender);
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_NAMES;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.align" }, usage = "/dh hologram align <hologram> <X|Y|Z|XZ|FACE> <otherHologram>", description = "Align hologram with other hologram on a specified axis or its facing angle.", minArgs = 3)
    public static class HologramAlignSub extends DecentCommand
    {
        public HologramAlignSub() {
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
                if (args.length == 1 || args.length == 3) {
                    return TabCompleteHandler.getPartialMatches(args[0], HologramAlignSub.PLUGIN.getHologramManager().getHologramNames());
                }
                else if (args.length == 2) {
                    return TabCompleteHandler.getPartialMatches(args[1], "X", "Y", "Z", "XZ", "FACE", "FACING");
                }
                else {
                    return null;
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.center" }, usage = "/dh hologram center <hologram>", description = "Move a Hologram into the center of a block.", minArgs = 1)
    public static class HologramCenterSub extends DecentCommand
    {
        public HologramCenterSub() {
            super("center");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final Location location = hologram.getLocation();
                final int x = (int)location.getX();
                final int z = (int)location.getZ();
                location.setX((x > location.getX()) ? (x - 0.5) : (x + 0.5));
                location.setZ((z > location.getZ()) ? (z - 0.5) : (z + 0.5));
                hologram.setLocation(location);
                hologram.realignLines();
                hologram.save();
                Lang.HOLOGRAM_MOVED.send(sender);
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_NAMES;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.clone" }, usage = "/dh hologram clone <hologram> <name> [temp] [-l:<world:x:y:z>]", description = "Clone an existing Hologram.", aliases = { "copy" }, minArgs = 2)
    public static class HologramCloneSub extends DecentCommand
    {
        public HologramCloneSub() {
            super("clone");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                if (Hologram.getCachedHologramNames().contains(args[1])) {
                    Lang.HOLOGRAM_ALREADY_EXISTS.send(sender, args[1]);
                    return true;
                }
                else {
                    final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                    boolean containsLocation = false;
                    boolean temp = false;
                    Location location = null;
                    if (args.length >= 3) {
                        for (int i = 2; i < args.length; ++i) {
                            final String s = args[i];
                            if (s.toLowerCase().startsWith("-l:")) {
                                final String locationString = s.substring(3);
                                location = LocationUtils.asLocation(locationString);
                                if (location != null) {
                                    containsLocation = true;
                                    break;
                                }
                            }
                            else {
                                temp = Validator.getBoolean(args[2], "Value of temp must be true or false.");
                            }
                        }
                    }
                    if (!(sender instanceof Player) && !containsLocation) {
                        Lang.ONLY_PLAYER.send(sender);
                        return true;
                    }
                    else {
                        if (location == null) {
                            final Player player = (Player)sender;
                            location = (Settings.HOLOGRAMS_EYE_LEVEL_POSITIONING ? player.getEyeLocation() : player.getLocation());
                        }
                        final Hologram clone = hologram.clone(args[1], location, temp);
                        clone.save();
                        clone.showAll();
                        clone.realignLines();
                        HologramCloneSub.PLUGIN.getHologramManager().registerHologram(clone);
                        Lang.HOLOGRAM_CLONED.send(sender);
                        return true;
                    }
                }
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_NAMES;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.create" }, usage = "/dh hologram create <name> [-l:world:x:y:z] [content]", description = "Create new Hologram.", aliases = { "new", "c" }, minArgs = 1)
    public static class HologramCreateSub extends DecentCommand
    {
        public HologramCreateSub() {
            super("create");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final String hologramName = args[0];
                if (!hologramName.matches("[a-zA-Z0-9_-]+")) {
                    Lang.HOLOGRAM_INVALID_NAME.send(sender, hologramName);
                    return true;
                }
                else if (HologramCreateSub.PLUGIN.getHologramManager().containsHologram(hologramName)) {
                    Lang.HOLOGRAM_ALREADY_EXISTS.send(sender, hologramName);
                    return true;
                }
                else {
                    boolean containsLocation = false;
                    Location location = null;
                    if (args.length >= 2 && args[1].toLowerCase().startsWith("-l:")) {
                        final String locationString = args[1].substring(3);
                        location = LocationUtils.asLocation(locationString);
                        containsLocation = (location != null);
                    }
                    if (!(sender instanceof Player) && !containsLocation) {
                        Lang.ONLY_PLAYER.send(sender);
                        return true;
                    }
                    else {
                        if (location == null) {
                            final Player player = (Player)sender;
                            location = (Settings.HOLOGRAMS_EYE_LEVEL_POSITIONING ? player.getEyeLocation() : player.getLocation());
                        }
                        final String content = Validator.getLineContent(args, containsLocation ? 2 : 1);
                        final Hologram hologram = new Hologram(hologramName, location);
                        final HologramPage page = hologram.getPage(0);
                        final HologramLine line = new HologramLine(page, page.getNextLineLocation(), content);
                        page.addLine(line);
                        hologram.showAll();
                        hologram.save();
                        HologramCreateSub.PLUGIN.getHologramManager().registerHologram(hologram);
                        Lang.HOLOGRAM_CREATED.send(sender);
                        return true;
                    }
                }
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length == 3 && (args[1].startsWith("#ICON:") || args[1].startsWith("#HEAD:") || args[1].startsWith("#SMALLHEAD:"))) {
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
    
    @CommandInfo(permissions = { "dh.command.holograms.delete" }, usage = "/dh hologram delete <hologram>", description = "Delete a Hologram.", aliases = { "del", "remove", "rem" }, minArgs = 1)
    public static class HologramDeleteSub extends DecentCommand
    {
        public HologramDeleteSub() {
            super("delete");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                hologram.delete();
                HologramDeleteSub.PLUGIN.getHologramManager().removeHologram(args[0]);
                Lang.HOLOGRAM_DELETED.send(sender);
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_NAMES;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.disable" }, usage = "/dh hologram disable <hologram>", description = "Disable a hologram.", aliases = { "off" }, minArgs = 1)
    public static class HologramDisableSub extends DecentCommand
    {
        public HologramDisableSub() {
            super("disable");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                if (!hologram.isEnabled()) {
                    Lang.HOLOGRAM_ALREADY_DISABLED.send(sender);
                    return true;
                }
                else {
                    hologram.disable(DisableCause.COMMAND);
                    hologram.save();
                    Lang.HOLOGRAM_DISABLED.send(sender);
                    return true;
                }
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_NAMES;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.setdisplayrange" }, usage = "/dh hologram setdisplayrange <hologram> <range>", description = "Set display range of a hologram.", aliases = { "displayrange" }, minArgs = 2)
    public static class HologramDisplayRangeSub extends DecentCommand
    {
        public HologramDisplayRangeSub() {
            super("setdisplayrange");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final int range = Validator.getInteger(args[1], 1, 64, "Range must be a valid number between 1 and 64.");
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                hologram.setDisplayRange(range);
                hologram.save();
                Lang.HOLOGRAM_DISPLAY_RANGE_SET.send(sender, range);
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_NAMES;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.downorigin" }, usage = "/dh hologram downorigin <hologram> <true|false>", description = "Set down origin state of the hologram.", aliases = { "setdownorigin" }, minArgs = 2)
    public static class HologramDownOriginSub extends DecentCommand
    {
        public HologramDownOriginSub() {
            super("downorigin");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final boolean value = Validator.getBoolean(args[1], Lang.HOLOGRAM_DOWN_ORIGIN_DOES_NOT_EXIST.getValue());
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                hologram.setDownOrigin(value);
                hologram.realignLines();
                hologram.save();
                Lang.HOLOGRAM_DOWN_ORIGIN_SET.send(sender, value);
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length == 1 || args.length == 3) {
                    return TabCompleteHandler.getPartialMatches(args[0], HologramDownOriginSub.PLUGIN.getHologramManager().getHologramNames());
                }
                else if (args.length == 2) {
                    return TabCompleteHandler.getPartialMatches(args[1], "true", "false");
                }
                else {
                    return null;
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.enable" }, usage = "/dh hologram enable <hologram>", description = "Enable a hologram.", aliases = { "on" }, minArgs = 1)
    public static class HologramEnableSub extends DecentCommand
    {
        public HologramEnableSub() {
            super("enable");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                if (hologram.isEnabled()) {
                    Lang.HOLOGRAM_ALREADY_ENABLED.send(sender);
                    return true;
                }
                else {
                    hologram.enable();
                    hologram.save();
                    Lang.HOLOGRAM_ENABLED.send(sender);
                    return true;
                }
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_NAMES;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.setfacing" }, usage = "/dh hologram setfacing <hologram> <facing>", description = "Set facing direction of a hologram.", aliases = { "facing", "setface", "face" }, minArgs = 2)
    public static class HologramFacingSub extends DecentCommand
    {
        public HologramFacingSub() {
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
                if (args.length == 1 || args.length == 3) {
                    return TabCompleteHandler.getPartialMatches(args[0], HologramFacingSub.PLUGIN.getHologramManager().getHologramNames());
                }
                else if (args.length == 2) {
                    return TabCompleteHandler.getPartialMatches(args[1], "NORTH", "EAST", "SOUTH", "WEST", "0", "45", "90", "135", "180", "-45", "-90", "-135");
                }
                else {
                    return null;
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.addflag" }, usage = "/dh hologram addflag <hologram> <flag>", description = "Add a flag to Hologram.", minArgs = 2)
    public static class HologramFlagAddSub extends DecentCommand
    {
        public HologramFlagAddSub() {
            super("addflag");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final EnumFlag flag = Validator.getFlag(args[1], String.format("Flag \"%s\" wasn't found.", args[1]));
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                hologram.addFlags(flag);
                hologram.save();
                Lang.HOLOGRAM_FLAG_ADDED.send(sender, flag.name());
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length == 1) {
                    return TabCompleteHandler.getPartialMatches(args[0], HologramFlagAddSub.PLUGIN.getHologramManager().getHologramNames());
                }
                else if (args.length == 2) {
                    return TabCompleteHandler.getPartialMatches(args[1], (Collection<String>)Arrays.stream(EnumFlag.values()).map((Function<? super EnumFlag, ?>)Enum::name).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                }
                else {
                    return null;
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.removeflag" }, usage = "/dh hologram removeflag <hologram> <flag>", description = "Remove a flag from Hologram.", aliases = { "remflag" }, minArgs = 2)
    public static class HologramFlagRemoveSub extends DecentCommand
    {
        public HologramFlagRemoveSub() {
            super("removeflag");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final EnumFlag flag = Validator.getFlag(args[1], String.format("Flag \"%s\" wasn't found.", args[1]));
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                hologram.removeFlags(flag);
                hologram.save();
                Lang.HOLOGRAM_FLAG_REMOVED.send(sender, flag.name());
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length == 1) {
                    return TabCompleteHandler.getPartialMatches(args[0], HologramFlagRemoveSub.PLUGIN.getHologramManager().getHologramNames());
                }
                else if (args.length == 2) {
                    return TabCompleteHandler.getPartialMatches(args[1], (Collection<String>)Arrays.stream(EnumFlag.values()).map((Function<? super EnumFlag, ?>)Enum::name).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                }
                else {
                    return null;
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.help" }, usage = "/dh hologram help", description = "Show help for holograms", aliases = { "?" })
    public static class HologramHelpSub extends DecentCommand
    {
        public HologramHelpSub() {
            super("help");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                sender.sendMessage("");
                Common.tell(sender, " &3&lDECENT HOLOGRAMS HELP (HOLOGRAMS)");
                Common.tell(sender, " All commands for editing holograms.");
                sender.sendMessage("");
                final CommandBase command = HologramHelpSub.PLUGIN.getCommandManager().getMainCommand().getSubCommand("holograms");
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
    
    @CommandInfo(permissions = { "dh.command.holograms.info" }, usage = "/dh hologram info <hologram>", description = "Show info about a Hologram.", minArgs = 1)
    public static class HologramInfoSub extends DecentCommand
    {
        public HologramInfoSub() {
            super("info");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                sender.sendMessage("");
                Common.tell(sender, " &3&lHOLOGRAM INFO");
                Common.tell(sender, " &fInformation about hologram.");
                sender.sendMessage("");
                Common.tell(sender, " &8\u2022 &7Name: &b%s", hologram.getName());
                Lang.getHologramInfo(hologram).iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final String s = iterator.next();
                    Common.tell(sender, s);
                }
                sender.sendMessage("");
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_NAMES;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.lines" }, usage = "/dh hologram lines <hologram> <page> [listPage]", description = "Lists all lines in a hologram.", aliases = { "line", "l" }, minArgs = 2)
    public static class HologramLinesSub extends DecentCommand
    {
        public HologramLinesSub() {
            super("lines");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0]);
                if (hologram == null) {
                    Lang.HOLOGRAM_DOES_NOT_EXIST.send(sender);
                    return true;
                }
                else {
                    final int pageIndex = Validator.getInteger(args[1]);
                    final HologramPage page = Validator.getHologramPage(hologram, pageIndex);
                    if (page == null) {
                        Lang.HOLOGRAM_DOES_NOT_EXIST.send(sender);
                        return true;
                    }
                    else {
                        sender.sendMessage("");
                        Common.tell(sender, " &3&lHOLOGRAM LINES");
                        Common.tell(sender, " &fLines in a page.");
                        sender.sendMessage("");
                        final int itemsPerPage = 15;
                        final int itemsTotal = page.size();
                        final int maxPage = (itemsTotal % 15 == 0) ? (itemsTotal / 15 - 1) : (itemsTotal / 15);
                        int currentPage = (args.length >= 3) ? (Validator.getInteger(args[2], "Page must be a valid integer.") - 1) : 0;
                        if (currentPage > maxPage) {
                            currentPage = maxPage;
                        }
                        final int startIndex = currentPage * 15;
                        final int endIndex = Math.min(startIndex + 15, itemsTotal);
                        final String itemFormat = "   %d. %s";
                        for (int i = startIndex; i < endIndex; ++i) {
                            final HologramLine line = page.getLine(i);
                            if (Validator.isPlayer(sender)) {
                                final String suggest = String.format("/dh l set %s %s %s", args[0], i + 1, line.getContent());
                                final String message = String.format("   %d. %s", i + 1, line.getContent());
                                final String hoverFormat = Common.colorize(Lang.LINE_EDIT_HOVER.getValue().replace("{prefix}", Common.PREFIX));
                                final String hover = String.format(hoverFormat, suggest);
                                Message.sendHoverSuggest((Player)sender, message, hover, suggest);
                            }
                            else {
                                sender.sendMessage(String.format("   %d. %s", i + 1, line.getContent()));
                            }
                        }
                        sender.sendMessage("");
                        if (maxPage > 0) {
                            ((Player)sender).spigot().sendMessage(Message.getPagesComponents(currentPage, maxPage == currentPage, "/dh h lines " + args[0] + " " + pageIndex + " %d"));
                            sender.sendMessage("");
                        }
                        return true;
                    }
                }
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_NAMES;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.movehere" }, usage = "/dh hologram movehere <hologram>", description = "Move a Hologram to yourself.", aliases = { "mvhr" }, playerOnly = true, minArgs = 1)
    public static class HologramMovehereSub extends DecentCommand
    {
        public HologramMovehereSub() {
            super("movehere");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final Player player = Validator.getPlayer(sender);
                final Location playerLocation = Settings.HOLOGRAMS_EYE_LEVEL_POSITIONING ? player.getEyeLocation() : player.getLocation();
                final Location location = hologram.getLocation();
                location.setWorld(playerLocation.getWorld());
                location.setX(playerLocation.getX());
                location.setY(playerLocation.getY());
                location.setZ(playerLocation.getZ());
                hologram.setLocation(location);
                hologram.realignLines();
                hologram.save();
                Lang.HOLOGRAM_MOVED.send(sender);
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_NAMES;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.move" }, usage = "/dh hologram move <hologram> <x> <y> <z>", description = "Move Hologram to a Location.", aliases = { "mv" }, minArgs = 4)
    public static class HologramMoveSub extends DecentCommand
    {
        public HologramMoveSub() {
            super("move");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final Location location = hologram.getLocation();
                final double x = Validator.getLocationValue(args[1], location.getX());
                final double y = Validator.getLocationValue(args[2], location.getY());
                final double z = Validator.getLocationValue(args[3], location.getZ());
                location.setX(x);
                location.setY(y);
                location.setZ(z);
                hologram.setLocation(location);
                hologram.realignLines();
                hologram.save();
                Lang.HOLOGRAM_MOVED.send(sender);
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length == 1) {
                    return TabCompleteHandler.getPartialMatches(args[0], HologramMoveSub.PLUGIN.getHologramManager().getHologramNames());
                }
                else if (args.length == 2 && Validator.isPlayer(sender)) {
                    final Hologram hologram = HologramMoveSub.PLUGIN.getHologramManager().getHologram(args[0]);
                    final Location location = (hologram == null) ? null : hologram.getLocation();
                    if (location != null) {
                        return Lists.newArrayList((Object[])new String[] { String.valueOf(location.getX()), "~" });
                    }
                    else {
                        return Lists.newArrayList((Object[])new String[] { String.valueOf(((Player)sender).getLocation().getX()) });
                    }
                }
                else if (args.length == 3 && Validator.isPlayer(sender)) {
                    final Hologram hologram2 = HologramMoveSub.PLUGIN.getHologramManager().getHologram(args[0]);
                    final Location location2 = (hologram2 == null) ? null : hologram2.getLocation();
                    if (location2 != null) {
                        return Lists.newArrayList((Object[])new String[] { String.valueOf(location2.getY()), "~" });
                    }
                    else {
                        return Lists.newArrayList((Object[])new String[] { String.valueOf(((Player)sender).getLocation().getY()) });
                    }
                }
                else if (args.length == 4 && Validator.isPlayer(sender)) {
                    final Hologram hologram3 = HologramMoveSub.PLUGIN.getHologramManager().getHologram(args[0]);
                    final Location location3 = (hologram3 == null) ? null : hologram3.getLocation();
                    if (location3 != null) {
                        return Lists.newArrayList((Object[])new String[] { String.valueOf(location3.getZ()), "~" });
                    }
                    else {
                        return Lists.newArrayList((Object[])new String[] { String.valueOf(((Player)sender).getLocation().getZ()) });
                    }
                }
                else {
                    return null;
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.near" }, usage = "/dh hologram near <range>", description = "List of holograms near you.", playerOnly = true, minArgs = 1)
    public static class HologramNearSub extends DecentCommand
    {
        public HologramNearSub() {
            super("near");
        }
        
        @Override
        public int getMinArgs() {
            return 1;
        }
        
        @Override
        public String getUsage() {
            return "/dh hologram near <range>";
        }
        
        @Override
        public String getDescription() {
            return "List of holograms near you.";
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Player player = (Player)sender;
                final int range = Validator.getIntegerInRange(Validator.getInteger(args[0], "Range must be a valid integer."), 1, 1000, "Range must be a valid integer between 1 and 1000.");
                final Location playerLocation = player.getLocation();
                final ArrayList nearHolograms = Lists.newArrayList();
                HologramNearSub.PLUGIN.getHologramManager().getHolograms().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Hologram hologram = iterator.next();
                    final Location hologramLocation = hologram.getLocation();
                    if (hologramLocation.getWorld().equals((Object)playerLocation.getWorld()) && hologramLocation.distanceSquared(playerLocation) <= range * range) {
                        nearHolograms.add(hologram);
                    }
                }
                if (nearHolograms.isEmpty()) {
                    Common.tell(sender, "%sThere are no holograms near you.", Common.PREFIX);
                }
                else {
                    player.sendMessage("");
                    Common.tell((CommandSender)player, " &3&lNEAR HOLOGRAMS");
                    Common.tell((CommandSender)player, " &fList of holograms near you.");
                    player.sendMessage("");
                    nearHolograms.iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final Hologram hologram2 = iterator2.next();
                        final Location loc = hologram2.getLocation();
                        Common.tell(sender, " &8\u2022 &7%s &8| &b%s, %.2f, %.2f, %.2f", hologram2.getName(), loc.getWorld().getName(), loc.getX(), loc.getY(), loc.getZ());
                    }
                    player.sendMessage("");
                }
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return null;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.setpermission" }, usage = "/dh hologram setpermission <hologram> [permission]", description = "Set hologram permission.", aliases = { "permission", "setperm", "perm" }, minArgs = 1)
    public static class HologramPermissionSub extends DecentCommand
    {
        public HologramPermissionSub() {
            super("setpermission");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                if (args.length >= 2) {
                    hologram.setPermission(args[1]);
                    Lang.HOLOGRAM_PERMISSION_SET.send(sender, args[1]);
                }
                else {
                    hologram.setPermission(null);
                    Lang.HOLOGRAM_PERMISSION_REMOVED.send(sender);
                }
                hologram.save();
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_NAMES;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.teleport" }, usage = "/dh hologram teleport <hologram>", description = "Teleport to a Hologram.", playerOnly = true, aliases = { "tp", "tele" }, minArgs = 1)
    public static class HologramTeleportSub extends DecentCommand
    {
        public HologramTeleportSub() {
            super("teleport");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final Player player = Validator.getPlayer(sender);
                player.teleport(hologram.getLocation());
                Lang.HOLOGRAM_TELEPORTED.send(sender);
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_NAMES;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.setupdateinterval" }, usage = "/dh hologram setupdateinterval <hologram> <interval>", description = "Set update interval of a hologram.", aliases = { "updateinterval" }, minArgs = 2)
    public static class HologramUpdateIntervalSub extends DecentCommand
    {
        public HologramUpdateIntervalSub() {
            super("setupdateinterval");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final int interval = Validator.getInteger(args[1], 1, 1200, "Interval must be a valid number between 1 and 1200.");
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                hologram.setUpdateInterval(interval);
                hologram.save();
                Lang.HOLOGRAM_UPDATE_INTERVAL_SET.send(sender, interval);
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_NAMES;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.setupdaterange" }, usage = "/dh hologram setupdaterange <hologram> <range>", description = "Set update range of a hologram.", aliases = { "updaterange" }, minArgs = 2)
    public static class HologramUpdateRangeSub extends DecentCommand
    {
        public HologramUpdateRangeSub() {
            super("setupdaterange");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final int range = Validator.getInteger(args[1], 1, 64, "Range must be a valid number between 1 and 64.");
                final Hologram hologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                hologram.setUpdateRange(range);
                hologram.save();
                Lang.HOLOGRAM_UPDATE_RANGE_SET.send(sender, range);
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_NAMES;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.holograms.rename" }, usage = "/dh hologram rename <hologram> <new_name>", description = "Rename a hologram.", minArgs = 2)
    public static class HologramRenameSub extends DecentCommand
    {
        public HologramRenameSub() {
            super("rename");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final Hologram oldHologram = Validator.getHologram(args[0], Lang.HOLOGRAM_DOES_NOT_EXIST.getValue());
                final String oldName = oldHologram.getName();
                final String newName = args[1];
                if (Hologram.getCachedHologramNames().contains(newName)) {
                    Lang.HOLOGRAM_ALREADY_EXISTS.send(sender, newName);
                    return false;
                }
                else {
                    final Hologram newHologram = oldHologram.clone(newName, oldHologram.getLocation(), false);
                    newHologram.save();
                    HologramRenameSub.PLUGIN.getHologramManager().registerHologram(newHologram);
                    newHologram.showAll();
                    oldHologram.delete();
                    Lang.HOLOGRAM_RENAMED.send(sender, oldName, newName);
                    return true;
                }
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return TabCompleteHandler.HOLOGRAM_NAMES;
        }
    }
}
