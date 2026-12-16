// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class ByteType extends ByteObjectType
{
    private static final ByteType singleTon;
    
    public static ByteType getSingleton() {
        return ByteType.singleTon;
    }
    
    private ByteType() {
        super(SqlType.BYTE, new Class[] { Byte.TYPE });
    }
    
    protected ByteType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public boolean isPrimitive() {
        return true;
    }
    
    static {
        singleTon = new ByteType();
    }
}
