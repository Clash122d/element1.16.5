// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal;

import java.sql.NClob;
import java.sql.Clob;
import java.sql.Blob;

public enum LobTypes
{
    BLOB(2004, (Class<?>)Blob.class), 
    CLOB(2005, (Class<?>)Clob.class), 
    NCLOB(2011, (Class<?>)NClob.class);
    
    private final int jdbcTypeCode;
    private final Class<?> jdbcTypeClass;
    
    private LobTypes(final int jdbcTypeCode, final Class<?> jdbcTypeClass) {
        this.jdbcTypeCode = jdbcTypeCode;
        this.jdbcTypeClass = jdbcTypeClass;
    }
    
    public int getJdbcTypeCode() {
        return this.jdbcTypeCode;
    }
    
    public Class<?> getJdbcTypeClass() {
        return this.jdbcTypeClass;
    }
}
