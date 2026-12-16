// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import java.util.Locale;
import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;
import java.nio.charset.StandardCharsets;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import java.util.ArrayList;
import java.util.List;
import me.yic.xc_libs.redis.jedis.exceptions.JedisDataException;
import me.yic.xc_libs.redis.jedis.exceptions.JedisAccessControlException;
import me.yic.xc_libs.redis.jedis.exceptions.JedisNoScriptException;
import me.yic.xc_libs.redis.jedis.exceptions.JedisBusyException;
import me.yic.xc_libs.redis.jedis.exceptions.JedisClusterException;
import me.yic.xc_libs.redis.jedis.exceptions.JedisAskDataException;
import me.yic.xc_libs.redis.jedis.exceptions.JedisMovedDataException;
import me.yic.xc_libs.redis.jedis.util.RedisInputStream;
import java.util.Iterator;
import java.io.IOException;
import me.yic.xc_libs.redis.jedis.exceptions.JedisConnectionException;
import me.yic.xc_libs.redis.jedis.args.Rawable;
import me.yic.xc_libs.redis.jedis.util.RedisOutputStream;
import java.nio.charset.Charset;

public final class Protocol
{
    public static final String DEFAULT_HOST = "127.0.0.1";
    public static final int DEFAULT_PORT = 6379;
    public static final int DEFAULT_SENTINEL_PORT = 26379;
    public static final int DEFAULT_TIMEOUT = 2000;
    public static final int DEFAULT_DATABASE = 0;
    public static final int CLUSTER_HASHSLOTS = 16384;
    public static final Charset CHARSET;
    public static final byte DOLLAR_BYTE = 36;
    public static final byte ASTERISK_BYTE = 42;
    public static final byte PLUS_BYTE = 43;
    public static final byte MINUS_BYTE = 45;
    public static final byte COLON_BYTE = 58;
    public static final byte[] BYTES_TRUE;
    public static final byte[] BYTES_FALSE;
    public static final byte[] BYTES_TILDE;
    public static final byte[] BYTES_EQUAL;
    public static final byte[] BYTES_ASTERISK;
    public static final byte[] POSITIVE_INFINITY_BYTES;
    public static final byte[] NEGATIVE_INFINITY_BYTES;
    private static final String ASK_PREFIX = "ASK ";
    private static final String MOVED_PREFIX = "MOVED ";
    private static final String CLUSTERDOWN_PREFIX = "CLUSTERDOWN ";
    private static final String BUSY_PREFIX = "BUSY ";
    private static final String NOSCRIPT_PREFIX = "NOSCRIPT ";
    private static final String WRONGPASS_PREFIX = "WRONGPASS";
    private static final String NOPERM_PREFIX = "NOPERM";
    
    private Protocol() {
    }
    
    public static void sendCommand(final RedisOutputStream os, final CommandArguments args) {
        try {
            os.write((byte)42);
            os.writeIntCrLf(args.size());
            for (final Rawable arg : args) {
                os.write((byte)36);
                final byte[] bin = arg.getRaw();
                os.writeIntCrLf(bin.length);
                os.write(bin);
                os.writeCrLf();
            }
        }
        catch (final IOException e) {
            throw new JedisConnectionException(e);
        }
    }
    
    private static void processError(final RedisInputStream is) {
        final String message = is.readLine();
        if (message.startsWith("MOVED ")) {
            final String[] movedInfo = parseTargetHostAndSlot(message);
            throw new JedisMovedDataException(message, HostAndPort.from(movedInfo[1]), Integer.parseInt(movedInfo[0]));
        }
        if (message.startsWith("ASK ")) {
            final String[] askInfo = parseTargetHostAndSlot(message);
            throw new JedisAskDataException(message, HostAndPort.from(askInfo[1]), Integer.parseInt(askInfo[0]));
        }
        if (message.startsWith("CLUSTERDOWN ")) {
            throw new JedisClusterException(message);
        }
        if (message.startsWith("BUSY ")) {
            throw new JedisBusyException(message);
        }
        if (message.startsWith("NOSCRIPT ")) {
            throw new JedisNoScriptException(message);
        }
        if (message.startsWith("WRONGPASS")) {
            throw new JedisAccessControlException(message);
        }
        if (message.startsWith("NOPERM")) {
            throw new JedisAccessControlException(message);
        }
        throw new JedisDataException(message);
    }
    
    public static String readErrorLineIfPossible(final RedisInputStream is) {
        final byte b = is.readByte();
        if (b != 45) {
            return null;
        }
        return is.readLine();
    }
    
    private static String[] parseTargetHostAndSlot(final String clusterRedirectResponse) {
        final String[] response = new String[2];
        final String[] messageInfo = clusterRedirectResponse.split(" ");
        response[0] = messageInfo[1];
        response[1] = messageInfo[2];
        return response;
    }
    
