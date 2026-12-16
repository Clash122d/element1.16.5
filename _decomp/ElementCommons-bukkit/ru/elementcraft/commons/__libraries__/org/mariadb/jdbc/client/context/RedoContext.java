// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.context;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client.RedoableClientMessage;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.ClientMessage;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.PrepareCache;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.ExceptionFactory;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.InitialHandshakePacket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.impl.TransactionSaver;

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
