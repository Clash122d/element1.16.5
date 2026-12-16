// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.entity.MyPet;

public class MyRabbit extends MyPet implements de.Keyle.MyPet.api.entity.types.MyRabbit
{
    protected boolean isBaby;
    protected RabbitType variant;
    
    public MyRabbit(final MyPetPlayer petOwner) {
        super(petOwner);
        this.isBaby = false;
        this.variant = RabbitType.BROWN;
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Rabbit;
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("Variant", new TagByte(this.variant.getId()));
        info.getCompoundData().put("Baby", new TagByte(this.isBaby()));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKeyAs("Variant", TagByte.class)) {
            this.setVariant(RabbitType.getTypeByID(info.getAs("Variant", TagByte.class).getByteData()));
        }
        if (info.containsKey("Baby")) {
            this.setBaby(info.getAs("Baby", TagByte.class).getBooleanData());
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
    public RabbitType getVariant() {
        return this.variant;
    }
    
    @Override
    public void setVariant(final RabbitType variant) {
        this.variant = variant;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public String toString() {
        return "MyRabbit{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", baby=" + this.isBaby() + ", variant=" + this.variant + "}";
    }
}
