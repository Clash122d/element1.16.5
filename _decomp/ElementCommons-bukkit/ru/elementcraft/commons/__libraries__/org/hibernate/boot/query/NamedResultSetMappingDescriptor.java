// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedResultSetMappingMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ResultSetMappingResolutionContext;

public interface NamedResultSetMappingDescriptor
{
    String getRegistrationName();
    
    NamedResultSetMappingMemento resolve(final ResultSetMappingResolutionContext p0);
}
