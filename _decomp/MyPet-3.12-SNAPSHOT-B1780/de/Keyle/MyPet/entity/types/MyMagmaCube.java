// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.entity.MyPet;

public class MyMagmaCube extends MyPet implements de.Keyle.MyPet.api.entity.types.MyMagmaCube
{
    protected int size;
    
    public MyMagmaCube(final MyPetPlayer petOwner) {
        super(petOwner);
        this.size = 1;
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("Size", new TagInt(this.getSize()));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("Size")) {
            this.setSize(info.getAs("Size", TagInt.class).getIntData());
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.MagmaCube;
    }
    
    @Override
    public int getSize() {
        return this.size;
    }
    
    @Override
    public void setSize(final int value) {
        this.size = Math.max(1, value);
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public String toString() {
        return "MyMagmaCube{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", size=" + this.getSize() + "}";
    }
}