    private static Object process(final RedisInputStream is) {
        final byte b = is.readByte();
        switch (b) {
            case 43: {
                return processStatusCodeReply(is);
            }
            case 36: {
                return processBulkReply(is);
            }
            case 42: {
                return processMultiBulkReply(is);
            }
            case 58: {
                return processInteger(is);
            }
            case 45: {
                processError(is);
                return null;
            }
            default: {
                throw new JedisConnectionException("Unknown reply: " + (char)b);
            }
        }
    }
    
    private static byte[] processStatusCodeReply(final RedisInputStream is) {
        return is.readLineBytes();
    }
    
    private static byte[] processBulkReply(final RedisInputStream is) {
        final int len = is.readIntCrLf();
        if (len == -1) {
            return null;
        }
        final byte[] read = new byte[len];
        int size;
        for (int offset = 0; offset < len; offset += size) {
            size = is.read(read, offset, len - offset);
            if (size == -1) {
                throw new JedisConnectionException("It seems like server has closed the connection.");
            }
        }
        is.readByte();
        is.readByte();
        return read;
    }
    
    private static Long processInteger(final RedisInputStream is) {
        return is.readLongCrLf();
    }
    
    private static List<Object> processMultiBulkReply(final RedisInputStream is) {
        final int num = is.readIntCrLf();
        if (num == -1) {
            return null;
        }
        final List<Object> ret = new ArrayList<Object>(num);
        for (int i = 0; i < num; ++i) {
            try {
                ret.add(process(is));
            }
            catch (final JedisDataException e) {
                ret.add(e);
            }
        }
        return ret;
    }
    
    public static Object read(final RedisInputStream is) {
        return process(is);
    }
    
    public static final byte[] toByteArray(final boolean value) {
        return value ? Protocol.BYTES_TRUE : Protocol.BYTES_FALSE;
    }
    
    public static final byte[] toByteArray(final int value) {
        return SafeEncoder.encode(String.valueOf(value));
    }
    
    public static final byte[] toByteArray(final long value) {
        return SafeEncoder.encode(String.valueOf(value));
    }
    
    public static final byte[] toByteArray(final double value) {
        if (value == Double.POSITIVE_INFINITY) {
            return Protocol.POSITIVE_INFINITY_BYTES;
        }
        if (value == Double.NEGATIVE_INFINITY) {
            return Protocol.NEGATIVE_INFINITY_BYTES;
        }
        return SafeEncoder.encode(String.valueOf(value));
    }
    
    static {
        CHARSET = StandardCharsets.UTF_8;
        BYTES_TRUE = toByteArray(1);
        BYTES_FALSE = toByteArray(0);
        BYTES_TILDE = SafeEncoder.encode("~");
        BYTES_EQUAL = SafeEncoder.encode("=");
        BYTES_ASTERISK = SafeEncoder.encode("*");
        POSITIVE_INFINITY_BYTES = "+inf".getBytes();
        NEGATIVE_INFINITY_BYTES = "-inf".getBytes();
    }
    
