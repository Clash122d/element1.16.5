// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.database;

import java.sql.SQLException;
import java.sql.Connection;

public interface DatabaseConnector
{
    void closeConnection();
    
    void connect(final ConnectionCallback p0);
    
    void connect(final ConnectionCallback p0, final boolean p1);
    
    Object getLock();
    
    boolean isFinished();
    
    void cleanup();
    
    public interface ConnectionCallback
    {
        void accept(final Connection p0) throws SQLException;
    }
}
