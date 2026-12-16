// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.commands;

import org.bukkit.World;
import org.bukkit.WorldType;
import org.bukkit.command.Command;
import com.pneumaticraft.commandhandler.multiverse.CommandHandler;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import com.onarandombox.MultiverseCore.api.MultiverseWorld;
import java.util.ArrayList;
import java.io.FilenameFilter;
import java.io.File;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.ChatColor;
import com.onarandombox.MultiverseCore.MultiverseCore;
import com.onarandombox.MultiverseCore.api.MVWorldManager;

public class ImportCommand extends MultiverseCommand
{
    private MVWorldManager worldManager;
    
    public ImportCommand(final MultiverseCore plugin) {
        super(plugin);
        this.setName("Import World");
        this.setCommandUsage("/mv import" + ChatColor.GREEN + " {NAME} {ENV}" + ChatColor.GOLD + " -g [GENERATOR[:ID]] [-n]");
        this.setArgRange(1, 5);
        this.addKey("mvimport");
        this.addKey("mvim");
        this.addKey("mv import");
        this.addCommandExample("/mv import " + ChatColor.GOLD + "gargamel" + ChatColor.GREEN + " normal");
        this.addCommandExample("/mv import " + ChatColor.GOLD + "hell_world" + ChatColor.GREEN + " nether");
        this.addCommandExample("To import a world that uses a generator, you'll need the generator:");
        this.addCommandExample("/mv import " + ChatColor.GOLD + "CleanRoom" + ChatColor.GREEN + " normal" + ChatColor.DARK_AQUA + " CleanRoomGenerator");
        this.setPermission("multiverse.core.import", "Imports a new world of the specified type.", PermissionDefault.OP);
        this.worldManager = this.plugin.getMVWorldManager();
    }
    
    private static boolean checkIfIsWorld(final File worldFolder) {
        if (worldFolder.isDirectory()) {
            final File[] files = worldFolder.listFiles(new FilenameFilter() {
                @Override
                public boolean accept(final File file, final String name) {
                    return name.equalsIgnoreCase("level.dat");
                }
            });
            if (files != null && files.length > 0) {
                return true;
            }
        }
        return false;
    }
    
    private String getPotentialWorlds() {
        final File worldFolder = this.plugin.getServer().getWorldContainer();
        if (worldFolder == null) {
            return "";
        }
        final File[] files = worldFolder.listFiles();
        String worldList = "";
        final Collection<MultiverseWorld> worlds = this.worldManager.getMVWorlds();
        final List<String> worldStrings = new ArrayList<String>();
        for (final MultiverseWorld world : worlds) {
            worldStrings.add(world.getName());
        }
        for (final String world2 : this.worldManager.getUnloadedWorlds()) {
            worldStrings.add(world2);
        }
        ChatColor currColor = ChatColor.WHITE;
        File[] array;
        for (int length = (array = files).length, i = 0; i < length; ++i) {
            final File file = array[i];
            if (file.isDirectory() && checkIfIsWorld(file) && !worldStrings.contains(file.getName())) {
                worldList = String.valueOf(worldList) + currColor + file.getName() + " ";
                if (currColor == ChatColor.WHITE) {
                    currColor = ChatColor.YELLOW;
                }
                else {
                    currColor = ChatColor.WHITE;
                }
            }
        }
        return worldList;
    }
    
    @Override
    public void runCommand(final CommandSender sender, final List<String> args) {
        final String worldName = args.get(0);
        if (worldName.toLowerCase().equals("--list") || worldName.toLowerCase().equals("-l")) {
            final String worldList = this.getPotentialWorlds();
            if (worldList.length() > 2) {
                sender.sendMessage(ChatColor.AQUA + "====[ These look like worlds ]====");
                sender.sendMessage(worldList);
            }
            else {
                sender.sendMessage(ChatColor.RED + "No potential worlds found. Sorry!");
            }
            return;
        }
        if (args.size() == 1) {
            this.showHelp(sender);
            return;
        }
        if (this.worldManager.isMVWorld(worldName)) {
            sender.sendMessage(ChatColor.GREEN + "Multiverse" + ChatColor.WHITE + " already knows about '" + ChatColor.AQUA + worldName + ChatColor.WHITE + "'!");
            return;
        }
        final File worldFile = new File(this.plugin.getServer().getWorldContainer(), worldName);
        final String generator = CommandHandler.getFlag("-g", args);
        boolean useSpawnAdjust = true;
        for (final String s : args) {
            if (s.equalsIgnoreCase("-n")) {
                useSpawnAdjust = false;
            }
        }
        final String env = args.get(1);
        final World.Environment environment = EnvironmentCommand.getEnvFromString(env);
        if (environment == null) {
            sender.sendMessage(ChatColor.RED + "That is not a valid environment.");
            EnvironmentCommand.showEnvironments(sender);
            return;
        }
        if (worldFile.exists() && env != null) {
            org.bukkit.command.Command.broadcastCommandMessage(sender, String.format("Starting import of world '%s'...", worldName));
            if (this.worldManager.addWorld(worldName, environment, null, null, null, generator, useSpawnAdjust)) {
                org.bukkit.command.Command.broadcastCommandMessage(sender, ChatColor.GREEN + "Complete!");
            }
            else {
                org.bukkit.command.Command.broadcastCommandMessage(sender, ChatColor.RED + "Failed!");
            }
        }
        else if (env == null) {
            sender.sendMessage(ChatColor.RED + "FAILED.");
            sender.sendMessage("That world environment did not exist.");
            sender.sendMessage("For a list of available world types, type: " + ChatColor.AQUA + "/mvenv");
        }
        else {
            sender.sendMessage(ChatColor.RED + "FAILED.");
            final String worldList2 = this.getPotentialWorlds();
            sender.sendMessage("That world folder does not exist. These look like worlds to me:");
            sender.sendMessage(worldList2);
        }
    }
}
