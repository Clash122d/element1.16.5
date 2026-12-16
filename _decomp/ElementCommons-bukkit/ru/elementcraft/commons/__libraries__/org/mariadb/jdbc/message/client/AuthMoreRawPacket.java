// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.ClientMessage;

public final class AuthMoreRawPacket implements ClientMessage
{
    private final byte[] raw;
    
    public AuthMoreRawPacket(final byte[] raw) {
        this.raw = raw;
    }
    
    @Override
    public int encode(final Writer writer, final Context context) throws IOException {
        if (this.raw.length == 0) {
            writer.writeEmptyPacket();
        }
        else {
            writer.writeBytes(this.raw);
            writer.flush();
        }
        return 0;
    }
}
