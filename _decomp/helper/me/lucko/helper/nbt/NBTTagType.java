// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.nbt;

import me.lucko.helper.shadows.nbt.NBTTagLongArray;
import me.lucko.helper.shadows.nbt.NBTTagIntArray;
import me.lucko.helper.shadows.nbt.NBTTagCompound;
import me.lucko.helper.shadows.nbt.NBTTagList;
import me.lucko.helper.shadows.nbt.NBTTagString;
import me.lucko.helper.shadows.nbt.NBTTagByteArray;
import me.lucko.helper.shadows.nbt.NBTTagDouble;
import me.lucko.helper.shadows.nbt.NBTTagFloat;
import me.lucko.helper.shadows.nbt.NBTTagLong;
import me.lucko.helper.shadows.nbt.NBTTagInt;
import me.lucko.helper.shadows.nbt.NBTTagShort;
import me.lucko.helper.shadows.nbt.NBTTagByte;
import me.lucko.helper.shadows.nbt.NBTTagEnd;
import me.lucko.helper.shadows.nbt.NBTBase;

public enum NBTTagType
{
    END((Class<? extends NBTBase>)NBTTagEnd.class, (byte)0), 
    BYTE((Class<? extends NBTBase>)NBTTagByte.class, (byte)1, true), 
    SHORT((Class<? extends NBTBase>)NBTTagShort.class, (byte)2, true), 
    INT((Class<? extends NBTBase>)NBTTagInt.class, (byte)3, true), 
    LONG((Class<? extends NBTBase>)NBTTagLong.class, (byte)4, true), 
    FLOAT((Class<? extends NBTBase>)NBTTagFloat.class, (byte)5, true), 
    DOUBLE((Class<? extends NBTBase>)NBTTagDouble.class, (byte)6, true), 
    BYTE_ARRAY((Class<? extends NBTBase>)NBTTagByteArray.class, (byte)7), 
    STRING((Class<? extends NBTBase>)NBTTagString.class, (byte)8), 
    LIST((Class<? extends NBTBase>)NBTTagList.class, (byte)9), 
    COMPOUND((Class<? extends NBTBase>)NBTTagCompound.class, (byte)10), 
    INT_ARRAY((Class<? extends NBTBase>)NBTTagIntArray.class, (byte)11), 
    LONG_ARRAY((Class<? extends NBTBase>)NBTTagLongArray.class, (byte)12);
    
    private static final NBTTagType[] TYPES;
    private final Class<? extends NBTBase> shadowClass;
    private final byte id;
    private final boolean number;
    
    public static NBTTagType of(final byte id) {
        return NBTTagType.TYPES[id];
    }
    
    private NBTTagType(final Class<? extends NBTBase> shadowClass, final byte id) {
        this(shadowClass, id, false);
    }
    
    private NBTTagType(final Class<? extends NBTBase> shadowClass, final byte id, final boolean number) {
        this.shadowClass = shadowClass;
        this.id = id;
        this.number = number;
    }
    
    public Class<? extends NBTBase> shadowClass() {
        return this.shadowClass;
    }
    
    public byte id() {
        return this.id;
    }
    
    public boolean number() {
        return this.number;
    }
    
    static {
        TYPES = values();
    }
}
