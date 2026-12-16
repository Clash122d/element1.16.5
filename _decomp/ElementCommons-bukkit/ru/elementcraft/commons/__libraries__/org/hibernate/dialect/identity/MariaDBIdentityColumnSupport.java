// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity;

public class MariaDBIdentityColumnSupport extends MySQLIdentityColumnSupport
{
    public static final MariaDBIdentityColumnSupport INSTANCE;
    
    @Override
    public String appendIdentitySelectToInsert(final String identityColumnName, final String insertString) {
        return insertString + " returning " + identityColumnName;
    }
    
    static {
        INSTANCE = new MariaDBIdentityColumnSupport();
    }
}
