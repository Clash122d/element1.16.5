// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skills;

import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.skills.Damage;

public class DamageImpl implements Damage
{
    protected MyPet myPet;
    protected UpgradeComputer<Number> damage;
    
    public DamageImpl(final MyPet myPet) {
        this.damage = new UpgradeComputer<Number>(0);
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
    }
    
    @Override
    public String toPrettyString(final String locale) {
        return "" + ChatColor.GOLD + this.damage.getValue().doubleValue() + ChatColor.RESET + " " + Translation.getString("Name.Damage", locale);
    }
    
    @Override
    public String[] getUpgradeMessage() {
        return new String[] { Util.formatText(Translation.getString("Message.Skill.Damage.Upgrade", this.myPet.getOwner().getLanguage()), this.myPet.getPetName(), this.getDamage().getValue().doubleValue()) };
    }
    
    @Override
    public UpgradeComputer<Number> getDamage() {
        return this.damage;
    }
    
    @Override
    public String toString() {
        return "DamageImpl{damage=" + this.damage.getValue().doubleValue() + '}';
    }
}
