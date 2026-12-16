// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.sound;

import java.util.Iterator;
import java.util.List;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.util.VectorUtils;
import org.bukkit.Location;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.ability.CoreAbility;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import java.util.Random;
import com.projectkorra.projectkorra.ability.AddonAbility;

public class HypersonicBeam extends SoundAbility implements AddonAbility
{
    private final long duration;
    private final long activationDuration;
    private final long cooldown;
    private final double distance;
    private final double hitBox;
    private final double damage;
    private final Random random;
    private long startTime;
    private boolean waitSneak;
    
    public HypersonicBeam(final Player player) {
        super(player);
        this.random = new Random();
        this.startTime = System.currentTimeMillis();
        this.waitSneak = true;
        this.duration = ProjectAddons.instance.getConfig().getLong("Abilities.Air.HypersonicBeam.Duration");
        this.activationDuration = ProjectAddons.instance.getConfig().getLong("Abilities.Air.HypersonicBeam.ActivationDuration");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Air.HypersonicBeam.Cooldown");
        this.distance = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.HypersonicBeam.Distance");
        this.hitBox = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.HypersonicBeam.HitBox");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.HypersonicBeam.Damage");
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
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (this.startTime + this.duration < System.currentTimeMillis()) {
            this.remove();
            return;
        }
        if (this.waitSneak) {
            if (this.player.isSneaking()) {
                this.waitSneak = false;
                this.startTime = System.currentTimeMillis();
            }
            return;
        }
        if (!this.player.isSneaking()) {
            this.remove();
            return;
        }
        if (this.random.nextBoolean()) {
            this.player.getLocation().getWorld().playSound(this.player.getLocation(), Sound.ENTITY_ENDERMAN_STARE, 0.5f, 1.0f);
        }
        if (this.startTime + this.activationDuration >= System.currentTimeMillis()) {
            return;
        }
        final Location location = this.player.getEyeLocation().clone();
        final Vector direction = location.getDirection().normalize();
        if (location.getWorld() != this.player.getWorld()) {
            this.remove();
            return;
        }
        final List<Vector> circle = VectorUtils.createCircle(new Location(this.player.getWorld(), 0.0, 0.0, 0.0), 0.5, 25.0, direction.clone(), true);
        for (final Vector vector : circle) {
            int iterations = 0;
            final Location tmpLoc = location.clone().add(vector);
        Label_0482:
            while (tmpLoc.distanceSquared(this.player.getLocation()) <= this.distance * this.distance) {
                if (++iterations >= 100) {
                    this.remove();
                    break;
                }
                ParticleEffect.ENCHANTMENT_TABLE.display(tmpLoc.clone(), 0.01f, 0.01f, 0.01f, 0.0f, 1);
                ParticleEffect.PORTAL.display(tmpLoc.clone(), 0.01f, 0.01f, 0.01f, 0.0f, 1);
                if (GeneralMethods.isSolid(tmpLoc.getBlock())) {
                    break;
                }
                for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(tmpLoc, this.hitBox, true)) {
                    if (entity instanceof final LivingEntity livingEntity) {
                        if (this.player == livingEntity) {
                            continue;
                        }
                        DamageHandler.damageEntity((Entity)livingEntity, this.damage, (Ability)this);
                        break Label_0482;
                    }
                }
                tmpLoc.add(direction.clone());
            }
        }
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        this.player.stopSound(Sound.ENTITY_ENDERMAN_STARE);
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), 25.0, true)) {
            if (entity instanceof final Player targetPlayer) {
                targetPlayer.stopSound(Sound.ENTITY_ENDERMAN_STARE);
            }
        }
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
        return "HypersonicBeam";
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
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Air.HypersonicBeam.Enabled");
    }
}
