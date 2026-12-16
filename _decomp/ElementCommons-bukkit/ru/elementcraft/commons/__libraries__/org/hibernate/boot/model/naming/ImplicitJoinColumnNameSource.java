// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;

public interface ImplicitJoinColumnNameSource extends ImplicitNameSource
{
    Nature getNature();
    
    EntityNaming getEntityNaming();
    
    AttributePath getAttributePath();
    
    Identifier getReferencedTableName();
    
    Identifier getReferencedColumnName();
    
    public enum Nature
    {
        ELEMENT_COLLECTION, 
        ENTITY_COLLECTION, 
        ENTITY;
    }
}
