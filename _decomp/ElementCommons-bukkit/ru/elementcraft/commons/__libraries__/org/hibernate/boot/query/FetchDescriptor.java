// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.ResultMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.FetchMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ResultSetMappingResolutionContext;

public interface FetchDescriptor
{
    FetchMemento resolve(final ResultSetMappingResolutionContext p0);
    
    ResultMemento asResultMemento(final NavigablePath p0, final ResultSetMappingResolutionContext p1);
}
