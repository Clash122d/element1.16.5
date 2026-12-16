// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.entity.MyPet;

public class MyGhast extends MyPet implements de.Keyle.MyPet.api.entity.types.MyGhast
{
    public MyGhast(final MyPetPlayer petOwner) {
        super(petOwner);
    }
    
    @Override
    public double getYSpawnOffset() {
        return 4.0;
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Ghast;
    }
    
    @Override
    public String toString() {
        return "MyGhast{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + "}";
    }
}
