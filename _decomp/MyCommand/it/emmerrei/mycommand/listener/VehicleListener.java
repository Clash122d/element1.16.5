// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener;

import org.bukkit.plugin.Plugin;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.entity.Entity;
import org.bukkit.block.Block;
import org.bukkit.entity.Vehicle;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Minecart;
import org.bukkit.block.BlockFace;
import org.bukkit.event.vehicle.VehicleUpdateEvent;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import java.util.List;
import it.emmerrei.mycommand.Main;
import org.bukkit.event.Listener;

public class VehicleListener implements Listener
{
    static Main plugin;
    public List<Player> AntiFlood;
    public List<Player> Shed;
    
    public VehicleListener(final Main plugin) {
        this.AntiFlood = new ArrayList<Player>();
        this.Shed = new ArrayList<Player>();
        VehicleListener.plugin = plugin;
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void MinecartEvent(final VehicleUpdateEvent event) {
        final Vehicle Vehicle = event.getVehicle();
        final Block Below = Vehicle.getLocation().getBlock().getRelative(BlockFace.SELF);
        final Entity passenger = Vehicle.getPassenger();
        if (!(passenger instanceof Player)) {
            return;
        }
        final Player player = (Player)passenger;
        if (!VehicleListener.plugin.checkPermissions(player, "mycommand.block.all.use") && !VehicleListener.plugin.checkPermissions(player, "mycommand.block.DETECTOR_RAIL.use")) {
            return;
        }
        if (Vehicle instanceof Minecart && Below.getType() == Material.DETECTOR_RAIL) {
            if (this.AntiFlood.contains(player)) {
                if (this.Shed.contains(player)) {
                    return;
                }
                this.Shed.add(player);
                final Location oldlocation = new Location(player.getWorld(), (double)player.getLocation().getBlockX(), (double)player.getLocation().getBlockY(), (double)player.getLocation().getBlockZ());
                this.RemoveCooldown(player, oldlocation);
            }
            else {
                final Location loc = event.getVehicle().getLocation();
                final String x = String.valueOf(loc.getBlockX());
                final String y = String.valueOf(loc.getBlockY());
                final String z = String.valueOf(loc.getBlockZ());
                final String world = player.getWorld().getName();
                if (VehicleListener.plugin.blockdatabase.isSet("block." + world + ".x" + x + "y" + y + "z" + z)) {
                    if (this.AntiFlood.contains(player)) {
                        return;
                    }
                    this.AntiFlood.add(player);
                    for (String s : VehicleListener.plugin.blockdatabase.getStringList("block." + world + ".x" + x + "y" + y + "z" + z + ".command")) {
                        s = ReplaceVariables.Replace(player, s, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                        if (VehicleListener.plugin.blockdatabase.getString("block." + world + ".x" + x + "y" + y + "z" + z + ".launchby").equalsIgnoreCase("player")) {
                            player.chat(s);
                        }
                        else {
                            if (!VehicleListener.plugin.blockdatabase.getString("block." + world + ".x" + x + "y" + y + "z" + z + ".launchby").equalsIgnoreCase("console")) {
                                continue;
                            }
                            if (s.startsWith("/")) {
                                s = s.replaceFirst("/", "");
                            }
                            VehicleListener.plugin.RunCommandsAsConsoleSender(s);
                        }
                    }
                }
            }
        }
    }
    
    public void RemoveCooldown(final Player player, final Location OldLocation) {
        VehicleListener.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)VehicleListener.plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                if (VehicleListener.this.AntiFlood.contains(player)) {
                    VehicleListener.this.AntiFlood.remove(player);
                }
                if (VehicleListener.this.Shed.contains(player)) {
                    VehicleListener.this.Shed.remove(player);
                }
                final Location newlocation = new Location(player.getWorld(), (double)player.getLocation().getBlockX(), (double)player.getLocation().getBlockY(), (double)player.getLocation().getBlockZ());
                if (OldLocation.equals((Object)newlocation)) {
                    player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "You can't stay here.");
                    player.leaveVehicle();
                }
            }
        }, 40L);
    }
}
