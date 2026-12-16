// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.DyeColor;
import de.Keyle.MyPet.entity.MyPet;

public class MySheep extends MyPet implements de.Keyle.MyPet.api.entity.types.MySheep
{
    protected DyeColor color;
    protected boolean isSheared;
    protected boolean isBaby;
    protected boolean isRainbow;
    
    public MySheep(final MyPetPlayer petOwner) {
        super(petOwner);
        this.color = DyeColor.WHITE;
        this.isSheared = false;
        this.isBaby = false;
        this.isRainbow = false;
    }
    
    @Override
    public DyeColor getColor() {
        return this.color;
    }
    
    @Override
    public void schedule() {
        super.schedule();
        if (this.isRainbow) {
            this.setColor(DyeColor.values()[(this.getColor().ordinal() + 1) % (DyeColor.values().length - 1)]);
        }
    }
    
    @Override
    public void setColor(final DyeColor color) {
        this.color = color;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("Color", new TagByte(this.getColor().getDyeData()));
        info.getCompoundData().put("Sheared", new TagByte(this.isSheared()));
        info.getCompoundData().put("Baby", new TagByte(this.isBaby()));
        info.getCompoundData().put("Rainbow", new TagByte(this.isRainbow()));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKeyAs("Color", TagInt.class)) {
            this.setColor(DyeColor.getByDyeData((byte)info.getAs("Color", TagInt.class).getIntData()));
        }
        else if (info.containsKeyAs("Color", TagByte.class)) {
            this.setColor(DyeColor.getByDyeData(info.getAs("Color", TagByte.class).getByteData()));
        }
        if (info.containsKey("Sheared")) {
            this.setSheared(info.getAs("Sheared", TagByte.class).getBooleanData());
        }
        if (info.containsKey("Baby")) {
            this.setBaby(info.getAs("Baby", TagByte.class).getBooleanData());
        }
        if (info.containsKey("Rainbow")) {
            this.setRainbow(info.getAs("Rainbow", TagByte.class).getBooleanData());
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Sheep;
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
    public boolean isSheared() {
        return this.isSheared;
    }
    
    @Override
    public void setSheared(final boolean flag) {
        this.isSheared = flag;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public String toString() {
        return "MySheep{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", color=" + this.getColor() + ", sheared=" + this.isSheared() + ", baby=" + this.isBaby() + "}";
    }
    
    public boolean isRainbow() {
        return this.isRainbow;
    }
    
    public void setRainbow(final boolean isRainbow) {
        this.isRainbow = isRainbow;
    }
}
