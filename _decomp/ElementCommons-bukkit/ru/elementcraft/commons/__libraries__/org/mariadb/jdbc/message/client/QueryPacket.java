// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.Parameters;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.ClientMessage;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import java.io.InputStream;

public final class QueryPacket implements RedoableClientMessage
{
    private final String sql;
    private final InputStream localInfileInputStream;
    
    public QueryPacket(final String sql) {
        this.sql = sql;
        this.localInfileInputStream = null;
    }
    
    public QueryPacket(final String sql, final InputStream localInfileInputStream) {
        this.sql = sql;
        this.localInfileInputStream = localInfileInputStream;
    }
    
    @Override
    public int batchUpdateLength() {
        return 1;
    }
    
    @Override
    public int encode(final Writer writer, final Context context) throws IOException {
        writer.initPacket();
        writer.writeByte(3);
        writer.writeString(this.sql);
        writer.flush();
        return 1;
    }
    
    public boolean isCommit() {
        return "COMMIT".equalsIgnoreCase(this.sql);
    }
    
    @Override
    public boolean validateLocalFileName(final String fileName, final Context context) {
        return ClientMessage.validateLocalFileName(this.sql, null, fileName, context);
    }
    
    @Override
    public InputStream getLocalInfileInputStream() {
        return this.localInfileInputStream;
    }
    
    @Override
    public String description() {
        return this.sql;
    }
}
