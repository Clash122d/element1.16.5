// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skills;

import org.bukkit.util.Vector;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.UpgradeComputer;
import java.util.Random;
import de.Keyle.MyPet.api.skill.skills.Knockback;

public class KnockbackImpl implements Knockback
{
    private static Random random;
    protected UpgradeComputer<Integer> chance;
    private MyPet myPet;
    
    public KnockbackImpl(final MyPet myPet) {
        this.chance = new UpgradeComputer<Integer>(0);
        this.myPet = myPet;
    }
    
    @Override
    public MyPet getMyPet() {
        return this.myPet;
    }
    
    @Override
    public boolean isActive() {
        return this.chance.getValue() > 0;
    }
    
    @Override
    public void reset() {
        this.chance.removeAllUpgrades();
    }
    
    @Override
    public String toPrettyString(final String locale) {
        return "" + ChatColor.GOLD + this.chance.getValue() + ChatColor.RESET + "%";
    }
    
    @Override
    public String[] getUpgradeMessage() {
        return new String[] { Util.formatText(Translation.getString("Message.Skill.Knockback.Upgrade", this.myPet.getOwner().getLanguage()), this.myPet.getPetName(), this.getChance().getValue()) };
    }
    
    @Override
    public boolean trigger() {
        return KnockbackImpl.random.nextDouble() < this.chance.getValue() / 100.0;
    }
    
    @Override
    public void apply(final LivingEntity target) {
        final double yaw = this.myPet.getLocation().get().getYaw() % 360.0f;
        target.setVelocity(new Vector(-Math.sin(yaw * 3.141592653589793 / 180.0) * 2.0 * 0.5, 0.1, Math.cos(yaw * 3.141592653589793 / 180.0) * 2.0 * 0.5));
    }
    
    @Override
    public UpgradeComputer<Integer> getChance() {
        return this.chance;
    }
    
    @Override
    public String toString() {
        return "KnockbackImpl{chance=" + this.chance + '}';
    }
    
    static {
        KnockbackImpl.random = new Random();
    }
}
