// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.graph;

import me.yic.xc_libs.redis.jedis.args.Rawable;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;

public class GraphProtocol
{
    public enum GraphCommand implements ProtocolCommand
    {
        QUERY, 
        RO_QUERY, 
        DELETE, 
        LIST, 
        PROFILE, 
        EXPLAIN, 
        SLOWLOG, 
        CONFIG;
        
        private final byte[] raw;
        
        private GraphCommand() {
            this.raw = SafeEncoder.encode("GRAPH." + this.name());
        }
        
        @Override
        public byte[] getRaw() {
            return this.raw;
        }
    }
    
    public enum GraphKeyword implements Rawable
    {
        CYPHER, 
        TIMEOUT, 
        SET, 
        GET, 
        __COMPACT("--COMPACT");
        
        private final byte[] raw;
        
        private GraphKeyword() {
            this.raw = SafeEncoder.encode(this.name());
        }
        
        private GraphKeyword(final String alt) {
            this.raw = SafeEncoder.encode(alt);
        }
        
        @Override
        public byte[] getRaw() {
            return this.raw;
        }
    }
}
