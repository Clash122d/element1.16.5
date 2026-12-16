// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skills;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.Color;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.skill.skills.Heal;

public class HealImpl implements Heal
{
    protected UpgradeComputer<Number> heal;
    protected UpgradeComputer<Integer> timer;
    private int timeCounter;
    private MyPet myPet;
    protected boolean particles;
    
    public HealImpl(final MyPet myPet) {
        this.heal = new UpgradeComputer<Number>(0);
        this.timer = new UpgradeComputer<Integer>(0);
        this.timeCounter = 0;
        this.particles = false;
        this.myPet = myPet;
    }
    
    @Override
    public MyPet getMyPet() {
        return this.myPet;
    }
    
    @Override
    public boolean isActive() {
        return this.heal.getValue().doubleValue() > 0.0;
    }
    
    @Override
    public void reset() {
        this.timer.removeAllUpgrades();
        this.heal.removeAllUpgrades();
    }
    
    @Override
    public String toPrettyString(final String locale) {
        return "+" + ChatColor.GOLD + this.heal.getValue().doubleValue() + ChatColor.RESET + Translation.getString("Name.HP", locale) + " -> " + ChatColor.GOLD + this.timer.getValue() + ChatColor.RESET + " " + Translation.getString("Name.Seconds", locale);
    }
    
    @Override
    public String[] getUpgradeMessage() {
        return new String[] { Util.formatText(Translation.getString("Message.Skill.HpRegeneration.Upgrade", this.myPet.getOwner().getLanguage()), this.myPet.getPetName(), this.getHeal().getValue().doubleValue(), this.getTimer().getValue()) };
    }
    
    @Override
    public void schedule() {
        if (this.myPet.getStatus() == MyPet.PetState.Here) {
            this.myPet.getEntity().ifPresent(entity -> {
                if (this.heal.getValue().doubleValue() > 0.0) {
                    if (this.timeCounter-- <= 0) {
                        if (this.myPet.getHealth() < this.myPet.getMaxHealth() - 0.009999999776482582) {
                            if (!this.particles) {
                                this.particles = true;
                                entity.getHandle().showPotionParticles(Color.LIME);
                            }
                            entity.setHealth(this.myPet.getHealth() + this.heal.getValue().doubleValue());
                        }
                        this.timeCounter = this.timer.getValue();
                    }
                    else {
                        this.particles = false;
                    }
                }
                if (this.particles) {
                    this.particles = false;
                    entity.getHandle().hidePotionParticles();
                }
            });
        }
        else if (this.particles) {
            this.particles = false;
        }
    }
    
    @Override
    public UpgradeComputer<Number> getHeal() {
        return this.heal;
    }
    
    @Override
    public UpgradeComputer<Integer> getTimer() {
        return this.timer;
    }
    
    @Override
    public String toString() {
        return "HealImpl{heal=" + this.heal.getValue().doubleValue() + ", timer=" + this.timer + '}';
    }
}
