// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.transform;

public class ColumnDefaultsBasicImpl implements ColumnDefaults
{
    public static final ColumnDefaultsBasicImpl INSTANCE;
    
    @Override
    public Boolean isNullable() {
        return Boolean.TRUE;
    }
    
    @Override
    public Integer getLength() {
        return null;
    }
    
    @Override
    public Integer getScale() {
        return null;
    }
    
    @Override
    public Integer getPrecision() {
        return null;
    }
    
    @Override
    public Boolean isUnique() {
        return Boolean.FALSE;
    }
    
    @Override
    public Boolean isInsertable() {
        return Boolean.TRUE;
    }
    
    @Override
    public Boolean isUpdateable() {
        return Boolean.TRUE;
    }
    
    static {
        INSTANCE = new ColumnDefaultsBasicImpl();
    }
}
