// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skills;

import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.skill.skills.Ranged;

public class RangedImpl implements Ranged
{
    protected UpgradeComputer<Number> damage;
    protected UpgradeComputer<Integer> rateOfFire;
    protected UpgradeComputer<Projectile> projectile;
    private MyPet myPet;
    
    public RangedImpl(final MyPet myPet) {
        this.damage = new UpgradeComputer<Number>(0);
        this.rateOfFire = new UpgradeComputer<Integer>(1);
        this.projectile = new UpgradeComputer<Projectile>(Projectile.Arrow);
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
        return this.damage.getValue().doubleValue() > 0.0;
    }
    
    @Override
    public void reset() {
        this.damage.removeAllUpgrades();
        this.rateOfFire.removeAllUpgrades();
        this.projectile.removeAllUpgrades();
    }
    
    @Override
    public String toPrettyString(final String locale) {
        return Util.formatText(Translation.getString("Message.Skill.Ranged.RoundsPerMinute", locale), String.format("%1.2f", 1.0 / (this.rateOfFire.getValue() * 50.0 / 1000.0) * 60.0)) + " -> " + ChatColor.GOLD + this.damage.getValue().doubleValue() + ChatColor.RESET + " " + Translation.getString("Name.Damage", locale);
    }
    
    @Override
    public String[] getUpgradeMessage() {
        return new String[] { Util.formatText(Translation.getString("Message.Skill.Ranged.Upgrade", this.myPet.getOwner()), this.myPet.getPetName(), Translation.getString("Name." + this.getProjectile().getValue().name(), this.myPet.getOwner()), this.damage, String.format("%1.2f", 1.0 / (this.getRateOfFire().getValue() * 50.0 / 1000.0) * 60.0)) };
    }
    
    @Override
    public UpgradeComputer<Integer> getRateOfFire() {
        return this.rateOfFire;
    }
    
    @Override
    public UpgradeComputer<Number> getDamage() {
        return this.damage;
    }
    
    @Override
    public UpgradeComputer<Projectile> getProjectile() {
        return this.projectile;
    }
    
    @Override
    public String toString() {
        return "RangedImpl{projectile=" + this.projectile + ", damage=" + this.damage + ", rateOfFire=" + this.rateOfFire + '}';
    }
}
