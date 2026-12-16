// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.Collection;

public interface SynchronizeableQuery
{
    Collection<String> getSynchronizedQuerySpaces();
    
    SynchronizeableQuery addSynchronizedQuerySpace(final String p0);
    
    SynchronizeableQuery addSynchronizedEntityName(final String p0) throws MappingException;
    
    SynchronizeableQuery addSynchronizedEntityClass(final Class<?> p0) throws MappingException;
}
