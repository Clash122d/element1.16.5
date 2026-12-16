// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;

public class CockroachDBIdentityColumnSupport extends IdentityColumnSupportImpl
{
    public static final CockroachDBIdentityColumnSupport INSTANCE;
    
    @Override
    public boolean supportsIdentityColumns() {
        return false;
    }
    
    @Override
    public String getIdentitySelectString(final String table, final String column, final int type) {
        return "select 1";
    }
    
    @Override
    public String getIdentityColumnString(final int type) {
        switch (type) {
            case -6:
            case 5: {
                return "serial2 not null";
            }
            case 4: {
                return "serial4 not null";
            }
            case -5: {
                return "serial8 not null";
            }
            default: {
                throw new MappingException("illegal identity column type");
            }
        }
    }
    
    @Override
    public boolean hasDataTypeInIdentityColumn() {
        return false;
    }
    
    static {
        INSTANCE = new CockroachDBIdentityColumnSupport();
    }
}
