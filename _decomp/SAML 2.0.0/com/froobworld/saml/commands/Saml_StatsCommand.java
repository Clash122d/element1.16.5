// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.commands;

import java.util.Iterator;
import java.util.Map;
import org.bukkit.ChatColor;
import com.froobworld.saml.utils.EntityNerfer;
import com.froobworld.saml.utils.EntityFreezer;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Bukkit;
import org.bukkit.World;
import java.util.HashMap;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;

public class Saml_StatsCommand implements CommandExecutor
{
    public boolean onCommand(final CommandSender sender, final Command command, final String cl, final String[] args) {
        int totalMobCount = 0;
        int totalAffectedMobCount = 0;
        int totalFrozenMobCount = 0;
        int totalNerfedMobCount = 0;
        final Map<World, Integer> worldMobCounts = new HashMap<World, Integer>();
        final Map<World, Integer> worldAffectedMobCounts = new HashMap<World, Integer>();
        final Map<World, Integer> worldFrozenMobCounts = new HashMap<World, Integer>();
        final Map<World, Integer> worldNerfedMobCounts = new HashMap<World, Integer>();
        for (final World world : Bukkit.getWorlds()) {
            int worldMobCount = 0;
            int worldAffectedMobCount = 0;
            int worldFrozenMobCount = 0;
            int worldNerfedMobCount = 0;
            for (final LivingEntity livingEntity : world.getLivingEntities()) {
                if (!(livingEntity instanceof Player)) {
                    if (livingEntity instanceof ArmorStand) {
                        continue;
                    }
                    ++worldMobCount;
                    boolean affected = false;
                    if (EntityFreezer.isFrozen(livingEntity)) {
                        ++worldFrozenMobCount;
                        affected = true;
                    }
                    if (EntityNerfer.isNerfed(livingEntity)) {
                        ++worldNerfedMobCount;
                        affected = true;
                    }
                    if (!affected) {
                        continue;
                    }
                    ++worldAffectedMobCount;
                }
            }
            totalMobCount += worldMobCount;
            totalAffectedMobCount += worldAffectedMobCount;
            totalFrozenMobCount += worldFrozenMobCount;
            totalNerfedMobCount += worldNerfedMobCount;
            worldMobCounts.put(world, worldMobCount);
            worldAffectedMobCounts.put(world, worldAffectedMobCount);
            worldFrozenMobCounts.put(world, worldFrozenMobCount);
            worldNerfedMobCounts.put(world, worldNerfedMobCount);
        }
        sender.sendMessage(ChatColor.YELLOW + "---- " + ChatColor.WHITE + "SAML stats" + ChatColor.YELLOW + " ----");
        sender.sendMessage(ChatColor.YELLOW + "Server-wide: " + ChatColor.WHITE + totalAffectedMobCount + "/" + totalMobCount + " affected (" + totalFrozenMobCount + " frozen, " + totalNerfedMobCount + " nerfed)");
        sender.sendMessage("");
        for (final World world : Bukkit.getWorlds()) {
            sender.sendMessage(ChatColor.YELLOW + world.getName() + ": " + ChatColor.WHITE + worldAffectedMobCounts.get(world) + "/" + worldMobCounts.get(world) + " affected (" + worldFrozenMobCounts.get(world) + " frozen, " + worldNerfedMobCounts.get(world) + " nerfed)");
        }
        return true;
    }
}
