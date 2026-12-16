// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skills;

import de.Keyle.MyPet.api.compat.ParticleCompat;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.UpgradeComputer;
import java.util.Random;
import de.Keyle.MyPet.api.skill.skills.Fire;

public class FireImpl implements Fire
{
    private static Random random;
    protected UpgradeComputer<Integer> chance;
    protected UpgradeComputer<Integer> duration;
    private MyPet myPet;
    
    public FireImpl(final MyPet myPet) {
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
        return "" + ChatColor.GOLD + this.chance.getValue() + ChatColor.RESET + "% -> " + ChatColor.GOLD + (double)this.duration.getValue() + ChatColor.RESET + " " + Translation.getString("Name.Seconds", locale);
    }
    
    @Override
    public String[] getUpgradeMessage() {
        return new String[] { Util.formatText(Translation.getString("Message.Skill.Fire.Upgrade", this.myPet.getOwner().getLanguage()), this.myPet.getPetName(), this.getChance().getValue(), this.getDuration().getValue()) };
    }
    
    @Override
    public boolean trigger() {
        return FireImpl.random.nextDouble() <= this.chance.getValue() / 100.0;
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
        target.setFireTicks(this.getDuration().getValue() * 20);
        MyPetApi.getPlatformHelper().playParticleEffect(target.getLocation(), ParticleCompat.SMOKE_LARGE.get(), 0.5f, 0.5f, 0.5f, 0.02f, 20, 20);
    }
    
    @Override
    public String toString() {
        return "FireImpl{chance=" + this.chance + ", duration=" + this.duration + '}';
    }
    
    static {
        FireImpl.random = new Random();
    }
}
