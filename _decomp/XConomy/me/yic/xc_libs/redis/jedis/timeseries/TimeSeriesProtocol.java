// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.timeseries;

import me.yic.xc_libs.redis.jedis.args.Rawable;
import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;

public class TimeSeriesProtocol
{
    public static final byte[] PLUS;
    public static final byte[] MINUS;
    
    static {
        PLUS = SafeEncoder.encode("+");
        MINUS = SafeEncoder.encode("-");
    }
    
    public enum TimeSeriesCommand implements ProtocolCommand
    {
        CREATE("TS.CREATE"), 
        RANGE("TS.RANGE"), 
        REVRANGE("TS.REVRANGE"), 
        MRANGE("TS.MRANGE"), 
        MREVRANGE("TS.MREVRANGE"), 
        CREATERULE("TS.CREATERULE"), 
        DELETERULE("TS.DELETERULE"), 
        ADD("TS.ADD"), 
        MADD("TS.MADD"), 
        DEL("TS.DEL"), 
        INCRBY("TS.INCRBY"), 
        DECRBY("TS.DECRBY"), 
        INFO("TS.INFO"), 
        GET("TS.GET"), 
        MGET("TS.MGET"), 
        ALTER("TS.ALTER"), 
        QUERYINDEX("TS.QUERYINDEX");
        
        private final byte[] raw;
        
        private TimeSeriesCommand(final String alt) {
            this.raw = SafeEncoder.encode(alt);
        }
        
        @Override
        public byte[] getRaw() {
            return this.raw;
        }
    }
    
    public enum TimeSeriesKeyword implements Rawable
    {
        RESET, 
        FILTER, 
        AGGREGATION, 
        LABELS, 
        RETENTION, 
        TIMESTAMP, 
        WITHLABELS, 
        SELECTED_LABELS, 
        COUNT, 
        ENCODING, 
        COMPRESSED, 
        UNCOMPRESSED, 
        CHUNK_SIZE, 
        DUPLICATE_POLICY, 
        ON_DUPLICATE, 
        ALIGN, 
        FILTER_BY_TS, 
        FILTER_BY_VALUE, 
        GROUPBY, 
        REDUCE, 
        DEBUG, 
        LATEST, 
        EMPTY, 
        BUCKETTIMESTAMP;
        
        private final byte[] raw;
        
        private TimeSeriesKeyword() {
            this.raw = SafeEncoder.encode(this.name());
        }
        
        @Override
        public byte[] getRaw() {
            return this.raw;
        }
    }
}
