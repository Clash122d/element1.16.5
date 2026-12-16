// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class DoubleType extends DoubleObjectType
{
    private static final DoubleType singleTon;
    
    public static DoubleType getSingleton() {
        return DoubleType.singleTon;
    }
    
    private DoubleType() {
        super(SqlType.DOUBLE, new Class[] { Double.TYPE });
    }
    
    protected DoubleType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public boolean isPrimitive() {
        return true;
    }
    
    static {
        singleTon = new DoubleType();
    }
}
