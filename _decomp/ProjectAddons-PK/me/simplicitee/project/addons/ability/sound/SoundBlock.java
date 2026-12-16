// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.sound;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.util.Vector;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.AddonAbility;

public class SoundBlock extends SoundAbility implements AddonAbility
{
    private final long duration;
    private final long cooldown;
    private final double radius;
    private final double damage;
    private long particlesCooldown;
    private double currentHealth;
    
    public SoundBlock(final Player player) {
        super(player);
        this.particlesCooldown = System.currentTimeMillis();
        this.duration = ProjectAddons.instance.getConfig().getLong("Abilities.Air.SoundBlock.Duration");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Air.SoundBlock.Cooldown");
        this.radius = (double)ProjectAddons.instance.getConfig().getLong("Abilities.Air.SoundBlock.Radius");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.SoundBlock.Damage");
        final double maxHealth = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.SoundBlock.MaxHealth");
        if (hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.currentHealth = maxHealth;
        this.start();
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (this.getStartTime() + this.duration < System.currentTimeMillis()) {
            this.remove();
            return;
        }
        this.handleDamage();
        this.handleAnimation();
    }
    
    private void handleDamage() {
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), this.radius)) {
            if (entity instanceof final LivingEntity livingEntity) {
                if (livingEntity == this.player) {
                    continue;
                }
                DamageHandler.damageEntity((Entity)livingEntity, this.damage, (Ability)this);
            }
        }
    }
    
    private void handleAnimation() {
        if (System.currentTimeMillis() - this.particlesCooldown < 250L) {
            return;
        }
        this.particlesCooldown = System.currentTimeMillis();
        for (final Vector vector : this.createHemisphere(this.player.getEyeLocation().getDirection().clone().normalize(), this.radius, 40, 25)) {
            ParticleEffect.ENCHANTMENT_TABLE.display(this.player.getLocation().clone().add(0.0, 1.0, 0.0).add(vector), 0.0f, 0.0f, 0.0f, 0.0f, 1);
        }
        this.player.getLocation().getWorld().playSound(this.player.getLocation(), Sound.ENTITY_ENDER_EYE_DEATH, 1.0f, 1.0f);
    }
    
    public boolean onDamage(final double damage, final Vector direction) {
        if (direction != null) {
            final Vector viewVector = this.player.getEyeLocation().getDirection().clone().normalize().subtract(direction);
            final double view = viewVector.getX() + viewVector.getY() + viewVector.getZ();
            if (view > 1.5 || view < -1.5) {
                return true;
            }
        }
        this.currentHealth -= damage;
        this.player.getLocation().getWorld().playSound(this.player.getLocation(), Sound.ENTITY_ENDER_EYE_DEATH, 1.0f, 1.0f);
        if (this.currentHealth <= 0.0) {
            this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_ITEM_BREAK, 1.0f, 1.0f);
            this.remove();
            return true;
        }
        return false;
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
        return "SoundBlock";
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
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Air.SoundBlock.Enabled");
    }
    
    public List<Vector> createHemisphere(final Vector direction, final double radius, final int numLongitudes, final int numLatitudes) {
        final List<Vector> tmp = new ArrayList<Vector>();
        final double phiStart = 0.0;
        final double phiLength = 3.141592653589793;
        for (int lat = 0; lat <= numLatitudes; ++lat) {
            final double theta = phiStart + lat / (double)numLatitudes * phiLength;
            final double sinTheta = Math.sin(theta);
            final double cosTheta = Math.cos(theta);
            for (int lon = 0; lon <= numLongitudes; ++lon) {
                final double phi = lon / (double)numLongitudes * 2.0 * 3.141592653589793;
                final double sinPhi = Math.sin(phi);
                final double cosPhi = Math.cos(phi);
                final double x = sinTheta * cosPhi;
                final double y = cosTheta;
                final double z = sinTheta * sinPhi;
                final double dotProduct = x * direction.getX() + y * direction.getY() + z * direction.getZ();
                if (dotProduct >= 0.0) {
                    final double px = x * radius;
                    final double py = y * radius;
                    final double pz = z * radius;
                    tmp.add(new Vector(px, py, pz));
                }
            }
        }
        return tmp;
    }
}
