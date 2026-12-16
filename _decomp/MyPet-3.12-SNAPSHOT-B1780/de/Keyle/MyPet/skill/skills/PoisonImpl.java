// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skills;

import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.entity.MyPet;
import java.util.Random;
import de.Keyle.MyPet.api.skill.skills.Poison;

public class PoisonImpl implements Poison
{
    private static Random random;
    private MyPet myPet;
    protected UpgradeComputer<Integer> chance;
    protected UpgradeComputer<Integer> duration;
    
    public PoisonImpl(final MyPet myPet) {
        this.chance = new UpgradeComputer<Integer>(0);
        this.duration = new UpgradeComputer<Integer>(0);
        this.myPet = myPet;
    }
    
    @Override
    public MyPet getMyPet() {
        return this.myPet;
    }
    
    @Override
    public boolean isActive() {
        return this.chance.getValue() > 0 && this.duration.getValue() > 0;
    }
    
    @Override
    public void reset() {
        this.chance.removeAllUpgrades();
        this.duration.removeAllUpgrades();
    }
    
    @Override
    public String toPrettyString(final String locale) {
        return "" + ChatColor.GOLD + this.chance.getValue() + ChatColor.RESET + "% -> " + ChatColor.GOLD + this.duration.getValue() + ChatColor.RESET + " " + Translation.getString("Name.Seconds", locale);
    }
    
    @Override
    public String[] getUpgradeMessage() {
        return new String[] { Util.formatText(Translation.getString("Message.Skill.Poison.Upgrade", this.myPet.getOwner().getLanguage()), this.myPet.getPetName(), this.getChance().getValue(), this.getDuration().getValue()) };
    }
    
    @Override
    public boolean trigger() {
        return PoisonImpl.random.nextDouble() <= this.chance.getValue() / 100.0;
    }
    
    @Override
    public UpgradeComputer<Integer> getDuration() {
        return this.duration;
    }
    
    @Override
    public UpgradeComputer<Integer> getChance() {
        return this.chance;
    }
    
    @Override
    public void apply(final LivingEntity target) {
        final PotionEffect effect = new PotionEffect(PotionEffectType.POISON, this.duration.getValue() * 20, 1, false);
        target.addPotionEffect(effect);
    }
    
    @Override
    public String toString() {
        return "PoisonImpl{chance=" + this.chance + ", duration=" + this.duration + '}';
    }
    
    static {
        PoisonImpl.random = new Random();
    }
}
