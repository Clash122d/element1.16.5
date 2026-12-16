// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.commands;

import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.ChatColor;
import java.util.ArrayList;
import com.dumptruckman.minecraft.util.Logging;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.permissions.PermissionDefault;
import com.onarandombox.MultiverseCore.MultiverseCore;

public class GeneratorCommand extends MultiverseCommand
{
    public GeneratorCommand(final MultiverseCore plugin) {
        super(plugin);
        this.setName("World Information");
        this.setCommandUsage("/mv generators");
        this.setArgRange(0, 0);
        this.addKey("mv generators");
        this.addKey("mvgenerators");
        this.addKey("mv gens");
        this.addKey("mvgens");
        this.addCommandExample("/mv generators");
        this.setPermission("multiverse.core.generator", "Returns a list of Loaded Generator Plugins.", PermissionDefault.OP);
    }
    
    @Override
    public void runCommand(final CommandSender sender, final List<String> args) {
        Logging.info("PLEASE IGNORE the 'Plugin X does not contain any generators' message below!", new Object[0]);
        final Plugin[] plugins = this.plugin.getServer().getPluginManager().getPlugins();
        final List<String> generators = new ArrayList<String>();
        Plugin[] array;
        for (int length = (array = plugins).length, i = 0; i < length; ++i) {
            final Plugin p = array[i];
            if (p.isEnabled() && p.getDefaultWorldGenerator("world", "") != null) {
                generators.add(p.getDescription().getName());
            }
        }
        sender.sendMessage(ChatColor.AQUA + "--- Loaded Generator Plugins ---");
        String loadedGens = "";
        boolean altColor = false;
        for (final String s : generators) {
            loadedGens = String.valueOf(loadedGens) + (altColor ? ChatColor.YELLOW : ChatColor.WHITE) + s + " ";
            altColor = !altColor;
        }
        if (loadedGens.length() == 0) {
            loadedGens = ChatColor.RED + "No Generator Plugins found.";
        }
        sender.sendMessage(loadedGens);
    }
}
