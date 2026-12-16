// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.message.client;

import net.skinsrestorer.shadow.mariadb.message.server.PrepareResultPacket;
import net.skinsrestorer.shadow.mariadb.message.ClientMessage;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import java.sql.SQLException;
import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.plugin.Codec;
import net.skinsrestorer.shadow.mariadb.codec.Parameter;
import net.skinsrestorer.shadow.mariadb.plugin.codec.ByteArrayCodec;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.util.Parameters;
import net.skinsrestorer.shadow.mariadb.export.Prepare;
import java.io.InputStream;
import net.skinsrestorer.shadow.mariadb.ServerPreparedStatement;

public final class ExecutePacket implements RedoableWithPrepareClientMessage
{
    private final String command;
    private final ServerPreparedStatement prep;
    private final InputStream localInfileInputStream;
    private Prepare prepareResult;
    private Parameters parameters;
    
    public ExecutePacket(final Prepare prepareResult, final Parameters parameters, final String command, final ServerPreparedStatement prep, final InputStream localInfileInputStream) {
        this.parameters = parameters;
        this.prepareResult = prepareResult;
        this.command = command;
        this.prep = prep;
        this.localInfileInputStream = localInfileInputStream;
    }
    
    @Override
    public void saveParameters() {
        this.parameters = this.parameters.clone();
    }
    
    @Override
    public void ensureReplayable(final Context context) throws IOException, SQLException {
        for (int parameterCount = this.parameters.size(), i = 0; i < parameterCount; ++i) {
            final net.skinsrestorer.shadow.mariadb.client.util.Parameter p = this.parameters.get(i);
            if (!p.isNull() && p.canEncodeLongData()) {
                this.parameters.set(i, new Parameter<Object>(ByteArrayCodec.INSTANCE, p.encodeData()));
            }
        }
    }
    
    @Override
    public int encode(final Writer writer, final Context context, final Prepare newPrepareResult) throws IOException, SQLException {
        final int statementId = (newPrepareResult != null && newPrepareResult.getStatementId() != -1) ? newPrepareResult.getStatementId() : ((this.prepareResult != null) ? this.prepareResult.getStatementId() : -1);
        final int parameterCount = this.parameters.size();
        for (int i = 0; i < parameterCount; ++i) {
            final net.skinsrestorer.shadow.mariadb.client.util.Parameter p = this.parameters.get(i);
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
                final net.skinsrestorer.shadow.mariadb.client.util.Parameter p2 = this.parameters.get(j);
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
                final net.skinsrestorer.shadow.mariadb.client.util.Parameter p2 = this.parameters.get(j);
                if (!p2.isNull() && !p2.canEncodeLongData()) {
                    p2.encodeBinary(writer);
                }
            }
        }
        writer.flush();
        return 1;
    }
    
    @Override
    public boolean canSkipMeta() {
        return true;
    }
    
    @Override
    public int batchUpdateLength() {
        return 1;
    }
    
    @Override
    public String getCommand() {
        return this.command;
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
    public String description() {
        return "EXECUTE " + this.command;
    }
    
    @Override
    public boolean validateLocalFileName(final String fileName, final Context context) {
        return ClientMessage.validateLocalFileName(this.command, this.parameters, fileName, context);
    }
    
    @Override
    public void setPrepareResult(final PrepareResultPacket prepareResult) {
        this.prepareResult = prepareResult;
    }
}
