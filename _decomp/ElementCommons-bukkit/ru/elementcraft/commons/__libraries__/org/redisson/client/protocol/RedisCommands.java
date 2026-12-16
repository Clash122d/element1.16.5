// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.IndexInfoDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.CompositeCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.JsonTypeConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.StringListListReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.StringToListConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.SlotsDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListResultReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.StringMapDataDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.TimeObjectDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.TimeLongObjectDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ClusterNodesDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubStatusDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.BooleanNumberReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.PendingEntryDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.PendingResultDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.StreamIdConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.AutoClaimMapReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.AutoClaimDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.FastAutoClaimDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.StreamConsumerInfoDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.StreamGroupInfoDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.StreamResultDecoderV2;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.StreamResultDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.StreamObjectMapReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.StreamIdDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectMapReplayDecoder2;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.EmptySetConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MapMergeDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.EmptyMapConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MapScanResultReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.StringListReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.InstantReplyConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.StringMapReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MapKeyDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectMapReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectMapEntryReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.BooleanNullReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.StringDataDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MapValueDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.BooleanNullSafeReplayConvertor;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.redisson.api.FunctionLibrary;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.FunctionStats;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.TrueReplayConvertor;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ScoredSortedSetPolledObjectDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListObjectDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.EmptyListConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListScanResultReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.DoubleNullSafeReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ScoredEntryScanDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ScoredSortedSetScanDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ScoredSortedSetScanReplayDecoder;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.DoubleCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.CodecDecoder;
import java.util.Iterator;
import java.util.Collections;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectFirstScoreReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListMultiDecoder2;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ScoredSortedSetReplayDecoderV2;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ScoredSortedSetReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.RankedEntryDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.BooleanNotNullReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.BooleanAmountReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectSetReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ScoredSortedSetRandomMapDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.BitsSizeReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ArrayBooleanDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.VoidReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.ShortReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.ByteReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.LongReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListFirstObjectDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.TypeConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.IntegerReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.Long2MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectListReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.DoubleReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.BooleanReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.IndexInfo;
import ru.elementcraft.commons.__libraries__.org.redisson.api.JsonType;
import ru.elementcraft.commons.__libraries__.org.redisson.cluster.ClusterNodeInfo;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectEncoding;
import ru.elementcraft.commons.__libraries__.org.redisson.api.FastAutoClaimResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamInfo;
import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MapScanResult;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.redisson.api.Entry;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListScanResult;
import java.util.Set;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RType;
import java.util.List;

