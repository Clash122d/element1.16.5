// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import java.util.List;

public class Transaction extends TransactionBase
{
    private final Jedis jedis;
    
    public Transaction(final Jedis jedis) {
        super(jedis.getConnection());
        this.jedis = jedis;
    }
    
    public Transaction(final Connection connection) {
        super(connection);
        this.jedis = null;
    }
    
    public Transaction(final Connection connection, final boolean doMulti) {
        super(connection, doMulti);
        this.jedis = null;
    }
    
    @Override
    protected final void processMultiResponse() {
    }
    
    @Override
    protected final void processAppendStatus() {
    }
    
    @Override
    protected final void processPipelinedResponses() {
        this.connection.getMany(1 + this.getPipelinedResponseLength());
    }
    
    @Override
    public final List<Object> exec() {
        List<Object> ret;
        try {
            ret = super.exec();
        }
        finally {
            if (this.jedis != null) {
                this.jedis.resetState();
            }
        }
        return ret;
    }
    
    @Override
    public final String discard() {
        String ret;
        try {
            ret = super.discard();
        }
        finally {
            if (this.jedis != null) {
                this.jedis.resetState();
            }
        }
        return ret;
    }
}
