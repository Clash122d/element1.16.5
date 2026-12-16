// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.DyeColor;
import org.bukkit.entity.Cat;
import de.Keyle.MyPet.entity.MyPet;

public class MyCat extends MyPet implements de.Keyle.MyPet.api.entity.types.MyCat
{
    protected boolean isBaby;
    protected boolean isTamed;
    protected Cat.Type catType;
    protected DyeColor collarColor;
    
    public MyCat(final MyPetPlayer petOwner) {
        super(petOwner);
        this.isBaby = false;
        this.isTamed = false;
        this.catType = Cat.Type.TABBY;
        this.collarColor = DyeColor.RED;
    }
    
    @Override
    public Cat.Type getCatType() {
        return this.catType;
    }
    
    @Override
    public void setCatType(final Cat.Type value) {
        this.catType = value;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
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
        info.getCompoundData().put("CatType", new TagInt(this.getCatType().ordinal()));
        info.getCompoundData().put("CollarColor", new TagByte(this.getCollarColor().ordinal()));
        info.getCompoundData().put("Tamed", new TagByte(this.isTamed()));
        info.getCompoundData().put("Baby", new TagByte(this.isBaby()));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("CatType")) {
            final Cat.Type leType = OwnCatType.values()[info.getAs("CatType", TagInt.class).getIntData()].getBukkitType();
            this.setCatType(leType);
        }
        if (info.containsKeyAs("CollarColor", TagInt.class)) {
            this.setCollarColor(DyeColor.values()[info.getAs("CollarColor", TagInt.class).getIntData()]);
        }
        else if (info.containsKeyAs("CollarColor", TagByte.class)) {
            this.setCollarColor(DyeColor.values()[info.getAs("CollarColor", TagByte.class).getByteData()]);
        }
        if (info.containsKey("Tamed")) {
            this.setTamed(info.getAs("Tamed", TagByte.class).getBooleanData());
        }
        if (info.containsKey("Baby")) {
            this.setBaby(info.getAs("Baby", TagByte.class).getBooleanData());
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Cat;
    }
    
    @Override
    public String toString() {
        return "MyCat{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", cattype=" + this.getCatType().name() + ", tamed=" + this.isTamed() + ", collar=" + this.getCollarColor() + ", baby=" + this.isBaby() + "}";
    }
    
    enum OwnCatType
    {
        TABBY(Cat.Type.TABBY), 
        BLACK(Cat.Type.BLACK), 
        RED(Cat.Type.RED), 
        SIAMESE(Cat.Type.SIAMESE), 
        BRITISH_SHORTHAIR(Cat.Type.BRITISH_SHORTHAIR), 
        CALICO(Cat.Type.CALICO), 
        PERSIAN(Cat.Type.PERSIAN), 
        RAGDOLL(Cat.Type.RAGDOLL), 
        WHITE(Cat.Type.WHITE), 
        JELLIE(Cat.Type.JELLIE), 
        ALL_BLACK(Cat.Type.ALL_BLACK);
        
        private Cat.Type bukkitType;
        
        private OwnCatType(final Cat.Type type) {
            this.bukkitType = type;
        }
        
        public Cat.Type getBukkitType() {
            return this.bukkitType;
        }
    }
}
