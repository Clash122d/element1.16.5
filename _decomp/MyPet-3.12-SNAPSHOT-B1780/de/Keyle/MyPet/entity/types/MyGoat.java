// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.entity.MyPet;

public class MyGoat extends MyPet implements de.Keyle.MyPet.api.entity.types.MyGoat
{
    protected boolean isBaby;
    protected boolean isScreaming;
    protected boolean leftHorn;
    protected boolean rightHorn;
    
    public MyGoat(final MyPetPlayer petOwner) {
        super(petOwner);
        this.isBaby = false;
        this.isScreaming = false;
        this.leftHorn = true;
        this.rightHorn = true;
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("Baby", new TagByte(this.isBaby()));
        info.getCompoundData().put("Screaming", new TagByte(this.isScreaming()));
        info.getCompoundData().put("LeftHorn", new TagByte(this.hasLeftHorn()));
        info.getCompoundData().put("RightHorn", new TagByte(this.hasRightHorn()));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("Baby")) {
            this.setBaby(info.getAs("Baby", TagByte.class).getBooleanData());
        }
        if (info.containsKey("Screaming")) {
            this.setScreaming(info.getAs("Screaming", TagByte.class).getBooleanData());
        }
        if (info.containsKey("LeftHorn")) {
            this.setLeftHorn(info.getAs("LeftHorn", TagByte.class).getBooleanData());
        }
        if (info.containsKey("RightHorn")) {
            this.setRightHorn(info.getAs("RightHorn", TagByte.class).getBooleanData());
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Goat;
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
    public boolean isScreaming() {
        return this.isScreaming;
    }
    
    @Override
    public void setScreaming(final boolean flag) {
        this.isScreaming = flag;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public boolean hasLeftHorn() {
        return this.leftHorn;
    }
    
    @Override
    public boolean hasRightHorn() {
        return this.rightHorn;
    }
    
    @Override
    public void setLeftHorn(final boolean leftHorn) {
        this.leftHorn = leftHorn;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public void setRightHorn(final boolean rightHorn) {
        this.rightHorn = rightHorn;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public String toString() {
        return "MyGoat{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", baby=" + this.isBaby() + "}";
    }
}