    public enum Command implements ProtocolCommand
    {
        PING, 
        SET, 
        GET, 
        GETDEL, 
        GETEX, 
        QUIT, 
        EXISTS, 
        DEL, 
        UNLINK, 
        TYPE, 
        FLUSHDB, 
        KEYS, 
        RANDOMKEY, 
        MOVE, 
        RENAME, 
        RENAMENX, 
        DBSIZE, 
        EXPIRE, 
        EXPIREAT, 
        TTL, 
        SELECT, 
        FLUSHALL, 
        GETSET, 
        MGET, 
        SETNX, 
        SETEX, 
        MSET, 
        MSETNX, 
        DECRBY, 
        DECR, 
        INCRBY, 
        INCR, 
        APPEND, 
        SUBSTR, 
        HSET, 
        HGET, 
        HSETNX, 
        HMSET, 
        HMGET, 
        HINCRBY, 
        HEXISTS, 
        HDEL, 
        HLEN, 
        HKEYS, 
        HVALS, 
        HGETALL, 
        HRANDFIELD, 
        HINCRBYFLOAT, 
        HSTRLEN, 
        MIGRATE, 
        RPUSH, 
        LPUSH, 
        LLEN, 
        LRANGE, 
        LTRIM, 
        LINDEX, 
        LSET, 
        LREM, 
        LPOP, 
        RPOP, 
        BLPOP, 
        BRPOP, 
        LINSERT, 
        LPOS, 
        RPOPLPUSH, 
        BRPOPLPUSH, 
        BLMOVE, 
        LMOVE, 
        SADD, 
        SMEMBERS, 
        SREM, 
        SPOP, 
        SMOVE, 
        SCARD, 
        SRANDMEMBER, 
        SINTER, 
        SINTERSTORE, 
        SUNION, 
        SUNIONSTORE, 
        SDIFF, 
        SDIFFSTORE, 
        SISMEMBER, 
        SMISMEMBER, 
        SINTERCARD, 
        MULTI, 
        DISCARD, 
        EXEC, 
        WATCH, 
        UNWATCH, 
        SORT, 
        SORT_RO, 
        AUTH, 
        INFO, 
        SHUTDOWN, 
        MONITOR, 
        CONFIG, 
        LCS, 
        SUBSCRIBE, 
        PUBLISH, 
        UNSUBSCRIBE, 
        PSUBSCRIBE, 
        PUNSUBSCRIBE, 
        PUBSUB, 
        STRLEN, 
        LPUSHX, 
        RPUSHX, 
        ECHO, 
        ZADD, 
        ZDIFF, 
        ZDIFFSTORE, 
        ZRANGE, 
        ZREM, 
        ZINCRBY, 
        ZRANK, 
        ZREVRANK, 
        ZREVRANGE, 
        ZRANDMEMBER, 
        ZCARD, 
        ZSCORE, 
        ZPOPMAX, 
        ZPOPMIN, 
        ZCOUNT, 
        ZUNION, 
        ZUNIONSTORE, 
        ZINTER, 
        ZINTERSTORE, 
        ZRANGEBYSCORE, 
        ZREVRANGEBYSCORE, 
        ZREMRANGEBYRANK, 
        ZREMRANGEBYSCORE, 
        ZLEXCOUNT, 
        ZRANGEBYLEX, 
        ZREVRANGEBYLEX, 
        ZREMRANGEBYLEX, 
        ZMSCORE, 
        ZRANGESTORE, 
        ZINTERCARD, 
        SAVE, 
        BGSAVE, 
        BGREWRITEAOF, 
        LASTSAVE, 
        PERSIST, 
        SETBIT, 
        GETBIT, 
        BITPOS, 
        SETRANGE, 
        GETRANGE, 
        EVAL, 
        EVALSHA, 
        SCRIPT, 
        SLOWLOG, 
        OBJECT, 
        BITCOUNT, 
        BITOP, 
        SENTINEL, 
        DUMP, 
        RESTORE, 
        PEXPIRE, 
        PEXPIREAT, 
        PTTL, 
        INCRBYFLOAT, 
        PSETEX, 
        CLIENT, 
        TIME, 
        SCAN, 
        HSCAN, 
        SSCAN, 
        ZSCAN, 
        WAIT, 
        CLUSTER, 
        ASKING, 
        READONLY, 
        READWRITE, 
        SLAVEOF, 
        REPLICAOF, 
        COPY, 
        PFADD, 
        PFCOUNT, 
        PFMERGE, 
        MODULE, 
        ACL, 
        GEOADD, 
        GEODIST, 
        GEOHASH, 
        GEOPOS, 
        GEORADIUS, 
        GEORADIUS_RO, 
        GEORADIUSBYMEMBER, 
        GEORADIUSBYMEMBER_RO, 
        BITFIELD, 
        TOUCH, 
        SWAPDB, 
        MEMORY, 
        BZPOPMIN, 
        BZPOPMAX, 
        XADD, 
        XLEN, 
        XDEL, 
        XTRIM, 
        XRANGE, 
        XREVRANGE, 
        XREAD, 
        XACK, 
        XGROUP, 
        XREADGROUP, 
        XPENDING, 
        XCLAIM, 
        XAUTOCLAIM, 
        XINFO, 
        BITFIELD_RO, 
        ROLE, 
        FAILOVER, 
        GEOSEARCH, 
        GEOSEARCHSTORE, 
        EVAL_RO, 
        EVALSHA_RO, 
        LOLWUT, 
        EXPIRETIME, 
        PEXPIRETIME, 
        FUNCTION, 
        FCALL, 
        FCALL_RO, 
        LMPOP, 
        BLMPOP, 
        ZMPOP, 
        BZMPOP, 
        COMMAND, 
        @Deprecated
        STRALGO;
        
        private final byte[] raw;
        
        private Command() {
            this.raw = SafeEncoder.encode(this.name());
        }
        
        @Override
        public byte[] getRaw() {
            return this.raw;
        }
    }
    
