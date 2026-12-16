// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.skills;

import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.UpgradeComputer;
import org.bukkit.Location;
import de.Keyle.MyPet.api.skill.skills.Control;

public class ControlImpl implements Control
{
    private Location moveTo;
    private Location prevMoveTo;
    private UpgradeComputer<Boolean> active;
    private MyPet myPet;
    
    public ControlImpl(final MyPet myPet) {
        this.active = new UpgradeComputer<Boolean>(false);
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
        return null;
    }
    
    public Location getLocation() {
        final Location tmpMoveTo = this.moveTo;
        this.moveTo = null;
        return tmpMoveTo;
    }
    
    public Location getLocation(final boolean delete) {
        final Location tmpMoveTo = this.moveTo;
        if (delete) {
            this.moveTo = null;
        }
        return tmpMoveTo;
    }
    
    public void setMoveTo(final Location loc) {
        if (!this.active.getValue()) {
            return;
        }
        if (this.prevMoveTo != null) {
            if (MyPetApi.getPlatformHelper().distanceSquared(loc, this.prevMoveTo) > 1.0) {
                this.moveTo = loc;
                this.prevMoveTo = loc;
            }
        }
        else {
            this.moveTo = loc;
        }
    }
    
    @Override
    public String toString() {
        return "ControlImpl{active=" + this.active + '}';
    }
}
