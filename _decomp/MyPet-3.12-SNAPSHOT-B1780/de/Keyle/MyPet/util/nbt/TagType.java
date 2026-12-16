// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nbt;

import java.util.HashMap;
import java.util.Map;

public enum TagType
{
    End(0, "TAG_End", (Class<? extends TagBase>)TagEnd.class), 
    Byte(1, "TAG_Byte", (Class<? extends TagBase>)TagByte.class), 
    Short(2, "TAG_Short", (Class<? extends TagBase>)TagShort.class), 
    Int(3, "TAG_Int", (Class<? extends TagBase>)TagInt.class), 
    Long(4, "TAG_Long", (Class<? extends TagBase>)TagLong.class), 
    Float(5, "TAG_Float", (Class<? extends TagBase>)TagFloat.class), 
    Double(6, "TAG_Double", (Class<? extends TagBase>)TagDouble.class), 
    Byte_Array(7, "TAG_Byte_Array", (Class<? extends TagBase>)TagByteArray.class), 
    String(8, "TAG_String", (Class<? extends TagBase>)TagString.class), 
    List(9, "TAG_List", (Class<? extends TagBase>)TagList.class), 
    Compound(10, "TAG_Compound", (Class<? extends TagBase>)TagCompound.class), 
    Int_Array(11, "TAG_Int_Array", (Class<? extends TagBase>)TagIntArray.class);
    
    private static final Map<Class<? extends TagBase>, TagType> class2Type;
    private static final Map<String, TagType> name2Type;
    private static final Map<Integer, TagType> id2Type;
    private final int id;
    private final String typeName;
    private final Class<? extends TagBase> typeClass;
    
    private TagType(final int id, final String typeName, final Class<? extends TagBase> typeClass) {
        this.id = id;
        this.typeName = typeName;
        this.typeClass = typeClass;
    }
    
    public int getTypeId() {
        return this.id;
    }
    
    public Class<? extends TagBase> getTypeClass() {
        return this.typeClass;
    }
    
    public String getTypeName() {
        return this.typeName;
    }
    
    public TagBase createNewTag() {
        try {
            return (TagBase)this.typeClass.newInstance();
        }
        catch (final InstantiationException e) {
            e.printStackTrace();
        }
        catch (final IllegalAccessException e2) {
            e2.printStackTrace();
        }
        return null;
    }
    
    public static <T extends TagBase> T createNewTag(final Class<T> clazz) {
        try {
            return clazz.newInstance();
        }
        catch (final InstantiationException e) {
            e.printStackTrace();
        }
        catch (final IllegalAccessException e2) {
            e2.printStackTrace();
        }
        return null;
    }
    
    public static TagType getTypeByName(final String name) {
        return TagType.name2Type.get(name);
    }
    
    public static TagType getTypeById(final int id) {
        return TagType.id2Type.get(id);
    }
    
    public static TagType getTypeByClass(final Class<? extends TagBase> clazz) {
        return TagType.class2Type.get(clazz);
    }
    
    static {
        class2Type = new HashMap<Class<? extends TagBase>, TagType>();
        name2Type = new HashMap<String, TagType>();
        id2Type = new HashMap<Integer, TagType>();
        for (final TagType type : values()) {
            TagType.class2Type.put(type.getTypeClass(), type);
            TagType.name2Type.put(type.getTypeName(), type);
            TagType.id2Type.put(type.getTypeId(), type);
        }
    }
}
