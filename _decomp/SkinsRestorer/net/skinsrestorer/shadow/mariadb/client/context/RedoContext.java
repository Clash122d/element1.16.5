// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.context;

import net.skinsrestorer.shadow.mariadb.message.client.RedoableClientMessage;
import net.skinsrestorer.shadow.mariadb.message.ClientMessage;
import net.skinsrestorer.shadow.mariadb.client.PrepareCache;
import net.skinsrestorer.shadow.mariadb.export.ExceptionFactory;
import net.skinsrestorer.shadow.mariadb.Configuration;
import net.skinsrestorer.shadow.mariadb.message.server.InitialHandshakePacket;
import net.skinsrestorer.shadow.mariadb.HostAddress;
import net.skinsrestorer.shadow.mariadb.client.impl.TransactionSaver;

public class RedoContext extends BaseContext
{
    private final TransactionSaver transactionSaver;
    
    public RedoContext(final HostAddress hostAddress, final InitialHandshakePacket handshake, final long clientCapabilities, final Configuration conf, final ExceptionFactory exceptionFactory, final PrepareCache prepareCache) {
        super(hostAddress, handshake, clientCapabilities, conf, exceptionFactory, prepareCache);
        this.transactionSaver = new TransactionSaver(conf.transactionReplaySize());
    }
    
    @Override
    public void setServerStatus(final int serverStatus) {
        this.serverStatus = serverStatus;
        if ((serverStatus & 0x1) == 0x0) {
            this.transactionSaver.clear();
        }
    }
    
    public void saveRedo(final ClientMessage msg) {
        if (msg instanceof RedoableClientMessage) {
            final RedoableClientMessage redoMsg = (RedoableClientMessage)msg;
            redoMsg.saveParameters();
            this.transactionSaver.add(redoMsg);
        }
    }
    
    public void saveRedo(final ClientMessage[] msgs) {
        for (final ClientMessage msg : msgs) {
            this.saveRedo(msg);
        }
    }
    
    public TransactionSaver getTransactionSaver() {
        return this.transactionSaver;
    }
}
