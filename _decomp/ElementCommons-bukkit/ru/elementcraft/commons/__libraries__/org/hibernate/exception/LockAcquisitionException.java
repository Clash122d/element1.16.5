// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.exception;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;

public class LockAcquisitionException extends JDBCException
{
    public LockAcquisitionException(final String string, final SQLException root) {
        super(string, root);
    }
    
    public LockAcquisitionException(final String string, final SQLException root, final String sql) {
        super(string, root, sql);
    }
}
