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

public class MyBee extends MyPet implements de.Keyle.MyPet.api.entity.types.MyBee
{
    protected boolean isBaby;
    protected boolean hasStrung;
    protected boolean hasNectar;
    protected boolean isAngry;
    
    public MyBee(final MyPetPlayer petOwner) {
        super(petOwner);
        this.isBaby = false;
        this.hasStrung = false;
        this.hasNectar = false;
        this.isAngry = false;
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("Baby", new TagByte(this.isBaby()));
        info.getCompoundData().put("HasNectar", new TagByte(this.hasNectar()));
        info.getCompoundData().put("HasStung", new TagByte(this.hasStung()));
        info.getCompoundData().put("Angry", new TagByte(this.isAngry()));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("Baby")) {
            this.setBaby(info.getAs("Baby", TagByte.class).getBooleanData());
        }
        if (info.containsKey("HasNectar")) {
            this.setHasNectar(info.getAs("HasNectar", TagByte.class).getBooleanData());
        }
        if (info.containsKey("HasStung")) {
            this.setHasStung(info.getAs("HasStung", TagByte.class).getBooleanData());
        }
        if (info.containsKey("Angry")) {
            this.setAngry(info.getAs("Angry", TagByte.class).getBooleanData());
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Bee;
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
    public String toString() {
        return "MyBee{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", baby=" + this.isBaby() + "}";
    }
    
    @Override
    public boolean hasNectar() {
        return this.hasNectar;
    }
    
    @Override
    public void setHasNectar(final boolean flag) {
        this.hasNectar = flag;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public boolean hasStung() {
        return this.hasStrung;
    }
    
    @Override
    public void setHasStung(final boolean flag) {
        this.hasStrung = flag;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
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
}
