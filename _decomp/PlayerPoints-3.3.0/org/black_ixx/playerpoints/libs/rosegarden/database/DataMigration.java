// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.database;

import java.sql.SQLException;
import java.sql.Connection;

public abstract class DataMigration
{
    private final int revision;
    
    public DataMigration(final int revision) {
        this.revision = revision;
    }
    
    public abstract void migrate(final DatabaseConnector p0, final Connection p1, final String p2) throws SQLException;
    
    public int getRevision() {
        return this.revision;
    }
}
