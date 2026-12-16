// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.cursor.spi;

import java.sql.ResultSet;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface RefCursorSupport extends Service
{
    void registerRefCursorParameter(final CallableStatement p0, final int p1);
    
    void registerRefCursorParameter(final CallableStatement p0, final String p1);
    
    ResultSet getResultSet(final CallableStatement p0, final int p1);
    
    ResultSet getResultSet(final CallableStatement p0, final String p1);
}
