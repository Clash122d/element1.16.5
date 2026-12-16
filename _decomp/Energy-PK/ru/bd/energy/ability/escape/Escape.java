// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy.ability.escape;

import org.bukkit.Location;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.PrioritizedEffectApplier;
import com.projectkorra.projectkorra.util.PotionEffectUtils;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.Item;
import org.bukkit.inventory.PlayerInventory;
import com.projectkorra.projectkorra.util.EffectUtils;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.CanBendQuery;
import org.bukkit.entity.Player;
import ru.bd.energy.EnergyAbility;

public class Escape extends EnergyAbility
{
    private final long duration;
    private final long startTime;
    
    public Escape(final Player player) {
        super(player);
        this.startTime = System.currentTimeMillis();
        this.cooldown = this.config.getLong("Cooldown");
        this.duration = this.config.getLong("Duration");
        if (!this.bPlayer.canBend((CoreAbility)this, CanBendQuery.builder().ignoreParalyze(true).ignoreMetalClips(true).ignoreChiBlocked(true).ignoreBloodBent(true).build())) {
            return;
        }
        this.bPlayer.addCooldown((Ability)this);
        final PlayerInventory playerInventory = player.getInventory();
        for (final ItemStack itemStack : playerInventory.getArmorContents()) {
            if (itemStack != null) {
                this.dropItem(itemStack);
            }
        }
        playerInventory.setArmorContents(new ItemStack[4]);
        final ItemStack[] contents = playerInventory.getContents();
        for (int i = 0; i < 8; ++i) {
            final ItemStack currentItem = contents[i];
            if (currentItem != null) {
                this.dropItem(currentItem);
                contents[i] = null;
            }
        }
        final ItemStack offHand = contents[40];
        if (offHand != null) {
            this.dropItem(offHand);
            contents[40] = null;
        }
        playerInventory.setContents(contents);
        this.applyEffects();
        this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_DONKEY_ANGRY, 1.0f, 0.5f);
        for (double j = 0.0; j < 5.0; j += 0.3) {
            EffectUtils.spawnCircle(this.player.getLocation(), j, Particle.SMOKE_LARGE);
        }
        this.start();
    }
    
    private void dropItem(final ItemStack itemStack) {
        final Item item = this.player.getWorld().dropItem(this.player.getLocation(), itemStack);
        item.setPickupDelay(20);
    }
    
    public void progress() {
        this.bPlayer.addCooldown((Ability)this);
        if (!this.bPlayer.canBend((CoreAbility)this, CanBendQuery.builder().ignoreBinds(true).ignoreCooldowns(true).ignoreParalyze(true).ignoreMetalClips(true).ignoreChiBlocked(true).ignoreBloodBent(true).build())) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() - this.startTime > this.duration) {
            this.remove();
            return;
        }
        this.bPlayer.removeAllPossibleControls(1);
        this.applyEffects();
    }
    
    public void remove() {
        if (this.player.getHealth() > 2.0) {
            this.player.setHealth(2.0);
        }
        this.player.removePotionEffect(PotionEffectType.INVISIBILITY);
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
    }
    
    private void applyEffects() {
        for (final PotionEffect potionEffect : this.player.getActivePotionEffects()) {
            final PotionEffectType potionEffectType = potionEffect.getType();
            if (PotionEffectUtils.isHarmfulEffect(potionEffectType)) {
                this.player.removePotionEffect(potionEffect.getType());
            }
        }
        PrioritizedEffectApplier.apply(this.player, PotionEffectType.INVISIBILITY, 1, 1, (int)this.duration / 50);
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return true;
    }
    
    public boolean isIgniteAbility() {
        return false;
    }
    
    public boolean isExplosiveAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "Escape";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
}
