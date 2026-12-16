// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skills;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import de.Keyle.MyPet.api.compat.ParticleCompat;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.compat.SoundCompat;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Creeper;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.UpgradeComputer;
import java.util.Random;
import de.Keyle.MyPet.api.skill.skills.Thorns;

public class ThornsImpl implements Thorns
{
    private static Random random;
    protected UpgradeComputer<Integer> chance;
    protected UpgradeComputer<Integer> reflectedDamage;
    private MyPet myPet;
    
    public ThornsImpl(final MyPet myPet) {
        this.chance = new UpgradeComputer<Integer>(0);
        this.reflectedDamage = new UpgradeComputer<Integer>(0);
        this.myPet = myPet;
    }
    
    @Override
    public MyPet getMyPet() {
        return this.myPet;
    }
    
    @Override
    public boolean isActive() {
        return this.chance.getValue() > 0 && this.reflectedDamage.getValue() > 0;
    }
    
    @Override
    public void reset() {
        this.chance.removeAllUpgrades();
        this.reflectedDamage.removeAllUpgrades();
    }
    
    @Override
    public String toPrettyString(final String locale) {
        return "" + ChatColor.GOLD + this.chance.getValue() + ChatColor.RESET + "% -> " + ChatColor.GOLD + this.reflectedDamage.getValue() + ChatColor.RESET + "% " + Translation.getString("Name.Damage", locale);
    }
    
    @Override
    public String[] getUpgradeMessage() {
        return new String[] { Util.formatText(Translation.getString("Message.Skill.Thorns.Upgrade", this.myPet.getOwner().getLanguage()), this.myPet.getPetName(), this.getChance().getValue(), this.getReflectedDamage().getValue()) };
    }
    
    protected double calculateReflectedDamage(final double damage) {
        return damage * this.reflectedDamage.getValue() / 100.0;
    }
    
    @Override
    public UpgradeComputer<Integer> getReflectedDamage() {
        return this.reflectedDamage;
    }
    
    @Override
    public UpgradeComputer<Integer> getChance() {
        return this.chance;
    }
    
    @Override
    public boolean trigger() {
        return ThornsImpl.random.nextDouble() < this.chance.getValue() / 100.0;
    }
    
    @Override
    public void apply(final LivingEntity damager, final EntityDamageByEntityEvent event) {
        if (damager instanceof Creeper) {
            return;
        }
        this.myPet.getEntity().ifPresent(entity -> {
            damager.damage(this.calculateReflectedDamage(event.getDamage()), (Entity)entity);
            entity.getHandle().makeSound(SoundCompat.THORNS_HIT.get(), 0.2f, 1.0f);
            MyPetApi.getPlatformHelper().playParticleEffect(entity.getLocation().add(0.0, 1.0, 0.0), ParticleCompat.CRIT_MAGIC.get(), 0.5f, 0.5f, 0.5f, 0.1f, 20, 20);
            MyPetApi.getPlatformHelper().playParticleEffect(entity.getLocation().add(0.0, 1.0, 0.0), ParticleCompat.CRIT.get(), 0.5f, 0.5f, 0.5f, 0.1f, 10, 20);
        });
    }
    
    @Override
    public String toString() {
        return "ThornsImpl{chance=" + this.chance + ", reflectedDamage=" + this.reflectedDamage + '}';
    }
    
    static {
        ThornsImpl.random = new Random();
    }
}
