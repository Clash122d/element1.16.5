// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy;

import java.util.Iterator;
import org.bukkit.entity.ArmorStand;
import org.bukkit.World;
import org.bukkit.Bukkit;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;

public class RemoveHeadsCommand implements CommandExecutor
{
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        if (!(sender instanceof ConsoleCommandSender)) {
            return true;
        }
        for (final World world : Bukkit.getWorlds()) {
            for (final ArmorStand armorStand : world.getEntitiesByClass((Class)ArmorStand.class)) {
                if (HeadsContainer.contains(armorStand)) {
                    continue;
                }
                if (!armorStand.isSmall() || !armorStand.isInvulnerable() || armorStand.hasGravity() || armorStand.isVisible()) {
                    continue;
                }
                armorStand.remove();
            }
        }
        return true;
    }
}
