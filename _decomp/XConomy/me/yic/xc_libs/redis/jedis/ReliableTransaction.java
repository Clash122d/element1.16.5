// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import java.util.List;
import me.yic.xc_libs.redis.jedis.exceptions.JedisException;

public class ReliableTransaction extends TransactionBase
{
    public ReliableTransaction(final Connection connection) {
        super(connection);
    }
    
    public ReliableTransaction(final Connection connection, final boolean doMulti) {
        super(connection, doMulti);
    }
    
    @Override
    protected final void processMultiResponse() {
        final String status = this.connection.getStatusCodeReply();
        if (!"OK".equals(status)) {
            throw new JedisException("MULTI command failed. Received response: " + status);
        }
    }
    
    @Override
    protected final void processAppendStatus() {
        final String status = this.connection.getStatusCodeReply();
        if (!"QUEUED".equals(status)) {
            throw new JedisException(status);
        }
    }
    
    @Override
    protected final void processPipelinedResponses() {
    }
    
    @Override
    public final List<Object> exec() {
        return super.exec();
    }
    
    @Override
    public final String discard() {
        final String status = super.discard();
        if (!"OK".equals(status)) {
            throw new JedisException("DISCARD command failed. Received response: " + status);
        }
        return status;
    }
}
