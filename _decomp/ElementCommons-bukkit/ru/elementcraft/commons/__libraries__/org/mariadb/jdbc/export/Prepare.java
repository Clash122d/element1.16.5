// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.BasePreparedStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Client;

public interface Prepare
{
    void close(final Client p0) throws SQLException;
    
    void decrementUse(final Client p0, final BasePreparedStatement p1) throws SQLException;
    
    int getStatementId();
    
    ColumnDecoder[] getParameters();
    
    ColumnDecoder[] getColumns();
    
    void setColumns(final ColumnDecoder[] p0);
}
