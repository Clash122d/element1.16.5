// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.admin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Optional;
import de.Keyle.MyPet.util.shop.ShopManager;
import de.Keyle.MyPet.api.skill.skilltree.Skilltree;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.skilltree.SkillTreeLoaderJSON;
import java.io.File;
import org.bukkit.configuration.ConfigurationSection;
import java.util.Iterator;
import org.bukkit.command.ConsoleCommandSender;
import de.Keyle.MyPet.api.util.hooks.PluginHook;
import de.Keyle.MyPet.api.skill.experience.ExperienceCalculatorManager;
import org.bukkit.permissions.Permission;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.util.logger.MyPetLogger;
import de.Keyle.MyPet.util.ConfigurationLoader;
import de.Keyle.MyPet.api.Configuration;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.command.CommandSender;
import java.util.List;
import de.Keyle.MyPet.api.commands.CommandOptionTabCompleter;

public class CommandOptionReload implements CommandOptionTabCompleter
{
    public static final List<String> COMMAND_OPTIONS;
    
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] args) {
        if (args.length == 0) {
            sender.sendMessage(Translation.getString("Message.Command.Help.MissingParameter", sender));
            sender.sendMessage(" -> " + ChatColor.DARK_AQUA + "/petadmin reload " + ChatColor.RED + "<what to reload?>");
            return false;
        }
        final String lowerCase = args[0].toLowerCase();
        switch (lowerCase) {
            case "all": {
                this.reloadConfig(sender);
                this.reloadSkilltrees(sender);
                this.reloadShops(sender);
                break;
            }
            case "config": {
                this.reloadConfig(sender);
                break;
            }
            case "skilltrees": {
                this.reloadSkilltrees(sender);
                break;
            }
            case "shops": {
                this.reloadShops(sender);
                break;
            }
            default: {
                sender.sendMessage(" -> " + ChatColor.DARK_AQUA + "/petadmin reload " + ChatColor.RED + "<what to reload?>");
                break;
            }
        }
        return true;
    }
    
    protected void reloadConfig(final CommandSender sender) {
        final int oldMaxPetCount = Configuration.Misc.MAX_STORED_PET_COUNT;
        ConfigurationLoader.loadConfiguration();
        ConfigurationLoader.loadCompatConfiguration();
        if (MyPetApi.getLogger() instanceof MyPetLogger) {
            ((MyPetLogger)MyPetApi.getLogger()).updateDebugLoggerLogLevel();
        }
        Translation.init();
        if (Configuration.Misc.MAX_STORED_PET_COUNT > oldMaxPetCount) {
            for (int i = oldMaxPetCount + 1; i <= Configuration.Misc.MAX_STORED_PET_COUNT; ++i) {
                try {
                    Bukkit.getPluginManager().addPermission(new Permission("MyPet.petstorage.limit." + i));
                }
                catch (final Exception ex) {}
            }
        }
        else if (oldMaxPetCount > Configuration.Misc.MAX_STORED_PET_COUNT) {
            for (int i = oldMaxPetCount; i > Configuration.Misc.MAX_STORED_PET_COUNT; --i) {
                try {
                    Bukkit.getPluginManager().removePermission("MyPet.petstorage.limit." + i);
                }
                catch (final Exception ex2) {}
            }
        }
        final ExperienceCalculatorManager calculatorManager = MyPetApi.getServiceManager().getService((Class<? extends ExperienceCalculatorManager>)ExperienceCalculatorManager.class).get();
        calculatorManager.switchCalculator(Configuration.LevelSystem.CALCULATION_MODE);
        MyPetApi.getPluginHookManager().getConfig().loadConfig();
        for (final PluginHook hook : MyPetApi.getPluginHookManager().getHooks()) {
            final ConfigurationSection pluginSection = MyPetApi.getPluginHookManager().getConfig().getConfig().getConfigurationSection(hook.getPluginName());
            if (pluginSection != null) {
                hook.loadConfig(pluginSection);
            }
        }
        if (!(sender instanceof ConsoleCommandSender)) {
            sender.sendMessage("[" + ChatColor.DARK_GREEN + "MyPet" + ChatColor.RESET + "] config reloaded!");
        }
        MyPetApi.getLogger().info("Config reloaded!");
    }
    
    protected void reloadSkilltrees(final CommandSender sender) {
        MyPetApi.getSkilltreeManager().clearSkilltrees();
        SkillTreeLoaderJSON.loadSkilltrees(new File(MyPetApi.getPlugin().getDataFolder(), "skilltrees"));
        for (final MyPet myPet : MyPetApi.getMyPetManager().getAllActiveMyPets()) {
            Skilltree skilltree = myPet.getSkilltree();
            if (skilltree != null) {
                final String skilltreeName = skilltree.getName();
                if (MyPetApi.getSkilltreeManager().hasSkilltree(skilltreeName)) {
                    skilltree = MyPetApi.getSkilltreeManager().getSkilltree(skilltreeName);
                    if (!skilltree.getMobTypes().contains(myPet.getPetType())) {
                        skilltree = null;
                    }
                }
                else {
                    skilltree = null;
                }
            }
            myPet.setSkilltree(skilltree);
        }
        sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] skilltrees reloaded!");
        MyPetApi.getLogger().info("Skilltrees reloaded!");
    }
    
    protected void reloadShops(final CommandSender sender) {
        final Optional<ShopManager> shopManager = MyPetApi.getServiceManager().getService((Class<? extends ShopManager>)ShopManager.class);
        if (shopManager.isPresent()) {
            MyPetApi.getServiceManager().getService((Class<? extends ShopManager>)ShopManager.class).get().onEnable();
        }
        sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] shops reloaded!");
        MyPetApi.getLogger().info("Shops reloaded!");
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender commandSender, final String[] strings) {
        if (strings.length > 2) {
            return Collections.emptyList();
        }
        return this.filterTabCompletionResults(CommandOptionReload.COMMAND_OPTIONS, strings[1]);
    }
    
    static {
        (COMMAND_OPTIONS = new ArrayList<String>()).add("all");
        CommandOptionReload.COMMAND_OPTIONS.add("config");
        CommandOptionReload.COMMAND_OPTIONS.add("skilltrees");
        CommandOptionReload.COMMAND_OPTIONS.add("shops");
    }
}
