// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.message.client;

import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;

public final class ChangeDbPacket implements RedoableClientMessage
{
    private final String database;
    
    public ChangeDbPacket(final String database) {
        this.database = database;
    }
    
    @Override
    public int encode(final Writer writer, final Context context) throws IOException {
        writer.initPacket();
        writer.writeByte(2);
        writer.writeString(this.database);
        writer.flush();
        return 1;
    }
}
