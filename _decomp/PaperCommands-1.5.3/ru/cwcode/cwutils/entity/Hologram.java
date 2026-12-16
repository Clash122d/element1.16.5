// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.entity;

import org.bukkit.scheduler.BukkitScheduler;
import java.util.Objects;
import ru.cwcode.cwutils.messages.Message;
import java.util.concurrent.ExecutionException;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.ArmorStand;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.Location;
import net.kyori.adventure.text.Component;

public class Hologram
{
    public static ArmorStand showText(final Component text, final int ticksToRemove, final Location loc, final JavaPlugin plugin) {
        if (Bukkit.isPrimaryThread()) {
            return spawnHologram(text, ticksToRemove, loc, plugin);
        }
        try {
            return Bukkit.getScheduler().callSyncMethod((Plugin)plugin, () -> spawnHologram(text, ticksToRemove, loc, plugin)).get();
        }
        catch (final InterruptedException | ExecutionException exception) {
            plugin.getLogger().warning(exception.getMessage());
            exception.printStackTrace();
            return null;
        }
    }
    
    public static ArmorStand showText(final String text, final int ticksToRemove, final Location loc, final JavaPlugin plugin) {
        return showText(Message.from(text), ticksToRemove, loc, plugin);
    }
    
    private static ArmorStand spawnHologram(final Component text, final int ticksToRemove, final Location loc, final JavaPlugin plugin) {
        return (ArmorStand)loc.getWorld().spawn(loc, (Class)ArmorStand.class, armorStand -> {
            armorStand.setVisible(false);
            armorStand.customName(text);
            armorStand.setCustomNameVisible(true);
            armorStand.setMarker(true);
            armorStand.setCanMove(false);
            armorStand.addScoreboardTag("hologram");
            armorStand.setCanTick(false);
            if (ticksToRemove > 0) {
                final BukkitScheduler scheduler = Bukkit.getScheduler();
                Objects.requireNonNull(armorStand);
                scheduler.scheduleSyncDelayedTask((Plugin)plugin, armorStand::remove, (long)ticksToRemove);
            }
        });
    }
}
