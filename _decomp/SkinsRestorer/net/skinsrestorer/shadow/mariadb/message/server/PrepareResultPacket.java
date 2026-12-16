// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.message.server;

import net.skinsrestorer.shadow.mariadb.util.log.Loggers;
import net.skinsrestorer.shadow.mariadb.ServerPreparedStatement;
import java.sql.SQLException;
import net.skinsrestorer.shadow.mariadb.client.Client;
import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.impl.StandardReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Reader;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.util.log.Logger;
import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;
import net.skinsrestorer.shadow.mariadb.export.Prepare;
import net.skinsrestorer.shadow.mariadb.client.Completion;

public class PrepareResultPacket implements Completion, Prepare
{
    static final ColumnDecoder CONSTANT_PARAMETER;
    private static final Logger logger;
    private final ColumnDecoder[] parameters;
    protected int statementId;
    private ColumnDecoder[] columns;
    
    public PrepareResultPacket(final ReadableByteBuf buffer, final Reader reader, final Context context) throws IOException {
        final boolean trace = PrepareResultPacket.logger.isTraceEnabled();
        buffer.readByte();
        this.statementId = buffer.readInt();
        final int numColumns = buffer.readUnsignedShort();
        final int numParams = buffer.readUnsignedShort();
        this.parameters = new ColumnDecoder[numParams];
        this.columns = new ColumnDecoder[numColumns];
        if (numParams > 0) {
            for (int i = 0; i < numParams; ++i) {
                this.parameters[i] = PrepareResultPacket.CONSTANT_PARAMETER;
                reader.skipPacket();
            }
            if (!context.isEofDeprecated()) {
                reader.skipPacket();
            }
        }
        if (numColumns > 0) {
            for (int i = 0; i < numColumns; ++i) {
                this.columns[i] = context.getColumnDecoderFunction().apply(new StandardReadableByteBuf(reader.readPacket(trace)));
            }
            if (!context.isEofDeprecated()) {
                reader.skipPacket();
            }
        }
    }
    
    @Override
    public void close(final Client con) throws SQLException {
        con.closePrepare(this);
    }
    
    @Override
    public void decrementUse(final Client con, final ServerPreparedStatement preparedStatement) throws SQLException {
        this.close(con);
    }
    
    @Override
    public int getStatementId() {
        return this.statementId;
    }
    
    @Override
    public ColumnDecoder[] getParameters() {
        return this.parameters;
    }
    
    @Override
    public ColumnDecoder[] getColumns() {
        return this.columns;
    }
    
    @Override
    public void setColumns(final ColumnDecoder[] columns) {
        this.columns = columns;
    }
    
    static {
        logger = Loggers.getLogger(PrepareResultPacket.class);
        final byte[] bytes = { 3, 100, 101, 102, 0, 0, 0, 1, 63, 0, 0, 12, 63, 0, 0, 0, 0, 0, 6, -128, 0, 0, 0, 0 };
        CONSTANT_PARAMETER = ColumnDecoder.decode(new StandardReadableByteBuf(bytes, bytes.length));
    }
}
