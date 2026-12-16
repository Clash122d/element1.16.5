// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api;

import java.util.HashMap;
import java.util.Iterator;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.ChatColor;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Set;
import org.bukkit.Bukkit;
import java.util.HashSet;
import de.Keyle.MyPet.api.util.configuration.ConfigurationYAML;
import de.Keyle.MyPet.MyPetApi;
import java.io.File;
import org.bukkit.World;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class WorldGroup
{
    private static Map<String, WorldGroup> allGroups;
    private static Map<String, WorldGroup> groupWorlds;
    public static final WorldGroup DEFAULT_GROUP;
    public static final WorldGroup DISABLED_GROUP;
    private String name;
    private boolean disabled;
    private List<String> worlds;
    
    public WorldGroup(final String groupName, final boolean disabled) {
        this.worlds = new ArrayList<String>();
        this.name = groupName.toLowerCase();
        this.disabled = disabled;
        if (WorldGroup.allGroups.containsKey(this.getName())) {
            return;
        }
        WorldGroup.allGroups.put(this.getName(), this);
    }
    
    public boolean addWorld(final String world) {
        if (WorldGroup.groupWorlds.containsKey(world)) {
            return false;
        }
        if (!this.worlds.contains(world)) {
            this.worlds.add(world);
            WorldGroup.groupWorlds.put(world, this);
            return true;
        }
        return false;
    }
    
    public String getName() {
        return this.name;
    }
    
    public List<String> getWorlds() {
        return this.worlds;
    }
    
    @Override
    public String toString() {
        return "WorldGroup{name=" + this.name + ", worlds=" + this.worlds + "}";
    }
    
    public boolean containsWorld(final String worldName) {
        return this.worlds.contains(worldName);
    }
    
    public static Collection<WorldGroup> getGroups() {
        return Collections.unmodifiableCollection((Collection<? extends WorldGroup>)WorldGroup.allGroups.values());
    }
    
    public static WorldGroup getGroupByWorld(final String name) {
        final WorldGroup group = WorldGroup.groupWorlds.get(name);
        if (group == null) {
            return WorldGroup.DISABLED_GROUP;
        }
        return group;
    }
    
    public static WorldGroup getGroupByWorld(final World world) {
        final WorldGroup group = WorldGroup.groupWorlds.get(world.getName());
        if (group == null) {
            return WorldGroup.DISABLED_GROUP;
        }
        return group;
    }
    
    public static WorldGroup getGroupByName(final String name) {
        final WorldGroup group = WorldGroup.allGroups.get(name);
        if (group == null) {
            return WorldGroup.DISABLED_GROUP;
        }
        return group;
    }
    
    public static void clearGroups() {
        WorldGroup.allGroups.clear();
        WorldGroup.groupWorlds.clear();
        WorldGroup.allGroups.put(WorldGroup.DEFAULT_GROUP.getName(), WorldGroup.DEFAULT_GROUP);
        WorldGroup.allGroups.put(WorldGroup.DISABLED_GROUP.getName(), WorldGroup.DISABLED_GROUP);
    }
    
    public static void loadGroups(final File f) {
        MyPetApi.getLogger().info("Loading WorldGroups...");
        final ConfigurationYAML yamlConfiguration = new ConfigurationYAML(f);
        final FileConfiguration config = yamlConfiguration.getConfig();
        clearGroups();
        if (config == null) {
            return;
        }
        config.options().header("######################################################################\n          This is the world group configuration of MyPet             #\n                You can find more info on the wiki:                  #\n  https://wiki.mypet-plugin.de/setup/configurations/worldgroups.yml  #\n######################################################################\n");
        config.options().copyHeader(true);
        final Set<String> disabledWorlds = new HashSet<String>();
        Set<String> groups;
        try {
            groups = config.getConfigurationSection("Groups").getKeys(false);
        }
        catch (final NullPointerException e) {
            groups = new HashSet<String>();
        }
        if (config.contains("Disabled")) {
            disabledWorlds.addAll(config.getStringList("Disabled"));
        }
        else {
            config.set("Disabled", (Object)new String[] { "example_world" });
            yamlConfiguration.saveConfig();
        }
        for (final String world : disabledWorlds) {
            if (Bukkit.getServer().getWorld(world) != null && WorldGroup.DISABLED_GROUP.addWorld(world)) {
                MyPetApi.getLogger().info("   disabled MyPet in '" + world + "'");
            }
        }
        groups = groups.stream().filter(s -> !s.equals("default")).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
        for (final String node : groups) {
            final List<String> worlds = config.getStringList("Groups." + node);
            if (worlds.size() > 0) {
                final WorldGroup newGroup = new WorldGroup(node, false);
                for (final String world2 : worlds) {
                    if (Bukkit.getServer().getWorld(world2) != null && newGroup.addWorld(world2)) {
                        MyPetApi.getLogger().info("   added '" + ChatColor.GOLD + world2 + ChatColor.RESET + "' to '" + newGroup.getName() + "'");
                    }
                }
            }
        }
        final List<String> worldNames = new ArrayList<String>();
        boolean newWorldFound = false;
        final List<String> worlds = config.getStringList("Groups." + WorldGroup.DEFAULT_GROUP.name);
        if (worlds.size() > 0) {
            for (final String world3 : worlds) {
                if (Bukkit.getServer().getWorld(world3) != null && WorldGroup.DEFAULT_GROUP.addWorld(world3)) {
                    MyPetApi.getLogger().info("   added '" + ChatColor.GOLD + world3 + ChatColor.RESET + "' to '" + WorldGroup.DEFAULT_GROUP.getName() + "'");
                    worldNames.add(world3);
                }
            }
        }
        for (final World world4 : Bukkit.getServer().getWorlds()) {
            if (WorldGroup.DEFAULT_GROUP.addWorld(world4.getName())) {
                MyPetApi.getLogger().info("   added " + ChatColor.GOLD + world4.getName() + ChatColor.RESET + " to 'default' group.");
                worldNames.add(world4.getName());
                newWorldFound = true;
            }
        }
        if (newWorldFound && worldNames.size() > 0) {
            config.set("Groups.default", (Object)worldNames);
            yamlConfiguration.saveConfig();
        }
    }
    
    public boolean isDisabled() {
        return this.disabled;
    }
    
    static {
        WorldGroup.allGroups = new HashMap<String, WorldGroup>();
        WorldGroup.groupWorlds = new HashMap<String, WorldGroup>();
        DEFAULT_GROUP = new WorldGroup("default", false);
        DISABLED_GROUP = new WorldGroup("---DISABLED---", true);
    }
}
