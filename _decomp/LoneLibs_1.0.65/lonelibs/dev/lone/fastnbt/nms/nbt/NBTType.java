// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

public enum NBTType
{
    End(0), 
    Byte(1), 
    Short(2), 
    Int(3), 
    Long(4), 
    Float(5), 
    Double(6), 
    ByteArray(7), 
    String(8), 
    List(9), 
    Compound(10), 
    IntArray(11), 
    LongArray(12), 
    AnyNumeric(99), 
    UNKNOWN(-1337);
    
    public final int id;
    
    private NBTType(final int i) {
        this.id = i;
    }
    
    public static NBTType byId(final byte id) {
        for (final NBTType value : values()) {
            if (value.id == id) {
                return value;
            }
        }
        return NBTType.UNKNOWN;
    }
}
