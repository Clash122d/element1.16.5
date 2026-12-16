// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skills;

import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.skill.skills.Ride;

public class RideImpl implements Ride
{
    protected UpgradeComputer<Integer> speed;
    protected UpgradeComputer<Number> jumpHeight;
    protected UpgradeComputer<Number> flyRegenRate;
    protected UpgradeComputer<Number> flyLimit;
    protected UpgradeComputer<Boolean> canFly;
    protected UpgradeComputer<Boolean> active;
    private MyPet myPet;
    
    public RideImpl(final MyPet myPet) {
        this.speed = new UpgradeComputer<Integer>(0);
        this.jumpHeight = new UpgradeComputer<Number>(0);
        this.flyRegenRate = new UpgradeComputer<Number>(0);
        this.flyLimit = new UpgradeComputer<Number>(0);
        this.canFly = new UpgradeComputer<Boolean>(false);
        this.active = new UpgradeComputer<Boolean>(false);
        this.myPet = myPet;
    }
    
    @Override
    public MyPet getMyPet() {
        return this.myPet;
    }
    
    @Override
    public void reset() {
        this.active.removeAllUpgrades();
        this.speed.removeAllUpgrades();
        this.jumpHeight.removeAllUpgrades();
        this.flyRegenRate.removeAllUpgrades();
        this.flyLimit.removeAllUpgrades();
        this.canFly.removeAllUpgrades();
    }
    
    @Override
    public String toPrettyString(final String locale) {
        return Translation.getString("Name.Speed", locale) + " +" + ChatColor.GOLD + this.speed.getValue() + ChatColor.RESET + "%";
    }
    
    @Override
    public String[] getUpgradeMessage() {
        return null;
    }
    
    @Override
    public boolean isActive() {
        return this.active.getValue();
    }
    
    @Override
    public UpgradeComputer<Boolean> getActive() {
        return this.active;
    }
    
    @Override
    public UpgradeComputer<Integer> getSpeedIncrease() {
        return this.speed;
    }
    
    @Override
    public UpgradeComputer<Number> getJumpHeight() {
        return this.jumpHeight;
    }
    
    @Override
    public UpgradeComputer<Number> getFlyLimit() {
        return this.flyLimit;
    }
    
    @Override
    public UpgradeComputer<Number> getFlyRegenRate() {
        return this.flyRegenRate;
    }
    
    @Override
    public UpgradeComputer<Boolean> getCanFly() {
        return this.canFly;
    }
    
    @Override
    public String toString() {
        return "RideImpl{speed=" + this.speed + ", jumpHeight=" + this.jumpHeight.getValue().doubleValue() + ", flyRegenRate=" + this.flyRegenRate.getValue().doubleValue() + ", flyLimit=" + this.flyLimit.getValue().doubleValue() + ", getCanFly=" + this.canFly + ", active=" + this.active + '}';
    }
}
