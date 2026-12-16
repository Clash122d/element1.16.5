// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi;

public enum NBTType
{
    NBTTagEnd(0), 
    NBTTagByte(1), 
    NBTTagShort(2), 
    NBTTagInt(3), 
    NBTTagLong(4), 
    NBTTagFloat(5), 
    NBTTagDouble(6), 
    NBTTagByteArray(7), 
    NBTTagString(8), 
    NBTTagList(9), 
    NBTTagCompound(10), 
    NBTTagIntArray(11), 
    NBTTagLongArray(12);
    
    private final int id;
    
    private NBTType(final int i) {
        this.id = i;
    }
    
    public int getId() {
        return this.id;
    }
    
    public static NBTType valueOf(final int id) {
        for (final NBTType t : values()) {
            if (t.getId() == id) {
                return t;
            }
        }
        return NBTType.NBTTagEnd;
    }
}
