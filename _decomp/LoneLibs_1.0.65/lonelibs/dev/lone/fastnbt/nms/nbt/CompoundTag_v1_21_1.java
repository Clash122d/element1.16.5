// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.StringReader;
import net.minecraft.commands.arguments.item.ArgumentParserItemStack;
import net.minecraft.core.HolderLookup;
import net.minecraft.commands.CommandDispatcher;
import net.minecraft.server.MinecraftServer;
import java.util.Set;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.GameProfileSerializer;
import java.util.List;
import java.util.UUID;
import lonelibs.dev.lone.fastnbt.nms.Version;
import lonelibs.dev.lone.fastnbt.nms.Implementation;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;

@Implementation.CyclicDependency(type = ICompoundTag.class, version = Version.v1_21_1)
public class CompoundTag_v1_21_1 implements ICompoundTag<NBTTagCompound, NBTTagList, NBTTagCompound>
{
    @Override
    public NBTTagCompound newInstance() {
        return new NBTTagCompound();
    }
    
    @Override
    public void setByte(final NBTTagCompound handle, final String key, final byte param) {
        handle.a(key, param);
    }
    
    @Override
    public void setShort(final NBTTagCompound handle, final String key, final short param) {
        handle.a(key, param);
    }
    
    @Override
    public void setInt(final NBTTagCompound handle, final String key, final int param) {
        handle.a(key, param);
    }
    
    @Override
    public void setLong(final NBTTagCompound handle, final String key, final long param) {
        handle.a(key, param);
    }
    
    @Override
    public void setUUID(final NBTTagCompound handle, final String key, final UUID param) {
        handle.a(key, param);
    }
    
    @Override
    public void setFloat(final NBTTagCompound handle, final String key, final float param) {
        handle.a(key, param);
    }
    
    @Override
    public void setDouble(final NBTTagCompound handle, final String key, final double param) {
        handle.a(key, param);
    }
    
    @Override
    public void setString(final NBTTagCompound handle, final String key, final String param) {
        handle.a(key, param);
    }
    
    @Override
    public void setByteArray(final NBTTagCompound handle, final String key, final byte[] param) {
        handle.a(key, param);
    }
    
    @Override
    public void setIntArray(final NBTTagCompound handle, final String key, final int[] param) {
        handle.a(key, param);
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
        handle.a(key, param);
    }
    
    @Override
    public boolean hasKey(final NBTTagCompound handle, final String key) {
        return handle != null && handle.e(key);
    }
    
    @Override
    public boolean hasUUID(final NBTTagCompound handle, final String key) {
        return handle != null && handle.b(key);
    }
    
    @Override
    public UUID getUUID(final NBTTagCompound handle, final String key) {
        if (!handle.b(key, NBTType.IntArray.id) && handle.b(key + "Most", NBTType.AnyNumeric.id) && handle.b(key + "Least", NBTType.AnyNumeric.id)) {
            return new UUID(handle.i(key + "Most"), handle.i(key + "Least"));
        }
        final NBTBase tag = handle.c(key);
        if (tag == null) {
            return null;
        }
        return GameProfileSerializer.a(tag);
    }
    
    @Override
    public byte getByte(final NBTTagCompound handle, final String key) {
        return handle.f(key);
    }
    
    @Override
    public short getShort(final NBTTagCompound handle, final String key) {
        return handle.g(key);
    }
    
    @Override
    public int getInt(final NBTTagCompound handle, final String key) {
        return handle.h(key);
    }
    
    @Override
    public long getLong(final NBTTagCompound handle, final String key) {
        return handle.i(key);
    }
    
    @Override
    public float getFloat(final NBTTagCompound handle, final String key) {
        return handle.j(key);
    }
    
    @Override
    public double getDouble(final NBTTagCompound handle, final String key) {
        return handle.k(key);
    }
    
    @Override
    public String getString(final NBTTagCompound handle, final String key) {
        if (!this.hasKey(handle, key)) {
            return null;
        }
        return handle.l(key);
    }
    
    @Override
    public byte[] getByteArray(final NBTTagCompound handle, final String key) {
        if (!this.hasKey(handle, key)) {
            return null;
        }
        return handle.m(key);
    }
    
    @Override
    public int[] getIntArray(final NBTTagCompound handle, final String key) {
        if (!this.hasKey(handle, key)) {
            return null;
        }
        return handle.n(key);
    }
    
    @Override
    public long[] getLongArray(final NBTTagCompound handle, final String key) {
        if (!this.hasKey(handle, key)) {
            return null;
        }
        return handle.o(key);
    }
    
    @Override
    public NBTTagCompound getCompound(final NBTTagCompound handle, final String key) {
        if (!handle.e(key)) {
            return null;
        }
        return handle.p(key);
    }
    
    @Override
    public NBTTagCompound getOrAddCompound(final NBTTagCompound handle, final String key) {
        if (!handle.e(key)) {
            handle.a(key, (NBTBase)new NBTTagCompound());
        }
        return handle.p(key);
    }
    
    @Override
    public NBTTagList getList(final NBTTagCompound handle, final String key, final int typeID) {
        if (!handle.e(key)) {
            return null;
        }
        return handle.c(key, typeID);
    }
    
    @Override
    public NBTTagList getOrAddList(final NBTTagCompound handle, final String key, final int typeID) {
        if (!handle.e(key)) {
            handle.a(key, (NBTBase)new NBTTagList());
        }
        return handle.c(key, typeID);
    }
    
    @Override
    public void putTag(final NBTTagCompound handle, final String key, final Object value) {
        handle.a(key, (NBTBase)value);
    }
    
    @Override
    public boolean getBoolean(final NBTTagCompound handle, final String key) {
        return handle.q(key);
    }
    
    @Override
    public Set<String> getKeys(final NBTTagCompound handle) {
        return handle.e();
    }
    
    @Override
    public boolean isEmpty(final NBTTagCompound handle) {
        return handle == null || handle.g();
    }
    
    @Override
    public void remove(final NBTTagCompound handle, final String key) {
        if (handle == null) {
            return;
        }
        handle.r(key);
    }
    
    @Override
    public void merge(final NBTTagCompound handle, final NBTTagCompound otherHandle) {
        handle.a(otherHandle);
    }
    
    @Override
    public String toString(final NBTTagCompound handle) {
        return handle.toString();
    }
    
    @Override
    public boolean isValid(final String component) {
        try {
            new ArgumentParserItemStack((HolderLookup.a)CommandDispatcher.a((HolderLookup.a)MinecraftServer.getDefaultRegistryAccess())).a(new StringReader(component));
            return true;
        }
        catch (final CommandSyntaxException ex) {
            System.err.println(ex);
            return false;
        }
    }
}
