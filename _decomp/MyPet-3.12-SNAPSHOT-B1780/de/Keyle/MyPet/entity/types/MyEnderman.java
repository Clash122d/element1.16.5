// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.types;

import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.api.util.inventory.material.MaterialHolder;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagShort;
import de.Keyle.MyPet.util.nbt.TagString;
import de.Keyle.MyPet.api.util.inventory.material.ItemDatabase;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Material;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.entity.MyPet;

public class MyEnderman extends MyPet implements de.Keyle.MyPet.api.entity.types.MyEnderman
{
    public boolean isScreaming;
    public boolean isPermaScreaming;
    public ItemStack block;
    
    public MyEnderman(final MyPetPlayer petOwner) {
        super(petOwner);
        this.isScreaming = false;
        this.isPermaScreaming = false;
        this.block = null;
    }
    
    @Override
    public ItemStack getBlock() {
        return this.block;
    }
    
    @Override
    public TagCompound writeExtendedInfo() {
        final TagCompound info = super.writeExtendedInfo();
        if (this.block != null && this.block.getType() != Material.AIR) {
            info.getCompoundData().put("Block", MyPetApi.getPlatformHelper().itemStackToCompund(this.block));
        }
        info.getCompoundData().put("Screaming", new TagByte(this.isPermaScreaming));
        return info;
    }
    
    @Override
    public void readExtendedInfo(final TagCompound info) {
        if (info.containsKey("BlockName")) {
            final ItemDatabase itemDatabase = MyPetApi.getServiceManager().getService((Class<? extends ItemDatabase>)ItemDatabase.class).get();
            final String id = info.getAs("BlockName", TagString.class).getStringData();
            final MaterialHolder materialHolder = itemDatabase.getByID(id);
            if (materialHolder != null) {
                final Material material = materialHolder.getMaterial();
                if (material != null) {
                    if (MyPetApi.getCompatUtil().isCompatible("1.13")) {
                        this.setBlock(new ItemStack(material, 1));
                    }
                    else {
                        final short data = materialHolder.getLegacyId().getData();
                        this.setBlock(new ItemStack(material, 1, data));
                    }
                    this.setBlock(new ItemStack(material, 1));
                }
            }
        }
        else if (info.containsKey("BlockID")) {
            byte data2 = 0;
            int id2;
            if (info.containsKeyAs("BlockID", TagShort.class)) {
                id2 = info.getAs("BlockID", TagShort.class).getShortData();
            }
            else {
                id2 = info.getAs("BlockID", TagInt.class).getIntData();
            }
            if (info.containsKeyAs("BlockData", TagShort.class)) {
                data2 = (byte)info.getAs("BlockData", TagShort.class).getShortData();
            }
            else if (info.containsKeyAs("BlockData", TagInt.class)) {
                data2 = (byte)info.getAs("BlockData", TagInt.class).getIntData();
            }
            final ItemDatabase itemDatabase2 = MyPetApi.getServiceManager().getService((Class<? extends ItemDatabase>)ItemDatabase.class).get();
            final MaterialHolder materialHolder2 = itemDatabase2.getByLegacyId(id2, data2);
            if (materialHolder2 != null) {
                final Material material2 = materialHolder2.getMaterial();
                if (MyPetApi.getCompatUtil().isCompatible("1.13")) {
                    this.setBlock(new ItemStack(material2, 1));
                }
                else {
                    this.setBlock(new ItemStack(material2, 1, (short)data2));
                }
            }
        }
        else if (info.containsKey("Block")) {
            final TagCompound itemStackCompund = info.getAs("Block", TagCompound.class);
            try {
                final ItemStack block = MyPetApi.getPlatformHelper().compundToItemStack(itemStackCompund);
                this.setBlock(block);
            }
            catch (final Exception e) {
                MyPetApi.getLogger().warning("Could not load Block item from pet data!");
            }
        }
        if (info.containsKey("Screaming")) {
            this.setPermaScreaming(info.getAs("Screaming", TagByte.class).getBooleanData());
        }
    }
    
    @Override
    public MyPetType getPetType() {
        return MyPetType.Enderman;
    }
    
    @Override
    public boolean isScreaming() {
        return this.isScreaming || this.isPermaScreaming;
    }
    
    @Override
    public void setScreaming(final boolean flag) {
        if (!flag && this.isPermaScreaming) {
            return;
        }
        this.isScreaming = flag;
        if (this.status == PetState.Here) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
        }
    }
    
    public void setPermaScreaming(final boolean flag) {
        this.setScreaming(this.isPermaScreaming = flag);
    }
    
    @Override
    public boolean hasBlock() {
        return this.block != null;
    }
    
    @Override
    public void setBlock(final ItemStack block) {
        if (block != null) {
            (this.block = block.clone()).setAmount(1);
            if (this.status == PetState.Here) {
                this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
            }
        }
        else {
            this.block = null;
            if (this.status == PetState.Here) {
                this.getEntity().ifPresent(entity -> entity.getHandle().updateVisuals());
            }
        }
    }
    
    @Override
    public String toString() {
        return "MyEnderman{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + ((this.skilltree != null) ? this.skilltree.getName() : "-") + ", worldgroup=" + this.worldGroup + ",Block=" + this.block + "}";
    }
}
