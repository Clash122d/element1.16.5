// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.air;

import org.bukkit.Location;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.FlightAbility;

public class FlightPassive extends FlightAbility implements AddonAbility, PassiveAbility
{
    private final float flySpeed;
    private final float startSpeed;
    private final float maxSpeed;
    private final float acceleration;
    private boolean toggled;
    private boolean active;
    private boolean pickup;
    private float original;
    private float speed;
    
    public FlightPassive(final Player player) {
        super(player);
        this.toggled = false;
        this.active = false;
        this.original = 0.8f;
        this.flySpeed = (float)ProjectAddons.instance.getConfig().getDouble("Passives.Air.Flying.FlySpeed");
        final float n = (float)ProjectAddons.instance.getConfig().getDouble("Passives.Air.Flying.Glide.StartSpeed");
        this.startSpeed = n;
        this.speed = n;
        this.maxSpeed = (float)ProjectAddons.instance.getConfig().getDouble("Passives.Air.Flying.Glide.MaxSpeed");
        this.acceleration = (float)ProjectAddons.instance.getConfig().getDouble("Passives.Air.Flying.Acceleration");
    }
    
    public void progress() {
        if (this.player.getLocation().getBlock().isLiquid()) {
            this.clear();
            return;
        }
        this.player.setAllowFlight(true);
        if (this.active && this.toggled) {
            this.player.setGliding(true);
            if (this.player.isSneaking() && this.player.getFlySpeed() < this.maxSpeed) {
                this.speed += this.acceleration;
                if (this.speed > this.maxSpeed) {
                    this.speed = this.maxSpeed;
                }
            }
            this.player.setVelocity(this.player.getEyeLocation().getDirection().multiply(this.speed));
        }
    }
    
    private void clear() {
        this.active = false;
        this.toggled = false;
        this.player.setFlying(false);
        this.player.setGliding(false);
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return true;
    }
    
    public long getCooldown() {
        return 0L;
    }
    
    public String getName() {
        return "Flying";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    public boolean isInstantiable() {
        return this.isEnabled();
    }
    
    public boolean isProgressable() {
        return true;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "Simplicitee";
    }
    
    public String getVersion() {
        return ProjectAddons.instance.version();
    }
    
    public void toggleGlide() {
        final boolean toggled = !this.toggled;
        this.toggled = toggled;
        if (!toggled) {
            this.player.setGliding(false);
            this.player.setFlying(true);
            this.speed = this.startSpeed;
        }
        else {
            this.player.setGliding(true);
            this.player.setFlying(false);
        }
    }
    
    public void fly(final boolean flying) {
        if (flying) {
            this.active = true;
            this.original = this.player.getFlySpeed();
            this.pickup = this.player.getCanPickupItems();
            this.player.setFlySpeed(this.flySpeed);
            this.player.setCanPickupItems(false);
        }
        else {
            this.player.setFlySpeed(this.original);
            this.player.setCanPickupItems(this.pickup);
            this.active = false;
        }
    }
    
    public boolean isActive() {
        return this.active;
    }
    
    public boolean isGliding() {
        return this.toggled;
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Passives.Air.Flying.Enabled");
    }
    
    public String getDescription() {
        return "A very rare ability for airbenders is being able to fly freely, without the need of any glider. The only airbenders known to have this ability were Guru Laghima and Zaheer";
    }
    
    public String getInstructions() {
        return "Use double jump to toggle flight, offhand swap to toggle between gliding and creative flight, and sneak while gliding to accelerate!";
    }
}
