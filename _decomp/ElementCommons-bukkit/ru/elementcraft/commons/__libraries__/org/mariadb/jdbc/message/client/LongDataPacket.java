// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client;

import java.sql.SQLException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.Parameter;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.ClientMessage;

public final class LongDataPacket implements ClientMessage
{
    private final int statementId;
    private final Parameter parameter;
    private final int index;
    
    public LongDataPacket(final int statementId, final Parameter parameter, final int index) {
        this.statementId = statementId;
        this.parameter = parameter;
        this.index = index;
    }
    
    @Override
    public int encode(final Writer writer, final Context context) throws IOException, SQLException {
        writer.initPacket();
        writer.writeByte(24);
        writer.writeInt(this.statementId);
        writer.writeShort((short)this.index);
        this.parameter.encodeLongData(writer);
        writer.flush();
        return 0;
    }
}
