// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.fire;

import java.util.Iterator;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.CombustionAbility;

public class Explode extends CombustionAbility implements AddonAbility
{
    @Attribute("Cooldown")
    private final long cooldown;
    @Attribute("Damage")
    private final double damage;
    @Attribute("Radius")
    private final double radius;
    @Attribute("Range")
    private final double range;
    private Location center;
    
    public Explode(final Player player) {
        super(player);
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Fire.Explode.Cooldown");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Fire.Explode.Damage");
        this.radius = ProjectAddons.instance.getConfig().getDouble("Abilities.Fire.Explode.Radius");
        this.range = ProjectAddons.instance.getConfig().getDouble("Abilities.Fire.Explode.Range");
        this.start();
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.player.isSneaking()) {
            this.center = GeneralMethods.getTargetedLocation(this.player, this.range, ElementalAbility.getTransparentMaterials());
            ParticleEffect.CRIT.display(this.center, 0.3f, 0.3f, 0.3f, 1.0f, 3);
            this.player.getWorld().playSound(this.center, Sound.ENTITY_CREEPER_PRIMED, 0.2f, 8.0f);
        }
        else if (this.center != null) {
            final float offset = (float)(this.radius / 2.0);
            playFirebendingParticles(this.center, 7, offset, offset, offset);
            ParticleEffect.CRIT.display(this.center, offset, offset, offset, 1.0f, 6);
            ParticleEffect.EXPLOSION_HUGE.display(this.center, 1.0f, 1.0f, 1.0f, 1.0f, 1);
            this.player.getWorld().playSound(this.center, Sound.ENTITY_GENERIC_EXPLODE, 2.0f, 3.0f);
            for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.center, this.radius)) {
                if (e instanceof LivingEntity) {
                    DamageHandler.damageEntity(e, this.damage, (Ability)this);
                }
            }
            this.remove();
        }
    }
    
    public void remove() {
        super.remove();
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
        return "Explode";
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
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Fire.Explode.Enabled");
    }
    
    public String getDescription() {
        return "Cause a spontaneous explosion where you are looking! Big boom!";
    }
    
    public String getInstructions() {
        return "Hold sneak to aim, release sneak to explode!";
    }
}
