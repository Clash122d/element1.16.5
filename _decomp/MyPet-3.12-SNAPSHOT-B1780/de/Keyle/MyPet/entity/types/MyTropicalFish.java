// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.entity.MyPet;

public class MyTropicalFish extends MyPet implements de.Keyle.MyPet.api.entity.types.MyTropicalFish
{
    protected int variant;
    
    public MyTropicalFish(final MyPetPlayer petOwner) {
        super(petOwner);
        this.variant = 0;
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.TropicalFish;
    }
    
    @Override
    public int getVariant() {
        return this.variant;
    }
    
    @Override
    public void setVariant(final int variant) {
        this.variant = Util.clamp(variant, 0, 235799809);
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
    
    public static int generateVariant(final int shape, final int pattern, final int baseColor, final int patternColor) {
        return (shape & 0xFF) | (pattern & 0xFF) << 8 | (baseColor & 0xFF) << 16 | (patternColor & 0xFF) << 24;
    }
    
    @Override
    public String toString() {
        return "MyTropicalFish{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", variant=" + this.variant + "}";
    }
}
