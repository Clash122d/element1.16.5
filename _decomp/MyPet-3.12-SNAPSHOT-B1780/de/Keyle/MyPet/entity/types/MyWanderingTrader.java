// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.entity.MyPet;

public class MyWanderingTrader extends MyPet implements de.Keyle.MyPet.api.entity.types.MyWanderingTrader
{
    protected TagCompound originalData;
    
    public MyWanderingTrader(final MyPetPlayer petOwner) {
        super(petOwner);
        this.originalData = null;
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        if (this.originalData != null) {
            info.getCompoundData().put("OriginalData", this.originalData);
        }
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("OriginalData")) {
            this.originalData = info.getAs("OriginalData", TagCompound.class);
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.WanderingTrader;
    }
    
    @Override
    public void setOriginalData(final TagCompound compound) {
        this.originalData = compound;
    }
    
    @Override
    public TagCompound getOriginalData() {
        return this.originalData;
    }
    
    @Override
    public boolean hasOriginalData() {
        return this.originalData != null;
    }
    
    @Override
    public String toString() {
        return "MyWanderingTrader{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + "}";
    }
}
