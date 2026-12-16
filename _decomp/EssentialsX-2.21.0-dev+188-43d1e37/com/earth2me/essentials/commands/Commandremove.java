// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import com.google.common.collect.Lists;
import org.bukkit.entity.Entity;
import org.bukkit.Chunk;
import java.util.Iterator;
import org.bukkit.entity.Ambient;
import org.bukkit.entity.WaterMob;
import org.bukkit.entity.Snowman;
import org.bukkit.entity.NPC;
import org.bukkit.entity.Animals;
import org.bukkit.entity.Slime;
import org.bukkit.entity.ComplexLivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Flying;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.Painting;
import org.bukkit.entity.ExperienceOrb;
import org.bukkit.entity.Minecart;
import org.bukkit.entity.Boat;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Item;
import org.bukkit.entity.LivingEntity;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.HumanEntity;
import com.earth2me.essentials.Mob;
import java.util.List;
import java.util.Locale;
import net.ess3.api.TranslatableException;
import java.util.ArrayList;
import com.earth2me.essentials.CommandSource;
import org.bukkit.World;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandremove extends EssentialsCommand
{
    public Commandremove() {
        super("remove");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        World world = user.getWorld();
        int radius = 0;
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        if (args.length >= 2) {
            try {
                radius = Integer.parseInt(args[1]);
            }
            catch (final NumberFormatException e) {
                world = this.ess.getWorld(args[1]);
            }
        }
        if (args.length >= 3) {
            radius = 0;
            world = this.ess.getWorld(args[2]);
        }
        this.parseCommand(server, user.getSource(), args, world, radius);
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            throw new NotEnoughArgumentsException();
        }
        final World world = this.ess.getWorld(args[1]);
        this.parseCommand(server, sender, args, world, 0);
    }
    
    private void parseCommand(final Server server, final CommandSource sender, final String[] args, final World world, final int radius) throws Exception {
        final List<String> types = new ArrayList<String>();
        final List<String> customTypes = new ArrayList<String>();
        if (world == null) {
            throw new TranslatableException("invalidWorld", new Object[0]);
        }
        if (args[0].contentEquals("*") || args[0].contentEquals("all")) {
            types.add(0, "ALL");
        }
        else {
            for (final String entityType : args[0].split(",")) {
                ToRemove toRemove;
                try {
                    toRemove = ToRemove.valueOf(entityType.toUpperCase(Locale.ENGLISH));
                }
                catch (final Exception e) {
                    try {
                        toRemove = ToRemove.valueOf(entityType.concat("S").toUpperCase(Locale.ENGLISH));
                    }
                    catch (final Exception ee) {
                        toRemove = ToRemove.CUSTOM;
                        customTypes.add(entityType);
                    }
                }
                types.add(toRemove.toString());
            }
        }
        this.removeHandler(sender, types, customTypes, world, radius);
    }
    
    private void removeHandler(final CommandSource sender, final List<String> types, final List<String> customTypes, final World world, int radius) {
        int removed = 0;
        if (radius > 0) {
            radius *= radius;
        }
        final ArrayList<ToRemove> removeTypes = new ArrayList<ToRemove>();
        final ArrayList<Mob> customRemoveTypes = new ArrayList<Mob>();
        for (final String s : types) {
            removeTypes.add(ToRemove.valueOf(s));
        }
        boolean warnUser = false;
        for (final String s2 : customTypes) {
            final Mob mobType = Mob.fromName(s2);
            if (mobType == null) {
                warnUser = true;
            }
            else {
                customRemoveTypes.add(mobType);
            }
        }
        if (warnUser) {
            sender.sendTl("invalidMob", new Object[0]);
        }
        for (final Chunk chunk : world.getLoadedChunks()) {
            for (final Entity e : chunk.getEntities()) {
                if (radius <= 0 || sender.getPlayer().getLocation().distanceSquared(e.getLocation()) <= radius) {
                    if (!(e instanceof HumanEntity)) {
                        for (final ToRemove toRemove : removeTypes) {
                            if (e instanceof Tameable && ((Tameable)e).isTamed() && (((Tameable)e).getOwner() instanceof Player || ((Tameable)e).getOwner() instanceof OfflinePlayer) && !removeTypes.contains(ToRemove.TAMED)) {
                                continue;
                            }
                            if (e instanceof LivingEntity && e.getCustomName() != null && !removeTypes.contains(ToRemove.NAMED)) {
                                continue;
                            }
                            switch (toRemove.ordinal()) {
                                case 17: {
                                    if (e instanceof Tameable && ((Tameable)e).isTamed()) {
                                        e.remove();
                                        ++removed;
                                        continue;
                                    }
                                    continue;
                                }
                                case 18: {
                                    if (e instanceof LivingEntity && e.getCustomName() != null) {
                                        e.remove();
                                        ++removed;
                                        continue;
                                    }
                                    continue;
                                }
                                case 0: {
                                    if (e instanceof Item) {
                                        e.remove();
                                        ++removed;
                                        continue;
                                    }
                                    continue;
                                }
                                case 1: {
                                    if (e instanceof Projectile) {
                                        e.remove();
                                        ++removed;
                                        continue;
                                    }
                                    continue;
                                }
                                case 2: {
                                    if (e instanceof Boat) {
                                        e.remove();
                                        ++removed;
                                        continue;
                                    }
                                    continue;
                                }
                                case 3: {
                                    if (e instanceof Minecart) {
                                        e.remove();
                                        ++removed;
                                        continue;
                                    }
                                    continue;
                                }
                                case 4: {
                                    if (e instanceof ExperienceOrb) {
                                        e.remove();
                                        ++removed;
                                        continue;
                                    }
                                    continue;
                                }
                                case 5: {
                                    if (e instanceof Painting) {
                                        e.remove();
                                        ++removed;
                                        continue;
                                    }
                                    continue;
                                }
                                case 6: {
                                    if (e instanceof ItemFrame) {
                                        e.remove();
                                        ++removed;
                                        continue;
                                    }
                                    continue;
                                }
                                case 7: {
                                    if (e instanceof EnderCrystal) {
                                        e.remove();
                                        ++removed;
                                        continue;
                                    }
                                    continue;
                                }
                                case 12: {
                                    if (e instanceof Flying) {
                                        e.remove();
                                        ++removed;
                                        continue;
                                    }
                                    continue;
                                }
                                case 8:
                                case 9: {
                                    if (e instanceof Monster || e instanceof ComplexLivingEntity || e instanceof Flying || e instanceof Slime) {
                                        e.remove();
                                        ++removed;
                                        continue;
                                    }
                                    continue;
                                }
                                case 10:
                                case 11: {
                                    if (e instanceof Animals || e instanceof NPC || e instanceof Snowman || e instanceof WaterMob || e instanceof Ambient) {
                                        e.remove();
                                        ++removed;
                                        continue;
                                    }
                                    continue;
                                }
                                case 13: {
                                    if (e instanceof Animals || e instanceof NPC || e instanceof Snowman || e instanceof WaterMob || e instanceof Monster || e instanceof ComplexLivingEntity || e instanceof Flying || e instanceof Slime || e instanceof Ambient) {
                                        e.remove();
                                        ++removed;
                                        continue;
                                    }
                                    continue;
                                }
                                case 14:
                                case 15: {
                                    e.remove();
                                    ++removed;
                                    continue;
                                }
                                case 16: {
                                    for (final Mob type : customRemoveTypes) {
                                        if (e.getType() == type.getType()) {
                                            e.remove();
                                            ++removed;
                                        }
                                    }
                                    continue;
                                }
                            }
                        }
                    }
                }
            }
        }
        sender.sendTl("removed", removed);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            final List<String> options = Lists.newArrayList();
            for (final ToRemove toRemove : ToRemove.values()) {
                options.add(toRemove.name().toLowerCase(Locale.ENGLISH));
            }
            return options;
        }
        if (args.length == 2) {
            final List<String> worlds = Lists.newArrayList();
            for (final World world : server.getWorlds()) {
                worlds.add(world.getName());
            }
            return worlds;
        }
        return Collections.emptyList();
    }
    
    private enum ToRemove
    {
        DROPS, 
        ARROWS, 
        BOATS, 
        MINECARTS, 
        XP, 
        PAINTINGS, 
        ITEMFRAMES, 
        ENDERCRYSTALS, 
        HOSTILE, 
        MONSTERS, 
        PASSIVE, 
        ANIMALS, 
        AMBIENT, 
        MOBS, 
        ENTITIES, 
        ALL, 
        CUSTOM, 
        TAMED, 
        NAMED;
    }
}
