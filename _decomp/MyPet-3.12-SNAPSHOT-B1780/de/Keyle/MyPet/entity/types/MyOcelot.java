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
import org.bukkit.entity.Ocelot;
import de.Keyle.MyPet.entity.MyPet;

public class MyOcelot extends MyPet implements de.Keyle.MyPet.api.entity.types.MyOcelot
{
    protected boolean isBaby;
    protected Ocelot.Type catType;
    
    public MyOcelot(final MyPetPlayer petOwner) {
        super(petOwner);
        this.isBaby = false;
        this.catType = Ocelot.Type.WILD_OCELOT;
    }
    
    @Override
    public Ocelot.Type getCatType() {
        return this.catType;
    }
    
    @Override
    public void setCatType(final Ocelot.Type value) {
        this.catType = value;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("CatType", new TagInt(this.getCatType().getId()));
        info.getCompoundData().put("Baby", new TagByte(this.isBaby()));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("CatType")) {
            this.setCatType(Ocelot.Type.getType(info.getAs("CatType", TagInt.class).getIntData()));
        }
        if (info.containsKey("Baby")) {
            this.setBaby(info.getAs("Baby", TagByte.class).getBooleanData());
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Ocelot;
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
        return "MyOcelot{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", cattype=" + this.getCatType().name() + ", baby=" + this.isBaby() + "}";
    }
}
