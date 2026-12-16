// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.message.client;

import net.skinsrestorer.shadow.mariadb.message.server.PrepareResultPacket;
import java.sql.SQLException;
import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.export.MaxAllowedPacketException;
import net.skinsrestorer.shadow.mariadb.client.util.Parameter;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import java.util.Iterator;
import java.util.ArrayList;
import net.skinsrestorer.shadow.mariadb.export.Prepare;
import net.skinsrestorer.shadow.mariadb.client.util.Parameters;
import java.util.List;
import net.skinsrestorer.shadow.mariadb.ServerPreparedStatement;

public final class BulkExecutePacket implements RedoableWithPrepareClientMessage
{
    private final String command;
    private final ServerPreparedStatement prep;
    private List<Parameters> batchParameterList;
    private Prepare prepareResult;
    
    public BulkExecutePacket(final Prepare prepareResult, final List<Parameters> batchParameterList, final String command, final ServerPreparedStatement prep) {
        this.batchParameterList = batchParameterList;
        this.prepareResult = prepareResult;
        this.command = command;
        this.prep = prep;
    }
    
    @Override
    public void saveParameters() {
        final List<Parameters> savedList = new ArrayList<Parameters>(this.batchParameterList.size());
        for (final Parameters parameterList : this.batchParameterList) {
            savedList.add(parameterList.clone());
        }
        this.batchParameterList = savedList;
    }
    
    @Override
    public int encode(final Writer writer, final Context context, final Prepare newPrepareResult) throws IOException, SQLException {
        final int statementId = (newPrepareResult != null && newPrepareResult.getStatementId() != -1) ? newPrepareResult.getStatementId() : ((this.prepareResult != null) ? this.prepareResult.getStatementId() : -1);
        final Iterator<Parameters> paramIterator = this.batchParameterList.iterator();
        Parameters parameters = paramIterator.next();
        final int parameterCount = parameters.size();
        final Parameter[] parameterHeaderType = new Parameter[parameterCount];
        for (int i = 0; i < parameterCount; ++i) {
            parameterHeaderType[i] = parameters.get(i);
        }
        byte[] lastCmdData = null;
        int bulkPacketNo = 0;
    Label_0120:
        while (true) {
            while (true) {
                ++bulkPacketNo;
                writer.initPacket();
                writer.writeByte(250);
                writer.writeInt(statementId);
                writer.writeShort((short)128);
                for (int j = 0; j < parameterCount; ++j) {
                    writer.writeShort((short)parameterHeaderType[j].getBinaryEncodeType());
                }
                if (lastCmdData != null) {
                    if (writer.throwMaxAllowedLength(lastCmdData.length)) {
                        throw new MaxAllowedPacketException("query size is >= to max_allowed_packet", writer.getCmdLength() != 0L);
                    }
                    writer.writeBytes(lastCmdData);
                    writer.mark();
                    lastCmdData = null;
                    if (!paramIterator.hasNext()) {
                        break;
                    }
                    parameters = paramIterator.next();
                }
                while (true) {
                    for (int j = 0; j < parameterCount; ++j) {
                        final Parameter param = parameters.get(j);
                        if (param.isNull()) {
                            writer.writeByte(1);
                        }
                        else {
                            writer.writeByte(0);
                            param.encodeBinary(writer);
                        }
                    }
                    if (!writer.isMarked() && writer.hasFlushed()) {
                        writer.flush();
                        if (!paramIterator.hasNext()) {
                            break Label_0120;
                        }
                        parameters = paramIterator.next();
                        for (int k = 0; k < parameterCount; ++k) {
                            parameterHeaderType[k] = parameters.get(k);
                        }
                        break;
                    }
                    else {
                        if (writer.isMarked() && writer.throwMaxAllowedLength(writer.pos())) {
                            writer.flushBufferStopAtMark();
                            writer.mark();
                            lastCmdData = writer.resetMark();
                            break;
                        }
                        writer.mark();
                        if (writer.bufIsDataAfterMark()) {
                            lastCmdData = writer.resetMark();
                            break;
                        }
                        if (!paramIterator.hasNext()) {
                            break Label_0120;
                        }
                        parameters = paramIterator.next();
                        for (int j = 0; j < parameterCount; ++j) {
                            if (parameterHeaderType[j].getBinaryEncodeType() != parameters.get(j).getBinaryEncodeType() && !parameters.get(j).isNull()) {
                                writer.flush();
                                for (int l = 0; l < parameterCount; ++l) {
                                    parameterHeaderType[l] = parameters.get(l);
                                }
                                continue Label_0120;
                            }
                        }
                    }
                }
            }
            break;
        }
        writer.flush();
        return bulkPacketNo;
    }
    
    @Override
    public int batchUpdateLength() {
        return this.batchParameterList.size();
    }
    
    @Override
    public String getCommand() {
        return this.command;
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
        return this.command;
    }
    
    @Override
    public void setPrepareResult(final PrepareResultPacket prepareResult) {
        this.prepareResult = prepareResult;
    }
}