public interface RedisCommands
{
    public static final RedisStrictCommand<Void> DEBUG = new RedisStrictCommand<Void>("DEBUG");
    public static final RedisStrictCommand<Long> GEOADD = new RedisStrictCommand<Long>("GEOADD");
    public static final RedisStrictCommand<Boolean> GEOADD_BOOLEAN = new RedisStrictCommand<Boolean>("GEOADD", new BooleanReplayConvertor());
    public static final RedisCommand<Double> GEODIST = new RedisCommand<Double>("GEODIST", new DoubleReplayConvertor());
    public static final RedisCommand<List<Object>> GEORADIUS_RO = new RedisCommand<List<Object>>("GEORADIUS_RO", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<List<Object>> GEORADIUSBYMEMBER_RO = new RedisCommand<List<Object>>("GEORADIUSBYMEMBER_RO", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<List<Object>> GEOSEARCH = new RedisCommand<List<Object>>("GEOSEARCH", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<Object> GEORADIUS_STORE = new RedisCommand<Object>("GEORADIUS", new Long2MultiDecoder());
    public static final RedisCommand<Object> GEORADIUSBYMEMBER_STORE = new RedisCommand<Object>("GEORADIUSBYMEMBER", new Long2MultiDecoder());
    public static final RedisCommand<Object> GEOSEARCHSTORE_STORE = new RedisCommand<Object>("GEOSEARCHSTORE", new Long2MultiDecoder());
    public static final RedisStrictCommand<Integer> KEYSLOT = new RedisStrictCommand<Integer>("CLUSTER", "KEYSLOT", new IntegerReplayConvertor());
    public static final RedisStrictCommand<RType> TYPE = new RedisStrictCommand<RType>("TYPE", new TypeConvertor());
    public static final RedisStrictCommand<Object> BITFIELD_LONG = new RedisStrictCommand<Object>("BITFIELD", null, new ListFirstObjectDecoder(), new LongReplayConvertor());
    public static final RedisStrictCommand<Object> BITFIELD_INT = new RedisStrictCommand<Object>("BITFIELD", null, new ListFirstObjectDecoder(), new IntegerReplayConvertor(0));
    public static final RedisStrictCommand<Object> BITFIELD_BYTE = new RedisStrictCommand<Object>("BITFIELD", null, new ListFirstObjectDecoder(), new ByteReplayConvertor());
    public static final RedisStrictCommand<Object> BITFIELD_SHORT = new RedisStrictCommand<Object>("BITFIELD", null, new ListFirstObjectDecoder(), new ShortReplayConvertor());
    public static final RedisStrictCommand<Void> BITFIELD_VOID = new RedisStrictCommand<Void>("BITFIELD", new VoidReplayConvertor());
    public static final RedisStrictCommand<boolean[]> BITFIELD_BOOLEANS = new RedisStrictCommand<boolean[]>("BITFIELD", null, new ArrayBooleanDecoder(), new BooleanReplayConvertor());
    public static final RedisStrictCommand<Boolean> GETBIT = new RedisStrictCommand<Boolean>("GETBIT", new BooleanReplayConvertor());
    public static final RedisStrictCommand<Long> BITS_SIZE = new RedisStrictCommand<Long>("STRLEN", new BitsSizeReplayConvertor());
    public static final RedisStrictCommand<Long> STRLEN = new RedisStrictCommand<Long>("STRLEN");
    public static final RedisStrictCommand<Long> BITCOUNT = new RedisStrictCommand<Long>("BITCOUNT");
    public static final RedisStrictCommand<Integer> BITPOS = new RedisStrictCommand<Integer>("BITPOS", new IntegerReplayConvertor());
    public static final RedisStrictCommand<Void> SETBIT_VOID = new RedisStrictCommand<Void>("SETBIT", new VoidReplayConvertor());
    public static final RedisStrictCommand<Boolean> SETBIT = new RedisStrictCommand<Boolean>("SETBIT", new BooleanReplayConvertor());
    public static final RedisStrictCommand<Void> BITOP = new RedisStrictCommand<Void>("BITOP", new VoidReplayConvertor());
    public static final RedisStrictCommand<Integer> WAIT = new RedisStrictCommand<Integer>("WAIT", new IntegerReplayConvertor());
    public static final RedisCommand<List<Integer>> WAITAOF = new RedisCommand<List<Integer>>("WAITAOF", new ObjectListReplayDecoder<Integer>(), (Convertor<List<Integer>>)new IntegerReplayConvertor());
    public static final RedisStrictCommand<Void> CLIENT_REPLY = new RedisStrictCommand<Void>("CLIENT", "REPLY", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> ASKING = new RedisStrictCommand<Void>("ASKING", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> READONLY = new RedisStrictCommand<Void>("READONLY", new VoidReplayConvertor());
    public static final RedisCommand<Map<Object, Object>> ZRANDMEMBER_ENTRIES = new RedisCommand<Map<Object, Object>>("ZRANDMEMBER", new ScoredSortedSetRandomMapDecoder());
    public static final RedisCommand<Set<Object>> ZRANDMEMBER = new RedisCommand<Set<Object>>("ZRANDMEMBER", new ObjectSetReplayDecoder<Object>());
    public static final RedisCommand<Object> ZRANDMEMBER_SINGLE = new RedisCommand<Object>("ZRANDMEMBER");
    public static final RedisStrictCommand<List<Object>> ZDIFF = new RedisStrictCommand<List<Object>>("ZDIFF", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<List<Object>> ZUNION = new RedisCommand<List<Object>>("ZUNION", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<List<Object>> ZINTER = new RedisCommand<List<Object>>("ZINTER", new ObjectListReplayDecoder<Object>());
    public static final RedisStrictCommand<Integer> ZINTERCARD_INT = new RedisStrictCommand<Integer>("ZINTERCARD", new IntegerReplayConvertor());
    public static final RedisStrictCommand<Integer> ZDIFFSTORE_INT = new RedisStrictCommand<Integer>("ZDIFFSTORE", new IntegerReplayConvertor());
    public static final RedisStrictCommand<Integer> ZUNIONSTORE_INT = new RedisStrictCommand<Integer>("ZUNIONSTORE", new IntegerReplayConvertor());
    public static final RedisStrictCommand<Integer> ZINTERSTORE_INT = new RedisStrictCommand<Integer>("ZINTERSTORE", new IntegerReplayConvertor());
    public static final RedisCommand<Boolean> ZADD_BOOL = new RedisCommand<Boolean>("ZADD", new BooleanAmountReplayConvertor());
    public static final RedisCommand<Boolean> ZADD_NX_BOOL = new RedisCommand<Boolean>("ZADD", new BooleanAmountReplayConvertor());
    public static final RedisCommand<Boolean> ZADD_BOOL_RAW = new RedisCommand<Boolean>("ZADD", new BooleanAmountReplayConvertor());
    public static final RedisCommand<Boolean> ZADD_RAW = new RedisCommand<Boolean>("ZADD");
    public static final RedisStrictCommand<Integer> ZADD_INT = new RedisStrictCommand<Integer>("ZADD", new IntegerReplayConvertor());
    public static final RedisCommand<Long> ZADD = new RedisCommand<Long>("ZADD");
    public static final RedisStrictCommand<Integer> ZREM_INT = new RedisStrictCommand<Integer>("ZREM", new IntegerReplayConvertor());
    public static final RedisStrictCommand<Long> ZREM_LONG = new RedisStrictCommand<Long>("ZREM");
    public static final RedisCommand<Boolean> ZREM = new RedisCommand<Boolean>("ZREM", new BooleanAmountReplayConvertor());
    public static final RedisStrictCommand<Integer> ZCARD_INT = new RedisStrictCommand<Integer>("ZCARD", new IntegerReplayConvertor());
    public static final RedisStrictCommand<Long> ZCARD = new RedisStrictCommand<Long>("ZCARD");
    public static final RedisStrictCommand<Integer> ZCOUNT = new RedisStrictCommand<Integer>("ZCOUNT", new IntegerReplayConvertor());
    public static final RedisStrictCommand<Integer> ZLEXCOUNT = new RedisStrictCommand<Integer>("ZLEXCOUNT", new IntegerReplayConvertor());
    public static final RedisCommand<Boolean> ZSCORE_CONTAINS = new RedisCommand<Boolean>("ZSCORE", new BooleanNotNullReplayConvertor());
    public static final RedisStrictCommand<Double> ZSCORE = new RedisStrictCommand<Double>("ZSCORE", new DoubleReplayConvertor());
    public static final RedisStrictCommand<Long> ZRANK = new RedisStrictCommand<Long>("ZRANK");
    public static final RedisCommand<Integer> ZRANK_INT = new RedisCommand<Integer>("ZRANK", new IntegerReplayConvertor());
    public static final RedisCommand<RankedEntry<?>> ZRANK_ENTRY = new RedisCommand<RankedEntry<?>>("ZRANK", new RankedEntryDecoder());
    public static final RedisStrictCommand<Long> ZREVRANK = new RedisStrictCommand<Long>("ZREVRANK");
    public static final RedisCommand<Integer> ZREVRANK_INT = new RedisCommand<Integer>("ZREVRANK", new IntegerReplayConvertor());
    public static final RedisCommand<RankedEntry<?>> ZREVRANK_ENTRY = new RedisCommand<RankedEntry<?>>("ZREVRANK", new RankedEntryDecoder());
    public static final RedisCommand<Object> ZRANGE_SINGLE = new RedisCommand<Object>("ZRANGE", new ListFirstObjectDecoder());
    public static final RedisCommand<Object> ZRANGE_SINGLE_ENTRY = new RedisCommand<Object>("ZRANGE", new ListFirstObjectDecoder((MultiDecoder<Object>)new ScoredSortedSetReplayDecoder()));
    public static final RedisCommand<Object> ZRANGE_SINGLE_ENTRY_V2 = new RedisCommand<Object>("ZRANGE", new ListMultiDecoder2<Object>((MultiDecoder<?>[])new MultiDecoder[] { new ListFirstObjectDecoder(), new ScoredSortedSetReplayDecoderV2() }));
    public static final RedisStrictCommand<Double> ZRANGE_SINGLE_SCORE = new RedisStrictCommand<Double>("ZRANGE", new ObjectFirstScoreReplayDecoder());
    public static final RedisCommand<List<Object>> ZRANGE = new RedisCommand<List<Object>>("ZRANGE", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<Integer> ZRANGESTORE = new RedisCommand<Integer>("ZRANGESTORE", new IntegerReplayConvertor());
    public static final RedisCommand<List<Object>> ZPOPMIN = new RedisCommand<List<Object>>("ZPOPMIN", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<List<Object>> ZPOPMAX = new RedisCommand<List<Object>>("ZPOPMAX", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<List<ScoredEntry>> BZMPOP_ENTRIES = new RedisCommand<List<ScoredEntry>>("BZMPOP", (MultiDecoder<List<ScoredEntry>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ObjectDecoder() {
            @Override
            public Object decode(final List parts, final State state) {
                final int i = 0;
                if (i < parts.size()) {
                    final List<List<Object>> entries = parts.get(i + 1);
                    final List<ScoredEntry> map = new ArrayList<ScoredEntry>();
                    for (final List<Object> entry : entries) {
                        map.add(new ScoredEntry(entry.get(1), entry.get(0)));
                    }
                    return map;
                }
                return Collections.emptyList();
            }
        }, new CodecDecoder(), new CodecDecoder() {
            @Override
            public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
                if ((paramNum + 1) % 2 == 0) {
                    return DoubleCodec.INSTANCE.getValueDecoder();
                }
                return codec.getValueDecoder();
            }
        } }));
    public static final RedisCommand<Map<String, Map<Object, Double>>> ZMPOP = new RedisCommand<Map<String, Map<Object, Double>>>("ZMPOP", (MultiDecoder<Map<String, Map<Object, Double>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ObjectDecoder() {
            @Override
            public Object decode(final List parts, final State state) {
                final Map<String, Map<Object, Object>> result = new HashMap<String, Map<Object, Object>>();
                for (int i = 0; i < parts.size(); i += 2) {
                    final List<List<Object>> entries = parts.get(i + 1);
                    final Map<Object, Object> map = new HashMap<Object, Object>(entries.size());
                    for (final List<Object> entry : entries) {
                        map.put(entry.get(0), entry.get(1));
                    }
                    result.put(parts.get(i), map);
                }
                return result;
            }
        }, new CodecDecoder(), new CodecDecoder() {
            @Override
            public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
                if ((paramNum + 1) % 2 == 0) {
                    return DoubleCodec.INSTANCE.getValueDecoder();
                }
                return codec.getValueDecoder();
            }
        } }));
    public static final RedisCommand<List<Object>> ZMPOP_VALUES = new RedisCommand<List<Object>>("ZMPOP", (MultiDecoder<List<Object>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ObjectDecoder() {
            @Override
            public Object decode(final List parts, final State state) {
                if (parts.isEmpty()) {
                    return parts;
                }
                return parts.get(1);
            }
        }, new CodecDecoder(), new ListFirstObjectDecoder() {
            @Override
            public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
                if ((paramNum + 1) % 2 == 0) {
                    return DoubleCodec.INSTANCE.getValueDecoder();
                }
                return codec.getValueDecoder();
            }
        } }));
    public static final RedisStrictCommand<Integer> ZREMRANGEBYRANK = new RedisStrictCommand<Integer>("ZREMRANGEBYRANK", new IntegerReplayConvertor());
    public static final RedisStrictCommand<Integer> ZREMRANGEBYSCORE = new RedisStrictCommand<Integer>("ZREMRANGEBYSCORE", new IntegerReplayConvertor());
    public static final RedisStrictCommand<Integer> ZREMRANGEBYLEX = new RedisStrictCommand<Integer>("ZREMRANGEBYLEX", new IntegerReplayConvertor());
    public static final RedisCommand<List<Object>> ZRANGEBYLEX = new RedisCommand<List<Object>>("ZRANGEBYLEX", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<List<Object>> ZREVRANGEBYLEX = new RedisCommand<List<Object>>("ZREVRANGEBYLEX", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<Set<Object>> ZRANGEBYSCORE = new RedisCommand<Set<Object>>("ZRANGEBYSCORE", new ObjectSetReplayDecoder<Object>());
    public static final RedisCommand<List<Object>> ZRANGEBYSCORE_LIST = new RedisCommand<List<Object>>("ZRANGEBYSCORE", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<List<Object>> ZREVRANGE = new RedisCommand<List<Object>>("ZREVRANGE", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<Set<Object>> ZREVRANGEBYSCORE = new RedisCommand<Set<Object>>("ZREVRANGEBYSCORE", new ObjectSetReplayDecoder<Object>());
    public static final RedisCommand<List<ScoredEntry<Object>>> ZREVRANGE_ENTRY = new RedisCommand<List<ScoredEntry<Object>>>("ZREVRANGE", new ScoredSortedSetReplayDecoder<Object>());
    public static final RedisCommand<List<ScoredEntry<Object>>> ZREVRANGE_ENTRY_V2 = new RedisCommand<List<ScoredEntry<Object>>>("ZREVRANGE", (MultiDecoder<List<ScoredEntry<Object>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new CodecDecoder(), new ScoredSortedSetReplayDecoderV2() }));
    public static final RedisCommand<List<ScoredEntry<Object>>> ZREVRANGEBYSCORE_ENTRY = new RedisCommand<List<ScoredEntry<Object>>>("ZREVRANGEBYSCORE", new ScoredSortedSetReplayDecoder<Object>());
    public static final RedisCommand<List<ScoredEntry<Object>>> ZREVRANGEBYSCORE_ENTRY_V2 = new RedisCommand<List<ScoredEntry<Object>>>("ZREVRANGEBYSCORE", (MultiDecoder<List<ScoredEntry<Object>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new CodecDecoder(), new ScoredSortedSetReplayDecoderV2() }));
    public static final RedisCommand<List<ScoredEntry<Object>>> ZRANGE_ENTRY = new RedisCommand<List<ScoredEntry<Object>>>("ZRANGE", new ScoredSortedSetReplayDecoder<Object>());
    public static final RedisCommand<List<ScoredEntry<Object>>> ZRANGE_ENTRY_V2 = new RedisCommand<List<ScoredEntry<Object>>>("ZRANGE", (MultiDecoder<List<ScoredEntry<Object>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new CodecDecoder(), new ScoredSortedSetReplayDecoderV2() }));
    public static final RedisCommand<List<ScoredEntry<Object>>> ZRANGEBYSCORE_ENTRY = new RedisCommand<List<ScoredEntry<Object>>>("ZRANGEBYSCORE", new ScoredSortedSetReplayDecoder<Object>());
    public static final RedisCommand<List<ScoredEntry<Object>>> ZRANGEBYSCORE_ENTRY_V2 = new RedisCommand<List<ScoredEntry<Object>>>("ZRANGEBYSCORE", (MultiDecoder<List<ScoredEntry<Object>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new CodecDecoder(), new ScoredSortedSetReplayDecoderV2() }));
    public static final RedisCommand<ListScanResult<Object>> ZSCAN = new RedisCommand<ListScanResult<Object>>("ZSCAN", (MultiDecoder<ListScanResult<Object>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ScoredSortedSetScanReplayDecoder(), new ScoredSortedSetScanDecoder() }));
    public static final RedisCommand<ListScanResult<Object>> ZSCAN_ENTRY = new RedisCommand<ListScanResult<Object>>("ZSCAN", (MultiDecoder<ListScanResult<Object>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ScoredEntryScanDecoder(), new ScoredSortedSetScanDecoder() }));
    public static final RedisStrictCommand<Double> ZINCRBY = new RedisStrictCommand<Double>("ZINCRBY", new DoubleNullSafeReplayConvertor());
    public static final RedisCommand<ListScanResult<String>> SCAN = new RedisCommand<ListScanResult<String>>("SCAN", (MultiDecoder<ListScanResult<String>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ListScanResultReplayDecoder(), new ObjectListReplayDecoder() }));
    public static final RedisStrictCommand<String> RANDOM_KEY = new RedisStrictCommand<String>("RANDOMKEY");
    public static final RedisCommand<String> PING = new RedisCommand<String>("PING");
    public static final RedisStrictCommand<Boolean> PING_BOOL = new RedisStrictCommand<Boolean>("PING", new BooleanNotNullReplayConvertor());
    public static final RedisStrictCommand<Void> SHUTDOWN = new RedisStrictCommand<Void>("SHUTDOWN", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> UNWATCH = new RedisStrictCommand<Void>("UNWATCH", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> WATCH = new RedisStrictCommand<Void>("WATCH", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> MULTI = new RedisStrictCommand<Void>("MULTI", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> DISCARD = new RedisStrictCommand<Void>("DISCARD", new VoidReplayConvertor());
    public static final RedisCommand<List<Object>> EXEC = new RedisCommand<List<Object>>("EXEC", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<Boolean> SADD_BOOL = new RedisCommand<Boolean>("SADD", new BooleanAmountReplayConvertor());
    public static final RedisCommand<Integer> SADD = new RedisCommand<Integer>("SADD", new IntegerReplayConvertor());
    public static final RedisCommand<Set<Object>> SPOP = new RedisCommand<Set<Object>>("SPOP", new ObjectSetReplayDecoder<Object>());
    public static final RedisCommand<Object> SPOP_SINGLE = new RedisCommand<Object>("SPOP");
    public static final RedisCommand<Boolean> SADD_SINGLE = new RedisCommand<Boolean>("SADD", new BooleanReplayConvertor());
    public static final RedisCommand<Integer> SREM = new RedisCommand<Integer>("SREM", new IntegerReplayConvertor());
    public static final RedisCommand<Boolean> SREM_SINGLE = new RedisCommand<Boolean>("SREM", new BooleanAmountReplayConvertor());
    public static final RedisCommand<Boolean> SMOVE = new RedisCommand<Boolean>("SMOVE", new BooleanReplayConvertor());
    public static final RedisCommand<Set<Object>> SMEMBERS = new RedisCommand<Set<Object>>("SMEMBERS", new ObjectSetReplayDecoder<Object>());
    public static final RedisCommand<Set<Object>> SRANDMEMBER = new RedisCommand<Set<Object>>("SRANDMEMBER", new ObjectSetReplayDecoder<Object>());
    public static final RedisCommand<Object> SRANDMEMBER_SINGLE = new RedisCommand<Object>("SRANDMEMBER");
    public static final RedisCommand<ListScanResult<Object>> SSCAN = new RedisCommand<ListScanResult<Object>>("SSCAN", (MultiDecoder<ListScanResult<Object>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ListScanResultReplayDecoder(), new ObjectListReplayDecoder() }));
    public static final RedisCommand<ListScanResult<Object>> EVAL_SCAN = new RedisCommand<ListScanResult<Object>>("EVAL", (MultiDecoder<ListScanResult<Object>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ListScanResultReplayDecoder(), new ObjectListReplayDecoder() }));
    public static final RedisCommand<Boolean> SISMEMBER = new RedisCommand<Boolean>("SISMEMBER", new BooleanReplayConvertor());
    public static final RedisStrictCommand<Integer> SCARD_INT = new RedisStrictCommand<Integer>("SCARD", new IntegerReplayConvertor());
    public static final RedisStrictCommand<Integer> SINTERCARD_INT = new RedisStrictCommand<Integer>("SINTERCARD", new IntegerReplayConvertor());
    public static final RedisStrictCommand<Long> SCARD = new RedisStrictCommand<Long>("SCARD");
    public static final RedisStrictCommand<Integer> SUNIONSTORE_INT = new RedisStrictCommand<Integer>("SUNIONSTORE", new IntegerReplayConvertor());
    public static final RedisStrictCommand<Integer> SDIFFSTORE_INT = new RedisStrictCommand<Integer>("SDIFFSTORE", new IntegerReplayConvertor());
    public static final RedisStrictCommand<Integer> SINTERSTORE_INT = new RedisStrictCommand<Integer>("SINTERSTORE", new IntegerReplayConvertor());
    public static final RedisStrictCommand<Long> SUNIONSTORE = new RedisStrictCommand<Long>("SUNIONSTORE");
    public static final RedisStrictCommand<Long> SINTERSTORE = new RedisStrictCommand<Long>("SINTERSTORE");
    public static final RedisStrictCommand<Long> SDIFFSTORE = new RedisStrictCommand<Long>("SDIFFSTORE");
    public static final RedisCommand<Set<Object>> SUNION = new RedisCommand<Set<Object>>("SUNION", new ObjectSetReplayDecoder<Object>());
    public static final RedisCommand<Set<Object>> SDIFF = new RedisCommand<Set<Object>>("SDIFF", new ObjectSetReplayDecoder<Object>());
    public static final RedisCommand<Set<Object>> SINTER = new RedisCommand<Set<Object>>("SINTER", new ObjectSetReplayDecoder<Object>());
    public static final RedisCommand<List<Long>> SMISMEMBER = new RedisCommand<List<Long>>("SMISMEMBER", new ObjectListReplayDecoder<Long>());
    public static final RedisStrictCommand<Long> LPOS = new RedisStrictCommand<Long>("LPOS");
    public static final RedisCommand<Void> LSET = new RedisCommand<Void>("LSET", new VoidReplayConvertor());
    public static final RedisCommand<Object> LPOP = new RedisCommand<Object>("LPOP");
    public static final RedisCommand<List<Object>> LPOP_LIST = new RedisCommand<List<Object>>("LPOP", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<Boolean> LREM = new RedisCommand<Boolean>("LREM", new BooleanAmountReplayConvertor());
    public static final RedisCommand<Object> LINDEX = new RedisCommand<Object>("LINDEX");
    public static final RedisCommand<Object> LMOVE = new RedisCommand<Object>("LMOVE");
    public static final RedisCommand<Integer> LINSERT_INT = new RedisCommand<Integer>("LINSERT", new IntegerReplayConvertor());
    public static final RedisStrictCommand<Integer> LLEN_INT = new RedisStrictCommand<Integer>("LLEN", new IntegerReplayConvertor());
    public static final RedisStrictCommand<Void> LTRIM = new RedisStrictCommand<Void>("LTRIM", new VoidReplayConvertor());
    public static final RedisStrictCommand<Boolean> PEXPIRE = new RedisStrictCommand<Boolean>("PEXPIRE", new BooleanReplayConvertor());
    public static final RedisStrictCommand<Boolean> PEXPIREAT = new RedisStrictCommand<Boolean>("PEXPIREAT", new BooleanReplayConvertor());
    public static final RedisStrictCommand<Boolean> PERSIST = new RedisStrictCommand<Boolean>("PERSIST", new BooleanReplayConvertor());
    public static final RedisStrictCommand<Long> PTTL = new RedisStrictCommand<Long>("PTTL");
    public static final RedisStrictCommand<Long> PEXPIRETIME = new RedisStrictCommand<Long>("PEXPIRETIME");
    public static final RedisCommand<Object> RPOPLPUSH = new RedisCommand<Object>("RPOPLPUSH");
    public static final RedisCommand<Object> BRPOPLPUSH = new RedisCommand<Object>("BRPOPLPUSH", new CodecDecoder() {
        @Override
        public Object decode(final List<Object> parts, final State state) {
            if (parts.isEmpty()) {
                return null;
            }
            return super.decode(parts, state);
        }
    });
    public static final RedisCommand<List<Object>> BLPOP = new RedisCommand<List<Object>>("BLPOP", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<List<Object>> BRPOP = new RedisCommand<List<Object>>("BRPOP", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<Map<String, Map<Object, Double>>> BZMPOP = new RedisCommand<Map<String, Map<Object, Double>>>("BZMPOP", RedisCommands.ZMPOP.getReplayMultiDecoder());
    public static final RedisCommand<List<Object>> BZMPOP_SINGLE_LIST = new RedisCommand<List<Object>>("BZMPOP", RedisCommands.ZMPOP_VALUES.getReplayMultiDecoder(), (Convertor<List<Object>>)new EmptyListConvertor());
    public static final RedisCommand<Object> BLPOP_VALUE = new RedisCommand<Object>("BLPOP", new ListObjectDecoder<Object>(1));
    public static final RedisCommand<Object> BLMOVE = new RedisCommand<Object>("BLMOVE", new ListFirstObjectDecoder());
    public static final RedisCommand<Object> BRPOP_VALUE = new RedisCommand<Object>("BRPOP", new ListObjectDecoder<Object>(1));
    public static final RedisCommand<Object> BZPOPMIN_VALUE = new RedisCommand<Object>("BZPOPMIN", new ScoredSortedSetPolledObjectDecoder());
    public static final RedisCommand<Object> BZPOPMAX_VALUE = new RedisCommand<Object>("BZPOPMAX", new ScoredSortedSetPolledObjectDecoder());
    public static final RedisCommand<Entry<String, Object>> BLPOP_NAME = new RedisCommand<Entry<String, Object>>("BLPOP", new ListObjectDecoder() {
        @Override
        public Object decode(final List parts, final State state) {
            if (parts.isEmpty()) {
                return null;
            }
            return new Entry(parts.get(0), parts.get(1));
        }
    });
    public static final RedisCommand<Entry<String, Object>> BRPOP_NAME = new RedisCommand<Entry<String, Object>>("BRPOP", new ListObjectDecoder() {
        @Override
        public Object decode(final List parts, final State state) {
            if (parts.isEmpty()) {
                return null;
            }
            return new Entry(parts.get(0), parts.get(1));
        }
    });
    public static final RedisCommand<Map<String, List<Object>>> BLMPOP = new RedisCommand<Map<String, List<Object>>>("BLMPOP", (MultiDecoder<Map<String, List<Object>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ObjectDecoder() {
            @Override
            public Object decode(final List parts, final State state) {
                if (parts.isEmpty()) {
                    return null;
                }
                return Collections.singletonMap(parts.get(0), parts.get(1));
            }
        }, new CodecDecoder(), new CodecDecoder() {
            @Override
            public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
                if ((paramNum + 1) % 2 == 0) {
                    return DoubleCodec.INSTANCE.getValueDecoder();
                }
                return codec.getValueDecoder();
            }
        } }));
    public static final Set<String> BLOCKING_COMMAND_NAMES = new HashSet<String>(Arrays.asList(RedisCommands.BRPOPLPUSH.getName(), RedisCommands.BZPOPMIN_VALUE.getName(), RedisCommands.BZPOPMAX_VALUE.getName(), RedisCommands.BLPOP.getName(), RedisCommands.BRPOP.getName(), RedisCommands.BLMOVE.getName(), RedisCommands.BZMPOP_SINGLE_LIST.getName(), RedisCommands.BLMPOP.getName()));
    public static final RedisCommand<Boolean> PFADD = new RedisCommand<Boolean>("PFADD", new BooleanReplayConvertor());
    public static final RedisStrictCommand<Long> PFCOUNT = new RedisStrictCommand<Long>("PFCOUNT");
    public static final RedisStrictCommand<Void> PFMERGE = new RedisStrictCommand<Void>("PFMERGE", new VoidReplayConvertor());
    public static final RedisCommand<List<Object>> SORT_LIST = new RedisCommand<List<Object>>("SORT", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<Set<Object>> SORT_SET = new RedisCommand<Set<Object>>("SORT", new ObjectSetReplayDecoder<Object>());
    public static final RedisCommand<Integer> SORT_TO = new RedisCommand<Integer>("SORT", new IntegerReplayConvertor());
    public static final RedisCommand<Object> RPOP = new RedisCommand<Object>("RPOP");
    public static final RedisCommand<List<Object>> RPOP_LIST = new RedisCommand<List<Object>>("RPOP", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<Integer> LPUSH = new RedisCommand<Integer>("LPUSH", new IntegerReplayConvertor());
    public static final RedisCommand<Integer> LPUSHX = new RedisCommand<Integer>("LPUSHX", new IntegerReplayConvertor());
    public static final RedisCommand<Boolean> LPUSH_BOOLEAN = new RedisCommand<Boolean>("LPUSH", new TrueReplayConvertor());
    public static final RedisStrictCommand<Void> LPUSH_VOID = new RedisStrictCommand<Void>("LPUSH", new VoidReplayConvertor());
    public static final RedisCommand<List<Object>> LRANGE = new RedisCommand<List<Object>>("LRANGE", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<Set<Object>> LRANGE_SET = new RedisCommand<Set<Object>>("LRANGE", new ObjectSetReplayDecoder<Object>());
    public static final RedisCommand<Integer> RPUSH = new RedisCommand<Integer>("RPUSH", new IntegerReplayConvertor());
    public static final RedisCommand<Integer> RPUSHX = new RedisCommand<Integer>("RPUSHX", new IntegerReplayConvertor());
    public static final RedisCommand<Boolean> RPUSH_BOOLEAN = new RedisCommand<Boolean>("RPUSH", new TrueReplayConvertor());
    public static final RedisCommand<Void> RPUSH_VOID = new RedisCommand<Void>("RPUSH", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> FUNCTION_DELETE = new RedisStrictCommand<Void>("FUNCTION", "DELETE", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> FUNCTION_FLUSH = new RedisStrictCommand<Void>("FUNCTION", "FLUSH", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> FUNCTION_KILL = new RedisStrictCommand<Void>("FUNCTION", "KILL", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> FUNCTION_RESTORE = new RedisStrictCommand<Void>("FUNCTION", "RESTORE", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> FUNCTION_LOAD = new RedisStrictCommand<Void>("FUNCTION", "LOAD", new VoidReplayConvertor());
    public static final RedisStrictCommand<Object> FUNCTION_DUMP = new RedisStrictCommand<Object>("FUNCTION", "DUMP");
    public static final RedisStrictCommand<Object> FUNCTION_STATS = new RedisStrictCommand<Object>("FUNCTION", "STATS", new ListMultiDecoder2<Object>((MultiDecoder<?>[])new MultiDecoder[] { new CodecDecoder() {
            @Override
            public Object decode(final List<Object> parts, final State state) {
                final FunctionStats.RunningFunction runningFunction = parts.get(1);
                final Map<String, FunctionStats.Engine> engines = parts.get(3);
                return new FunctionStats(runningFunction, engines);
            }
        }, new ObjectDecoder() {
            @Override
            public Object decode(final List parts, final State state) {
                if (parts.size() == 2) {
                    final Map<String, FunctionStats.Engine> result = new HashMap<String, FunctionStats.Engine>();
                    final List<Object> objects = parts.get(1);
                    final Long libraries = objects.get(1);
                    final Long functions = objects.get(3);
                    final String engine = parts.get(0);
                    result.put(engine, new FunctionStats.Engine(libraries, functions));
                    return result;
                }
                final String name = parts.get(1);
                final List<Object> command = parts.get(3);
                final Long duration = parts.get(5);
                return new FunctionStats.RunningFunction(name, command, Duration.ofMillis(duration));
            }
        }, new ObjectDecoder(StringCodec.INSTANCE.getValueDecoder()) }));
    public static final RedisStrictCommand<Object> FUNCTION_LIST = new RedisStrictCommand<Object>("FUNCTION", "LIST", new ListMultiDecoder2<Object>((MultiDecoder<?>[])new MultiDecoder[] { new CodecDecoder(), new ObjectDecoder() {
            @Override
            public Object decode(final List parts, final State state) {
                final String name = parts.get(1);
                final String engine = parts.get(3);
                String code = null;
                if (parts.size() > 6) {
                    code = parts.get(6);
                }
                final List<FunctionLibrary.Function> functions = parts.get(5);
                return new FunctionLibrary(name, engine, code, functions);
            }
        }, new CodecDecoder(), new ObjectDecoder() {
            @Override
            public Object decode(final List parts, final State state) {
                final String functionName = parts.get(1);
                final String functionDescription = parts.get(3);
                final List<FunctionLibrary.Flag> functionFlags = parts.get(5).stream().map(s -> FunctionLibrary.Flag.valueOf(s.toUpperCase(Locale.ENGLISH).replace("-", "_"))).collect((Collector<? super Object, ?, List<FunctionLibrary.Flag>>)Collectors.toList());
                return new FunctionLibrary.Function(functionName, functionDescription, functionFlags);
            }
        }, new CodecDecoder() }));
    public static final RedisStrictCommand<Boolean> FCALL_BOOLEAN_SAFE = new RedisStrictCommand<Boolean>("FCALL", new BooleanNullSafeReplayConvertor());
    public static final RedisStrictCommand<Long> FCALL_LONG = new RedisStrictCommand<Long>("FCALL");
    public static final RedisCommand<List<Object>> FCALL_LIST = new RedisCommand<List<Object>>("FCALL", new ObjectListReplayDecoder<Object>());
    public static final RedisStrictCommand<String> FCALL_STRING = new RedisStrictCommand<String>("FCALL", (MultiDecoder<String>)new ObjectDecoder(StringCodec.INSTANCE.getValueDecoder()));
    public static final RedisCommand<Object> FCALL_OBJECT = new RedisCommand<Object>("FCALL");
    public static final RedisCommand<Object> FCALL_MAP_VALUE = new RedisCommand<Object>("FCALL", new MapValueDecoder<Object>());
    public static final RedisCommand<List<Object>> FCALL_MAP_VALUE_LIST = new RedisCommand<List<Object>>("FCALL", (MultiDecoder<List<Object>>)new MapValueDecoder((MultiDecoder<Object>)new ObjectListReplayDecoder()));
    public static final RedisStrictCommand<String> SCRIPT_LOAD = new RedisStrictCommand<String>("SCRIPT", "LOAD", (MultiDecoder<String>)new ObjectDecoder((Decoder<Object>)new StringDataDecoder()));
    public static final RedisStrictCommand<Boolean> SCRIPT_KILL = new RedisStrictCommand<Boolean>("SCRIPT", "KILL", new BooleanReplayConvertor());
    public static final RedisStrictCommand<Boolean> SCRIPT_FLUSH = new RedisStrictCommand<Boolean>("SCRIPT", "FLUSH", new BooleanReplayConvertor());
    public static final RedisStrictCommand<List<Boolean>> SCRIPT_EXISTS = new RedisStrictCommand<List<Boolean>>("SCRIPT", "EXISTS", new ObjectListReplayDecoder<Boolean>(), new BooleanReplayConvertor());
    public static final RedisStrictCommand<Boolean> EVAL_BOOLEAN_AMOUNT = new RedisStrictCommand<Boolean>("EVAL", new BooleanAmountReplayConvertor());
    public static final RedisStrictCommand<Boolean> EVAL_BOOLEAN = new RedisStrictCommand<Boolean>("EVAL", new BooleanReplayConvertor());
    public static final RedisStrictCommand<Boolean> EVAL_BOOLEAN_SAFE = new RedisStrictCommand<Boolean>("EVAL", new BooleanNullSafeReplayConvertor());
    public static final RedisStrictCommand<Boolean> EVAL_NULL_BOOLEAN = new RedisStrictCommand<Boolean>("EVAL", new BooleanNullReplayConvertor());
    public static final RedisStrictCommand<String> EVAL_STRING = new RedisStrictCommand<String>("EVAL", (MultiDecoder<String>)new ObjectDecoder(StringCodec.INSTANCE.getValueDecoder()));
    public static final RedisStrictCommand<Integer> EVAL_INTEGER = new RedisStrictCommand<Integer>("EVAL", new IntegerReplayConvertor());
    public static final RedisStrictCommand<Double> EVAL_DOUBLE = new RedisStrictCommand<Double>("EVAL", new DoubleNullSafeReplayConvertor());
    public static final RedisStrictCommand<Long> EVAL_LONG = new RedisStrictCommand<Long>("EVAL");
    public static final RedisStrictCommand<Long> EVAL_LONG_SAFE = new RedisStrictCommand<Long>("EVAL", new LongReplayConvertor());
    public static final RedisStrictCommand<Void> EVAL_VOID = new RedisStrictCommand<Void>("EVAL", new VoidReplayConvertor());
    public static final RedisCommand<Object> EVAL_FIRST_LIST = new RedisCommand<Object>("EVAL", new ListFirstObjectDecoder());
    public static final RedisCommand<Object> EVAL_FIRST_LIST_ENTRY = new RedisCommand<Object>("EVAL", new ListFirstObjectDecoder((MultiDecoder<Object>)new ScoredSortedSetReplayDecoder()));
    public static final RedisCommand<List<Object>> EVAL_LIST = new RedisCommand<List<Object>>("EVAL", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<List<Object>> EVAL_LIST_ENTRY = new RedisCommand<List<Object>>("EVAL", (MultiDecoder<List<Object>>)new ScoredSortedSetReplayDecoder());
    public static final RedisCommand<List<Object>> EVAL_LIST_REVERSE = new RedisCommand<List<Object>>("EVAL", new ObjectListReplayDecoder<Object>(true));
    public static final RedisCommand<List<Integer>> EVAL_INT_LIST = new RedisCommand<List<Integer>>("EVAL", new ObjectListReplayDecoder<Integer>(), (Convertor<List<Integer>>)new IntegerReplayConvertor());
    public static final RedisCommand<List<Long>> EVAL_LONG_LIST = new RedisCommand<List<Long>>("EVAL", new ObjectListReplayDecoder<Long>());
    public static final RedisCommand<Set<Object>> EVAL_SET = new RedisCommand<Set<Object>>("EVAL", new ObjectSetReplayDecoder<Object>());
    public static final RedisCommand<Object> EVAL_OBJECT = new RedisCommand<Object>("EVAL");
    public static final RedisCommand<Object> EVAL_MAP_VALUE = new RedisCommand<Object>("EVAL", new MapValueDecoder<Object>());
    public static final RedisCommand<Set<Map.Entry<Object, Object>>> EVAL_MAP_ENTRY = new RedisCommand<Set<Map.Entry<Object, Object>>>("EVAL", new ObjectMapEntryReplayDecoder());
    public static final RedisCommand<Map<Object, Object>> EVAL_MAP = new RedisCommand<Map<Object, Object>>("EVAL", new ObjectMapReplayDecoder<Object, Object>());
    public static final RedisCommand<List<Object>> EVAL_MAP_VALUE_LIST = new RedisCommand<List<Object>>("EVAL", (MultiDecoder<List<Object>>)new MapValueDecoder((MultiDecoder<Object>)new ObjectListReplayDecoder()));
    public static final RedisCommand<Set<Object>> EVAL_MAP_VALUE_SET = new RedisCommand<Set<Object>>("EVAL", (MultiDecoder<Set<Object>>)new MapValueDecoder((MultiDecoder<Object>)new ObjectSetReplayDecoder()));
    public static final RedisCommand<Set<Object>> EVAL_MAP_KEY_SET = new RedisCommand<Set<Object>>("EVAL", (MultiDecoder<Set<Object>>)new MapKeyDecoder((MultiDecoder<Object>)new ObjectSetReplayDecoder()));
    public static final RedisStrictCommand<Long> INCR = new RedisStrictCommand<Long>("INCR");
    public static final RedisStrictCommand<Long> INCRBY = new RedisStrictCommand<Long>("INCRBY");
    public static final RedisStrictCommand<Double> INCRBYFLOAT = new RedisStrictCommand<Double>("INCRBYFLOAT", new DoubleNullSafeReplayConvertor());
    public static final RedisStrictCommand<Long> DECR = new RedisStrictCommand<Long>("DECR");
    public static final RedisStrictCommand<Map<String, String>> HELLO = new RedisStrictCommand<Map<String, String>>("HELLO", new StringMapReplayDecoder());
    public static final RedisStrictCommand<Void> AUTH = new RedisStrictCommand<Void>("AUTH", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> SELECT = new RedisStrictCommand<Void>("SELECT", new VoidReplayConvertor());
    public static final RedisStrictCommand<Long> CLIENT_ID = new RedisStrictCommand<Long>("CLIENT", "ID");
    public static final RedisStrictCommand<Void> CLIENT_TRACKING = new RedisStrictCommand<Void>("CLIENT", "TRACKING", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> CLIENT_SETNAME = new RedisStrictCommand<Void>("CLIENT", "SETNAME", new VoidReplayConvertor());
    public static final RedisStrictCommand<String> CLIENT_GETNAME = new RedisStrictCommand<String>("CLIENT", "GETNAME", (MultiDecoder<String>)new ObjectDecoder((Decoder<Object>)new StringDataDecoder()));
    public static final RedisStrictCommand<Void> FLUSHDB = new RedisStrictCommand<Void>("FLUSHDB", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> SWAPDB = new RedisStrictCommand<Void>("SWAPDB", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> FLUSHALL = new RedisStrictCommand<Void>("FLUSHALL", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> SAVE = new RedisStrictCommand<Void>("SAVE", new VoidReplayConvertor());
    public static final RedisStrictCommand<Long> LASTSAVE = new RedisStrictCommand<Long>("LASTSAVE");
    public static final RedisStrictCommand<Instant> LASTSAVE_INSTANT = new RedisStrictCommand<Instant>("LASTSAVE", new InstantReplyConvertor());
    public static final RedisStrictCommand<Void> BGSAVE = new RedisStrictCommand<Void>("BGSAVE", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> BGREWRITEAOF = new RedisStrictCommand<Void>("BGREWRITEAOF", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> FLUSHDB_ASYNC = new RedisStrictCommand<Void>("FLUSHDB", "ASYNC", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> FLUSHALL_ASYNC = new RedisStrictCommand<Void>("FLUSHALL", "ASYNC", new VoidReplayConvertor());
    public static final RedisStrictCommand<List<String>> KEYS = new RedisStrictCommand<List<String>>("KEYS", new StringListReplayDecoder());
    public static final RedisCommand<List<Object>> MGET = new RedisCommand<List<Object>>("MGET", new ObjectListReplayDecoder<Object>());
    public static final RedisStrictCommand<Void> MSET = new RedisStrictCommand<Void>("MSET", new VoidReplayConvertor());
    public static final RedisStrictCommand<Boolean> MSETNX = new RedisStrictCommand<Boolean>("MSETNX", new BooleanReplayConvertor());
    public static final RedisCommand<Boolean> HPEXPIRE = new RedisCommand<Boolean>("HPEXPIRE", (MultiDecoder<Boolean>)new ListFirstObjectDecoder(), new Convertor<Boolean>() {
        @Override
        public Boolean convert(final Object obj) {
            final Long val = (Long)obj;
            if (val == -2L) {
                return null;
            }
            return val == 1L;
        }
    });
    public static final RedisCommand<Boolean> HPERSIST = new RedisCommand<Boolean>("HPERSIST", (MultiDecoder<Boolean>)new ListFirstObjectDecoder(), new Convertor<Boolean>() {
        @Override
        public Boolean convert(final Object obj) {
            final Long val = (Long)obj;
            if (val == -2L) {
                return null;
            }
            return val == 1L;
        }
    });
    public static final RedisCommand<Long> HPTTL = new RedisCommand<Long>("HPTTL", (MultiDecoder<Long>)new ListFirstObjectDecoder(), new LongReplayConvertor());
    public static final RedisStrictCommand<Boolean> HSETNX = new RedisStrictCommand<Boolean>("HSETNX", new BooleanReplayConvertor());
    public static final RedisStrictCommand<Boolean> HSET = new RedisStrictCommand<Boolean>("HSET", new BooleanReplayConvertor());
    public static final RedisStrictCommand<Void> HSET_VOID = new RedisStrictCommand<Void>("HSET", new VoidReplayConvertor());
    public static final RedisCommand<MapScanResult<Object, Object>> HSCAN = new RedisCommand<MapScanResult<Object, Object>>("HSCAN", (MultiDecoder<MapScanResult<Object, Object>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new MapScanResultReplayDecoder(), new ObjectMapReplayDecoder() }));
    public static final RedisCommand<Map<Object, Object>> HRANDFIELD = new RedisCommand<Map<Object, Object>>("HRANDFIELD", new ObjectMapReplayDecoder<Object, Object>(), (Convertor<Map<Object, Object>>)new EmptyMapConvertor());
    public static final RedisCommand<Map<Object, Object>> HRANDFIELD_V2 = new RedisCommand<Map<Object, Object>>("HRANDFIELD", (MultiDecoder<Map<Object, Object>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new MapMergeDecoder(), new ObjectMapReplayDecoder() }), (Convertor<Map<Object, Object>>)new EmptyMapConvertor());
    public static final RedisCommand<Set<Object>> HRANDFIELD_KEYS = new RedisCommand<Set<Object>>("HRANDFIELD", (MultiDecoder<Set<Object>>)new MapKeyDecoder((MultiDecoder<Object>)new ObjectSetReplayDecoder()), (Convertor<Set<Object>>)new EmptySetConvertor());
    public static final RedisCommand<Map<Object, Object>> HGETALL = new RedisCommand<Map<Object, Object>>("HGETALL", new ObjectMapReplayDecoder<Object, Object>());
    public static final RedisCommand<Set<Map.Entry<Object, Object>>> HGETALL_ENTRY = new RedisCommand<Set<Map.Entry<Object, Object>>>("HGETALL", new ObjectMapEntryReplayDecoder());
    public static final RedisCommand<List<Object>> HVALS = new RedisCommand<List<Object>>("HVALS", (MultiDecoder<List<Object>>)new MapValueDecoder((MultiDecoder<Object>)new ObjectListReplayDecoder()));
    public static final RedisCommand<Boolean> HEXISTS = new RedisCommand<Boolean>("HEXISTS", new BooleanReplayConvertor());
    public static final RedisStrictCommand<Integer> HLEN = new RedisStrictCommand<Integer>("HLEN", new IntegerReplayConvertor());
    public static final RedisCommand<Integer> HSTRLEN = new RedisCommand<Integer>("HSTRLEN", new IntegerReplayConvertor());
    public static final RedisStrictCommand<Long> HLEN_LONG = new RedisStrictCommand<Long>("HLEN");
    public static final RedisCommand<Set<Object>> HKEYS = new RedisCommand<Set<Object>>("HKEYS", (MultiDecoder<Set<Object>>)new MapKeyDecoder((MultiDecoder<Object>)new ObjectSetReplayDecoder()));
    public static final RedisCommand<List<Object>> HMGET = new RedisCommand<List<Object>>("HMGET", new ObjectListReplayDecoder<Object>());
    public static final RedisCommand<Void> HMSET = new RedisCommand<Void>("HMSET", new VoidReplayConvertor());
    public static final RedisCommand<Object> HGET = new RedisCommand<Object>("HGET", new MapValueDecoder<Object>());
    public static final RedisCommand<Long> HDEL = new RedisStrictCommand<Long>("HDEL");
    public static final RedisStrictCommand<Long> DEL = new RedisStrictCommand<Long>("DEL");
    public static final RedisStrictCommand<Long> DBSIZE = new RedisStrictCommand<Long>("DBSIZE");
    public static final RedisStrictCommand<Boolean> DEL_BOOL = new RedisStrictCommand<Boolean>("DEL", new BooleanNullSafeReplayConvertor());
    public static final RedisStrictCommand<Boolean> DEL_OBJECTS = new RedisStrictCommand<Boolean>("DEL", new BooleanAmountReplayConvertor());
    public static final RedisStrictCommand<Void> DEL_VOID = new RedisStrictCommand<Void>("DEL", new VoidReplayConvertor());
    public static final RedisStrictCommand<Long> UNLINK = new RedisStrictCommand<Long>("UNLINK");
    public static final RedisStrictCommand<Boolean> UNLINK_BOOL = new RedisStrictCommand<Boolean>("UNLINK", new BooleanNullSafeReplayConvertor());
    public static final RedisCommand<Object> DUMP = new RedisCommand<Object>("DUMP");
    public static final RedisStrictCommand<Void> RESTORE = new RedisStrictCommand<Void>("RESTORE", new VoidReplayConvertor());
    public static final RedisCommand<Object> GET = new RedisCommand<Object>("GET");
    public static final RedisCommand<Object> GETEX = new RedisCommand<Object>("GETEX");
    public static final RedisCommand<Object> GETRANGE = new RedisCommand<Object>("GETRANGE");
    public static final RedisCommand<Long> SETRANGE = new RedisCommand<Long>("SETRANGE");
    public static final RedisStrictCommand<Long> GET_LONG = new RedisStrictCommand<Long>("GET", new LongReplayConvertor());
    public static final RedisStrictCommand<Integer> GET_INTEGER = new RedisStrictCommand<Integer>("GET", new IntegerReplayConvertor(0));
    public static final RedisStrictCommand<Double> GET_DOUBLE = new RedisStrictCommand<Double>("GET", new DoubleNullSafeReplayConvertor());
    public static final RedisCommand<Object> GETSET = new RedisCommand<Object>("GETSET");
    public static final RedisCommand<Object> LCS = new RedisCommand<Object>("LCS");
    public static final RedisCommand<Long> GETSET_LONG = new RedisCommand<Long>("GETSET", new LongReplayConvertor());
    public static final RedisCommand<Double> GETSET_DOUBLE = new RedisCommand<Double>("GETSET", new DoubleReplayConvertor(0.0));
    public static final RedisCommand<Void> SET = new RedisCommand<Void>("SET", new VoidReplayConvertor());
    public static final RedisCommand<Void> APPEND = new RedisCommand<Void>("APPEND", new VoidReplayConvertor());
    public static final RedisCommand<Boolean> SET_BOOLEAN = new RedisCommand<Boolean>("SET", new BooleanNotNullReplayConvertor());
    public static final RedisCommand<Boolean> SETNX = new RedisCommand<Boolean>("SETNX", new BooleanReplayConvertor());
    public static final RedisCommand<Void> PSETEX = new RedisCommand<Void>("PSETEX", new VoidReplayConvertor());
    public static final RedisCommand<Map<StreamMessageId, Map<Object, Object>>> XRANGE = new RedisCommand<Map<StreamMessageId, Map<Object, Object>>>("XRANGE", (MultiDecoder<Map<StreamMessageId, Map<Object, Object>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ObjectMapReplayDecoder2(), new ObjectDecoder(new StreamIdDecoder()), new StreamObjectMapReplayDecoder() }));
    public static final RedisCommand<Map<StreamMessageId, Map<Object, Object>>> XREVRANGE = new RedisCommand<Map<StreamMessageId, Map<Object, Object>>>("XREVRANGE", RedisCommands.XRANGE.getReplayMultiDecoder());
    public static final RedisCommand<Map<String, Map<StreamMessageId, Map<Object, Object>>>> XREAD = new RedisCommand<Map<String, Map<StreamMessageId, Map<Object, Object>>>>("XREAD", (MultiDecoder<Map<String, Map<StreamMessageId, Map<Object, Object>>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new StreamResultDecoder(false), new ObjectDecoder(StringCodec.INSTANCE.getValueDecoder()), new ObjectDecoder(new StreamIdDecoder()), new ObjectDecoder(new StreamIdDecoder()), new StreamObjectMapReplayDecoder() }));
    public static final RedisCommand<Map<String, Map<StreamMessageId, Map<Object, Object>>>> XREAD_BLOCKING = new RedisCommand<Map<String, Map<StreamMessageId, Map<Object, Object>>>>("XREAD", RedisCommands.XREAD.getReplayMultiDecoder());
    public static final RedisCommand<Map<String, Map<StreamMessageId, Map<Object, Object>>>> XREAD_V2 = new RedisCommand<Map<String, Map<StreamMessageId, Map<Object, Object>>>>("XREAD", (MultiDecoder<Map<String, Map<StreamMessageId, Map<Object, Object>>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new StreamResultDecoderV2(false), new CodecDecoder(), new ObjectDecoder(new StreamIdDecoder()), new StreamObjectMapReplayDecoder() }), (Convertor<Map<String, Map<StreamMessageId, Map<Object, Object>>>>)new EmptyMapConvertor());
    public static final RedisCommand<Map<String, Map<StreamMessageId, Map<Object, Object>>>> XREAD_BLOCKING_V2 = new RedisCommand<Map<String, Map<StreamMessageId, Map<Object, Object>>>>("XREAD", RedisCommands.XREAD_V2.getReplayMultiDecoder());
    public static final RedisCommand<Map<StreamMessageId, Map<Object, Object>>> XREAD_SINGLE_V2 = new RedisCommand<Map<StreamMessageId, Map<Object, Object>>>("XREAD", (MultiDecoder<Map<StreamMessageId, Map<Object, Object>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new StreamResultDecoderV2(true), new CodecDecoder(), new ObjectDecoder(new StreamIdDecoder()), new StreamObjectMapReplayDecoder() }), (Convertor<Map<StreamMessageId, Map<Object, Object>>>)new EmptyMapConvertor());
    public static final RedisCommand<Map<StreamMessageId, Map<Object, Object>>> XREAD_BLOCKING_SINGLE_V2 = new RedisCommand<Map<StreamMessageId, Map<Object, Object>>>("XREAD", RedisCommands.XREAD_SINGLE_V2.getReplayMultiDecoder());
    public static final RedisCommand<Map<StreamMessageId, Map<Object, Object>>> XREAD_SINGLE = new RedisCommand<Map<StreamMessageId, Map<Object, Object>>>("XREAD", (MultiDecoder<Map<StreamMessageId, Map<Object, Object>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new StreamResultDecoder(true), new ObjectDecoder(StringCodec.INSTANCE.getValueDecoder()), new ObjectDecoder(new StreamIdDecoder()), new ObjectDecoder(new StreamIdDecoder()), new StreamObjectMapReplayDecoder() }));
    public static final RedisCommand<Map<StreamMessageId, Map<Object, Object>>> XREAD_BLOCKING_SINGLE = new RedisCommand<Map<StreamMessageId, Map<Object, Object>>>("XREAD", RedisCommands.XREAD_SINGLE.getReplayMultiDecoder());
    public static final RedisCommand<Map<String, Map<StreamMessageId, Map<Object, Object>>>> XREADGROUP_V2 = new RedisCommand<Map<String, Map<StreamMessageId, Map<Object, Object>>>>("XREADGROUP", RedisCommands.XREAD_V2.getReplayMultiDecoder());
    public static final RedisCommand<Map<String, Map<StreamMessageId, Map<Object, Object>>>> XREADGROUP_BLOCKING_V2 = new RedisCommand<Map<String, Map<StreamMessageId, Map<Object, Object>>>>("XREADGROUP", RedisCommands.XREADGROUP_V2.getReplayMultiDecoder());
    public static final RedisCommand<Map<String, Map<StreamMessageId, Map<Object, Object>>>> XREADGROUP = new RedisCommand<Map<String, Map<StreamMessageId, Map<Object, Object>>>>("XREADGROUP", RedisCommands.XREAD.getReplayMultiDecoder());
    public static final RedisCommand<Map<String, Map<StreamMessageId, Map<Object, Object>>>> XREADGROUP_BLOCKING = new RedisCommand<Map<String, Map<StreamMessageId, Map<Object, Object>>>>("XREADGROUP", RedisCommands.XREADGROUP.getReplayMultiDecoder());
    public static final RedisCommand<Map<StreamMessageId, Map<Object, Object>>> XREADGROUP_SINGLE = new RedisCommand<Map<StreamMessageId, Map<Object, Object>>>("XREADGROUP", (MultiDecoder<Map<StreamMessageId, Map<Object, Object>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new StreamResultDecoder(true), new ObjectDecoder(StringCodec.INSTANCE.getValueDecoder()), new ObjectDecoder(new StreamIdDecoder()), new ObjectDecoder(new StreamIdDecoder()), new StreamObjectMapReplayDecoder() }));
    public static final RedisCommand<Map<StreamMessageId, Map<Object, Object>>> XREADGROUP_SINGLE_V2 = new RedisCommand<Map<StreamMessageId, Map<Object, Object>>>("XREADGROUP", (MultiDecoder<Map<StreamMessageId, Map<Object, Object>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new StreamResultDecoderV2(true), new CodecDecoder(), new ObjectDecoder(new StreamIdDecoder()), new StreamObjectMapReplayDecoder() }));
    public static final RedisCommand<StreamInfo<Object, Object>> XINFO_GROUPS = new RedisCommand<StreamInfo<Object, Object>>("XINFO", "GROUPS", (MultiDecoder<StreamInfo<Object, Object>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ObjectListReplayDecoder(), new StreamGroupInfoDecoder() }));
    public static final RedisCommand<StreamInfo<Object, Object>> XINFO_CONSUMERS = new RedisCommand<StreamInfo<Object, Object>>("XINFO", "CONSUMERS", (MultiDecoder<StreamInfo<Object, Object>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ObjectListReplayDecoder(), new StreamConsumerInfoDecoder() }));
    public static final RedisCommand<Object> XCLAIM_IDS = new RedisCommand<Object>("XCLAIM", new ObjectDecoder<Object>(new StreamIdDecoder()));
    public static final RedisCommand<Map<StreamMessageId, Map<Object, Object>>> XCLAIM = new RedisCommand<Map<StreamMessageId, Map<Object, Object>>>("XCLAIM", (MultiDecoder<Map<StreamMessageId, Map<Object, Object>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ObjectMapReplayDecoder2(), new ObjectDecoder(new StreamIdDecoder()), new StreamObjectMapReplayDecoder() }));
    public static final RedisCommand<FastAutoClaimResult> XAUTOCLAIM_IDS = new RedisCommand<FastAutoClaimResult>("XAUTOCLAIM", (MultiDecoder<FastAutoClaimResult>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new FastAutoClaimDecoder(), new ObjectListReplayDecoder(false, new StreamIdDecoder()) }));
    public static final RedisCommand<Map<StreamMessageId, Map<Object, Object>>> XAUTOCLAIM = new RedisCommand<Map<StreamMessageId, Map<Object, Object>>>("XAUTOCLAIM", (MultiDecoder<Map<StreamMessageId, Map<Object, Object>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new AutoClaimDecoder(), new AutoClaimMapReplayDecoder(), new ObjectDecoder(new StreamIdDecoder()), new StreamObjectMapReplayDecoder() }));
    public static final RedisCommand<Map<StreamMessageId, Map<Object, Object>>> XREADGROUP_BLOCKING_SINGLE = new RedisCommand<Map<StreamMessageId, Map<Object, Object>>>("XREADGROUP", RedisCommands.XREADGROUP_SINGLE.getReplayMultiDecoder());
    public static final RedisCommand<Map<StreamMessageId, Map<Object, Object>>> XREADGROUP_BLOCKING_SINGLE_V2 = new RedisCommand<Map<StreamMessageId, Map<Object, Object>>>("XREADGROUP", RedisCommands.XREADGROUP_SINGLE_V2.getReplayMultiDecoder());
    public static final Set<RedisCommand> BLOCKING_COMMANDS = new HashSet<RedisCommand>(Arrays.asList(RedisCommands.XREAD_BLOCKING_SINGLE, RedisCommands.XREAD_BLOCKING, RedisCommands.XREADGROUP_BLOCKING_SINGLE, RedisCommands.XREADGROUP_BLOCKING, RedisCommands.XREAD_BLOCKING_SINGLE_V2, RedisCommands.XREAD_BLOCKING_V2, RedisCommands.XREADGROUP_BLOCKING_SINGLE_V2, RedisCommands.XREADGROUP_BLOCKING_V2));
    public static final RedisStrictCommand<StreamMessageId> XADD = new RedisStrictCommand<StreamMessageId>("XADD", new StreamIdConvertor());
    public static final RedisStrictCommand<Void> XGROUP = new RedisStrictCommand<Void>("XGROUP", new VoidReplayConvertor());
    public static final RedisStrictCommand<Long> XGROUP_LONG = new RedisStrictCommand<Long>("XGROUP");
    public static final RedisStrictCommand<Void> XADD_VOID = new RedisStrictCommand<Void>("XADD", new VoidReplayConvertor());
    public static final RedisStrictCommand<Long> XLEN = new RedisStrictCommand<Long>("XLEN");
    public static final RedisStrictCommand<Long> XACK = new RedisStrictCommand<Long>("XACK");
    public static final RedisStrictCommand<Long> XDEL = new RedisStrictCommand<Long>("XDEL");
    public static final RedisStrictCommand<Long> XTRIM = new RedisStrictCommand<Long>("XTRIM");
    public static final RedisCommand<Object> XPENDING = new RedisCommand<Object>("XPENDING", new ListMultiDecoder2<Object>((MultiDecoder<?>[])new MultiDecoder[] { new PendingResultDecoder(), new ObjectListReplayDecoder(), new ObjectListReplayDecoder() }), new EmptyListConvertor());
    public static final RedisCommand<Object> XPENDING_ENTRIES = new RedisCommand<Object>("XPENDING", new PendingEntryDecoder());
    public static final RedisStrictCommand<Long> TOUCH_LONG = new RedisStrictCommand<Long>("TOUCH", new LongReplayConvertor());
    public static final RedisStrictCommand<Boolean> TOUCH = new RedisStrictCommand<Boolean>("TOUCH", new BooleanReplayConvertor());
    public static final RedisStrictCommand<Long> EXISTS_LONG = new RedisStrictCommand<Long>("EXISTS", new LongReplayConvertor());
    public static final RedisStrictCommand<Boolean> EXISTS = new RedisStrictCommand<Boolean>("EXISTS", new BooleanAmountReplayConvertor());
    public static final RedisStrictCommand<Boolean> NOT_EXISTS = new RedisStrictCommand<Boolean>("EXISTS", new BooleanNumberReplayConvertor(1L));
    public static final RedisStrictCommand<Long> OBJECT_IDLETIME = new RedisStrictCommand<Long>("OBJECT", "IDLETIME", new LongReplayConvertor());
    public static final RedisStrictCommand<Integer> OBJECT_REFCOUNT = new RedisStrictCommand<Integer>("OBJECT", "REFCOUNT", new IntegerReplayConvertor(0));
    public static final RedisStrictCommand<Integer> OBJECT_FREQ = new RedisStrictCommand<Integer>("OBJECT", "FREQ", new IntegerReplayConvertor(0));
    public static final RedisStrictCommand<ObjectEncoding> OBJECT_ENCODING = new RedisStrictCommand<ObjectEncoding>("OBJECT", "ENCODING", new Convertor<ObjectEncoding>() {
        @Override
        public ObjectEncoding convert(final Object obj) {
            return ObjectEncoding.valueOfEncoding(obj);
        }
    });
    public static final RedisStrictCommand<Long> MEMORY_USAGE = new RedisStrictCommand<Long>("MEMORY", "USAGE", new LongReplayConvertor());
    public static final RedisStrictCommand<Map<String, String>> MEMORY_STATS = new RedisStrictCommand<Map<String, String>>("MEMORY", "STATS", new StringMapReplayDecoder());
    public static final RedisStrictCommand<Boolean> RENAMENX = new RedisStrictCommand<Boolean>("RENAMENX", new BooleanReplayConvertor());
    public static final RedisStrictCommand<Void> RENAME = new RedisStrictCommand<Void>("RENAME", new VoidReplayConvertor());
    public static final RedisStrictCommand<Boolean> MOVE = new RedisStrictCommand<Boolean>("MOVE", new BooleanReplayConvertor());
    public static final RedisStrictCommand<Boolean> COPY = new RedisStrictCommand<Boolean>("COPY", new BooleanReplayConvertor());
    public static final RedisStrictCommand<Void> MIGRATE = new RedisStrictCommand<Void>("MIGRATE", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> QUIT = new RedisStrictCommand<Void>("QUIT", new VoidReplayConvertor());
    public static final RedisStrictCommand<Long> PUBLISH = new RedisStrictCommand<Long>("PUBLISH");
    public static final RedisStrictCommand<Long> SPUBLISH = new RedisStrictCommand<Long>("SPUBLISH");
    public static final RedisCommand<Long> PUBSUB_NUMSUB = new RedisCommand<Long>("PUBSUB", "NUMSUB", new ListObjectDecoder<Long>(1));
    public static final RedisCommand<Long> PUBSUB_NUMPAT = new RedisCommand<Long>("PUBSUB", "NUMPAT", new ListObjectDecoder<Long>(1));
    public static final RedisCommand<List<String>> PUBSUB_CHANNELS = new RedisStrictCommand<List<String>>("PUBSUB", "CHANNELS", new StringListReplayDecoder());
    public static final RedisCommand<List<String>> PUBSUB_SHARDCHANNELS = new RedisStrictCommand<List<String>>("PUBSUB", "SHARDCHANNELS", new StringListReplayDecoder());
    public static final RedisCommand<Long> PUBSUB_SHARDNUMSUB = new RedisCommand<Long>("PUBSUB", "SHARDNUMSUB", new ListObjectDecoder<Long>(1));
    public static final RedisCommand<Object> SSUBSCRIBE = new RedisCommand<Object>("SSUBSCRIBE", new PubSubStatusDecoder());
    public static final RedisCommand<Object> SUBSCRIBE = new RedisCommand<Object>("SUBSCRIBE", new PubSubStatusDecoder());
    public static final RedisCommand<Object> UNSUBSCRIBE = new RedisCommand<Object>("UNSUBSCRIBE", new PubSubStatusDecoder());
    public static final RedisCommand<Object> SUNSUBSCRIBE = new RedisCommand<Object>("SUNSUBSCRIBE", new PubSubStatusDecoder());
    public static final RedisCommand<Object> PSUBSCRIBE = new RedisCommand<Object>("PSUBSCRIBE", new PubSubStatusDecoder());
    public static final RedisCommand<Object> PUNSUBSCRIBE = new RedisCommand<Object>("PUNSUBSCRIBE", new PubSubStatusDecoder());
    public static final Set<String> PUBSUB_COMMANDS = Collections.unmodifiableSet((Set<? extends String>)new HashSet<String>(Arrays.asList(RedisCommands.PSUBSCRIBE.getName(), RedisCommands.SUBSCRIBE.getName(), RedisCommands.PUNSUBSCRIBE.getName(), RedisCommands.UNSUBSCRIBE.getName(), RedisCommands.SSUBSCRIBE.getName(), RedisCommands.SUNSUBSCRIBE.getName())));
    public static final Set<String> SCAN_COMMANDS = new HashSet<String>(Arrays.asList(RedisCommands.HSCAN.getName(), RedisCommands.SCAN.getName(), RedisCommands.ZSCAN.getName(), RedisCommands.SSCAN.getName()));
    public static final RedisStrictCommand<List<ClusterNodeInfo>> REDIS_CLUSTER_NODES = new RedisStrictCommand<List<ClusterNodeInfo>>("CLUSTER", "NODES", (MultiDecoder<List<ClusterNodeInfo>>)new ObjectDecoder((Decoder<Object>)new ClusterNodesDecoder("redis")));
    public static final RedisStrictCommand<Long> TIME_LONG = new RedisStrictCommand<Long>("TIME", new TimeLongObjectDecoder());
    public static final RedisStrictCommand<Time> TIME = new RedisStrictCommand<Time>("TIME", new TimeObjectDecoder());
    public static final RedisStrictCommand<Map<String, String>> CLUSTER_INFO = new RedisStrictCommand<Map<String, String>>("CLUSTER", "INFO", new StringMapDataDecoder());
    public static final RedisStrictCommand<Void> SENTINEL_FAILOVER = new RedisStrictCommand<Void>("SENTINEL", "FAILOVER", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> SENTINEL_REMOVE = new RedisStrictCommand<Void>("SENTINEL", "REMOVE", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> SENTINEL_MONITOR = new RedisStrictCommand<Void>("SENTINEL", "MONITOR", new VoidReplayConvertor());
    public static final RedisCommand<List<Map<String, String>>> SENTINEL_MASTERS = new RedisCommand<List<Map<String, String>>>("SENTINEL", "MASTERS", (MultiDecoder<List<Map<String, String>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ListResultReplayDecoder(), new ObjectMapReplayDecoder() }));
    public static final RedisCommand<Map<String, String>> SENTINEL_MASTER = new RedisCommand<Map<String, String>>("SENTINEL", "MASTER", new ObjectMapReplayDecoder<String, String>());
    public static final RedisCommand<List<Map<String, String>>> SENTINEL_SLAVES = new RedisCommand<List<Map<String, String>>>("SENTINEL", "SLAVES", (MultiDecoder<List<Map<String, String>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ListResultReplayDecoder(), new ObjectMapReplayDecoder() }));
    public static final RedisCommand<List<Map<String, String>>> SENTINEL_SENTINELS = new RedisCommand<List<Map<String, String>>>("SENTINEL", "SENTINELS", (MultiDecoder<List<Map<String, String>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ListResultReplayDecoder(), new ObjectMapReplayDecoder() }));
    public static final RedisStrictCommand<String> CLUSTER_MYID = new RedisStrictCommand<String>("CLUSTER", "MYID");
    public static final RedisStrictCommand<Void> CLUSTER_ADDSLOTS = new RedisStrictCommand<Void>("CLUSTER", "ADDSLOTS");
    public static final RedisStrictCommand<Void> CLUSTER_REPLICATE = new RedisStrictCommand<Void>("CLUSTER", "REPLICATE");
    public static final RedisStrictCommand<Void> CLUSTER_FORGET = new RedisStrictCommand<Void>("CLUSTER", "FORGET");
    public static final RedisCommand<Object> CLUSTER_SLOTS = new RedisCommand<Object>("CLUSTER", "SLOTS", new SlotsDecoder());
    public static final RedisStrictCommand<Void> CLUSTER_RESET = new RedisStrictCommand<Void>("CLUSTER", "RESET");
    public static final RedisStrictCommand<Void> CLUSTER_DELSLOTS = new RedisStrictCommand<Void>("CLUSTER", "DELSLOTS");
    public static final RedisStrictCommand<Void> CLUSTER_FLUSHSLOTS = new RedisStrictCommand<Void>("CLUSTER", "FLUSHSLOTS");
    public static final RedisStrictCommand<Long> CLUSTER_COUNTFAILUREREPORTS = new RedisStrictCommand<Long>("CLUSTER", "COUNT-FAILURE-REPORTS");
    public static final RedisStrictCommand<Long> CLUSTER_COUNTKEYSINSLOT = new RedisStrictCommand<Long>("CLUSTER", "COUNTKEYSINSLOT");
    public static final RedisStrictCommand<List<String>> CLUSTER_GETKEYSINSLOT = new RedisStrictCommand<List<String>>("CLUSTER", "GETKEYSINSLOT", new StringListReplayDecoder());
    public static final RedisStrictCommand<Void> CLUSTER_SETSLOT = new RedisStrictCommand<Void>("CLUSTER", "SETSLOT");
    public static final RedisStrictCommand<Void> CLUSTER_MEET = new RedisStrictCommand<Void>("CLUSTER", "MEET");
    public static final RedisStrictCommand<List<String>> CONFIG_GET = new RedisStrictCommand<List<String>>("CONFIG", "GET", new StringListReplayDecoder());
    public static final RedisStrictCommand<Map<String, String>> CONFIG_GET_MAP = new RedisStrictCommand<Map<String, String>>("CONFIG", "GET", new ObjectMapReplayDecoder<String, String>());
    public static final RedisStrictCommand<Void> CONFIG_SET = new RedisStrictCommand<Void>("CONFIG", "SET", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> CONFIG_RESETSTAT = new RedisStrictCommand<Void>("CONFIG", "RESETSTAT", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> CONFIG_REWRITE = new RedisStrictCommand<Void>("CONFIG", "REWRITE", new VoidReplayConvertor());
    public static final RedisStrictCommand<List<String>> CLIENT_LIST = new RedisStrictCommand<List<String>>("CLIENT", "LIST", new StringToListConvertor());
    public static final RedisStrictCommand<Map<String, String>> INFO_ALL = new RedisStrictCommand<Map<String, String>>("INFO", "ALL", new StringMapDataDecoder());
    public static final RedisStrictCommand<Map<String, String>> INFO_DEFAULT = new RedisStrictCommand<Map<String, String>>("INFO", "DEFAULT", new StringMapDataDecoder());
    public static final RedisStrictCommand<Map<String, String>> INFO_SERVER = new RedisStrictCommand<Map<String, String>>("INFO", "SERVER", new StringMapDataDecoder());
    public static final RedisStrictCommand<Map<String, String>> INFO_CLIENTS = new RedisStrictCommand<Map<String, String>>("INFO", "CLIENTS", new StringMapDataDecoder());
    public static final RedisStrictCommand<Map<String, String>> INFO_MEMORY = new RedisStrictCommand<Map<String, String>>("INFO", "MEMORY", new StringMapDataDecoder());
    public static final RedisStrictCommand<Map<String, String>> INFO_PERSISTENCE = new RedisStrictCommand<Map<String, String>>("INFO", "PERSISTENCE", new StringMapDataDecoder());
    public static final RedisStrictCommand<Map<String, String>> INFO_STATS = new RedisStrictCommand<Map<String, String>>("INFO", "STATS", new StringMapDataDecoder());
    public static final RedisStrictCommand<Map<String, String>> INFO_REPLICATION = new RedisStrictCommand<Map<String, String>>("INFO", "REPLICATION", new StringMapDataDecoder());
    public static final RedisStrictCommand<Map<String, String>> INFO_CPU = new RedisStrictCommand<Map<String, String>>("INFO", "CPU", new StringMapDataDecoder());
    public static final RedisStrictCommand<Map<String, String>> INFO_COMMANDSTATS = new RedisStrictCommand<Map<String, String>>("INFO", "COMMANDSTATS", new StringMapDataDecoder());
    public static final RedisStrictCommand<Map<String, String>> INFO_CLUSTER = new RedisStrictCommand<Map<String, String>>("INFO", "CLUSTER", new StringMapDataDecoder());
    public static final RedisStrictCommand<Map<String, String>> INFO_KEYSPACE = new RedisStrictCommand<Map<String, String>>("INFO", "KEYSPACE", new StringMapDataDecoder());
    public static final Set<RedisCommand> NO_RETRY_COMMANDS = new HashSet<RedisCommand>(Arrays.asList(RedisCommands.SET_BOOLEAN));
    public static final Set<String> NO_RETRY = new HashSet<String>(Arrays.asList(RedisCommands.RPOPLPUSH.getName(), RedisCommands.LPOP.getName(), RedisCommands.RPOP.getName(), RedisCommands.LPUSH.getName(), RedisCommands.RPUSH.getName(), RedisCommands.LPUSHX.getName(), RedisCommands.RPUSHX.getName(), RedisCommands.GEOADD.getName(), RedisCommands.XADD.getName(), RedisCommands.APPEND.getName(), RedisCommands.DECR.getName(), "DECRBY", RedisCommands.INCR.getName(), RedisCommands.INCRBY.getName(), RedisCommands.ZINCRBY.getName(), "HINCRBYFLOAT", "HINCRBY", "INCRBYFLOAT", RedisCommands.SETNX.getName(), RedisCommands.MSETNX.getName(), RedisCommands.HSETNX.getName()));
    public static final RedisStrictCommand<Long> JSON_STRLEN = new RedisStrictCommand<Long>("JSON.STRLEN");
    public static final RedisCommand<List<Long>> JSON_STRLEN_LIST = new RedisCommand<List<Long>>("JSON.STRLEN", new ObjectListReplayDecoder<Long>(), (Convertor<List<Long>>)new LongReplayConvertor());
    public static final RedisStrictCommand<Long> JSON_STRAPPEND = new RedisStrictCommand<Long>("JSON.STRAPPEND");
    public static final RedisCommand<List<Long>> JSON_STRAPPEND_LIST = new RedisCommand<List<Long>>("JSON.STRAPPEND", new ObjectListReplayDecoder<Long>(), (Convertor<List<Long>>)new LongReplayConvertor());
    public static final RedisCommand<Long> JSON_ARRAPPEND = new RedisCommand<Long>("JSON.ARRAPPEND", (MultiDecoder<Long>)new ListFirstObjectDecoder(), new LongReplayConvertor());
    public static final RedisCommand<List<Long>> JSON_ARRAPPEND_LIST = new RedisCommand<List<Long>>("JSON.ARRAPPEND", new ObjectListReplayDecoder<Long>(), (Convertor<List<Long>>)new LongReplayConvertor());
    public static final RedisStrictCommand<Long> JSON_ARRINDEX = new RedisStrictCommand<Long>("JSON.ARRINDEX");
    public static final RedisCommand<List<Long>> JSON_ARRINDEX_LIST = new RedisCommand<List<Long>>("JSON.ARRINDEX", new ObjectListReplayDecoder<Long>(), (Convertor<List<Long>>)new LongReplayConvertor());
    public static final RedisStrictCommand<Long> JSON_ARRINSERT = new RedisStrictCommand<Long>("JSON.ARRINSERT");
    public static final RedisCommand<List<Long>> JSON_ARRINSERT_LIST = new RedisCommand<List<Long>>("JSON.ARRINSERT", new ObjectListReplayDecoder<Long>(), (Convertor<List<Long>>)new LongReplayConvertor());
    public static final RedisStrictCommand<Long> JSON_ARRLEN = new RedisStrictCommand<Long>("JSON.ARRLEN");
    public static final RedisCommand<List<Long>> JSON_ARRLEN_LIST = new RedisCommand<List<Long>>("JSON.ARRLEN", new ObjectListReplayDecoder<Long>(), (Convertor<List<Long>>)new LongReplayConvertor());
    public static final RedisStrictCommand<Object> JSON_ARRPOP = new RedisStrictCommand<Object>("JSON.ARRPOP");
    public static final RedisCommand<List<Object>> JSON_ARRPOP_LIST = new RedisCommand<List<Object>>("JSON.ARRPOP", new ObjectListReplayDecoder<Object>());
    public static final RedisStrictCommand<Long> JSON_ARRTRIM = new RedisStrictCommand<Long>("JSON.ARRTRIM");
    public static final RedisCommand<List<Long>> JSON_ARRTRIM_LIST = new RedisCommand<List<Long>>("JSON.ARRTRIM", new ObjectListReplayDecoder<Long>(), (Convertor<List<Long>>)new LongReplayConvertor());
    public static final RedisStrictCommand<Long> JSON_OBJLEN = new RedisStrictCommand<Long>("JSON.OBJLEN");
    public static final RedisCommand<List<Long>> JSON_OBJLEN_LIST = new RedisCommand<List<Long>>("JSON.OBJLEN", new ObjectListReplayDecoder<Long>(), (Convertor<List<Long>>)new LongReplayConvertor());
    public static final RedisCommand<List<String>> JSON_OBJKEYS = new RedisCommand<List<String>>("JSON.OBJKEYS", new StringListListReplayDecoder());
    public static final RedisCommand<List<List<String>>> JSON_OBJKEYS_LIST = new RedisCommand<List<List<String>>>("JSON.OBJKEYS", (MultiDecoder<List<List<String>>>)new StringListListReplayDecoder());
    public static final RedisCommand<Boolean> JSON_TOGGLE = new RedisCommand<Boolean>("JSON.TOGGLE", new BooleanReplayConvertor());
    public static final RedisCommand<List<Boolean>> JSON_TOGGLE_LIST = new RedisCommand<List<Boolean>>("JSON.TOGGLE", new ObjectListReplayDecoder<Boolean>(), (Convertor<List<Boolean>>)new BooleanReplayConvertor());
    public static final RedisCommand<JsonType> JSON_TYPE = new RedisCommand<JsonType>("JSON.TYPE", new JsonTypeConvertor());
    public static final RedisStrictCommand<Long> JSON_CLEAR = new RedisStrictCommand<Long>("JSON.CLEAR");
    public static final RedisStrictCommand<Object> JSON_GET = new RedisStrictCommand<Object>("JSON.GET");
    public static final RedisStrictCommand<Void> JSON_DEL = new RedisStrictCommand<Void>("JSON.DEL", new VoidReplayConvertor());
    public static final RedisStrictCommand<Long> JSON_DEL_LONG = new RedisStrictCommand<Long>("JSON.DEL");
    public static final RedisStrictCommand<Boolean> JSON_DEL_BOOLEAN = new RedisStrictCommand<Boolean>("JSON.DEL", new BooleanReplayConvertor());
    public static final RedisStrictCommand<Void> JSON_MSET = new RedisStrictCommand<Void>("JSON.MSET", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> JSON_SET = new RedisStrictCommand<Void>("JSON.SET", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> JSON_MERGE = new RedisStrictCommand<Void>("JSON.MERGE", new VoidReplayConvertor());
    public static final RedisStrictCommand<Boolean> JSON_SET_BOOLEAN = new RedisStrictCommand<Boolean>("JSON.SET", new BooleanNotNullReplayConvertor());
    public static final RedisStrictCommand<Void> FT_CREATE = new RedisStrictCommand<Void>("FT.CREATE", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> FT_ALIASADD = new RedisStrictCommand<Void>("FT.ALIASADD", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> FT_ALIASDEL = new RedisStrictCommand<Void>("FT.ALIASDEL", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> FT_ALIASUPDATE = new RedisStrictCommand<Void>("FT.ALIASUPDATE", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> FT_ALTER = new RedisStrictCommand<Void>("FT.ALTER", new VoidReplayConvertor());
    public static final RedisCommand<Map<String, Map<String, Object>>> FT_SPELLCHECK = new RedisCommand<Map<String, Map<String, Object>>>("FT.SPELLCHECK", (MultiDecoder<Map<String, Map<String, Object>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new StreamObjectMapReplayDecoder(), new ObjectMapReplayDecoder() {
            @Override
            public Map decode(final List parts, final State state) {
                return super.decode(parts.subList(1, parts.size()), state);
            }
        }, new ListFirstObjectDecoder(new EmptyMapConvertor()), new ObjectMapReplayDecoder(true, new CompositeCodec(DoubleCodec.INSTANCE, StringCodec.INSTANCE)) }));
    public static final RedisStrictCommand<Long> FT_DICTADD = new RedisStrictCommand<Long>("FT.DICTADD");
    public static final RedisStrictCommand<Long> FT_DICTDEL = new RedisStrictCommand<Long>("FT.DICTDEL");
    public static final RedisStrictCommand<List<String>> FT_DICTDUMP = new RedisStrictCommand<List<String>>("FT.DICTDUMP", new StringListReplayDecoder());
    public static final RedisStrictCommand<List<String>> FT_LIST = new RedisStrictCommand<List<String>>("FT._LIST", new StringListReplayDecoder());
    public static final RedisStrictCommand<Void> FT_DROPINDEX = new RedisStrictCommand<Void>("FT.DROPINDEX", new VoidReplayConvertor());
    public static final RedisStrictCommand<Void> FT_CURSOR_DEL = new RedisStrictCommand<Void>("FT.CURSOR", "DEL", new VoidReplayConvertor());
    public static final RedisStrictCommand<Map<String, String>> FT_CONFIG_GET = new RedisStrictCommand<Map<String, String>>("FT.CONFIG", "GET", new ObjectMapReplayDecoder<String, String>());
    public static final RedisStrictCommand<Void> FT_CONFIG_SET = new RedisStrictCommand<Void>("FT.CONFIG", "SET", new VoidReplayConvertor());
    public static final RedisCommand<IndexInfo> FT_INFO = new RedisCommand<IndexInfo>("FT.INFO", (MultiDecoder<IndexInfo>)new IndexInfoDecoder());
    public static final RedisCommand<Map<String, List<String>>> FT_SYNDUMP = new RedisCommand<Map<String, List<String>>>("FT.SYNDUMP", (MultiDecoder<Map<String, List<String>>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ObjectMapReplayDecoder(), new ObjectListReplayDecoder() }));
    public static final RedisCommand<Void> FT_SYNUPDATE = new RedisCommand<Void>("FT.SYNUPDATE", new VoidReplayConvertor());
}
