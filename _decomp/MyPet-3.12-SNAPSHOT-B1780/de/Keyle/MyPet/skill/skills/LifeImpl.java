// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skills;

import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.skill.skills.Life;

public class LifeImpl implements Life
{
    protected UpgradeComputer<Number> life;
    private MyPet myPet;
    
    public LifeImpl(final MyPet myPet) {
        this.life = new UpgradeComputer<Number>(0);
        this.myPet = myPet;
    }
    
    @Override
    public MyPet getMyPet() {
        return this.myPet;
    }
    
    @Override
    public boolean isActive() {
        return this.life.getValue().doubleValue() > 0.0;
    }
    
    @Override
    public void reset() {
        this.life.removeAllUpgrades();
    }
    
    @Override
    public String toPrettyString(final String locale) {
        return "+" + ChatColor.GOLD + this.life.getValue().doubleValue();
    }
    
    @Override
    public String[] getUpgradeMessage() {
        return new String[] { Util.formatText(Translation.getString("Message.Skill.Hp.Upgrade", this.myPet.getOwner().getLanguage()), this.myPet.getPetName(), this.myPet.getMaxHealth()) };
    }
    
    @Override
    public UpgradeComputer<Number> getLife() {
        return this.life;
    }
    
    @Override
    public String toString() {
        return "LifeImpl{life=" + this.life.getValue().doubleValue() + '}';
    }
}
