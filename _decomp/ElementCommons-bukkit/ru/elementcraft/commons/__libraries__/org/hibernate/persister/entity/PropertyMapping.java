// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;

@Deprecated(since = "6", forRemoval = true)
@Remove
public interface PropertyMapping
{
    Type toType(final String p0) throws QueryException;
    
    String[] toColumns(final String p0) throws QueryException, UnsupportedOperationException;
}
