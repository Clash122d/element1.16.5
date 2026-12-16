// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitDiscriminatorColumnNameSource;

public interface DiscriminatorSource extends ImplicitDiscriminatorColumnNameSource
{
    RelationalValueSource getDiscriminatorRelationalValueSource();
    
    String getExplicitHibernateTypeName();
    
    boolean isForced();
    
    boolean isInserted();
}
