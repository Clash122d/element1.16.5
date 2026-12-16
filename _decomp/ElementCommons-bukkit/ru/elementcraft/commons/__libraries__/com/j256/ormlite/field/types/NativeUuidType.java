// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class NativeUuidType extends UuidType
{
    private static final NativeUuidType singleTon;
    
    public static NativeUuidType getSingleton() {
        return NativeUuidType.singleTon;
    }
    
    private NativeUuidType() {
        super(SqlType.UUID);
    }
    
    protected NativeUuidType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    static {
        singleTon = new NativeUuidType();
    }
}
