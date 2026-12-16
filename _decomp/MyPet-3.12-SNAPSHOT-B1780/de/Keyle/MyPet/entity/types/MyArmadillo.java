// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import net.md_5.bungee.api.ChatColor;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.entity.MyPet;

public class MyArmadillo extends MyPet implements de.Keyle.MyPet.api.entity.types.MyArmadillo
{
    boolean isBaby;
    
    public MyArmadillo(final MyPetPlayer petOwner) {
        super(petOwner);
        this.isBaby = false;
    }
    
    @Override
    public boolean isBaby() {
        return this.isBaby;
    }
    
    @Override
    public void setBaby(final boolean flag) {
        this.isBaby = flag;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("Baby", new TagByte(this.isBaby()));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("Baby")) {
            this.setBaby(info.getAs("Baby", TagByte.class).getBooleanData());
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Armadillo;
    }
    
    @Override
    public String toString() {
        return "MyArmadillo{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", saddle=, baby=" + this.isBaby() + "}";
    }
}
