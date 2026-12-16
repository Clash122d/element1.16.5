// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.CallableStatement;

public interface JdbcCallRefCursorExtractor
{
    ResultSet extractResultSet(final CallableStatement p0, final SharedSessionContractImplementor p1);
}
