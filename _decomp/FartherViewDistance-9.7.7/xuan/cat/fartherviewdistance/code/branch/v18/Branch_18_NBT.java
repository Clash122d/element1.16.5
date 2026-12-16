// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v18;

import net.minecraft.nbt.NBTTagCompound;
import xuan.cat.fartherviewdistance.api.branch.BranchNBT;

public final class Branch_18_NBT implements BranchNBT
{
    protected NBTTagCompound tag;
    
    public Branch_18_NBT() {
        this.tag = new NBTTagCompound();
    }
    
    public Branch_18_NBT(final NBTTagCompound tag) {
        this.tag = tag;
    }
    
    public NBTTagCompound getNMSTag() {
        return this.tag;
    }
    
    @Override
    public String toString() {
        return this.tag.toString();
    }
}
