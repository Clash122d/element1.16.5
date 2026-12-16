// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.configuration.ConfigurationYAML;
import java.io.File;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.WorldGroup;
import org.bukkit.event.world.WorldInitEvent;
import org.bukkit.event.Listener;

public class WorldListener implements Listener
{
    @EventHandler
    public void on(final WorldInitEvent event) {
        if (WorldGroup.getGroupByWorld(event.getWorld().getName()) == WorldGroup.DISABLED_GROUP) {
            if (WorldGroup.DEFAULT_GROUP.addWorld(event.getWorld().getName())) {
                final File groupsFile = new File(MyPetApi.getPlugin().getDataFolder().getPath() + File.separator + "worldgroups.yml");
                final ConfigurationYAML yamlConfiguration = new ConfigurationYAML(groupsFile);
                final FileConfiguration config = yamlConfiguration.getConfig();
                config.set("Groups.default", (Object)WorldGroup.DEFAULT_GROUP.getWorlds());
                yamlConfiguration.saveConfig();
                MyPetApi.getLogger().info("added " + ChatColor.YELLOW + event.getWorld().getName() + ChatColor.RESET + " to '" + ChatColor.YELLOW + "default" + ChatColor.RESET + "' group.");
            }
            else {
                MyPetApi.getLogger().warning("An error occured while adding " + ChatColor.YELLOW + event.getWorld().getName() + ChatColor.RESET + " to '" + ChatColor.YELLOW + "default" + ChatColor.RESET + "' group. Please restart the server.");
            }
        }
    }
}
