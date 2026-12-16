// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Statement;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.ClientMessage;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Client;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.PrepareResultPacket;
import java.sql.SQLException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.Prepare;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.BasePreparedStatement;

public interface RedoableWithPrepareClientMessage extends RedoableClientMessage
{
    String getCommand();
    
    BasePreparedStatement prep();
    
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
