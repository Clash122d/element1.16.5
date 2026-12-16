// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.message.client;

import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import net.skinsrestorer.shadow.mariadb.message.ClientMessage;

public final class ClosePreparePacket implements ClientMessage
{
    private final int statementId;
    
    public ClosePreparePacket(final int statementId) {
        this.statementId = statementId;
    }
    
    @Override
    public int encode(final Writer writer, final Context context) throws IOException {
        assert this.statementId != 0;
        writer.initPacket();
        writer.writeByte(25);
        writer.writeInt(this.statementId);
        writer.flush();
        return 0;
    }
}
