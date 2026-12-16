// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.transform;

interface ColumnDefaults
{
    Boolean isNullable();
    
    Integer getLength();
    
    Integer getScale();
    
    Integer getPrecision();
    
    Boolean isUnique();
    
    Boolean isInsertable();
    
    Boolean isUpdateable();
}
