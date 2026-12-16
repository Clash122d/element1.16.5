// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.entity.MyPet;

public class MyParrot extends MyPet implements de.Keyle.MyPet.api.entity.types.MyParrot
{
    int variant;
    
    public MyParrot(final MyPetPlayer petOwner) {
        super(petOwner);
        this.variant = 0;
    }
    
    @Override
    public double getYSpawnOffset() {
        return 1.0;
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Parrot;
    }
    
    @Override
    public int getVariant() {
        return this.variant;
    }
    
    @Override
    public void setVariant(final int variant) {
        this.variant = Math.min(4, Math.max(0, variant));
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("Variant", new TagInt(this.getVariant()));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("Variant")) {
            this.setVariant(info.getAs("Variant", TagInt.class).getIntData());
        }
    }
    
    @Override
    public String toString() {
        return "MyParrot{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", variant=" + this.variant + "}";
    }
}
