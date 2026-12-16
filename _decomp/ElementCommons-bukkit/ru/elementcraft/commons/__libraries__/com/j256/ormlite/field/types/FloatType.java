// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class FloatType extends FloatObjectType
{
    private static final FloatType singleTon;
    
    public static FloatType getSingleton() {
        return FloatType.singleTon;
    }
    
    private FloatType() {
        super(SqlType.FLOAT, new Class[] { Float.TYPE });
    }
    
    protected FloatType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public boolean isPrimitive() {
        return true;
    }
    
    static {
        singleTon = new FloatType();
    }
}
