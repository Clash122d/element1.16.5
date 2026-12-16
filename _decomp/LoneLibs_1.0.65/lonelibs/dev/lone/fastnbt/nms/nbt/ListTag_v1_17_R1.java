// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import java.text.MessageFormat;
import java.util.Iterator;
import java.util.List;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagShort;
import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.Nullable;
import net.minecraft.nbt.NBTTagLongArray;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTTagByte;
import lonelibs.dev.lone.fastnbt.nms.Version;
import lonelibs.dev.lone.fastnbt.nms.Implementation;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;

@Implementation.CyclicDependency(type = IListTag.class, version = Version.v1_17_R1)
public class ListTag_v1_17_R1 implements IListTag<NBTTagList, NBTBase, NBTTagCompound>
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
        return null;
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
        return list.h(i);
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
        if (any instanceof final NBTBase tt) {
            return tt;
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
        else if (any instanceof final byte[]array3) {
            tag = (NBTBase)new NBTTagByteArray(array3);
        }
        else if (any instanceof final String s) {
            tag = (NBTBase)NBTTagString.a(s);
        }
        else if (any instanceof final int[]array2) {
            tag = (NBTBase)new NBTTagIntArray(array2);
        }
        else if (any instanceof final long[]array) {
            tag = (NBTBase)new NBTTagLongArray(array);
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
