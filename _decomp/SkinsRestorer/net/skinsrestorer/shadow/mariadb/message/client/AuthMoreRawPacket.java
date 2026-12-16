// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.message.client;

import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import net.skinsrestorer.shadow.mariadb.message.ClientMessage;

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
