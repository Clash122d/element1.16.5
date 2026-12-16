// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class BooleanType extends BooleanObjectType
{
    private static final BooleanType singleTon;
    
    public static BooleanType getSingleton() {
        return BooleanType.singleTon;
    }
    
    private BooleanType() {
        super(SqlType.BOOLEAN, new Class[] { Boolean.TYPE });
    }
    
    protected BooleanType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    protected BooleanType(final SqlType sqlType) {
        super(sqlType);
    }
    
    @Override
    public boolean isPrimitive() {
        return true;
    }
    
    static {
        singleTon = new BooleanType();
    }
}
