// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class LongStringType extends StringType
{
    private static final LongStringType singleTon;
    
    public static LongStringType getSingleton() {
        return LongStringType.singleTon;
    }
    
    private LongStringType() {
        super(SqlType.LONG_STRING);
    }
    
    protected LongStringType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public boolean isAppropriateId() {
        return false;
    }
    
    @Override
    public int getDefaultWidth() {
        return 0;
    }
    
    @Override
    public Class<?> getPrimaryClass() {
        return String.class;
    }
    
    static {
        singleTon = new LongStringType();
    }
}
