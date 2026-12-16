// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public enum IsolationLevel
{
    READ_UNCOMMITTED(1, 0), 
    READ_COMMITTED(2, 3), 
    REPEATABLE_READ(4, 1), 
    SNAPSHOT(6, 1), 
    SERIALIZABLE(8, 1);
    
    private final String sql;
    private final int jdbc;
    private final int lockMode;
    
    public static IsolationLevel fromJdbc(final int i) {
        switch (i) {
            case 1: {
                return IsolationLevel.READ_UNCOMMITTED;
            }
            case 2: {
                return IsolationLevel.READ_COMMITTED;
            }
            case 4: {
                return IsolationLevel.REPEATABLE_READ;
            }
            case 6: {
                return IsolationLevel.SNAPSHOT;
            }
            case 8: {
                return IsolationLevel.SERIALIZABLE;
            }
            default: {
                throw DbException.getInvalidValueException("isolation level", i);
            }
        }
    }
    
    public static IsolationLevel fromLockMode(final int n) {
        switch (n) {
            case 0: {
                return IsolationLevel.READ_UNCOMMITTED;
            }
            default: {
                return IsolationLevel.READ_COMMITTED;
            }
            case 1:
            case 2: {
                return IsolationLevel.SERIALIZABLE;
            }
        }
    }
    
    public static IsolationLevel fromSql(final String s) {
        switch (s) {
            case "READ UNCOMMITTED": {
                return IsolationLevel.READ_UNCOMMITTED;
            }
            case "READ COMMITTED": {
                return IsolationLevel.READ_COMMITTED;
            }
            case "REPEATABLE READ": {
                return IsolationLevel.REPEATABLE_READ;
            }
            case "SNAPSHOT": {
                return IsolationLevel.SNAPSHOT;
            }
            case "SERIALIZABLE": {
                return IsolationLevel.SERIALIZABLE;
            }
            default: {
                throw DbException.getInvalidValueException("isolation level", s);
            }
        }
    }
    
    private IsolationLevel(final int jdbc, final int lockMode) {
        this.sql = this.name().replace('_', ' ').intern();
        this.jdbc = jdbc;
        this.lockMode = lockMode;
    }
    
    public String getSQL() {
        return this.sql;
    }
    
    public int getJdbc() {
        return this.jdbc;
    }
    
    public int getLockMode() {
        return this.lockMode;
    }
    
    public boolean allowNonRepeatableRead() {
        return this.ordinal() < IsolationLevel.REPEATABLE_READ.ordinal();
    }
}
