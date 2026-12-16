// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.chi;

import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.entity.LivingEntity;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class Jab extends ChiAbility implements AddonAbility
{
    @Attribute("Cooldown")
    private final long cooldown;
    @Attribute("MaxUses")
    private final int maxUses;
    private int uses;
    
    public Jab(final Player player, final Entity entity, final JabHand hand) {
        super(player);
        this.uses = 0;
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Chi.Jab.Cooldown");
        this.maxUses = ProjectAddons.instance.getConfig().getInt("Abilities.Chi.Jab.MaxUses");
        this.start();
        this.activate(entity, hand);
    }
    
    public void activate(final Entity entity, final JabHand hand) {
        if (this.bPlayer.isOnCooldown("jab interval")) {
            return;
        }
        if (entity instanceof final LivingEntity lent) {
            ++this.uses;
            ParticleEffect.END_ROD.display(entity.getLocation().clone().add(0.0, 1.0, 0.0), 0.02f, 0.2f, 0.2f, 2.0f, 4);
            if (hand == JabHand.LEFT) {
                final double damage = WeakeningJab.isAffected((Entity)lent) ? WeakeningJab.getModifier() : 1.0;
                DamageHandler.damageEntity(entity, this.player, damage, (Ability)this);
            }
            this.bPlayer.addCooldown("jab interval", 70L);
            lent.setNoDamageTicks(0);
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Jab";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public void progress() {
        if (this.uses >= this.maxUses) {
            this.remove();
            this.bPlayer.addCooldown((Ability)this);
        }
    }
    
    public String getDescription() {
        return "A fundamental ability for any chiblocker, this ability allows for rapid attacks and can be chained for different combos!";
    }
    
    public String getInstructions() {
        return "Left click or Right click";
    }
    
    public String getAuthor() {
        return "Simplicitee";
    }
    
    public String getVersion() {
        return ProjectAddons.instance.version();
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Chi.Jab.Enabled");
    }
    
    public enum JabHand
    {
        RIGHT, 
        LEFT;
    }
}
