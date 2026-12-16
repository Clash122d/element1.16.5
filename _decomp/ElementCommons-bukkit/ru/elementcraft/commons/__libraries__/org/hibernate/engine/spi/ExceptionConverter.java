// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public interface ExceptionConverter
{
    RuntimeException convertCommitException(final RuntimeException p0);
    
    RuntimeException convert(final HibernateException p0, final LockOptions p1);
    
    RuntimeException convert(final HibernateException p0);
    
    RuntimeException convert(final RuntimeException p0);
    
    RuntimeException convert(final RuntimeException p0, final LockOptions p1);
    
    JDBCException convert(final SQLException p0, final String p1);
}
