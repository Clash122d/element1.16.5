// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import org.bukkit.entity.EntityType;
import org.bukkit.entity.Slime;
import org.bukkit.entity.Ghast;
import org.bukkit.entity.Monster;
import com.dumptruckman.minecraft.util.Logging;
import org.bukkit.entity.Animals;
import org.bukkit.entity.Squid;
import org.bukkit.entity.Golem;
import org.bukkit.World;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.LivingEntity;
import org.bukkit.command.CommandSender;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import com.onarandombox.MultiverseCore.api.MultiverseWorld;
import java.util.List;
import org.bukkit.entity.Entity;
import com.onarandombox.MultiverseCore.MultiverseCore;
import com.onarandombox.MultiverseCore.api.WorldPurger;

public class SimpleWorldPurger implements WorldPurger
{
    private MultiverseCore plugin;
    private Class<Entity> ambientClass;
    
    public SimpleWorldPurger(final MultiverseCore plugin) {
        this.ambientClass = null;
        this.plugin = plugin;
        try {
            final Class entityClass = Class.forName("org.bukkit.entity.Ambient");
            if (Entity.class.isAssignableFrom(entityClass)) {
                this.ambientClass = entityClass;
            }
        }
        catch (final ClassNotFoundException ex) {}
    }
    
    @Override
    public void purgeWorlds(final List<MultiverseWorld> worlds) {
        if (worlds == null || worlds.isEmpty()) {
            return;
        }
        for (final MultiverseWorld world : worlds) {
            this.purgeWorld(world);
        }
    }
    
    @Override
    public void purgeWorld(final MultiverseWorld world) {
        if (world == null) {
            return;
        }
        final ArrayList<String> allMobs = new ArrayList<String>(world.getAnimalList());
        allMobs.addAll(world.getMonsterList());
        this.purgeWorld(world, allMobs, !world.canAnimalsSpawn(), !world.canMonstersSpawn());
    }
    
    @Override
    public boolean shouldWeKillThisCreature(final MultiverseWorld world, final Entity e) {
        final ArrayList<String> allMobs = new ArrayList<String>(world.getAnimalList());
        allMobs.addAll(world.getMonsterList());
        return this.shouldWeKillThisCreature(e, allMobs, !world.canAnimalsSpawn(), !world.canMonstersSpawn());
    }
    
    @Override
    public void purgeWorld(final MultiverseWorld mvworld, final List<String> thingsToKill, final boolean negateAnimals, final boolean negateMonsters, final CommandSender sender) {
        if (mvworld == null) {
            return;
        }
        final World world = mvworld.getCBWorld();
        if (world == null) {
            return;
        }
        int projectilesKilled = 0;
        int entitiesKilled = 0;
        final boolean specifiedAll = thingsToKill.contains("ALL");
        final boolean specifiedAnimals = thingsToKill.contains("ANIMALS") || specifiedAll;
        final boolean specifiedMonsters = thingsToKill.contains("MONSTERS") || specifiedAll;
        final List<Entity> worldEntities = world.getEntities();
        final List<LivingEntity> livingEntities = new ArrayList<LivingEntity>(worldEntities.size());
        final List<Projectile> projectiles = new ArrayList<Projectile>(worldEntities.size());
        for (final Entity e : worldEntities) {
            if (e instanceof Projectile) {
                final Projectile p = (Projectile)e;
                if (p.getShooter() == null) {
                    continue;
                }
                projectiles.add((Projectile)e);
            }
            else {
                if (!(e instanceof LivingEntity)) {
                    continue;
                }
                livingEntities.add((LivingEntity)e);
            }
        }
        for (final LivingEntity e2 : livingEntities) {
            if (this.killDecision((Entity)e2, thingsToKill, negateAnimals, negateMonsters, specifiedAnimals, specifiedMonsters)) {
                final Iterator<Projectile> it = projectiles.iterator();
                while (it.hasNext()) {
                    final Projectile p2 = it.next();
                    if (p2.getShooter().equals(e2)) {
                        p2.remove();
                        it.remove();
                        ++projectilesKilled;
                    }
                }
                e2.remove();
                ++entitiesKilled;
            }
        }
        if (sender != null) {
            sender.sendMessage(String.valueOf(entitiesKilled) + " entities purged from the world '" + world.getName() + "' along with " + projectilesKilled + " projectiles that belonged to them.");
        }
    }
    
    private boolean killDecision(final Entity e, final List<String> thingsToKill, final boolean negateAnimals, final boolean negateMonsters, final boolean specifiedAnimals, final boolean specifiedMonsters) {
        boolean negate = false;
        boolean specified = false;
        if (e instanceof Golem || e instanceof Squid || e instanceof Animals || (this.ambientClass != null && this.ambientClass.isInstance(e))) {
            if (specifiedAnimals && !negateAnimals) {
                Logging.finest("Removing an entity because I was told to remove all animals in world %s: %s", e.getWorld().getName(), e);
                return true;
            }
            if (specifiedAnimals) {
                specified = true;
            }
            negate = negateAnimals;
        }
        else if (e instanceof Monster || e instanceof Ghast || e instanceof Slime) {
            if (specifiedMonsters && !negateMonsters) {
                Logging.finest("Removing an entity because I was told to remove all monsters in world %s: %s", e.getWorld().getName(), e);
                return true;
            }
            if (specifiedMonsters) {
                specified = true;
            }
            negate = negateMonsters;
        }
        for (final String s : thingsToKill) {
            final EntityType type = EntityType.fromName(s);
            if (type != null && type.equals((Object)e.getType())) {
                specified = true;
                if (!negate) {
                    Logging.finest("Removing an entity because it WAS specified and we are NOT negating in world %s: %s", e.getWorld().getName(), e);
                    return true;
                }
                break;
            }
        }
        if (!specified && negate) {
            Logging.finest("Removing an entity because it was NOT specified and we ARE negating in world %s: %s", e.getWorld().getName(), e);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean shouldWeKillThisCreature(final Entity e, final List<String> thingsToKill, final boolean negateAnimals, final boolean negateMonsters) {
        final boolean specifiedAll = thingsToKill.contains("ALL");
        final boolean specifiedAnimals = thingsToKill.contains("ANIMALS") || specifiedAll;
        final boolean specifiedMonsters = thingsToKill.contains("MONSTERS") || specifiedAll;
        return this.killDecision(e, thingsToKill, negateAnimals, negateMonsters, specifiedAnimals, specifiedMonsters);
    }
    
    @Override
    public void purgeWorld(final MultiverseWorld mvworld, final List<String> thingsToKill, final boolean negateAnimals, final boolean negateMonsters) {
        this.purgeWorld(mvworld, thingsToKill, negateAnimals, negateMonsters, null);
    }
}
