// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import java.text.MessageFormat;
import java.util.Iterator;
import java.util.List;
import net.minecraft.server.v1_16_R3.NBTTagString;
import net.minecraft.server.v1_16_R3.NBTTagDouble;
import net.minecraft.server.v1_16_R3.NBTTagFloat;
import net.minecraft.server.v1_16_R3.NBTTagLong;
import net.minecraft.server.v1_16_R3.NBTTagInt;
import net.minecraft.server.v1_16_R3.NBTTagShort;
import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.Nullable;
import net.minecraft.server.v1_16_R3.NBTTagLongArray;
import net.minecraft.server.v1_16_R3.NBTTagIntArray;
import net.minecraft.server.v1_16_R3.NBTTagByteArray;
import net.minecraft.server.v1_16_R3.NBTTagByte;
import lonelibs.dev.lone.fastnbt.nms.Version;
import lonelibs.dev.lone.fastnbt.nms.Implementation;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import net.minecraft.server.v1_16_R3.NBTBase;
import net.minecraft.server.v1_16_R3.NBTTagList;

@Implementation.CyclicDependency(type = IListTag.class, version = Version.v1_16_R3)
public class NBTTagList_v1_16_R3 implements IListTag<NBTTagList, NBTBase, NBTTagCompound>
{
    @Override
    public NBTTagList newNmsInstance() {
        return new NBTTagList();
    }
    
    @Override
    public boolean isEmpty(final NBTTagList list) {
        return list.isEmpty();
    }
    
    @Override
    public NBTTagCompound getCompoundAt(final NBTTagList list, final int i) {
        if (i >= 0 && i < list.size()) {
            final NBTBase tag = list.get(i);
            if (tag.getTypeId() != NBTType.Compound.id) {
                throwIllegalArgumentException(i, tag, "Compound");
            }
            return (NBTTagCompound)tag;
        }
        return new NBTTagCompound();
    }
    
    @Override
    public NBTTagList getListAt(final NBTTagList list, final int i) {
        if (i >= 0 && i < list.size()) {
            final NBTBase tag = list.get(i);
            if (tag.getTypeId() != NBTType.List.id) {
                throwIllegalArgumentException(i, tag, "ListTag");
            }
            return (NBTTagList)tag;
        }
        return null;
    }
    
    @Override
    public byte getByteAt(final NBTTagList list, final int i) {
        if (i >= 0 && i < list.size()) {
            final NBTBase tag = list.get(i);
            if (tag.getTypeId() != NBTType.Byte.id) {
                throwIllegalArgumentException(i, tag, "ByteTag");
            }
            return ((NBTTagByte)tag).asByte();
        }
        return 0;
    }
    
    @Override
    public short getShortAt(final NBTTagList list, final int i) {
        return list.d(i);
    }
    
    @Override
    public int getIntAt(final NBTTagList list, final int i) {
        return list.e(i);
    }
    
    @Override
    public byte[] getByteArrayAt(final NBTTagList list, final int i) {
        if (i >= 0 && i < list.size()) {
            final NBTBase tag = list.get(i);
            if (tag.getTypeId() != NBTType.ByteArray.id) {
                throwIllegalArgumentException(i, tag, "ByteArrayTag");
            }
            return ((NBTTagByteArray)tag).getBytes();
        }
        return null;
    }
    
    @Override
    public int[] getIntArrayAt(final NBTTagList list, final int i) {
        if (i >= 0 && i < list.size()) {
            final NBTBase tag = list.get(i);
            if (tag.getTypeId() != NBTType.IntArray.id) {
                throwIllegalArgumentException(i, tag, "IntArrayTag");
            }
            return ((NBTTagIntArray)tag).getInts();
        }
        return null;
    }
    
    @Override
    public long[] getLongArrayAt(final NBTTagList list, final int i) {
        if (i >= 0 && i < list.size()) {
            final NBTBase tag = list.get(i);
            if (tag.getTypeId() != NBTType.LongArray.id) {
                throwIllegalArgumentException(i, tag, "LongArrayTag");
            }
            return ((NBTTagLongArray)tag).getLongs();
        }
        return null;
    }
    
    @Override
    public double getDoubleAt(final NBTTagList list, final int i) {
        return list.getDoubleAt(i);
    }
    
    @Override
    public float getFloatAt(final NBTTagList list, final int i) {
        return list.i(i);
    }
    
    @Override
    public String getStringAt(final NBTTagList list, final int i) {
        return list.getString(i);
    }
    
    @Override
    public int size(final NBTTagList list) {
        return list.size();
    }
    
    @Override
    public NBTBase get(final NBTTagList list, final int i) {
        return list.get(i);
    }
    
    @Override
    public void set(final NBTTagList list, final int i, final Object any) {
        final NBTBase tag = this.anyToTag(any);
        if (tag != null) {
            list.a(i, tag);
            return;
        }
        throw new IllegalArgumentException("This object is not supported by FastNbt: " + String.valueOf(any.getClass()));
    }
    
    @Override
    public void add(final NBTTagList list, final int i, @Nullable final Object any) {
        if (any == null) {
            return;
        }
        final NBTBase tag = this.anyToTag(any);
        if (tag != null) {
            list.b(i, tag);
            return;
        }
        throw new IllegalArgumentException("This object is not supported by FastNbt: " + String.valueOf(any.getClass()));
    }
    
    @Nullable
    private NBTBase anyToTag(final Object any) {
        NBTBase tag = null;
        if (any instanceof NBTBase) {
            return (NBTBase)any;
        }
        if (any instanceof Byte) {
            tag = (NBTBase)NBTTagByte.a((byte)any);
        }
        else if (any instanceof Short) {
            tag = (NBTBase)NBTTagShort.a((short)any);
        }
        else if (any instanceof Integer) {
            tag = (NBTBase)NBTTagInt.a((int)any);
        }
        else if (any instanceof Long) {
            tag = (NBTBase)NBTTagLong.a((long)any);
        }
        else if (any instanceof Float) {
            tag = (NBTBase)NBTTagFloat.a((float)any);
        }
        else if (any instanceof Double) {
            tag = (NBTBase)NBTTagDouble.a((double)any);
        }
        else if (any instanceof byte[]) {
            tag = (NBTBase)new NBTTagByteArray((byte[])any);
        }
        else if (any instanceof String) {
            tag = (NBTBase)NBTTagString.a((String)any);
        }
        else if (any instanceof int[]) {
            tag = (NBTBase)new NBTTagIntArray((int[])any);
        }
        else if (any instanceof long[]) {
            tag = (NBTBase)new NBTTagLongArray((long[])any);
        }
        else if (any instanceof List) {
            final List<?> anySubList = (List<?>)any;
            tag = (NBTBase)new NBTTagList();
            final NBTTagList listTag = (NBTTagList)tag;
            for (final Object anyListEntry : anySubList) {
                final NBTBase entryTag = this.anyToTag(anyListEntry);
                if (entryTag == null) {
                    continue;
                }
                listTag.add(listTag.size(), entryTag);
            }
        }
        return tag;
    }
    
    @Override
    public NBTBase remove(final NBTTagList list, final int i) {
        return list.remove(i);
    }
    
    @Override
    public String toString(final NBTTagList list) {
        return list.toString();
    }
    
    private static void throwIllegalArgumentException(final int i, final NBTBase tag, final String typeName) {
        throw new IllegalArgumentException(MessageFormat.format("Tag at {0} is not a {1}: {2}", i, typeName, NBTType.byId(tag.getTypeId())));
    }
}
