// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.actions;

import org.bukkit.entity.Player;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.bukkit.BukkitWorld;
import com.sk89q.worldguard.WorldGuard;
import me.jet315.antiafkpro.manager.AFKPlayer;
import java.util.logging.Level;
import org.bukkit.Bukkit;

public class RegionAction extends Action
{
    private String world;
    private String region;
    
    public RegionAction(final ActionType actionType, final String str) {
        super(actionType, str);
        this.world = "";
        this.region = "";
        try {
            final String[] split = str.split(":");
            this.world = split[0];
            this.region = split[1];
            if (Bukkit.getServer().getPluginManager().getPlugin("WorldGuard") == null) {
                throw new Exception();
            }
        }
        catch (final Exception ex) {
            for (int i = 0; i < 4; ++i) {
                Bukkit.getLogger().log(Level.INFO, "AntiAfkPro >> Error >> Unable to pass action REGION as the value " + str + " is unknown.");
            }
        }
    }
    
    @Override
    public boolean execute(final AFKPlayer afkPlayer) {
        try {
            final Player player = afkPlayer.getPlayer();
            return player.getWorld().getName().equalsIgnoreCase(this.world) && WorldGuard.getInstance().getPlatform().getRegionContainer().get((World)new BukkitWorld(Bukkit.getWorld(this.world))).getRegion(this.region).contains(player.getLocation().getBlockX(), player.getLocation().getBlockY(), player.getLocation().getBlockZ());
        }
        catch (final Exception ex) {
            return false;
        }
    }
}
