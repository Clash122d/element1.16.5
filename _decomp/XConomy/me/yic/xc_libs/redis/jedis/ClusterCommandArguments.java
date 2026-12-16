// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import me.yic.xc_libs.redis.jedis.exceptions.JedisClusterOperationException;
import me.yic.xc_libs.redis.jedis.util.JedisClusterCRC16;
import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;

public class ClusterCommandArguments extends CommandArguments
{
    private int commandHashSlot;
    
    public ClusterCommandArguments(final ProtocolCommand command) {
        super(command);
        this.commandHashSlot = -1;
    }
    
    public int getCommandHashSlot() {
        return this.commandHashSlot;
    }
    
    @Override
    protected CommandArguments processKey(final byte[] key) {
        final int hashSlot = JedisClusterCRC16.getSlot(key);
        if (this.commandHashSlot < 0) {
            this.commandHashSlot = hashSlot;
        }
        else if (this.commandHashSlot != hashSlot) {
            throw new JedisClusterOperationException("Keys must belong to same hashslot.");
        }
        return this;
    }
    
    @Override
    protected CommandArguments processKey(final String key) {
        final int hashSlot = JedisClusterCRC16.getSlot(key);
        if (this.commandHashSlot < 0) {
            this.commandHashSlot = hashSlot;
        }
        else if (this.commandHashSlot != hashSlot) {
            throw new JedisClusterOperationException("Keys must belong to same hashslot.");
        }
        return this;
    }
}
