// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.db.action;

import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.UUID;

public class ActionGiveMoney
{
    private final String server;
    private final UUID uuid;
    private final Double count;
    
    public ActionGiveMoney(final String server, final UUID uuid, final Double count) {
        this.server = server;
        this.uuid = uuid;
        this.count = count;
    }
    
    public String toSql(final String table) {
        return String.format("INSERT INTO %s (server, uuid, count)VALUES('%s', '%s', %s)", table, this.server, this.uuid, this.count);
    }
    
    public static ActionGiveMoney fromResultSet(final ResultSet resultSet, final boolean hasServer) throws SQLException {
        String server;
        if (hasServer) {
            server = resultSet.getString("server");
        }
        else {
            server = "this";
        }
        final String uuid = resultSet.getString("uuid");
        final Double count = resultSet.getDouble("count");
        return new ActionGiveMoney(server, UUID.fromString(uuid), count);
    }
    
    public static ActionGiveMoney fromResultSet(final ResultSet resultSet) throws SQLException {
        return fromResultSet(resultSet, true);
    }
    
    @Override
    public String toString() {
        return "ActionGiveMoney{server='" + this.server + "', uuid=" + String.valueOf(this.uuid) + ", count=" + this.count;
    }
    
    public String getServer() {
        return this.server;
    }
    
    public UUID getUuid() {
        return this.uuid;
    }
    
    public Double getCount() {
        return this.count;
    }
}
