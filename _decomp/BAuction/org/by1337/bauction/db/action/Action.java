// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.db.action;

import java.sql.SQLException;
import org.by1337.bauction.util.id.CUniqueName;
import java.sql.ResultSet;
import org.by1337.bauction.api.util.UniqueName;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;
import java.util.UUID;

public class Action
{
    private final ActionType type;
    @Nullable
    private final UUID owner;
    @Nullable
    private final UniqueName item;
    private final UUID server;
    
    public Action(final ActionType type, @Nullable final UUID owner, @Nullable final UniqueName item, final UUID server) {
        this.type = type;
        this.owner = owner;
        this.item = item;
        this.server = server;
    }
    
    public ActionType getType() {
        return this.type;
    }
    
    @Nullable
    public UUID getOwner() {
        return this.owner;
    }
    
    @Nullable
    public UniqueName getItem() {
        return this.item;
    }
    
    public UUID getServer() {
        return this.server;
    }
    
    public String toSql(final String table) {
        return String.format("INSERT INTO %s (time, type, owner, server, uuid)VALUES(%s, '%s', '%s', '%s', '%s')", table, System.currentTimeMillis(), this.type.name(), this.owner, this.server, (this.item == null) ? "null" : this.item.getKey());
    }
    
    public static Action fromResultSet(final ResultSet resultSet) throws SQLException {
        final ActionType type = ActionType.valueOf(resultSet.getString("type"));
        final String owner = resultSet.getString("owner");
        final String uuid = resultSet.getString("uuid");
        return new Action(type, "null".equals(owner) ? null : UUID.fromString(owner), "null".equals(uuid) ? null : new CUniqueName(uuid), null);
    }
    
    @Override
    public String toString() {
        return "Action{type=" + String.valueOf(this.type) + ", owner=" + String.valueOf(this.owner) + ", item=" + String.valueOf(this.item);
    }
}
