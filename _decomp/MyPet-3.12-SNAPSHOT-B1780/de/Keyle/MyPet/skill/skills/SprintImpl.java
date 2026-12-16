// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skills;

import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.UpgradeComputer;
import de.Keyle.MyPet.api.skill.skills.Sprint;

public class SprintImpl implements Sprint
{
    protected UpgradeComputer<Boolean> active;
    private MyPet myPet;
    
    public SprintImpl(final MyPet myPet) {
        this.active = new UpgradeComputer<Boolean>(false);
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
        return this.active.getValue();
    }
    
    @Override
    public UpgradeComputer<Boolean> getActive() {
        return this.active;
    }
    
    @Override
    public void reset() {
        this.active.removeAllUpgrades();
    }
    
    @Override
    public String toPrettyString(final String locale) {
        return "";
    }
    
    @Override
    public String[] getUpgradeMessage() {
        if (this.getActive().getValue()) {
            return new String[] { Util.formatText(Translation.getString("Message.Skill.Sprint.Upgrade", this.myPet.getOwner().getLanguage()), this.myPet.getPetName()) };
        }
        return null;
    }
    
    @Override
    public String toString() {
        return "SprintImpl{active=" + this.active + '}';
    }
}
