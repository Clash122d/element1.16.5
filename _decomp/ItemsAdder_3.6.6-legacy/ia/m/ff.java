// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import dev.lone.LoneLibs.nbt.nbtapi.NBTCompound;
import dev.lone.LoneLibs.nbt.nbtapi.NBTTileEntity;
import org.bukkit.block.Block;
import dev.lone.LoneLibs.nbt.nbtapi.NBTEntity;
import org.bukkit.entity.Entity;
import org.bukkit.ChatColor;
import org.apache.commons.lang.StringUtils;
import dev.lone.LoneLibs.nbt.nbtapi.NBTType;

public class fF implements fA
{
    final String xu;
    Object xv;
    String[] xw;
    NBTType xo;
    
    public fF(final String xu, final String s, final String s2) {
        this.xu = xu;
        this.xv = s;
        final String s3 = "NBTTag" + StringUtils.capitalize(s2.toLowerCase());
        try {
            this.xo = NBTType.valueOf(s3);
        }
        catch (final Throwable t) {
            ru.dU("Unknown nbt.type '" + s2 + "' for nbt path '" + xu + "'." + ChatColor.GRAY + " Allowed: string, int, float, double, byte, short");
            return;
        }
        switch (fG.xx[this.xo.ordinal()]) {
            case 2: {
                this.xv = Integer.parseInt(s);
                break;
            }
            case 3: {
                this.xv = Float.parseFloat(s);
                break;
            }
            case 4: {
                this.xv = Double.parseDouble(s);
                break;
            }
            case 5: {
                this.xv = Byte.parseByte(s);
                break;
            }
            case 6: {
                this.xv = Short.parseShort(s);
                break;
            }
        }
        this.xw = xu.split("\\.");
    }
    
    public String ie() {
        return this.xu;
    }
    
    public Object if() {
        return this.xv;
    }
    
    @Override
    public boolean J(final Entity entity) {
        final NBTEntity nbtEntity = new NBTEntity(entity);
        if (!nbtEntity.hasKey(this.xw[0])) {
            return false;
        }
        NBTType nbtType = nbtEntity.getType(this.xw[0]);
        Object o;
        if (nbtType != NBTType.NBTTagCompound) {
            o = nbtEntity;
        }
        else {
            o = nbtEntity.getCompound(this.xw[0]);
            for (int i = 1; i < this.xw.length - 1; ++i) {
                if (!((NBTCompound)o).hasKey(this.xw[i])) {
                    return false;
                }
                o = ((NBTCompound)o).getCompound(this.xw[i]);
            }
            if (!((NBTCompound)o).hasKey(this.xw[this.xw.length - 1])) {
                return false;
            }
            nbtType = ((NBTCompound)o).getType(this.xw[this.xw.length - 1]);
            if (nbtType != this.xo) {
                return false;
            }
        }
        if (nbtType == NBTType.NBTTagString) {
            return ((NBTCompound)o).getString(this.xw[this.xw.length - 1]).equals(this.xv);
        }
        if (nbtType == NBTType.NBTTagInt) {
            return ((NBTCompound)o).getInteger(this.xw[this.xw.length - 1]).equals(this.xv);
        }
        if (nbtType == NBTType.NBTTagDouble) {
            return ((NBTCompound)o).getDouble(this.xw[this.xw.length - 1]).equals(this.xv);
        }
        if (nbtType == NBTType.NBTTagFloat) {
            return ((NBTCompound)o).getFloat(this.xw[this.xw.length - 1]).equals(this.xv);
        }
        if (nbtType == NBTType.NBTTagByte) {
            return ((NBTCompound)o).getByte(this.xw[this.xw.length - 1]).equals(this.xv);
        }
        return nbtType == NBTType.NBTTagShort && ((NBTCompound)o).getShort(this.xw[this.xw.length - 1]).equals(this.xv);
    }
    
    @Override
    public boolean aJ(final Block block) {
        final NBTTileEntity nbtTileEntity = new NBTTileEntity(block.getState());
        if (!nbtTileEntity.hasKey(this.xw[0])) {
            return false;
        }
        NBTCompound nbtCompound = nbtTileEntity.getCompound(this.xw[0]);
        for (int i = 1; i < this.xw.length - 1; ++i) {
            if (!nbtCompound.hasKey(this.xw[i])) {
                return false;
            }
            nbtCompound = nbtCompound.getCompound(this.xw[i]);
        }
        if (!nbtCompound.hasKey(this.xw[this.xw.length - 1])) {
            return false;
        }
        final NBTType type = nbtCompound.getType(this.xw[this.xw.length - 1]);
        if (type != this.xo) {
            return false;
        }
        if (type == NBTType.NBTTagString) {
            return nbtCompound.getString(this.xw[this.xw.length - 1]).equals(this.xv);
        }
        if (type == NBTType.NBTTagInt) {
            return nbtCompound.getInteger(this.xw[this.xw.length - 1]).equals(this.xv);
        }
        if (type == NBTType.NBTTagDouble) {
            return nbtCompound.getDouble(this.xw[this.xw.length - 1]).equals(this.xv);
        }
        if (type == NBTType.NBTTagFloat) {
            return nbtCompound.getFloat(this.xw[this.xw.length - 1]).equals(this.xv);
        }
        if (type == NBTType.NBTTagByte) {
            return nbtCompound.getByte(this.xw[this.xw.length - 1]).equals(this.xv);
        }
        return type == NBTType.NBTTagShort && nbtCompound.getShort(this.xw[this.xw.length - 1]).equals(this.xv);
    }
}
