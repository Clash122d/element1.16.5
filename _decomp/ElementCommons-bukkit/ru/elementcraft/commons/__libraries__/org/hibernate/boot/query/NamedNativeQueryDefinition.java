// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NamedNativeQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;

public interface NamedNativeQueryDefinition extends NamedQueryDefinition
{
    String getSqlQueryString();
    
    String getResultSetMappingName();
    
    String getResultSetMappingClassName();
    
    NamedNativeQueryMemento resolve(final SessionFactoryImplementor p0);
}
