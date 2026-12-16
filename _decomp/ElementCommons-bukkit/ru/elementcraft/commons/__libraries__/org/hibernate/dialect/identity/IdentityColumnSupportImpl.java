// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity;

import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.GetGeneratedKeysDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;

public class IdentityColumnSupportImpl implements IdentityColumnSupport
{
    public static final IdentityColumnSupportImpl INSTANCE;
    
    @Override
    public boolean supportsIdentityColumns() {
        return false;
    }
    
    @Override
    public boolean supportsInsertSelectIdentity() {
        return false;
    }
    
    @Override
    public boolean hasDataTypeInIdentityColumn() {
        return true;
    }
    
    @Override
    public String appendIdentitySelectToInsert(final String insertString) {
        return insertString;
    }
    
    @Override
    public String getIdentitySelectString(final String table, final String column, final int type) throws MappingException {
        throw new MappingException(this.getClass().getName() + " does not support identity key generation");
    }
    
    @Override
    public String getIdentityColumnString(final int type) throws MappingException {
        throw new MappingException(this.getClass().getName() + " does not support identity key generation");
    }
    
    @Override
    public String getIdentityInsertString() {
        return null;
    }
    
    @Override
    public GetGeneratedKeysDelegate buildGetGeneratedKeysDelegate(final EntityPersister persister) {
        return new GetGeneratedKeysDelegate(persister, true, EventType.INSERT);
    }
    
    static {
        INSTANCE = new IdentityColumnSupportImpl();
    }
}
