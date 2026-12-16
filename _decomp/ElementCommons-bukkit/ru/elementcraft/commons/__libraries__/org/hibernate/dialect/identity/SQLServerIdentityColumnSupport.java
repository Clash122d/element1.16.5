// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity;

public class SQLServerIdentityColumnSupport extends AbstractTransactSQLIdentityColumnSupport
{
    public static final SQLServerIdentityColumnSupport INSTANCE;
    
    @Override
    public String appendIdentitySelectToInsert(final String insertSQL) {
        return insertSQL + " select scope_identity()";
    }
    
    static {
        INSTANCE = new SQLServerIdentityColumnSupport();
    }
}
