// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import java.util.Set;
import net.minecraft.server.v1_16_R3.NBTBase;
import net.minecraft.server.v1_16_R3.GameProfileSerializer;
import java.util.List;
import java.util.UUID;
import lonelibs.dev.lone.fastnbt.nms.Version;
import lonelibs.dev.lone.fastnbt.nms.Implementation;
import net.minecraft.server.v1_16_R3.NBTTagList;
import net.minecraft.server.v1_16_R3.NBTTagCompound;

@Implementation.CyclicDependency(type = ICompoundTag.class, version = Version.v1_16_R3)
public class Compound_v1_16_R3 implements ICompoundTag<NBTTagCompound, NBTTagList, NBTTagCompound>
{
    @Override
    public NBTTagCompound newInstance() {
        return new NBTTagCompound();
    }
    
    @Override
    public void setByte(final NBTTagCompound handle, final String key, final byte param) {
        handle.setByte(key, param);
    }
    
    @Override
    public void setShort(final NBTTagCompound handle, final String key, final short param) {
        handle.setShort(key, param);
    }
    
    @Override
    public void setInt(final NBTTagCompound handle, final String key, final int param) {
        handle.setInt(key, param);
    }
    
    @Override
    public void setLong(final NBTTagCompound handle, final String key, final long param) {
        handle.setLong(key, param);
    }
    
    @Override
    public void setUUID(final NBTTagCompound handle, final String key, final UUID param) {
        handle.a(key, param);
    }
    
    @Override
    public void setFloat(final NBTTagCompound handle, final String key, final float param) {
        handle.setFloat(key, param);
    }
    
    @Override
    public void setDouble(final NBTTagCompound handle, final String key, final double param) {
        handle.setDouble(key, param);
    }
    
    @Override
    public void setString(final NBTTagCompound handle, final String key, final String param) {
        handle.setString(key, param);
    }
    
    @Override
    public void setByteArray(final NBTTagCompound handle, final String key, final byte[] param) {
        handle.setByteArray(key, param);
    }
    
    @Override
    public void setIntArray(final NBTTagCompound handle, final String key, final int[] param) {
        handle.setIntArray(key, param);
    }
    
    @Override
    public void setIntegerList(final NBTTagCompound handle, final String key, final List<Integer> param) {
        handle.b(key, (List)param);
    }
    
    @Override
    public void setLongArray(final NBTTagCompound handle, final String key, final long[] param) {
        handle.a(key, param);
    }
    
    @Override
    public void setLongList(final NBTTagCompound handle, final String key, final List<Long> param) {
        handle.c(key, (List)param);
    }
    
    @Override
    public void setBoolean(final NBTTagCompound handle, final String key, final boolean param) {
        handle.setBoolean(key, param);
    }
    
    @Override
    public boolean hasKey(final NBTTagCompound handle, final String key) {
        return handle != null && handle.hasKey(key);
    }
    
    @Override
    public boolean hasUUID(final NBTTagCompound handle, final String key) {
        return handle != null && handle.b(key);
    }
    
    @Override
    public UUID getUUID(final NBTTagCompound handle, final String key) {
        if (!handle.hasKeyOfType(key, 11) && handle.hasKeyOfType(key + "Most", NBTType.AnyNumeric.id) && handle.hasKeyOfType(key + "Least", NBTType.AnyNumeric.id)) {
            return new UUID(handle.getLong(key + "Most"), handle.getLong(key + "Least"));
        }
        final NBTBase tag = handle.get(key);
        if (tag == null) {
            return null;
        }
        return GameProfileSerializer.a(tag);
    }
    
    @Override
    public byte getByte(final NBTTagCompound handle, final String key) {
        return handle.getByte(key);
    }
    
    @Override
    public short getShort(final NBTTagCompound handle, final String key) {
        return handle.getShort(key);
    }
    
    @Override
    public int getInt(final NBTTagCompound handle, final String key) {
        return handle.getInt(key);
    }
    
    @Override
    public long getLong(final NBTTagCompound handle, final String key) {
        return handle.getLong(key);
    }
    
    @Override
    public float getFloat(final NBTTagCompound handle, final String key) {
        return handle.getFloat(key);
    }
    
    @Override
    public double getDouble(final NBTTagCompound handle, final String key) {
        return handle.getDouble(key);
    }
    
    @Override
    public String getString(final NBTTagCompound handle, final String key) {
        if (!this.hasKey(handle, key)) {
            return null;
        }
        return handle.getString(key);
    }
    
    @Override
    public byte[] getByteArray(final NBTTagCompound handle, final String key) {
        if (!this.hasKey(handle, key)) {
            return null;
        }
        return handle.getByteArray(key);
    }
    
    @Override
    public int[] getIntArray(final NBTTagCompound handle, final String key) {
        if (!this.hasKey(handle, key)) {
            return null;
        }
        return handle.getIntArray(key);
    }
    
    @Override
    public long[] getLongArray(final NBTTagCompound handle, final String key) {
        if (!this.hasKey(handle, key)) {
            return null;
        }
        return handle.getLongArray(key);
    }
    
    @Override
    public NBTTagCompound getCompound(final NBTTagCompound handle, final String key) {
        if (!handle.hasKey(key)) {
            return null;
        }
        return handle.getCompound(key);
    }
    
    @Override
    public NBTTagCompound getOrAddCompound(final NBTTagCompound handle, final String key) {
        if (!handle.hasKey(key)) {
            handle.set(key, (NBTBase)new NBTTagCompound());
        }
        return handle.getCompound(key);
    }
    
    @Override
    public NBTTagList getList(final NBTTagCompound handle, final String key, final int typeID) {
        if (!handle.hasKey(key)) {
            return null;
        }
        return handle.getList(key, typeID);
    }
    
    @Override
    public NBTTagList getOrAddList(final NBTTagCompound handle, final String key, final int typeID) {
        if (!handle.hasKey(key)) {
            handle.set(key, (NBTBase)new NBTTagList());
        }
        return handle.getList(key, typeID);
    }
    
    @Override
    public void putTag(final NBTTagCompound handle, final String key, final Object value) {
        handle.set(key, (NBTBase)value);
    }
    
    @Override
    public boolean getBoolean(final NBTTagCompound handle, final String key) {
        return handle.getBoolean(key);
    }
    
    @Override
    public Set<String> getKeys(final NBTTagCompound handle) {
        return handle.getKeys();
    }
    
    @Override
    public boolean isEmpty(final NBTTagCompound handle) {
        return handle == null || handle.isEmpty();
    }
    
    @Override
    public void remove(final NBTTagCompound handle, final String key) {
        if (handle == null) {
            return;
        }
        handle.remove(key);
    }
    
    @Override
    public void merge(final NBTTagCompound handle, final NBTTagCompound otherHandle) {
        handle.a(otherHandle);
    }
    
    @Override
    public String toString(final NBTTagCompound handle) {
        return handle.toString();
    }
}
