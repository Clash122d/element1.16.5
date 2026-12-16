// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.Prepare;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import java.sql.SQLException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.ClientMessage;

public interface RedoableClientMessage extends ClientMessage
{
    default void saveParameters() {
    }
    
    default void ensureReplayable(final Context context) throws IOException, SQLException {
    }
    
    default int encode(final Writer writer, final Context context, final Prepare newPrepareResult) throws IOException, SQLException {
        return this.encode(writer, context);
    }
    
    default int reEncode(final Writer writer, final Context context, final Prepare newPrepareResult) throws IOException, SQLException {
        return this.encode(writer, context, newPrepareResult);
    }
}
