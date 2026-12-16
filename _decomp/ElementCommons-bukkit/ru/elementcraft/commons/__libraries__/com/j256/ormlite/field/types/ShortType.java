// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class ShortType extends ShortObjectType
{
    private static final ShortType singleTon;
    
    public static ShortType getSingleton() {
        return ShortType.singleTon;
    }
    
    private ShortType() {
        super(SqlType.SHORT, new Class[] { Short.TYPE });
    }
    
    protected ShortType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public boolean isPrimitive() {
        return true;
    }
    
    static {
        singleTon = new ShortType();
    }
}
