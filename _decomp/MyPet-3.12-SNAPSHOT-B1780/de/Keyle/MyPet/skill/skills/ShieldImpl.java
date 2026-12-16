// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skills;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.Location;
import de.Keyle.MyPet.api.compat.ParticleCompat;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.compat.SoundCompat;
import org.bukkit.event.entity.EntityDamageEvent;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.UpgradeComputer;
import java.util.Random;
import de.Keyle.MyPet.api.skill.skills.Shield;

public class ShieldImpl implements Shield
{
    private static Random random;
    protected UpgradeComputer<Integer> chance;
    protected UpgradeComputer<Integer> redirectedDamage;
    private MyPet myPet;
    
    public ShieldImpl(final MyPet myPet) {
        this.chance = new UpgradeComputer<Integer>(0);
        this.redirectedDamage = new UpgradeComputer<Integer>(0);
        this.myPet = myPet;
    }
    
    public void setMyPet(final MyPet myPet) {
        this.myPet = myPet;
    }
    
    @Override
    public MyPet getMyPet() {
        return this.myPet;
    }
    
    @Override
    public boolean isActive() {
        return this.chance.getValue() > 0 && this.redirectedDamage.getValue() > 0;
    }
    
    @Override
    public void reset() {
        this.chance.removeAllUpgrades();
        this.redirectedDamage.removeAllUpgrades();
    }
    
    @Override
    public String toPrettyString(final String locale) {
        return Util.formatText(Translation.getString("Message.Skill.Shield.Format", locale), this.myPet.getPetName(), this.chance.getValue(), this.redirectedDamage.getValue());
    }
    
    @Override
    public String[] getUpgradeMessage() {
        return new String[] { Util.formatText(Translation.getString("Message.Skill.Shield.Upgrade", this.myPet.getOwner().getLanguage()), this.myPet.getPetName(), this.getChance().getValue(), this.getRedirectedDamage().getValue()) };
    }
    
    public boolean trigger() {
        return ShieldImpl.random.nextDouble() < this.chance.getValue() / 100.0;
    }
    
    protected double calculateRedirectedDamage(final double damage) {
        return damage * this.redirectedDamage.getValue() / 100.0;
    }
    
    public void apply(final EntityDamageEvent event) {
        final double redirectedDamage = this.calculateRedirectedDamage(event.getFinalDamage());
        if (this.myPet.getStatus() == MyPet.PetState.Here && this.myPet.getHealth() - redirectedDamage > 0.0) {
            this.myPet.getEntity().ifPresent(myPetBukkitEntity -> {
                myPetBukkitEntity.damage(redirectedDamage);
                event.setDamage(event.getDamage() - redirectedDamage);
                myPetBukkitEntity.getHandle().makeSound(SoundCompat.ENDERMAN_TELEPORT.get(), 0.2f, 1.0f);
                MyPetApi.getPlatformHelper().playParticleEffect(this.myPet.getOwner().getPlayer().getLocation().add(0.0, 1.0, 0.0), ParticleCompat.CRIT_MAGIC.get(), 0.5f, 0.5f, 0.5f, 0.1f, 20, 20);
                MyPetApi.getPlatformHelper().playParticleEffect(this.myPet.getLocation().get().add(0.0, 1.0, 0.0), ParticleCompat.CRIT.get(), 0.5f, 0.5f, 0.5f, 0.1f, 10, 20);
            });
        }
    }
    
    @Override
    public UpgradeComputer<Integer> getChance() {
        return this.chance;
    }
    
    @Override
    public UpgradeComputer<Integer> getRedirectedDamage() {
        return this.redirectedDamage;
    }
    
    @Override
    public String toString() {
        return "ShieldImpl{chance=" + this.chance + ", redirectedDamage=" + this.redirectedDamage.getValue() + '}';
    }
    
    static {
        ShieldImpl.random = new Random();
    }
}
