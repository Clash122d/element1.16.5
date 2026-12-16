// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.GetGeneratedKeysDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.PostInsertIdentityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;

public interface IdentityColumnSupport
{
    boolean supportsIdentityColumns();
    
    boolean supportsInsertSelectIdentity();
    
    boolean hasDataTypeInIdentityColumn();
    
    @Deprecated(forRemoval = true, since = "6.5")
    String appendIdentitySelectToInsert(final String p0);
    
    default String appendIdentitySelectToInsert(final String identityColumnName, final String insertString) {
        return this.appendIdentitySelectToInsert(insertString);
    }
    
    String getIdentitySelectString(final String p0, final String p1, final int p2) throws MappingException;
    
    String getIdentityColumnString(final int p0) throws MappingException;
    
    String getIdentityInsertString();
    
    default boolean hasIdentityInsertKeyword() {
        return this.getIdentityInsertString() != null;
    }
    
    @Deprecated(forRemoval = true, since = "6.5")
    default GetGeneratedKeysDelegate buildGetGeneratedKeysDelegate(final PostInsertIdentityPersister persister, final Dialect dialect) {
        return this.buildGetGeneratedKeysDelegate(persister);
    }
    
    GetGeneratedKeysDelegate buildGetGeneratedKeysDelegate(final EntityPersister p0);
}
