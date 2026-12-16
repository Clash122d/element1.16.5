// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.nbt;

public enum NBTType
{
    END("TAG_End", false, false, false), 
    BYTE("TAG_Byte", true, true, false), 
    SHORT("TAG_Short", true, true, false), 
    INT("TAG_Int", true, true, false), 
    LONG("TAG_Long", true, true, false), 
    FLOAT("TAG_Float", true, true, false), 
    DOUBLE("TAG_Double", true, true, false), 
    BYTE_ARRAY("TAG_Byte_Array", false, false, true), 
    STRING("TAG_String", true, false, false), 
    LIST("TAG_List", false, false, false), 
    COMPOUND("TAG_Compound", false, false, false), 
    INT_ARRAY("TAG_Int_Array", false, false, true), 
    LONG_ARRAY("TAG_Long_Array", false, false, true);
    
    private final String name;
    private final boolean numeric;
    private final boolean primitive;
    private final boolean array;
    private final byte id;
    
    private NBTType(final String name, final boolean primitive, final boolean numeric, final boolean array) {
        this.name = name;
        this.id = (byte)this.ordinal();
        this.numeric = numeric;
        this.primitive = primitive;
        this.array = array;
    }
    
    public static NBTType getById(final byte id) {
        return values()[id];
    }
    
    public byte getId() {
        return this.id;
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean isNumeric() {
        return this.numeric;
    }
    
    public boolean isPrimitive() {
        return this.primitive;
    }
    
    public boolean isArray() {
        return this.array;
    }
    
    @Override
    public String toString() {
        return this.getName();
    }
}
