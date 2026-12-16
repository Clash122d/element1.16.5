// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class EnumToStringType extends EnumStringType
{
    private static final EnumToStringType singleTon;
    
    public static EnumToStringType getSingleton() {
        return EnumToStringType.singleTon;
    }
    
    private EnumToStringType() {
        super(SqlType.STRING, new Class[] { Enum.class });
    }
    
    protected EnumToStringType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    protected String getEnumName(final Enum<?> enumVal) {
        return enumVal.toString();
    }
    
    static {
        singleTon = new EnumToStringType();
    }
}
