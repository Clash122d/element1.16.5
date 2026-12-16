// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;

public class AbstractTransactSQLIdentityColumnSupport extends IdentityColumnSupportImpl
{
    public static final AbstractTransactSQLIdentityColumnSupport INSTANCE;
    
    @Override
    public boolean supportsIdentityColumns() {
        return true;
    }
    
    @Override
    public String getIdentityColumnString(final int type) throws MappingException {
        return "identity not null";
    }
    
    @Override
    public String getIdentitySelectString(final String table, final String column, final int type) throws MappingException {
        return "select @@identity";
    }
    
    @Override
    public boolean supportsInsertSelectIdentity() {
        return true;
    }
    
    @Override
    public String appendIdentitySelectToInsert(final String insertSQL) {
        return insertSQL + "\nselect @@identity";
    }
    
    static {
        INSTANCE = new AbstractTransactSQLIdentityColumnSupport();
    }
}
