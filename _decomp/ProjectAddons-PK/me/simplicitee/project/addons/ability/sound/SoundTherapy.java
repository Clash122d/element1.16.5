// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.sound;

import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.Ability;
import java.util.Iterator;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.attribute.Attribute;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.util.VectorUtils;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import java.util.List;
import com.projectkorra.projectkorra.ability.AddonAbility;

public class SoundTherapy extends SoundAbility implements AddonAbility
{
    private final long duration;
    private final long cooldown;
    private final double health;
    private final List<Vector> particles;
    
    public SoundTherapy(final Player player) {
        super(player);
        this.duration = ProjectAddons.instance.getConfig().getLong("Abilities.Air.SoundTherapy.Duration");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Air.SoundTherapy.Cooldown");
        final double radius = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.SoundTherapy.Radius");
        this.health = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.SoundTherapy.Health");
        this.particles = VectorUtils.createSphere(radius, 0.1, 0.1);
        if (hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.start();
    }
    
    public long getProgressDelay() {
        return 1000L;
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
        this.healPlayer();
        this.handleAnimation();
    }
    
    private void healPlayer() {
        final double maxHealth = this.player.getAttribute(Attribute.GENERIC_MAX_HEALTH).getValue();
        final double health = this.player.getHealth();
        final double newHealth = health + this.health;
        if (newHealth > maxHealth) {
            return;
        }
        this.player.setHealth(newHealth);
    }
    
    private void handleAnimation() {
        for (final Vector vector : this.particles) {
            ParticleEffect.ENCHANTMENT_TABLE.display(this.player.getLocation().clone().add(vector), 0.05f, 0.05f, 0.05f, 0.0f, 3);
        }
        this.player.getLocation().getWorld().playSound(this.player.getLocation(), Sound.ENTITY_ENDER_DRAGON_FLAP, 1.0f, 1.0f);
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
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
        return "SoundTherapy";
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
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Air.SoundTherapy.Enabled");
    }
}
