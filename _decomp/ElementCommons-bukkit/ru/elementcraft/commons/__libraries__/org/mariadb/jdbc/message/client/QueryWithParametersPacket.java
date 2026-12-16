// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.ClientMessage;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import java.sql.SQLException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.codec.Parameter;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.ByteArrayCodec;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.Parameters;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.ClientParser;

public final class QueryWithParametersPacket implements RedoableClientMessage
{
    private final String preSqlCmd;
    private final ClientParser parser;
    private final InputStream localInfileInputStream;
    private Parameters parameters;
    
    public QueryWithParametersPacket(final String preSqlCmd, final ClientParser parser, final Parameters parameters, final InputStream localInfileInputStream) {
        this.preSqlCmd = preSqlCmd;
        this.parser = parser;
        this.parameters = parameters;
        this.localInfileInputStream = localInfileInputStream;
    }
    
    @Override
    public void ensureReplayable(final Context context) throws IOException, SQLException {
        for (int parameterCount = this.parameters.size(), i = 0; i < parameterCount; ++i) {
            final ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.Parameter p = this.parameters.get(i);
            if (!p.isNull() && p.canEncodeLongData()) {
                this.parameters.set(i, new Parameter<Object>(ByteArrayCodec.INSTANCE, p.encodeData()));
            }
        }
    }
    
    @Override
    public void saveParameters() {
        this.parameters = this.parameters.clone();
    }
    
    @Override
    public int encode(final Writer encoder, final Context context) throws IOException, SQLException {
        encoder.initPacket();
        encoder.writeByte(3);
        if (this.preSqlCmd != null) {
            encoder.writeAscii(this.preSqlCmd);
        }
        if (this.parser.getParamPositions().size() == 0) {
            encoder.writeBytes(this.parser.getQuery());
        }
        else {
            int pos = 0;
            for (int i = 0; i < this.parser.getParamPositions().size(); ++i) {
                final int paramPos = this.parser.getParamPositions().get(i);
                encoder.writeBytes(this.parser.getQuery(), pos, paramPos - pos);
                pos = paramPos + 1;
                this.parameters.get(i).encodeText(encoder, context);
            }
            encoder.writeBytes(this.parser.getQuery(), pos, this.parser.getQuery().length - pos);
        }
        encoder.flush();
        return 1;
    }
    
    @Override
    public int batchUpdateLength() {
        return 1;
    }
    
    @Override
    public boolean validateLocalFileName(final String fileName, final Context context) {
        return ClientMessage.validateLocalFileName(this.parser.getSql(), this.parameters, fileName, context);
    }
    
    @Override
    public InputStream getLocalInfileInputStream() {
        return this.localInfileInputStream;
    }
    
    @Override
    public String description() {
        return this.parser.getSql();
    }
}
