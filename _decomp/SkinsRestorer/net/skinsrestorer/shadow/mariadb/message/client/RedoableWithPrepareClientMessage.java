// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.message.client;

import net.skinsrestorer.shadow.mariadb.Statement;
import net.skinsrestorer.shadow.mariadb.message.ClientMessage;
import net.skinsrestorer.shadow.mariadb.client.Client;
import net.skinsrestorer.shadow.mariadb.message.server.PrepareResultPacket;
import java.sql.SQLException;
import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.export.Prepare;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import net.skinsrestorer.shadow.mariadb.ServerPreparedStatement;

public interface RedoableWithPrepareClientMessage extends RedoableClientMessage
{
    String getCommand();
    
    ServerPreparedStatement prep();
    
    default int encode(final Writer writer, final Context context) throws IOException, SQLException {
        return this.encode(writer, context, null);
    }
    
    int encode(final Writer p0, final Context p1, final Prepare p2) throws IOException, SQLException;
    
    default int reEncode(final Writer writer, final Context context, final Prepare newPrepareResult) throws IOException, SQLException {
        return this.encode(writer, context, newPrepareResult);
    }
    
    void setPrepareResult(final PrepareResultPacket p0);
    
    default void rePrepare(final Client client) throws SQLException {
        final PreparePacket preparePacket = new PreparePacket(this.getCommand());
        this.setPrepareResult(client.execute(preparePacket, this.prep(), 0, 0L, 1007, 1003, false, true).get(0));
    }
}
