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

public class MyFrog extends MyPet implements de.Keyle.MyPet.api.entity.types.MyFrog
{
    protected int frogVariant;
    
    public MyFrog(final MyPetPlayer petOwner) {
        super(petOwner);
        this.frogVariant = 0;
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("FrogType", new TagInt(this.getFrogVariant()));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("FrogType")) {
            this.setFrogVariant(info.getAs("FrogType", TagInt.class).getIntData());
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Frog;
    }
    
    @Override
    public int getFrogVariant() {
        return this.frogVariant;
    }
    
    @Override
    public void setFrogVariant(final int variant) {
        this.frogVariant = Math.min(2, Math.max(0, variant));
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public String toString() {
        return "MyFrog{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + "}";
    }
}
