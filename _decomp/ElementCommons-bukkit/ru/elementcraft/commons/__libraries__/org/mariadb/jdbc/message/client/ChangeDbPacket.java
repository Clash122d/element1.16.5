// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;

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
