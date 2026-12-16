// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagCompound;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.entity.MyPet;

public class MyWarden extends MyPet implements de.Keyle.MyPet.api.entity.types.MyWarden
{
    protected boolean heartAttack;
    
    public MyWarden(final MyPetPlayer petOwner) {
        super(petOwner);
        this.heartAttack = false;
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Warden;
    }
    
    @Override
    public String toString() {
        return "MyWarden{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + "}";
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("HeartAttack", new TagByte(this.hasHeartAttack()));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("HeartAttack")) {
            this.setHeartAttack(info.getAs("HeartAttack", TagByte.class).getBooleanData());
        }
    }
    
    @Override
    public void setHeartAttack(final boolean flag) {
        this.heartAttack = flag;
    }
    
    @Override
    public boolean hasHeartAttack() {
        return this.heartAttack;
    }
}
