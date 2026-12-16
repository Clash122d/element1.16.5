// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.plugin.commands;

import java.util.Iterator;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import eu.decentsoftware.holograms.api.utils.Common;
import java.util.List;
import java.util.Collection;
import eu.decentsoftware.holograms.api.features.AbstractFeature;
import eu.decentsoftware.holograms.api.commands.DecentCommandException;
import org.bukkit.command.CommandSender;
import eu.decentsoftware.holograms.api.commands.TabCompleteHandler;
import eu.decentsoftware.holograms.api.Lang;
import eu.decentsoftware.holograms.api.commands.CommandHandler;
import eu.decentsoftware.holograms.api.commands.CommandBase;
import eu.decentsoftware.holograms.api.commands.CommandInfo;
import eu.decentsoftware.holograms.api.commands.DecentCommand;

@CommandInfo(permissions = { "dh.command.features" }, usage = "/dh features help", description = "All commands for managing features.", aliases = { "feature", "f" })
public class FeatureSubCommand extends DecentCommand
{
    public FeatureSubCommand() {
        super("features");
        this.addSubCommand(new FeatureHelpSub());
        this.addSubCommand(new FeatureListSub());
        this.addSubCommand(new FeatureInfoSub());
        this.addSubCommand(new FeatureEnableSub());
        this.addSubCommand(new FeatureDisableSub());
        this.addSubCommand(new FeatureReloadSub());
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
    
    @CommandInfo(permissions = { "dh.command.features.disable" }, usage = "/dh feature disable <feature>", description = "Disable a Feature.", aliases = { "off" }, minArgs = 1)
    public static class FeatureDisableSub extends DecentCommand
    {
        public FeatureDisableSub() {
            super("disable");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final AbstractFeature feature = FeatureDisableSub.PLUGIN.getFeatureManager().getFeature(args[0]);
                if (feature == null) {
                    Lang.FEATURE_DOES_NOT_EXIST.send(sender, args[0]);
                }
                else if (!feature.isEnabled()) {
                    Lang.FEATURE_ALREADY_DISABLED.send(sender, args[0]);
                    return true;
                }
                else {
                    feature.disable();
                    Lang.FEATURE_DISABLED.send(sender, args[0]);
                }
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length == 1) {
                    return TabCompleteHandler.getPartialMatches(args[0], FeatureDisableSub.PLUGIN.getFeatureManager().getFeatureNames());
                }
                else {
                    return null;
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.features.enable" }, usage = "/dh feature enable <feature>", description = "Enable a Feature.", aliases = { "on" }, minArgs = 1)
    public static class FeatureEnableSub extends DecentCommand
    {
        public FeatureEnableSub() {
            super("enable");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final AbstractFeature feature = FeatureEnableSub.PLUGIN.getFeatureManager().getFeature(args[0]);
                if (feature == null) {
                    Lang.FEATURE_DOES_NOT_EXIST.send(sender, args[0]);
                }
                else if (feature.isEnabled()) {
                    Lang.FEATURE_ALREADY_ENABLED.send(sender, args[0]);
                    return true;
                }
                else {
                    feature.enable();
                    Lang.FEATURE_ENABLED.send(sender, args[0]);
                }
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length == 1) {
                    return TabCompleteHandler.getPartialMatches(args[0], FeatureEnableSub.PLUGIN.getFeatureManager().getFeatureNames());
                }
                else {
                    return null;
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.features.help" }, usage = "/dh feature help", description = "Show help for features.", aliases = { "?" })
    public static class FeatureHelpSub extends DecentCommand
    {
        public FeatureHelpSub() {
            super("help");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                sender.sendMessage("");
                Common.tell(sender, " &3&lDECENT HOLOGRAMS HELP (FEATURES)");
                Common.tell(sender, " All commands for managing features.");
                sender.sendMessage("");
                final CommandBase command = FeatureHelpSub.PLUGIN.getCommandManager().getMainCommand().getSubCommand("features");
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
    
    @CommandInfo(permissions = { "dh.command.features.info" }, usage = "/dh feature info <feature>", description = "Info about feature.", minArgs = 1)
    public static class FeatureInfoSub extends DecentCommand
    {
        public FeatureInfoSub() {
            super("info");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final AbstractFeature feature = FeatureInfoSub.PLUGIN.getFeatureManager().getFeature(args[0]);
                if (feature == null) {
                    Common.tell(sender, "%sFeature with that name does not exist.", Common.PREFIX);
                }
                else {
                    sender.sendMessage("");
                    Common.tell(sender, " &3&lFEATURE INFO");
                    Common.tell(sender, " Info about feature.");
                    sender.sendMessage("");
                    Common.tell(sender, " &8\u2022 &7Name: &b%s", feature.getName());
                    Common.tell(sender, " &8\u2022 &7Description: &b%s", feature.getDescription());
                    Common.tell(sender, " &8\u2022 &7Status: &b%s", feature.isEnabled() ? "&aON" : "&cOFF");
                    sender.sendMessage("");
                }
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length == 1) {
                    return TabCompleteHandler.getPartialMatches(args[0], FeatureInfoSub.PLUGIN.getFeatureManager().getFeatureNames());
                }
                else {
                    return null;
                }
            };
        }
    }
    
    @CommandInfo(permissions = { "dh.command.features.list" }, usage = "/dh feature list", description = "List of all features")
    public static class FeatureListSub extends DecentCommand
    {
        public FeatureListSub() {
            super("list");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final ArrayList features = Lists.newArrayList((Iterable)FeatureListSub.PLUGIN.getFeatureManager().getFeatures());
                if (features.isEmpty()) {
                    Common.tell(sender, "%sThere are no features are currently registered.");
                }
                else {
                    sender.sendMessage("");
                    Common.tell(sender, " &3&lFEATURES LIST");
                    Common.tell(sender, " List of all features.");
                    sender.sendMessage("");
                    features.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final AbstractFeature feature = iterator.next();
                        Common.tell(sender, " &8\u2022 &b%s &8- %s", feature.getName(), feature.isEnabled() ? "&aON" : "&cOFF");
                    }
                    sender.sendMessage("");
                }
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return null;
        }
    }
    
    @CommandInfo(permissions = { "dh.command.features.reload" }, usage = "/dh feature reload <feature>", description = "Reload a Feature.", minArgs = 1)
    public static class FeatureReloadSub extends DecentCommand
    {
        public FeatureReloadSub() {
            super("reload");
        }
        
        public CommandHandler getCommandHandler() {
            return (sender, args) -> {
                final AbstractFeature feature = FeatureReloadSub.PLUGIN.getFeatureManager().getFeature(args[0]);
                if (feature == null) {
                    Lang.FEATURE_DOES_NOT_EXIST.send(sender, args[0]);
                }
                else {
                    feature.reload();
                    Lang.FEATURE_RELOADED.send(sender, args[0]);
                }
                return true;
            };
        }
        
        public TabCompleteHandler getTabCompleteHandler() {
            return (sender, args) -> {
                if (args.length == 1) {
                    return TabCompleteHandler.getPartialMatches(args[0], FeatureReloadSub.PLUGIN.getFeatureManager().getFeatureNames());
                }
                else {
                    return null;
                }
            };
        }
    }
}
