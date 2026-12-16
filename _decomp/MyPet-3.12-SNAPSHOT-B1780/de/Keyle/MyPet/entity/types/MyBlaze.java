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

public class MyBlaze extends MyPet implements de.Keyle.MyPet.api.entity.types.MyBlaze
{
    protected boolean isOnFire;
    
    public MyBlaze(final MyPetPlayer petOwner) {
        super(petOwner);
        this.isOnFire = false;
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("Fire", new TagByte(this.isOnFire()));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("Fire")) {
            this.setOnFire(info.getAs("Fire", TagByte.class).getBooleanData());
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Blaze;
    }
    
    @Override
    public boolean isOnFire() {
        return this.isOnFire;
    }
    
    @Override
    public void setOnFire(final boolean flag) {
        this.isOnFire = flag;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public String toString() {
        return "MyBlaze{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", isOnFire=" + this.isOnFire + "}";
    }
}
