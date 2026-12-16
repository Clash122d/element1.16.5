// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.message.client;

import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import net.skinsrestorer.shadow.mariadb.message.ClientMessage;

public final class QuitPacket implements ClientMessage
{
    public static final QuitPacket INSTANCE;
    
    @Override
    public int encode(final Writer writer, final Context context) throws IOException {
        writer.initPacket();
        writer.writeByte(1);
        writer.flush();
        return 0;
    }
    
    static {
        INSTANCE = new QuitPacket();
    }
}
