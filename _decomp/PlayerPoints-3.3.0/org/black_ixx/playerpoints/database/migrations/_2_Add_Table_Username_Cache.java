// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.database.migrations;

import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Connection;
import org.black_ixx.playerpoints.libs.rosegarden.database.DatabaseConnector;
import org.black_ixx.playerpoints.libs.rosegarden.database.DataMigration;

public class _2_Add_Table_Username_Cache extends DataMigration
{
    public _2_Add_Table_Username_Cache() {
        super(2);
    }
    
    @Override
    public void migrate(final DatabaseConnector connector, final Connection connection, final String tablePrefix) throws SQLException {
        try (final Statement statement = connection.createStatement()) {
            statement.executeUpdate("CREATE TABLE " + tablePrefix + "username_cache (uuid VARCHAR(36) NOT NULL, username VARCHAR(30) NOT NULL, UNIQUE (uuid))");
        }
        try (final Statement statement = connection.createStatement()) {
            statement.addBatch("CREATE INDEX " + tablePrefix + "username_cache_uuid_index ON " + tablePrefix + "username_cache (uuid)");
            statement.addBatch("CREATE INDEX " + tablePrefix + "username_cache_username_index ON " + tablePrefix + "username_cache (username)");
            statement.executeBatch();
        }
    }
}
