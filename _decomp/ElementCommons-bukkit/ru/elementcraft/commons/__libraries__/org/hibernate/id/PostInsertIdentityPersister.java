// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

@Deprecated(forRemoval = true, since = "6.5")
public interface PostInsertIdentityPersister extends EntityPersister
{
    String getIdentitySelectString();
    
    String[] getIdentifierColumnNames();
    
    String getSelectByUniqueKeyString(final String p0);
    
    default String getSelectByUniqueKeyString(final String[] propertyNames) {
        return super.getSelectByUniqueKeyString(propertyNames);
    }
    
    String[] getRootTableKeyColumnNames();
}
