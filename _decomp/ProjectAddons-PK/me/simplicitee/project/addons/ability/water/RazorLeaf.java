// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.water;

import java.util.Iterator;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.block.Block;
import me.simplicitee.project.addons.ProjectAddons;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.Location;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.PlantAbility;

public class RazorLeaf extends PlantAbility implements AddonAbility
{
    @Attribute("Cooldown")
    private long cooldown;
    @Attribute("Damage")
    private double damage;
    @Attribute("Radius")
    private double radius;
    @Attribute("Range")
    private double range;
    private Location center;
    private int particles;
    private TempBlock source;
    private Vector direction;
    
    public RazorLeaf(final Player player, final boolean sourced) {
        super(player);
        if (hasAbility(player, (Class)RazorLeaf.class)) {
            return;
        }
        if (sourced) {
            final Block source = player.getTargetBlock(getTransparentMaterialSet(), 7);
            if (!this.isPlantbendable(source)) {
                return;
            }
            this.source = TempBlockManager.createTempBlock(source, Material.AIR);
            this.center = source.getLocation().clone().add(0.5, 0.5, 0.5);
        }
        else {
            this.source = null;
            this.center = player.getEyeLocation().clone().add(player.getEyeLocation().getDirection().clone().normalize().multiply(1.5));
        }
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Water.RazorLeaf.Cooldown");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Water.RazorLeaf.Damage");
        this.radius = ProjectAddons.instance.getConfig().getDouble("Abilities.Water.RazorLeaf.Radius");
        this.range = ProjectAddons.instance.getConfig().getDouble("Abilities.Water.RazorLeaf.Range");
        this.particles = ProjectAddons.instance.getConfig().getInt("Abilities.Water.RazorLeaf.Particles");
        this.start();
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.player.getWorld().equals(this.center.getWorld())) {
            this.remove();
            return;
        }
        if (this.center.distance(this.player.getEyeLocation()) >= this.range) {
            this.remove();
            return;
        }
        if (this.player.isSneaking()) {
            final Location holding = this.player.getEyeLocation().clone().add(this.player.getEyeLocation().getDirection().clone().normalize().multiply(1.5));
            this.direction = GeneralMethods.getDirection(this.center, holding);
        }
        else {
            Location target = null;
            final Entity e = GeneralMethods.getTargetedEntity(this.player, this.range);
            if (e == null || !(e instanceof LivingEntity)) {
                target = GeneralMethods.getTargetedLocation(this.player, this.range, new Material[0]);
            }
            else {
                target = e.getLocation().clone().add(0.0, 1.0, 0.0);
            }
            this.direction = GeneralMethods.getDirection(this.center, target);
        }
        if (this.direction.length() > 1.0) {
            this.center = this.center.add(this.direction.normalize().multiply(0.75));
        }
        else {
            this.center = this.center.add(this.direction);
        }
        if (!this.center.getBlock().isLiquid() && this.center.getBlock().getType() != Material.AIR) {
            this.remove();
            return;
        }
        playPlantbendingSound(this.center);
        for (int n = 0; n < this.particles; ++n) {
            final Location start = this.center.clone();
            final double c = 0.075;
            final double phi = n * 137.5;
            final double r = 0.075 * Math.sqrt(n);
            final double x = r * Math.cos(Math.toRadians(phi));
            final double z = r * Math.sin(Math.toRadians(phi));
            final Location current = start.clone().add(x, 0.0, z);
            if (current.distance(start) > this.radius) {
                break;
            }
            GeneralMethods.displayColoredParticle(current, "3D9970");
        }
        final Iterator<Entity> iterator = GeneralMethods.getEntitiesAroundPoint(this.center, this.radius + 1.0).iterator();
        while (iterator.hasNext()) {
            final Entity e = iterator.next();
            if (e instanceof LivingEntity && e.getEntityId() != this.player.getEntityId()) {
                DamageHandler.damageEntity(e, this.damage, (Ability)this);
                this.remove();
            }
        }
    }
    
    public void remove() {
        super.remove();
        if (this.source != null && this.source.getBlock().getType() == Material.AIR) {
            this.source.revertBlock();
        }
        this.bPlayer.addCooldown((Ability)this);
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "RazorLeaf";
    }
    
    public Location getLocation() {
        return this.center;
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
    
    public String getDescription() {
        return "Spin leaves around really fast and make them razor sharp!";
    }
    
    public String getInstructions() {
        return "Sneak at plants to begin, hold to aim, and release to shoot it! Sneaking again will pull it back towards you!";
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Water.RazorLeaf.Enabled");
    }
}
