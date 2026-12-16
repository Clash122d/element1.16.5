// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import org.bukkit.ChatColor;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.entity.MyPet;

public class MyPufferfish extends MyPet implements de.Keyle.MyPet.api.entity.types.MyPufferfish
{
    protected PuffState puffState;
    
    public MyPufferfish(final MyPetPlayer petOwner) {
        super(petOwner);
        this.puffState = PuffState.Unpuffed;
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Pufferfish;
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("PuffState", new TagInt(this.puffState.ordinal()));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("PuffState")) {
            this.setPuffState(PuffState.values()[info.getAs("PuffState", TagInt.class).getIntData()]);
        }
    }
    
    @Override
    public void setPuffState(final PuffState state) {
        this.puffState = state;
    }
    
    @Override
    public PuffState getPuffState() {
        return this.puffState;
    }
    
    @Override
    public String toString() {
        return "MyPufferfish{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", puff=" + this.puffState + "}";
    }
}
