// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.util.nbt.TagString;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.DyeColor;
import de.Keyle.MyPet.entity.MyPet;

public class MyWolf extends MyPet implements de.Keyle.MyPet.api.entity.types.MyWolf
{
    protected boolean isBaby;
    protected boolean isTamed;
    protected boolean isAngry;
    protected DyeColor collarColor;
    protected String variantString;
    
    public MyWolf(final MyPetPlayer petOwner) {
        super(petOwner);
        this.isBaby = false;
        this.isTamed = false;
        this.isAngry = false;
        this.collarColor = DyeColor.RED;
        this.variantString = "pale";
    }
    
    @Override
    public DyeColor getCollarColor() {
        return this.collarColor;
    }
    
    @Override
    public void setCollarColor(final DyeColor value) {
        this.collarColor = value;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("Baby", new TagByte(this.isBaby()));
        info.getCompoundData().put("Tamed", new TagByte(this.isTamed()));
        info.getCompoundData().put("Angry", new TagByte(this.isAngry()));
        info.getCompoundData().put("CollarColor", new TagByte(this.getCollarColor().ordinal()));
        info.getCompoundData().put("Variant", new TagString(this.getVariant()));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("CollarColor")) {
            this.setCollarColor(DyeColor.values()[info.getAs("CollarColor", TagByte.class).getByteData()]);
        }
        if (info.containsKey("Tamed")) {
            this.setTamed(info.getAs("Tamed", TagByte.class).getBooleanData());
        }
        if (info.containsKey("Baby")) {
            this.setBaby(info.getAs("Baby", TagByte.class).getBooleanData());
        }
        if (info.containsKey("Angry")) {
            this.setAngry(info.getAs("Angry", TagByte.class).getBooleanData());
        }
        if (info.containsKey("Variant")) {
            this.setVariant(info.getAs("Variant", TagString.class).getStringData());
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Wolf;
    }
    
    @Override
    public boolean isAngry() {
        return this.isAngry;
    }
    
    @Override
    public void setAngry(final boolean flag) {
        this.isAngry = flag;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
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
    public boolean isTamed() {
        return this.isTamed;
    }
    
    @Override
    public void setTamed(final boolean flag) {
        this.isTamed = flag;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public String getVariant() {
        return this.variantString;
    }
    
    @Override
    public void setVariant(final String variant) {
        this.variantString = variant;
    }
    
    @Override
    public String toString() {
        return "MyWolf{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", collarcolor=" + this.getCollarColor() + ", baby=" + this.isBaby() + "}";
    }
}
