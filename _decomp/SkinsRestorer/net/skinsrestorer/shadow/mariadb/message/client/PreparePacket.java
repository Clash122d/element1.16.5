// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.message.client;

import java.sql.SQLException;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.BasePreparedStatement;
import net.skinsrestorer.shadow.mariadb.export.Prepare;
import net.skinsrestorer.shadow.mariadb.ServerPreparedStatement;
import net.skinsrestorer.shadow.mariadb.message.server.PrepareResultPacket;
import net.skinsrestorer.shadow.mariadb.message.server.CachedPrepareResultPacket;
import net.skinsrestorer.shadow.mariadb.message.server.ErrorPacket;
import net.skinsrestorer.shadow.mariadb.client.Completion;
import java.util.concurrent.locks.ReentrantLock;
import net.skinsrestorer.shadow.mariadb.export.ExceptionFactory;
import net.skinsrestorer.shadow.mariadb.client.socket.Reader;
import net.skinsrestorer.shadow.mariadb.Statement;
import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import net.skinsrestorer.shadow.mariadb.message.ClientMessage;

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
    public Completion readPacket(final Statement stmt, final int fetchSize, final long maxRows, final int resultSetConcurrency, final int resultSetType, final boolean closeOnCompletion, final Reader reader, final Writer writer, final Context context, final ExceptionFactory exceptionFactory, final ReentrantLock lock, final boolean traceEnable, final ClientMessage message) throws IOException, SQLException {
        final ReadableByteBuf buf = reader.readReusablePacket(traceEnable);
        if (buf.getUnsignedByte() == 255) {
            final ErrorPacket errorPacket = new ErrorPacket(buf, context);
            throw exceptionFactory.withSql(this.description()).create(errorPacket.getMessage(), errorPacket.getSqlState(), errorPacket.getErrorCode());
        }
        if (context.getConf().useServerPrepStmts() && context.getConf().cachePrepStmts() && this.sql.length() < 8192) {
            final PrepareResultPacket prepare = new CachedPrepareResultPacket(buf, reader, context);
            final PrepareResultPacket previousCached = (PrepareResultPacket)context.getPrepareCache().put(this.sql, prepare, (stmt instanceof ServerPreparedStatement) ? ((ServerPreparedStatement)stmt) : null);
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
