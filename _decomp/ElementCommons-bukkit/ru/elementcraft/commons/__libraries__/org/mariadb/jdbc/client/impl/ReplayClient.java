// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.impl;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Loggers;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.Prepare;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.PrepareResultPacket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client.PreparePacket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client.RedoableWithPrepareClientMessage;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.context.RedoContext;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Completion;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Statement;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.MaxAllowedPacketException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client.RedoableClientMessage;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.ClientMessage;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.ClosableLock;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Logger;

public class ReplayClient extends StandardClient
{
    private static final Logger logger;
    
    public ReplayClient(final Configuration conf, final HostAddress hostAddress, final ClosableLock lock, final boolean skipPostCommands) throws SQLException {
        super(conf, hostAddress, lock, skipPostCommands);
    }
    
    @Override
    public int sendQuery(final ClientMessage message) throws SQLException {
        this.checkNotClosed();
        try {
            if (message instanceof RedoableClientMessage) {
                ((RedoableClientMessage)message).ensureReplayable(this.context);
            }
            return message.encode(this.writer, this.context);
        }
        catch (final MaxAllowedPacketException maxE) {
            if (maxE.isMustReconnect()) {
                this.destroySocket();
                throw this.exceptionFactory.withSql(message.description()).create("Packet too big for current server max_allowed_packet value", "08000", maxE);
            }
            throw this.exceptionFactory.withSql(message.description()).create("Packet too big for current server max_allowed_packet value", "HZ000", maxE);
        }
        catch (final IOException ioException) {
            this.destroySocket();
            throw this.exceptionFactory.withSql(message.description()).create("Socket error", "08000", ioException);
        }
    }
    
    @Override
    public List<Completion> executePipeline(final ClientMessage[] messages, final Statement stmt, final int fetchSize, final long maxRows, final int resultSetConcurrency, final int resultSetType, final boolean closeOnCompletion, final boolean canRedo) throws SQLException {
        final List<Completion> res = super.executePipeline(messages, stmt, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion, canRedo);
        ((RedoContext)this.context).saveRedo(messages);
        return res;
    }
    
    @Override
    public List<Completion> execute(final ClientMessage message, final Statement stmt, final int fetchSize, final long maxRows, final int resultSetConcurrency, final int resultSetType, final boolean closeOnCompletion, final boolean canRedo) throws SQLException {
        final List<Completion> completions = super.execute(message, stmt, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion, canRedo);
        ((RedoContext)this.context).saveRedo(message);
        return completions;
    }
    
    public void transactionReplay(final TransactionSaver transactionSaver) throws SQLException {
        final RedoableClientMessage[] buffers = transactionSaver.getBuffers();
        try {
            for (int i = 0; i < transactionSaver.getIdx(); ++i) {
                final RedoableClientMessage querySaver = buffers[i];
                int responseNo;
                if (querySaver instanceof RedoableWithPrepareClientMessage) {
                    final RedoableWithPrepareClientMessage redoable = (RedoableWithPrepareClientMessage)querySaver;
                    final String cmd = redoable.getCommand();
                    Prepare prepare = this.context.getPrepareCacheCmd(cmd, redoable.prep());
                    if (prepare == null) {
                        final PreparePacket preparePacket = new PreparePacket(cmd);
                        this.sendQuery(preparePacket);
                        prepare = (PrepareResultPacket)this.readPacket(preparePacket);
                        ReplayClient.logger.info("replayed command after failover: " + preparePacket.description());
                    }
                    responseNo = querySaver.reEncode(this.writer, this.context, prepare);
                }
                else {
                    responseNo = querySaver.reEncode(this.writer, this.context, null);
                }
                ReplayClient.logger.info("replayed command after failover: " + querySaver.description());
                for (int j = 0; j < responseNo; ++j) {
                    this.readResponse(querySaver);
                }
            }
        }
        catch (final IOException e) {
            throw this.context.getExceptionFactory().create("Socket error during transaction replay", "08000", e);
        }
    }
    
    static {
        logger = Loggers.getLogger(ReplayClient.class);
    }
}
