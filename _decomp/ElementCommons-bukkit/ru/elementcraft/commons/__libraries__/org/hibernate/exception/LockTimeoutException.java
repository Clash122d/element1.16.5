// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.exception;

import java.sql.SQLException;

public class LockTimeoutException extends LockAcquisitionException
{
    public LockTimeoutException(final String string, final SQLException root) {
        super(string, root);
    }
    
    public LockTimeoutException(final String string, final SQLException root, final String sql) {
        super(string, root, sql);
    }
}
