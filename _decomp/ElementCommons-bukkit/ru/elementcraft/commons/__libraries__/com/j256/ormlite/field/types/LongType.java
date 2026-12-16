// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class LongType extends LongObjectType
{
    private static final LongType singleTon;
    
    public static LongType getSingleton() {
        return LongType.singleTon;
    }
    
    private LongType() {
        super(SqlType.LONG, new Class[] { Long.TYPE });
    }
    
    protected LongType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public boolean isPrimitive() {
        return true;
    }
    
    static {
        singleTon = new LongType();
    }
}
