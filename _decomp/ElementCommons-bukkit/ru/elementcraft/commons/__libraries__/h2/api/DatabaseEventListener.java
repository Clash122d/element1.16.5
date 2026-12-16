// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.api;

import java.sql.SQLException;
import java.util.EventListener;

public interface DatabaseEventListener extends EventListener
{
    public static final int STATE_SCAN_FILE = 0;
    public static final int STATE_CREATE_INDEX = 1;
    public static final int STATE_RECOVER = 2;
    public static final int STATE_BACKUP_FILE = 3;
    public static final int STATE_RECONNECTED = 4;
    public static final int STATE_STATEMENT_START = 5;
    public static final int STATE_STATEMENT_END = 6;
    public static final int STATE_STATEMENT_PROGRESS = 7;
    
    default void init(final String s) {
    }
    
    default void opened() {
    }
    
    default void exceptionThrown(final SQLException ex, final String s) {
    }
    
    default void setProgress(final int n, final String s, final long n2, final long n3) {
    }
    
    default void closingDatabase() {
    }
}
