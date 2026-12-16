// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.air;

import org.bukkit.Location;
import java.util.Iterator;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import me.simplicitee.project.addons.ProjectAddons;
import java.util.Random;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.AirAbility;

public class Zephyr extends AirAbility implements AddonAbility
{
    @Attribute("Radius")
    private final double radius;
    @Attribute("Cooldown")
    private final long cooldown;
    private int angle;
    
    public Zephyr(final Player player) {
        super(player);
        this.angle = new Random().nextInt(360);
        this.radius = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.Zephyr.Radius");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Air.Zephyr.Cooldown");
        this.start();
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead() || !this.player.isSneaking() || this.player.getLocation().getBlock().isLiquid()) {
            this.remove();
            return;
        }
        for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), this.radius)) {
            if (e instanceof final LivingEntity livingEntity) {
                if (livingEntity.getEyeLocation().getY() < this.player.getLocation().getY() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, livingEntity.getLocation())) {
                    continue;
                }
                ParticleEffect.CLOUD.display(e.getLocation().clone().add(0.0, -0.5, 0.0), 0.15f, 0.1f, 0.15f, 0.06f, 3);
                final Vector newVelocity = e.getVelocity().clone();
                newVelocity.setY(e.getVelocity().getY() * 0.7);
                newVelocity.setX(this.player.getLocation().getDirection().getX() * 0.1);
                newVelocity.setZ(this.player.getLocation().getDirection().getZ() * 0.1);
                e.setVelocity(newVelocity);
                e.setFallDistance(0.0f);
            }
        }
        final Location anim = this.player.getLocation().clone();
        for (int i = 0; i < 6; ++i) {
            final Vector orTho = new Vector(0.0, -0.5, 0.0);
            final double x = anim.getX() + (this.radius + 0.5) * Math.cos((60 * i + this.angle) * 3.14 / 180.0);
            final double y = anim.getZ() + (this.radius + 0.5) * Math.sin((60 * i + this.angle) * 3.14 / 180.0);
            orTho.add(new Vector(x, anim.getY(), y));
            playAirbendingParticles(orTho.toLocation(anim.getWorld()), 1, 0.0f, 0.0f, 0.0f);
        }
        this.angle += 4;
    }
    
    public void remove() {
        super.remove();
        this.bPlayer.addCooldown((Ability)this);
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return true;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "Zephyr";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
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
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Air.Zephyr.Enabled");
    }
    
    public String getDescription() {
        return "Use many gental air currents to slow the fall of entities around you, including yourself!";
    }
    
    public String getInstructions() {
        return "Sneak";
    }
}
