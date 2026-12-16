// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import org.bukkit.entity.Ghast;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Slime;
import org.bukkit.entity.EnderDragon;
import org.bukkit.entity.Animals;
import org.bukkit.entity.Squid;
import org.bukkit.World;
import java.util.logging.Level;
import org.bukkit.entity.Entity;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import com.onarandombox.MultiverseCore.api.MultiverseWorld;
import java.util.List;
import org.bukkit.command.CommandSender;
import com.onarandombox.MultiverseCore.MultiverseCore;

@Deprecated
public class PurgeWorlds
{
    private MultiverseCore plugin;
    
    public PurgeWorlds(final MultiverseCore plugin) {
        this.plugin = plugin;
    }
    
    public void purgeWorlds(final CommandSender sender, final List<MultiverseWorld> worlds) {
        if (worlds == null || worlds.isEmpty()) {
            return;
        }
        for (final MultiverseWorld world : worlds) {
            this.purgeWorld(sender, world);
        }
    }
    
    public void purgeWorld(final CommandSender sender, final MultiverseWorld world) {
        if (world == null) {
            return;
        }
        final ArrayList<String> allMobs = new ArrayList<String>(world.getAnimalList());
        allMobs.addAll(world.getMonsterList());
        this.purgeWorld(sender, world, allMobs, !world.canAnimalsSpawn(), !world.canMonstersSpawn());
    }
    
    public void purgeWorld(final CommandSender sender, final MultiverseWorld mvworld, final List<String> thingsToKill, final boolean negateAnimals, final boolean negateMonsters) {
        if (mvworld == null) {
            return;
        }
        final World world = this.plugin.getServer().getWorld(mvworld.getName());
        if (world == null) {
            return;
        }
        int entitiesKilled = 0;
        for (final Entity e : world.getEntities()) {
            this.plugin.log(Level.FINEST, "Entity list (aval for purge) from WORLD < " + mvworld.getName() + " >: " + e.toString());
            if (this.killMonster(mvworld, e, thingsToKill, negateMonsters)) {
                ++entitiesKilled;
            }
            else {
                if (!this.killCreature(mvworld, e, thingsToKill, negateAnimals)) {
                    continue;
                }
                ++entitiesKilled;
            }
        }
        if (sender != null) {
            sender.sendMessage(String.valueOf(entitiesKilled) + " entities purged from the world '" + world.getName() + "'");
        }
    }
    
    private boolean killCreature(final MultiverseWorld mvworld, final Entity e, final List<String> creaturesToKill, final boolean negate) {
        final String entityName = e.toString().replaceAll("Craft", "").toUpperCase();
        if (e instanceof Squid || e instanceof Animals) {
            if (creaturesToKill.contains(entityName) || creaturesToKill.contains("ALL") || creaturesToKill.contains("ANIMALS")) {
                if (!negate) {
                    e.remove();
                    return true;
                }
            }
            else if (negate) {
                e.remove();
                return true;
            }
        }
        return false;
    }
    
    private boolean killMonster(final MultiverseWorld mvworld, final Entity e, final List<String> creaturesToKill, final boolean negate) {
        String entityName = "";
        if (e instanceof EnderDragon) {
            entityName = "ENDERDRAGON";
        }
        else {
            entityName = e.toString().replaceAll("Craft", "").toUpperCase();
        }
        if (e instanceof Slime || e instanceof Monster || e instanceof Ghast || e instanceof EnderDragon) {
            this.plugin.log(Level.FINEST, "Looking at a monster: " + e);
            if (creaturesToKill.contains(entityName) || creaturesToKill.contains("ALL") || creaturesToKill.contains("MONSTERS")) {
                if (!negate) {
                    this.plugin.log(Level.FINEST, "Removing a monster: " + e);
                    e.remove();
                    return true;
                }
            }
            else if (negate) {
                this.plugin.log(Level.FINEST, "Removing a monster: " + e);
                e.remove();
                return true;
            }
        }
        return false;
    }
}
