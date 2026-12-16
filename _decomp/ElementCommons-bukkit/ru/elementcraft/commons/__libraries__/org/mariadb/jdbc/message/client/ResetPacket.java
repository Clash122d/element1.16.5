// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.ClientMessage;

public final class ResetPacket implements ClientMessage
{
    public static final ResetPacket INSTANCE;
    
    @Override
    public int encode(final Writer writer, final Context context) throws IOException {
        writer.initPacket();
        writer.writeByte(31);
        writer.flush();
        return 1;
    }
    
    static {
        INSTANCE = new ResetPacket();
    }
}
