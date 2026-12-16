// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection;

import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Joinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.PropertyMapping;

@Deprecated(since = "6", forRemoval = true)
public interface QueryableCollection extends PropertyMapping, Joinable, CollectionPersister
{
    String selectFragment(final String p0, final String p1);
    
    String[] getIndexColumnNames();
    
    String[] getIndexFormulas();
    
    String[] getIndexColumnNames(final String p0);
    
    String[] getElementColumnNames(final String p0);
    
    String[] getElementColumnNames();
    
    String getSQLOrderByString(final String p0);
    
    String getManyToManyOrderByString(final String p0);
    
    boolean hasWhere();
    
    EntityPersister getElementPersister();
    
    FetchMode getFetchMode();
}
