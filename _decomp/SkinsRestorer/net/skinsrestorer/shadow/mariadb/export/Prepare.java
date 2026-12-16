// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.export;

import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;
import net.skinsrestorer.shadow.mariadb.ServerPreparedStatement;
import java.sql.SQLException;
import net.skinsrestorer.shadow.mariadb.client.Client;

public interface Prepare
{
    void close(final Client p0) throws SQLException;
    
    void decrementUse(final Client p0, final ServerPreparedStatement p1) throws SQLException;
    
    int getStatementId();
    
    ColumnDecoder[] getParameters();
    
    ColumnDecoder[] getColumns();
    
    void setColumns(final ColumnDecoder[] p0);
}
