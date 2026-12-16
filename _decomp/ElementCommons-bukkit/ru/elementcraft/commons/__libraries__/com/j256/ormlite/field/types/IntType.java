// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class IntType extends IntegerObjectType
{
    private static final IntType singleTon;
    
    public static IntType getSingleton() {
        return IntType.singleTon;
    }
    
    private IntType() {
        super(SqlType.INTEGER, new Class[] { Integer.TYPE });
    }
    
    protected IntType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public boolean isPrimitive() {
        return true;
    }
    
    static {
        singleTon = new IntType();
    }
}
