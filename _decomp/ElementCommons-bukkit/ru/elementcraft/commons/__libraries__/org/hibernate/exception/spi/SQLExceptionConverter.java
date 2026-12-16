// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import java.sql.SQLException;
import java.io.Serializable;

public interface SQLExceptionConverter extends Serializable
{
    JDBCException convert(final SQLException p0, final String p1, final String p2);
}
