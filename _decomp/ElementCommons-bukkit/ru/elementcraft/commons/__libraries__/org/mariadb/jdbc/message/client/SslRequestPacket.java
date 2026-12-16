// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.ClientMessage;

public final class SslRequestPacket implements ClientMessage
{
    private final long clientCapabilities;
    private final byte exchangeCharset;
    
    private SslRequestPacket(final long clientCapabilities, final byte exchangeCharset) {
        this.clientCapabilities = clientCapabilities;
        this.exchangeCharset = exchangeCharset;
    }
    
    public static SslRequestPacket create(final long clientCapabilities, final byte exchangeCharset) {
        return new SslRequestPacket(clientCapabilities, exchangeCharset);
    }
    
    @Override
    public int encode(final Writer writer, final Context context) throws IOException {
        writer.writeInt((int)this.clientCapabilities);
        writer.writeInt(1073741824);
        writer.writeByte(this.exchangeCharset);
        writer.writeBytes(new byte[19]);
        writer.writeInt((int)(this.clientCapabilities >> 32));
        writer.flush();
        return 0;
    }
}
