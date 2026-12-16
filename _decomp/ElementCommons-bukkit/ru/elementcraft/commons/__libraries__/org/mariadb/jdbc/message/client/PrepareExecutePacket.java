// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.ByteArrayCodec;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.BasePreparedStatement;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.CachedPrepareResultPacket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.ErrorPacket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Completion;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.ClientMessage;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.ClosableLock;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.ExceptionFactory;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Reader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Statement;
import java.sql.SQLException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.Parameter;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.Prepare;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.Parameters;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.PrepareResultPacket;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.ServerPreparedStatement;

public final class PrepareExecutePacket implements RedoableWithPrepareClientMessage
{
    private final String sql;
    private final ServerPreparedStatement prep;
    private final InputStream localInfileInputStream;
    private PrepareResultPacket prepareResult;
    private Parameters parameters;
    
    public PrepareExecutePacket(final String sql, final Parameters parameters, final ServerPreparedStatement prep, final InputStream localInfileInputStream) {
        this.sql = sql;
        this.parameters = parameters;
        this.prep = prep;
        this.localInfileInputStream = localInfileInputStream;
        this.prepareResult = null;
    }
    
    @Override
    public int encode(final Writer writer, final Context context, final Prepare newPrepareResult) throws IOException, SQLException {
        int statementId = -1;
        if (newPrepareResult == null) {
            writer.initPacket();
            writer.writeByte(22);
            writer.writeString(this.sql);
            writer.flushPipeline();
        }
        else {
            statementId = newPrepareResult.getStatementId();
        }
        final int parameterCount = this.parameters.size();
        for (int i = 0; i < parameterCount; ++i) {
            final Parameter p = this.parameters.get(i);
            if (!p.isNull() && p.canEncodeLongData()) {
                new LongDataPacket(statementId, p, i).encode(writer, context);
            }
        }
        writer.initPacket();
        writer.writeByte(23);
        writer.writeInt(statementId);
        writer.writeByte(0);
        writer.writeInt(1);
        if (parameterCount > 0) {
            final int nullCount = (parameterCount + 7) / 8;
            final byte[] nullBitsBuffer = new byte[nullCount];
            final int initialPos = writer.pos();
            writer.pos(initialPos + nullCount);
            writer.writeByte(1);
            for (int j = 0; j < parameterCount; ++j) {
                final Parameter p2 = this.parameters.get(j);
                writer.writeByte(p2.getBinaryEncodeType());
                writer.writeByte(0);
                if (p2.isNull()) {
                    final byte[] array = nullBitsBuffer;
                    final int n = j / 8;
                    array[n] |= (byte)(1 << j % 8);
                }
            }
            writer.writeBytesAtPos(nullBitsBuffer, initialPos);
            for (int j = 0; j < parameterCount; ++j) {
                final Parameter p2 = this.parameters.get(j);
                if (!p2.isNull() && !p2.canEncodeLongData()) {
                    p2.encodeBinary(writer, context);
                }
            }
        }
        writer.flush();
        return (newPrepareResult == null) ? 2 : 1;
    }
    
    @Override
    public Completion readPacket(final Statement stmt, final int fetchSize, final long maxRows, final int resultSetConcurrency, final int resultSetType, final boolean closeOnCompletion, final Reader reader, final Writer writer, final Context context, final ExceptionFactory exceptionFactory, final ClosableLock lock, final boolean traceEnable, final ClientMessage message, final Consumer<String> redirectFct) throws IOException, SQLException {
        if (this.prepareResult != null) {
            return super.readPacket(stmt, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion, reader, writer, context, exceptionFactory, lock, traceEnable, message, redirectFct);
        }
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
            return this.prepareResult = ((previousCached != null) ? previousCached : prepare);
        }
        final PrepareResultPacket prepareResult = new PrepareResultPacket(buf, reader, context);
        if (stmt != null) {
            ((BasePreparedStatement)stmt).setPrepareResult(prepareResult);
        }
        return this.prepareResult = prepareResult;
    }
    
    @Override
    public void saveParameters() {
        this.parameters = this.parameters.clone();
    }
    
    @Override
    public void ensureReplayable(final Context context) throws IOException, SQLException {
        for (int parameterCount = this.parameters.size(), i = 0; i < parameterCount; ++i) {
            final Parameter p = this.parameters.get(i);
            if (!p.isNull() && p.canEncodeLongData()) {
                this.parameters.set(i, new ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.codec.Parameter<Object>(ByteArrayCodec.INSTANCE, p.encodeData()));
            }
        }
    }
    
    @Override
    public boolean canSkipMeta() {
        return true;
    }
    
    @Override
    public String description() {
        return "PREPARE + EXECUTE " + this.sql;
    }
    
    @Override
    public int batchUpdateLength() {
        return 1;
    }
    
    @Override
    public String getCommand() {
        return this.sql;
    }
    
    @Override
    public InputStream getLocalInfileInputStream() {
        return this.localInfileInputStream;
    }
    
    @Override
    public ServerPreparedStatement prep() {
        return this.prep;
    }
    
    @Override
    public boolean binaryProtocol() {
        return true;
    }
    
    @Override
    public boolean validateLocalFileName(final String fileName, final Context context) {
        return ClientMessage.validateLocalFileName(this.sql, this.parameters, fileName, context);
    }
    
    @Override
    public void setPrepareResult(final PrepareResultPacket prepareResult) {
        this.prepareResult = prepareResult;
    }
}