    public enum Keyword implements Rawable
    {
        AGGREGATE, 
        ALPHA, 
        BY, 
        GET, 
        LIMIT, 
        NO, 
        NOSORT, 
        ONE, 
        SET, 
        STORE, 
        WEIGHTS, 
        WITHSCORES, 
        RESETSTAT, 
        REWRITE, 
        RESET, 
        FLUSH, 
        EXISTS, 
        LOAD, 
        LEN, 
        HELP, 
        SCHEDULE, 
        MATCH, 
        COUNT, 
        TYPE, 
        KEYS, 
        REFCOUNT, 
        ENCODING, 
        IDLETIME, 
        FREQ, 
        REPLACE, 
        GETNAME, 
        SETNAME, 
        LIST, 
        ID, 
        KILL, 
        PAUSE, 
        UNBLOCK, 
        STREAMS, 
        CREATE, 
        MKSTREAM, 
        SETID, 
        DESTROY, 
        DELCONSUMER, 
        MAXLEN, 
        GROUP, 
        IDLE, 
        TIME, 
        BLOCK, 
        NOACK, 
        RETRYCOUNT, 
        STREAM, 
        GROUPS, 
        CONSUMERS, 
        JUSTID, 
        WITHVALUES, 
        NOMKSTREAM, 
        MINID, 
        CREATECONSUMER, 
        SETUSER, 
        GETUSER, 
        DELUSER, 
        WHOAMI, 
        USERS, 
        CAT, 
        GENPASS, 
        LOG, 
        SAVE, 
        DRYRUN, 
        COPY, 
        AUTH, 
        AUTH2, 
        NX, 
        XX, 
        EX, 
        PX, 
        EXAT, 
        PXAT, 
        CH, 
        ABSTTL, 
        KEEPTTL, 
        INCR, 
        INFO, 
        CHANNELS, 
        NUMPAT, 
        NUMSUB, 
        NOW, 
        REV, 
        WITHCOORD, 
        WITHDIST, 
        WITHHASH, 
        ANY, 
        FROMMEMBER, 
        FROMLONLAT, 
        BYRADIUS, 
        BYBOX, 
        BYLEX, 
        BYSCORE, 
        STOREDIST, 
        TO, 
        FORCE, 
        TIMEOUT, 
        DB, 
        UNLOAD, 
        ABORT, 
        IDX, 
        MINMATCHLEN, 
        WITHMATCHLEN, 
        FULL, 
        DELETE, 
        LIBRARYNAME, 
        WITHCODE, 
        DESCRIPTION, 
        GETKEYS, 
        GETKEYSANDFLAGS, 
        DOCS, 
        FILTERBY, 
        DUMP, 
        MODULE, 
        ACLCAT, 
        PATTERN, 
        DOCTOR, 
        USAGE, 
        SAMPLES, 
        PURGE, 
        STATS, 
        @Deprecated
        ASC, 
        @Deprecated
        DESC, 
        @Deprecated
        LCS, 
        @Deprecated
        STRINGS;
        
        private final byte[] raw;
        
        private Keyword() {
            this.raw = SafeEncoder.encode(this.name());
        }
        
        @Override
        public byte[] getRaw() {
            return this.raw;
        }
    }
    
    public enum SentinelKeyword implements Rawable
    {
        MYID, 
        MASTERS, 
        MASTER, 
        SENTINELS, 
        SLAVES, 
        REPLICAS, 
        RESET, 
        FAILOVER, 
        REMOVE, 
        SET, 
        MONITOR, 
        GET_MASTER_ADDR_BY_NAME("GET-MASTER-ADDR-BY-NAME");
        
        private final byte[] raw;
        
        private SentinelKeyword() {
            this.raw = SafeEncoder.encode(this.name());
        }
        
        private SentinelKeyword(final String str) {
            this.raw = SafeEncoder.encode(str);
        }
        
        @Override
        public byte[] getRaw() {
            return this.raw;
        }
    }
    
    public enum ResponseKeyword implements Rawable
    {
        SUBSCRIBE, 
        PSUBSCRIBE, 
        UNSUBSCRIBE, 
        PUNSUBSCRIBE, 
        MESSAGE, 
        PMESSAGE, 
        PONG;
        
        private final byte[] raw;
        
        private ResponseKeyword() {
            this.raw = SafeEncoder.encode(this.name().toLowerCase(Locale.ENGLISH));
        }
        
        @Override
        public byte[] getRaw() {
            return this.raw;
        }
    }
    
    public enum ClusterKeyword implements Rawable
    {
        MEET, 
        RESET, 
        INFO, 
        FAILOVER, 
        SLOTS, 
        NODES, 
        REPLICAS, 
        SLAVES, 
        MYID, 
        ADDSLOTS, 
        DELSLOTS, 
        GETKEYSINSLOT, 
        SETSLOT, 
        NODE, 
        MIGRATING, 
        IMPORTING, 
        STABLE, 
        FORGET, 
        FLUSHSLOTS, 
        KEYSLOT, 
        COUNTKEYSINSLOT, 
        SAVECONFIG, 
        REPLICATE, 
        LINKS, 
        ADDSLOTSRANGE, 
        DELSLOTSRANGE, 
        BUMPEPOCH;
        
        private final byte[] raw;
        
        private ClusterKeyword() {
            this.raw = SafeEncoder.encode(this.name());
        }
        
        @Override
        public byte[] getRaw() {
            return this.raw;
        }
    }
}
