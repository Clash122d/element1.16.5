// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;

public enum SybaseDriverKind
{
    JCONNECT, 
    JTDS, 
    OTHER;
    
    public static SybaseDriverKind determineKind(final DialectResolutionInfo dialectResolutionInfo) {
        final String driverName = dialectResolutionInfo.getDriverName();
        if (driverName == null) {
            return SybaseDriverKind.OTHER;
        }
        final String s = driverName;
        switch (s) {
            case "jConnect (TM) for JDBC (TM)": {
                return SybaseDriverKind.JCONNECT;
            }
            case "jTDS Type 4 JDBC Driver for MS SQL Server and Sybase": {
                return SybaseDriverKind.JTDS;
            }
            default: {
                return SybaseDriverKind.OTHER;
            }
        }
    }
}
