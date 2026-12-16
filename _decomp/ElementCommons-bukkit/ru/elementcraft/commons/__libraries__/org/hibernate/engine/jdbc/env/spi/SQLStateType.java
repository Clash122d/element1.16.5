// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi;

public enum SQLStateType
{
    XOpen, 
    SQL99, 
    UNKNOWN;
    
    public static SQLStateType interpretReportedSQLStateType(final int sqlStateType) {
        switch (sqlStateType) {
            case 2: {
                return SQLStateType.SQL99;
            }
            case 1: {
                return SQLStateType.XOpen;
            }
            default: {
                return SQLStateType.UNKNOWN;
            }
        }
    }
}
