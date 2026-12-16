// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.BasePreparedStatement;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.Prepare;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.ServerPreparedStatement;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.PrepareResultPacket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.CachedPrepareResultPacket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.ErrorPacket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Completion;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.ClosableLock;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.ExceptionFactory;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Reader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Statement;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.ClientMessage;

public final class PreparePacket implements ClientMessage
{
    private final String sql;
    
    public PreparePacket(final String sql) {
        this.sql = sql;
    }
    
    @Override
    public int encode(final Writer writer, final Context context) throws IOException {
        writer.initPacket();
        writer.writeByte(22);
        writer.writeString(this.sql);
        writer.flush();
        return 1;
    }
    
    @Override
    public Completion readPacket(final Statement stmt, final int fetchSize, final long maxRows, final int resultSetConcurrency, final int resultSetType, final boolean closeOnCompletion, final Reader reader, final Writer writer, final Context context, final ExceptionFactory exceptionFactory, final ClosableLock lock, final boolean traceEnable, final ClientMessage message, final Consumer<String> redirectFct) throws IOException, SQLException {
        final ReadableByteBuf buf = reader.readReusablePacket(traceEnable);
        if (buf.getUnsignedByte() == 255) {
            final ErrorPacket errorPacket = new ErrorPacket(buf, context);
            throw exceptionFactory.withSql(this.description()).create(errorPacket.getMessage(), errorPacket.getSqlState(), errorPacket.getErrorCode());
        }
        if (context.getConf().useServerPrepStmts() && context.getConf().cachePrepStmts() && this.sql.length() < 8192) {
            final PrepareResultPacket prepare = new CachedPrepareResultPacket(buf, reader, context);
            final PrepareResultPacket previousCached = (PrepareResultPacket)context.putPrepareCacheCmd(this.sql, prepare, (stmt instanceof ServerPreparedStatement) ? ((ServerPreparedStatement)stmt) : null);
            if (stmt != null) {
                ((BasePreparedStatement)stmt).setPrepareResult((previousCached != null) ? previousCached : prepare);
            }
            return (previousCached != null) ? previousCached : prepare;
        }
        final PrepareResultPacket prepareResult = new PrepareResultPacket(buf, reader, context);
        if (stmt != null) {
            ((BasePreparedStatement)stmt).setPrepareResult(prepareResult);
        }
        return prepareResult;
    }
    
    @Override
    public String description() {
        return "PREPARE " + this.sql;
    }
}
