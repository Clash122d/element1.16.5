// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.sound;

import me.frep.vulcan.api.event.VulcanFlagEvent;
import java.time.Duration;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.Iterator;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.util.VectorUtils;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ArmorStand;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.List;
import com.projectkorra.projectkorra.ability.CoreAbility;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Location;
import java.util.Random;
import com.projectkorra.projectkorra.ability.AddonAbility;

public class SonicVortex extends SoundAbility implements AddonAbility
{
    private final long duration;
    private final long cooldown;
    private final double damage;
    private final double radius;
    private final double height;
    private final double distance;
    private final double range;
    private final Random random;
    private Location origin;
    private Location originUp;
    private LivingEntity target;
    
    public SonicVortex(final Player player) {
        super(player);
        this.random = new Random();
        this.duration = ProjectAddons.instance.getConfig().getLong("Abilities.Air.SonicVortex.Duration");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Air.SonicVortex.Cooldown");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.SonicVortex.Damage");
        this.radius = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.SonicVortex.Radius");
        this.range = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.SonicVortex.Range");
        this.height = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.SonicVortex.Height");
        this.distance = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.SonicVortex.Distance");
        if (hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.start();
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreBindsCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (this.getStartTime() + this.duration < System.currentTimeMillis()) {
            this.remove();
            return;
        }
        this.handleEntity();
        this.handleAnimation();
    }
    
    private void handleEntity() {
        if (this.target == null || !this.target.isValid()) {
            final Entity entity = GeneralMethods.getTargetedEntity(this.player, this.range, (List)List.of(this.player));
            if (entity instanceof final LivingEntity livingEntity) {
                if (!(livingEntity instanceof ArmorStand)) {
                    this.target = livingEntity;
                    this.origin = entity.getLocation();
                    this.originUp = this.origin.clone().add(0.0, 5.0, 0.0);
                }
            }
        }
        if (this.target == null) {
            return;
        }
        final Location targetLocation = this.target.getLocation().clone();
        if (targetLocation.getWorld() != this.originUp.getWorld()) {
            this.remove();
            return;
        }
        if (targetLocation.distanceSquared(this.originUp) > this.distance * this.distance) {
            this.remove();
            return;
        }
        final Vector vector = GeneralMethods.getDirection(targetLocation.add(0.0, 1.0, 0.0), this.originUp.clone()).normalize().multiply(0.5);
        this.bypassAntiCheat((Entity)this.target);
        GeneralMethods.setVelocity((Entity)this.target, vector);
        DamageHandler.damageEntity((Entity)this.target, this.damage, (Ability)this);
    }
    
    private void handleAnimation() {
        if (this.target == null) {
            return;
        }
        for (final Vector vector : VectorUtils.createCircle(new Location(this.origin.getWorld(), 0.0, 0.0, 0.0), this.radius, 20.0, new Vector(0, 1, 0), true, (VectorUtils.CircleHandler)new VectorUtils.CircleHandler() {
            private int iterations = 0;
            
            public double onRadius(final double radius) {
                return radius + 0.01;
            }
            
            public Location onLocation(final Location location) {
                return location.clone().add(0.0, 0.05, 0.0);
            }
            
            public double onIncrement(final double currentValue, final double increment) {
                if (currentValue > 6.283185307179586 && this.iterations <= SonicVortex.this.height) {
                    ++this.iterations;
                    return 0.0;
                }
                return currentValue + increment;
            }
        })) {
            ParticleEffect.ENCHANTMENT_TABLE.display(this.origin.clone().add(vector), 0.3f, 0.3f, 0.3f, 0.0f, 1);
        }
        if (this.random.nextBoolean()) {
            this.origin.getWorld().playSound(this.origin, Sound.ENTITY_ELDER_GUARDIAN_AMBIENT, 1.0f, 1.0f);
        }
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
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
        return "SonicVortex";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "BoomEaro";
    }
    
    public String getVersion() {
        return "1.0";
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Air.SonicVortex.Enabled");
    }
    
    private void bypassAntiCheat(final Entity entity) {
        if (entity instanceof final Player targetPlayer) {
            ProjectKorra.vulcanBypassManager.applyTempBypass(Duration.ofSeconds(5L), event -> {
                if (!event.getPlayer().equals(targetPlayer)) {
                    return false;
                }
                else {
                    final String check = event.getCheck().getName();
                    return check.equals("jump") || check.equals("flight");
                }
            });
        }
    }
}
