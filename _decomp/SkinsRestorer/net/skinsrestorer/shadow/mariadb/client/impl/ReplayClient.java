// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.impl;

import net.skinsrestorer.shadow.mariadb.util.log.Loggers;
import net.skinsrestorer.shadow.mariadb.export.Prepare;
import net.skinsrestorer.shadow.mariadb.message.server.PrepareResultPacket;
import net.skinsrestorer.shadow.mariadb.message.client.PreparePacket;
import net.skinsrestorer.shadow.mariadb.message.client.RedoableWithPrepareClientMessage;
import net.skinsrestorer.shadow.mariadb.client.context.RedoContext;
import net.skinsrestorer.shadow.mariadb.client.Completion;
import java.util.List;
import net.skinsrestorer.shadow.mariadb.Statement;
import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.export.MaxAllowedPacketException;
import net.skinsrestorer.shadow.mariadb.message.client.RedoableClientMessage;
import net.skinsrestorer.shadow.mariadb.message.ClientMessage;
import java.sql.SQLException;
import java.util.concurrent.locks.ReentrantLock;
import net.skinsrestorer.shadow.mariadb.HostAddress;
import net.skinsrestorer.shadow.mariadb.Configuration;
import net.skinsrestorer.shadow.mariadb.util.log.Logger;

public class ReplayClient extends StandardClient
{
    private static final Logger logger;
    
    public ReplayClient(final Configuration conf, final HostAddress hostAddress, final ReentrantLock lock, final boolean skipPostCommands) throws SQLException {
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
        catch (final IOException ioException) {
            if (!(ioException instanceof MaxAllowedPacketException)) {
                this.destroySocket();
                throw this.exceptionFactory.withSql(message.description()).create("Socket error", "08000", ioException);
            }
            if (((MaxAllowedPacketException)ioException).isMustReconnect()) {
                this.destroySocket();
                throw this.exceptionFactory.withSql(message.description()).create("Packet too big for current server max_allowed_packet value", "08000", ioException);
            }
            throw this.exceptionFactory.withSql(message.description()).create("Packet too big for current server max_allowed_packet value", "HZ000", ioException);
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
                    Prepare prepare = this.context.getPrepareCache().get(cmd, redoable.prep());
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
