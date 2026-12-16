// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.transform;

public interface SourceColumnAdapter
{
    String getName();
    
    Boolean isNotNull();
    
    Boolean isUnique();
    
    Integer getLength();
    
    Integer getPrecision();
    
    Integer getScale();
    
    String getSqlType();
    
    String getComment();
    
    String getCheck();
    
    String getDefault();
    
    String getIndex();
    
    String getUniqueKey();
    
    String getRead();
    
    String getWrite();
}
