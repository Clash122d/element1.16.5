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

public class MyGuardian extends MyPet implements de.Keyle.MyPet.api.entity.types.MyGuardian
{
    protected boolean isElder;
    
    public MyGuardian(final MyPetPlayer petOwner) {
        super(petOwner);
        this.isElder = false;
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Guardian;
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("Elder", new TagByte(this.isElder));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("Elder")) {
            this.setElder(info.getAs("Elder", TagByte.class).getBooleanData());
        }
    }
    
    @Override
    public boolean isElder() {
        return this.isElder;
    }
    
    @Override
    public void setElder(final boolean flag) {
        this.isElder = flag;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public String toString() {
        return "MyGuardian{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", elder=" + this.isElder() + "}";
    }
}
