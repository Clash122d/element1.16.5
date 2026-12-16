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

public class MyCreeper extends MyPet implements de.Keyle.MyPet.api.entity.types.MyCreeper
{
    protected boolean isPowered;
    
    public MyCreeper(final MyPetPlayer petOwner) {
        super(petOwner);
        this.isPowered = false;
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("Powered", new TagByte(this.isPowered()));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("Powered")) {
            this.setPowered(info.getAs("Powered", TagByte.class).getBooleanData());
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Creeper;
    }
    
    @Override
    public boolean isPowered() {
        return this.isPowered;
    }
    
    @Override
    public void setPowered(final boolean flag) {
        this.isPowered = flag;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public String toString() {
        return "MyCreeper{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ",powered=" + this.isPowered() + "}";
    }
}
