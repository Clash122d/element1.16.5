// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.transform;

class ColumnDefaultsInsertableNonUpdateableImpl implements ColumnDefaults
{
    public static final ColumnDefaultsInsertableNonUpdateableImpl INSTANCE;
    
    @Override
    public Boolean isNullable() {
        return null;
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
        return null;
    }
    
    @Override
    public Boolean isInsertable() {
        return true;
    }
    
    @Override
    public Boolean isUpdateable() {
        return false;
    }
    
    static {
        INSTANCE = new ColumnDefaultsInsertableNonUpdateableImpl();
    }
}
