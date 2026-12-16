// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.entity.Panda;
import de.Keyle.MyPet.entity.MyPet;

public class MyPanda extends MyPet implements de.Keyle.MyPet.api.entity.types.MyPanda
{
    protected boolean isBaby;
    protected Panda.Gene mainGene;
    protected Panda.Gene hiddenGene;
    
    public MyPanda(final MyPetPlayer petOwner) {
        super(petOwner);
        this.isBaby = false;
        this.mainGene = Panda.Gene.NORMAL;
        this.hiddenGene = Panda.Gene.NORMAL;
    }
    
    @Override
    public Panda.Gene getMainGene() {
        return this.mainGene;
    }
    
    @Override
    public void setMainGene(final Panda.Gene gene) {
        this.mainGene = gene;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public Panda.Gene getHiddenGene() {
        return this.hiddenGene;
    }
    
    @Override
    public void setHiddenGene(final Panda.Gene gene) {
        this.hiddenGene = gene;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public boolean isBaby() {
        return this.isBaby;
    }
    
    @Override
    public void setBaby(final boolean flag) {
        this.isBaby = flag;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        info.getCompoundData().put("Baby", new TagByte(this.isBaby()));
        info.getCompoundData().put("MainGene", new TagInt(this.getMainGene().ordinal()));
        info.getCompoundData().put("HiddenGene", new TagInt(this.getHiddenGene().ordinal()));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("Baby")) {
            this.setBaby(info.getAs("Baby", TagByte.class).getBooleanData());
        }
        if (info.containsKey("MainGene")) {
            this.setMainGene(Panda.Gene.values()[info.getAs("MainGene", TagInt.class).getIntData()]);
        }
        if (info.containsKey("HiddenGene")) {
            this.setHiddenGene(Panda.Gene.values()[info.getAs("HiddenGene", TagInt.class).getIntData()]);
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Panda;
    }
    
    @Override
    public String toString() {
        return "MyPanda{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ", baby=" + this.isBaby() + "}";
    }
}
