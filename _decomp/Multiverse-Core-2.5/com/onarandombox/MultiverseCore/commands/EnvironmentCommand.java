// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.commands;

import org.bukkit.World;
import org.bukkit.WorldType;
import java.util.List;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.permissions.PermissionDefault;
import com.onarandombox.MultiverseCore.MultiverseCore;

public class EnvironmentCommand extends MultiverseCommand
{
    public EnvironmentCommand(final MultiverseCore plugin) {
        super(plugin);
        this.setName("List Environments");
        this.setCommandUsage("/mv env");
        this.setArgRange(0, 0);
        this.addKey("mvenv");
        this.addKey("mv env");
        this.addKey("mv type");
        this.addKey("mv environment");
        this.addKey("mv environments");
        this.addCommandExample("/mv env");
        this.setPermission("multiverse.core.list.environments", "Lists valid known environments/world types.", PermissionDefault.OP);
    }
    
    public static void showEnvironments(final CommandSender sender) {
        sender.sendMessage(ChatColor.YELLOW + "Valid Environments are:");
        sender.sendMessage(ChatColor.GREEN + "NORMAL");
        sender.sendMessage(ChatColor.RED + "NETHER");
        sender.sendMessage(ChatColor.AQUA + "END");
    }
    
    public static void showWorldTypes(final CommandSender sender) {
        sender.sendMessage(ChatColor.YELLOW + "Valid World Types are:");
        sender.sendMessage(String.format("%sNORMAL%s, %sFLAT, %sLARGEBIOMES %sor %sVERSION_1_1", ChatColor.GREEN, ChatColor.WHITE, ChatColor.AQUA, ChatColor.RED, ChatColor.WHITE, ChatColor.GOLD));
    }
    
    @Override
    public void runCommand(final CommandSender sender, final List<String> args) {
        showEnvironments(sender);
        showWorldTypes(sender);
    }
    
    public static WorldType getWorldTypeFromString(String type) {
        if (type.equalsIgnoreCase("normal")) {
            type = "NORMAL";
        }
        else if (type.equalsIgnoreCase("flat")) {
            type = "FLAT";
        }
        else if (type.equalsIgnoreCase("largebiomes")) {
            type = "LARGE_BIOMES";
        }
        else if (type.equalsIgnoreCase("amplified")) {
            type = "AMPLIFIED";
        }
        try {
            return WorldType.valueOf(type);
        }
        catch (final IllegalArgumentException e) {
            return null;
        }
    }
    
    public static World.Environment getEnvFromString(String env) {
        env = env.toUpperCase();
        if (env.equalsIgnoreCase("HELL") || env.equalsIgnoreCase("NETHER")) {
            env = "NETHER";
        }
        if (env.equalsIgnoreCase("END") || env.equalsIgnoreCase("THEEND") || env.equalsIgnoreCase("STARWARS")) {
            env = "THE_END";
        }
        if (env.equalsIgnoreCase("NORMAL") || env.equalsIgnoreCase("WORLD")) {
            env = "NORMAL";
        }
        try {
            return World.Environment.valueOf(env);
        }
        catch (final IllegalArgumentException e) {
            return null;
        }
    }
}
