// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.earth;

import org.bukkit.Location;
import java.util.Random;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.MetalAbility;

public class ShrapnelBlast extends MetalAbility implements AddonAbility
{
    public ShrapnelBlast(final Player player) {
        super(player);
        if (this.bPlayer.isOnCooldown("Shrapnel")) {
            return;
        }
        final int shots = ProjectAddons.instance.getConfig().getInt("Abilities.Earth.Shrapnel.Blast.Shots");
        final int spread = ProjectAddons.instance.getConfig().getInt("Abilities.Earth.Shrapnel.Blast.Spread");
        final long cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Earth.Shrapnel.Blast.Cooldown");
        final double speed = ProjectAddons.instance.getConfig().getDouble("Abilities.Earth.Shrapnel.Blast.Speed");
        for (int i = 0; i < shots; ++i) {
            final Location loc = player.getLocation().clone();
            final int yaw = new Random().nextInt(spread / 2) - spread / 4;
            loc.setYaw(loc.getYaw() + yaw);
            final int pitch = new Random().nextInt(spread / 2) - spread / 4;
            loc.setPitch(loc.getPitch() + pitch);
            new ShrapnelShot(player, loc.getDirection(), speed);
        }
        this.bPlayer.addCooldown("Shrapnel", cooldown);
    }
    
    public long getCooldown() {
        return 0L;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "ShrapnelBlast";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public void progress() {
    }
    
    public boolean isHiddenAbility() {
        return true;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return null;
    }
    
    public String getVersion() {
        return null;
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Earth.Shrapnel.Enabled");
    }
}
