// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity;

public class MySQLIdentityColumnSupport extends IdentityColumnSupportImpl
{
    public static final MySQLIdentityColumnSupport INSTANCE;
    
    @Override
    public boolean supportsIdentityColumns() {
        return true;
    }
    
    @Override
    public String getIdentitySelectString(final String table, final String column, final int type) {
        return "select last_insert_id()";
    }
    
    @Override
    public String getIdentityColumnString(final int type) {
        return "not null auto_increment";
    }
    
    static {
        INSTANCE = new MySQLIdentityColumnSupport();
    }
}
