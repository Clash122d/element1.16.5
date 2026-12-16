// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.bloom;

import me.yic.xc_libs.redis.jedis.args.Rawable;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;

public class RedisBloomProtocol
{
    public enum BloomFilterCommand implements ProtocolCommand
    {
        RESERVE("BF.RESERVE"), 
        ADD("BF.ADD"), 
        MADD("BF.MADD"), 
        EXISTS("BF.EXISTS"), 
        MEXISTS("BF.MEXISTS"), 
        INSERT("BF.INSERT"), 
        SCANDUMP("BF.SCANDUMP"), 
        LOADCHUNK("BF.LOADCHUNK"), 
        INFO("BF.INFO");
        
        private final byte[] raw;
        
        private BloomFilterCommand(final String alt) {
            this.raw = SafeEncoder.encode(alt);
        }
        
        @Override
        public byte[] getRaw() {
            return this.raw;
        }
    }
    
    public enum CuckooFilterCommand implements ProtocolCommand
    {
        RESERVE("CF.RESERVE"), 
        ADD("CF.ADD"), 
        ADDNX("CF.ADDNX"), 
        INSERT("CF.INSERT"), 
        INSERTNX("CF.INSERTNX"), 
        EXISTS("CF.EXISTS"), 
        MEXISTS("CF.MEXISTS"), 
        DEL("CF.DEL"), 
        COUNT("CF.COUNT"), 
        SCANDUMP("CF.SCANDUMP"), 
        LOADCHUNK("CF.LOADCHUNK"), 
        INFO("CF.INFO");
        
        private final byte[] raw;
        
        private CuckooFilterCommand(final String alt) {
            this.raw = SafeEncoder.encode(alt);
        }
        
        @Override
        public byte[] getRaw() {
            return this.raw;
        }
    }
    
    public enum CountMinSketchCommand implements ProtocolCommand
    {
        INITBYDIM("CMS.INITBYDIM"), 
        INITBYPROB("CMS.INITBYPROB"), 
        INCRBY("CMS.INCRBY"), 
        QUERY("CMS.QUERY"), 
        MERGE("CMS.MERGE"), 
        INFO("CMS.INFO");
        
        private final byte[] raw;
        
        private CountMinSketchCommand(final String alt) {
            this.raw = SafeEncoder.encode(alt);
        }
        
        @Override
        public byte[] getRaw() {
            return this.raw;
        }
    }
    
    public enum TopKCommand implements ProtocolCommand
    {
        RESERVE("TOPK.RESERVE"), 
        ADD("TOPK.ADD"), 
        INCRBY("TOPK.INCRBY"), 
        QUERY("TOPK.QUERY"), 
        COUNT("TOPK.COUNT"), 
        LIST("TOPK.LIST"), 
        INFO("TOPK.INFO");
        
        private final byte[] raw;
        
        private TopKCommand(final String alt) {
            this.raw = SafeEncoder.encode(alt);
        }
        
        @Override
        public byte[] getRaw() {
            return this.raw;
        }
    }
    
    public enum TDigestCommand implements ProtocolCommand
    {
        CREATE, 
        INFO, 
        ADD, 
        RESET, 
        MERGE, 
        CDF, 
        QUANTILE, 
        MIN, 
        MAX, 
        TRIMMED_MEAN, 
        RANK, 
        REVRANK, 
        BYRANK, 
        BYREVRANK;
        
        private final byte[] raw;
        
        private TDigestCommand() {
            this.raw = SafeEncoder.encode("TDIGEST." + this.name());
        }
        
        @Override
        public byte[] getRaw() {
            return this.raw;
        }
    }
    
    public enum RedisBloomKeyword implements Rawable
    {
        CAPACITY, 
        ERROR, 
        NOCREATE, 
        EXPANSION, 
        NONSCALING, 
        BUCKETSIZE, 
        MAXITERATIONS, 
        ITEMS, 
        WEIGHTS, 
        COMPRESSION, 
        OVERRIDE;
        
        private final byte[] raw;
        
        private RedisBloomKeyword() {
            this.raw = SafeEncoder.encode(this.name());
        }
        
        @Override
        public byte[] getRaw() {
            return this.raw;
        }
    }
}
