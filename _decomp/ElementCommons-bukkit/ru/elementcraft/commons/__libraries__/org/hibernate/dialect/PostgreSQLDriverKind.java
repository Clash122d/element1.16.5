// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;

public enum PostgreSQLDriverKind
{
    PG_JDBC, 
    VERT_X, 
    OTHER;
    
    public static PostgreSQLDriverKind determineKind(final DialectResolutionInfo dialectResolutionInfo) {
        final String driverName = dialectResolutionInfo.getDriverName();
        if (driverName == null) {
            return PostgreSQLDriverKind.PG_JDBC;
        }
        final String s = driverName;
        switch (s) {
            case "PostgreSQL JDBC Driver": {
                return PostgreSQLDriverKind.PG_JDBC;
            }
            default: {
                return PostgreSQLDriverKind.OTHER;
            }
        }
    }
}
