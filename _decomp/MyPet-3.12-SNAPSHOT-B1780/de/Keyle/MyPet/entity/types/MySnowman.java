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

public class MySnowman extends MyPet implements de.Keyle.MyPet.api.entity.types.MySnowman
{
    boolean sheared;
    
    public MySnowman(final MyPetPlayer petOwner) {
        super(petOwner);
        this.sheared = false;
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Snowman;
    }
    
    @Override
    public boolean isSheared() {
        return this.sheared;
    }
    
    @Override
    public void setSheared(final boolean flag) {
        this.sheared = flag;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("Sheared", new TagByte(this.isSheared()));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("Sheared")) {
            this.setSheared(info.getAs("Sheared", TagByte.class).getBooleanData());
        }
    }
    
    @Override
    public String toString() {
        return "MySnowman{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + "}";
    }
}
