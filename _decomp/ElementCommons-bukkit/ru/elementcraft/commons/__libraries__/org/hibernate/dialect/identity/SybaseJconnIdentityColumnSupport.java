// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity;

import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.SybaseJConnGetGeneratedKeysDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.GetGeneratedKeysDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

public class SybaseJconnIdentityColumnSupport extends AbstractTransactSQLIdentityColumnSupport
{
    public static final SybaseJconnIdentityColumnSupport INSTANCE;
    
    @Override
    public GetGeneratedKeysDelegate buildGetGeneratedKeysDelegate(final EntityPersister persister) {
        return new SybaseJConnGetGeneratedKeysDelegate(persister);
    }
    
    static {
        INSTANCE = new SybaseJconnIdentityColumnSupport();
    }
}
