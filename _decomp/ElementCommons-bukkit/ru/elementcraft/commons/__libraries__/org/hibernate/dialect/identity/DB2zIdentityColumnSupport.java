// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity;

public class DB2zIdentityColumnSupport extends DB2IdentityColumnSupport
{
    public static final DB2zIdentityColumnSupport INSTANCE;
    
    @Override
    public String getIdentitySelectString(final String table, final String column, final int type) {
        return "select identity_val_local() from sysibm.sysdummy1";
    }
    
    static {
        INSTANCE = new DB2zIdentityColumnSupport();
    }
}
