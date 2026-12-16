// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.sound;

import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class DissonanceTrap extends SoundTrap
{
    public DissonanceTrap(final Player player) {
        super(player);
    }
    
    @Override
    public void onTrapped(final Entity entity) {
        if (entity instanceof final LivingEntity livingEntity) {
            DamageHandler.damageEntity(entity, this.damage, (Ability)this);
            livingEntity.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, 80, 1, true, false));
            livingEntity.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 80, 1, true, false));
            livingEntity.addPotionEffect(new PotionEffect(PotionEffectType.POISON, 80, 1, true, false));
            livingEntity.addPotionEffect(new PotionEffect(PotionEffectType.WITHER, 80, 1, true, false));
        }
    }
    
    @Override
    public String getName() {
        return "DissonanceTrap";
    }
}
