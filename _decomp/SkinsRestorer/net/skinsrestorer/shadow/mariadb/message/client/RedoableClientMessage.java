// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.message.client;

import net.skinsrestorer.shadow.mariadb.export.Prepare;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import java.sql.SQLException;
import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.message.ClientMessage;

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
