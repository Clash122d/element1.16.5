// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import java.util.Collection;
import java.io.Serializable;
import java.util.AbstractSet;
import org.json.JSONObject;
import me.yic.xc_libs.redis.jedis.exceptions.JedisException;
import java.util.AbstractMap;
import java.util.LinkedHashSet;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import me.yic.xc_libs.redis.jedis.util.JedisByteHashMap;
import java.util.ArrayList;
import me.yic.xc_libs.redis.jedis.util.DoublePrecision;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import java.util.HashMap;
import java.util.Iterator;
import me.yic.xc_libs.redis.jedis.timeseries.TSKeyValue;
import me.yic.xc_libs.redis.jedis.timeseries.TSKeyedElements;
import me.yic.xc_libs.redis.jedis.timeseries.TSElement;
import me.yic.xc_libs.redis.jedis.search.aggr.AggregationResult;
import org.json.JSONArray;
import me.yic.xc_libs.redis.jedis.resps.LibraryInfo;
import me.yic.xc_libs.redis.jedis.resps.LCSMatchResult;
import me.yic.xc_libs.redis.jedis.resps.StreamPendingSummary;
import me.yic.xc_libs.redis.jedis.resps.StreamFullInfo;
import me.yic.xc_libs.redis.jedis.resps.StreamGroupFullInfo;
import me.yic.xc_libs.redis.jedis.resps.StreamConsumerFullInfo;
import me.yic.xc_libs.redis.jedis.resps.StreamConsumersInfo;
import me.yic.xc_libs.redis.jedis.resps.StreamGroupInfo;
import me.yic.xc_libs.redis.jedis.resps.StreamInfo;
import me.yic.xc_libs.redis.jedis.resps.StreamPendingEntry;
import me.yic.xc_libs.redis.jedis.resps.StreamEntry;
import me.yic.xc_libs.redis.jedis.resps.AccessControlLogEntry;
import me.yic.xc_libs.redis.jedis.resps.AccessControlUser;
import me.yic.xc_libs.redis.jedis.resps.CommandInfo;
import me.yic.xc_libs.redis.jedis.resps.CommandDocument;
import me.yic.xc_libs.redis.jedis.resps.GeoRadiusResponse;
import me.yic.xc_libs.redis.jedis.resps.ScanResult;
import me.yic.xc_libs.redis.jedis.resps.KeyedZSetElement;
import me.yic.xc_libs.redis.jedis.resps.Tuple;
import me.yic.xc_libs.redis.jedis.util.KeyValue;
import me.yic.xc_libs.redis.jedis.resps.KeyedListElement;
import java.util.Set;
import java.util.Map;
import java.util.List;

public final class BuilderFactory
{
    public static final Builder<Object> RAW_OBJECT;
    public static final Builder<List<Object>> RAW_OBJECT_LIST;
    public static final Builder<Object> ENCODED_OBJECT;
    public static final Builder<List<Object>> ENCODED_OBJECT_LIST;
    public static final Builder<Map<String, Object>> ENCODED_OBJECT_MAP;
    public static final Builder<Long> LONG;
    public static final Builder<List<Long>> LONG_LIST;
    public static final Builder<Double> DOUBLE;
    public static final Builder<List<Double>> DOUBLE_LIST;
    public static final Builder<Boolean> BOOLEAN;
    public static final Builder<List<Boolean>> BOOLEAN_LIST;
    public static final Builder<List<Boolean>> BOOLEAN_WITH_ERROR_LIST;
    public static final Builder<byte[]> BYTE_ARRAY;
    public static final Builder<List<byte[]>> BYTE_ARRAY_LIST;
    public static final Builder<byte[]> BINARY;
    public static final Builder<List<byte[]>> BINARY_LIST;
    public static final Builder<Set<byte[]>> BINARY_SET;
    public static final Builder<Map<byte[], byte[]>> BINARY_MAP;
    public static final Builder<String> STRING;
    public static final Builder<List<String>> STRING_LIST;
    public static final Builder<Set<String>> STRING_SET;
    public static final Builder<Set<String>> STRING_ORDERED_SET;
    public static final Builder<Map<String, String>> STRING_MAP;
    public static final Builder<KeyedListElement> KEYED_LIST_ELEMENT;
    public static final Builder<KeyValue<String, List<String>>> KEYED_STRING_LIST;
    public static final Builder<List<KeyValue<String, List<String>>>> KEYED_STRING_LIST_LIST;
    public static final Builder<KeyValue<byte[], List<byte[]>>> KEYED_BINARY_LIST;
    public static final Builder<Tuple> TUPLE;
    public static final Builder<KeyedZSetElement> KEYED_ZSET_ELEMENT;
    public static final Builder<List<Tuple>> TUPLE_LIST;
    public static final Builder<Set<Tuple>> TUPLE_ZSET;
    private static final Builder<List<Tuple>> TUPLE_LIST_FROM_PAIRS;
    public static final Builder<KeyValue<String, List<Tuple>>> KEYED_TUPLE_LIST;
    public static final Builder<KeyValue<byte[], List<Tuple>>> BINARY_KEYED_TUPLE_LIST;
    public static final Builder<ScanResult<String>> SCAN_RESPONSE;
    public static final Builder<ScanResult<Map.Entry<String, String>>> HSCAN_RESPONSE;
    public static final Builder<ScanResult<String>> SSCAN_RESPONSE;
    public static final Builder<ScanResult<Tuple>> ZSCAN_RESPONSE;
    public static final Builder<ScanResult<byte[]>> SCAN_BINARY_RESPONSE;
    public static final Builder<ScanResult<Map.Entry<byte[], byte[]>>> HSCAN_BINARY_RESPONSE;
    public static final Builder<ScanResult<byte[]>> SSCAN_BINARY_RESPONSE;
    public static final Builder<Map<String, Long>> PUBSUB_NUMSUB_MAP;
    public static final Builder<List<GeoCoordinate>> GEO_COORDINATE_LIST;
    public static final Builder<List<GeoRadiusResponse>> GEORADIUS_WITH_PARAMS_RESULT;
    public static final Builder<Map<String, CommandDocument>> COMMAND_DOCS_RESPONSE;
    public static final Builder<Map<String, CommandInfo>> COMMAND_INFO_RESPONSE;
    public static final Builder<List<Module>> MODULE_LIST;
    public static final Builder<AccessControlUser> ACCESS_CONTROL_USER;
    public static final Builder<List<AccessControlLogEntry>> ACCESS_CONTROL_LOG_ENTRY_LIST;
    public static final Builder<StreamEntryID> STREAM_ENTRY_ID;
    public static final Builder<List<StreamEntryID>> STREAM_ENTRY_ID_LIST;
    public static final Builder<StreamEntry> STREAM_ENTRY;
    public static final Builder<List<StreamEntry>> STREAM_ENTRY_LIST;
    public static final Builder<Map.Entry<StreamEntryID, List<StreamEntry>>> STREAM_AUTO_CLAIM_RESPONSE;
    public static final Builder<Map.Entry<StreamEntryID, List<StreamEntryID>>> STREAM_AUTO_CLAIM_ID_RESPONSE;
    public static final Builder<List<Map.Entry<String, List<StreamEntry>>>> STREAM_READ_RESPONSE;
    public static final Builder<List<StreamPendingEntry>> STREAM_PENDING_ENTRY_LIST;
    public static final Builder<StreamInfo> STREAM_INFO;
    public static final Builder<List<StreamGroupInfo>> STREAM_GROUP_INFO_LIST;
    public static final Builder<List<StreamConsumersInfo>> STREAM_CONSUMERS_INFO_LIST;
    private static final Builder<List<StreamConsumerFullInfo>> STREAM_CONSUMER_FULL_INFO_LIST;
    private static final Builder<List<StreamGroupFullInfo>> STREAM_GROUP_FULL_INFO_LIST;
    public static final Builder<StreamFullInfo> STREAM_INFO_FULL;
    public static final Builder<StreamPendingSummary> STREAM_PENDING_SUMMARY;
    public static final Builder<LCSMatchResult> STR_ALGO_LCS_RESULT_BUILDER;
    public static final Builder<Map<String, String>> STRING_MAP_FROM_PAIRS;
    public static final Builder<List<LibraryInfo>> LIBRARY_LIST;
    public static final Builder<Class<?>> JSON_TYPE;
    public static final Builder<List<Class<?>>> JSON_TYPE_LIST;
    public static final Builder<Object> JSON_OBJECT;
    public static final Builder<JSONArray> JSON_ARRAY;
    public static final Builder<List<JSONArray>> JSON_ARRAY_LIST;
    public static final Builder<List<List<String>>> STRING_LIST_LIST;
    public static final Builder<List<List<Object>>> ENCODED_OBJECT_LIST_LIST;
    public static final Builder<AggregationResult> SEARCH_AGGREGATION_RESULT;
    public static final Builder<AggregationResult> SEARCH_AGGREGATION_RESULT_WITH_CURSOR;
    public static final Builder<Map<String, List<String>>> SEARCH_SYNONYM_GROUPS;
    public static final Builder<TSElement> TIMESERIES_ELEMENT;
    public static final Builder<List<TSElement>> TIMESERIES_ELEMENT_LIST;
    public static final Builder<List<TSKeyedElements>> TIMESERIES_MRANGE_RESPONSE;
    public static final Builder<List<TSKeyValue<TSElement>>> TIMESERIES_MGET_RESPONSE;
    public static final Builder<Map.Entry<Long, byte[]>> BLOOM_SCANDUMP_RESPONSE;
    
    private static Map<String, Object> createMapFromDecodingFunctions(final Iterator<Object> iterator, final Map<String, Builder> mappingFunctions) {
        final Map<String, Object> resultMap = new HashMap<String, Object>();
        while (iterator.hasNext()) {
            final String mapKey = BuilderFactory.STRING.build(iterator.next());
            if (mappingFunctions.containsKey(mapKey)) {
                resultMap.put(mapKey, mappingFunctions.get(mapKey).build(iterator.next()));
            }
            else {
                final Object unknownData = iterator.next();
                for (final Builder b : mappingFunctions.values()) {
                    try {
                        resultMap.put(mapKey, b.build(unknownData));
                    }
                    catch (final ClassCastException ex) {
                        continue;
                    }
                    break;
                }
            }
        }
        return resultMap;
    }
    
    private BuilderFactory() {
        throw new InstantiationError("Must not instantiate this class");
    }
    
    static {
        RAW_OBJECT = new Builder<Object>() {
            @Override
            public Object build(final Object data) {
                return data;
            }
            
            @Override
            public String toString() {
                return "Object";
            }
        };
        RAW_OBJECT_LIST = new Builder<List<Object>>() {
            @Override
            public List<Object> build(final Object data) {
                return (List)data;
            }
            
            @Override
            public String toString() {
                return "List<Object>";
            }
        };
        ENCODED_OBJECT = new Builder<Object>() {
            @Override
            public Object build(final Object data) {
                return SafeEncoder.encodeObject(data);
            }
            
            @Override
            public String toString() {
                return "Object";
            }
        };
        ENCODED_OBJECT_LIST = new Builder<List<Object>>() {
            @Override
            public List<Object> build(final Object data) {
                return (List)SafeEncoder.encodeObject(data);
            }
            
            @Override
            public String toString() {
                return "List<Object>";
            }
        };
        ENCODED_OBJECT_MAP = new Builder<Map<String, Object>>() {
            @Override
            public Map<String, Object> build(final Object data) {
                final List list = (List)data;
                final Map<String, Object> map = new HashMap<String, Object>(list.size() / 2, 1.0f);
                final Iterator iterator = list.iterator();
                while (iterator.hasNext()) {
                    map.put(BuilderFactory.STRING.build(iterator.next()), BuilderFactory.ENCODED_OBJECT.build(iterator.next()));
                }
                return map;
            }
        };
        LONG = new Builder<Long>() {
            @Override
            public Long build(final Object data) {
                return (Long)data;
            }
            
            @Override
            public String toString() {
                return "Long";
            }
        };
        LONG_LIST = new Builder<List<Long>>() {
            @Override
            public List<Long> build(final Object data) {
                if (null == data) {
                    return null;
                }
                return (List)data;
            }
            
            @Override
            public String toString() {
                return "List<Long>";
            }
        };
        DOUBLE = new Builder<Double>() {
            @Override
            public Double build(final Object data) {
                return DoublePrecision.parseFloatingPointNumber(BuilderFactory.STRING.build(data));
            }
            
            @Override
            public String toString() {
                return "Double";
            }
        };
        DOUBLE_LIST = new Builder<List<Double>>() {
            @Override
            public List<Double> build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<byte[]> values = (List<byte[]>)data;
                final List<Double> doubles = new ArrayList<Double>(values.size());
                for (final byte[] value : values) {
                    doubles.add(BuilderFactory.DOUBLE.build(value));
                }
                return doubles;
            }
            
            @Override
            public String toString() {
                return "List<Double>";
            }
        };
        BOOLEAN = new Builder<Boolean>() {
            @Override
            public Boolean build(final Object data) {
                if (data == null) {
                    return null;
                }
                return (long)data == 1L;
            }
            
            @Override
            public String toString() {
                return "Boolean";
            }
        };
        BOOLEAN_LIST = new Builder<List<Boolean>>() {
            @Override
            public List<Boolean> build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<Long> longs = (List<Long>)data;
                final List<Boolean> booleans = new ArrayList<Boolean>(longs.size());
                for (final Long value : longs) {
                    booleans.add((value == null) ? null : Boolean.valueOf(value == 1L));
                }
                return booleans;
            }
            
            @Override
            public String toString() {
                return "List<Boolean>";
            }
        };
        BOOLEAN_WITH_ERROR_LIST = new Builder<List<Boolean>>() {
            @Override
            public List<Boolean> build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<Object> longs = (List<Object>)data;
                final List<Boolean> booleans = new ArrayList<Boolean>(longs.size());
                for (final Object value : longs) {
                    Boolean bool = null;
                    if (value != null && value instanceof Long) {
                        final long longValue = (long)value;
                        if (longValue == 1L) {
                            bool = Boolean.TRUE;
                        }
                        else if (longValue == 0L) {
                            bool = Boolean.FALSE;
                        }
                    }
                    booleans.add(bool);
                }
                return booleans;
            }
            
            @Override
            public String toString() {
                return "List<Boolean>";
            }
        };
        BYTE_ARRAY = new Builder<byte[]>() {
            @Override
            public byte[] build(final Object data) {
                return (byte[])data;
            }
            
            @Override
            public String toString() {
                return "byte[]";
            }
        };
        BYTE_ARRAY_LIST = new Builder<List<byte[]>>() {
            @Override
            public List<byte[]> build(final Object data) {
                if (null == data) {
                    return null;
                }
                return (List)data;
            }
            
            @Override
            public String toString() {
                return "List<byte[]>";
            }
        };
        BINARY = new Builder<byte[]>() {
            @Override
            public byte[] build(final Object data) {
                return (byte[])data;
            }
            
            @Override
            public String toString() {
                return "byte[]";
            }
        };
        BINARY_LIST = new Builder<List<byte[]>>() {
            @Override
            public List<byte[]> build(final Object data) {
                return (List)data;
            }
            
            @Override
            public String toString() {
                return "List<byte[]>";
            }
        };
        BINARY_SET = new Builder<Set<byte[]>>() {
            @Override
            public Set<byte[]> build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<byte[]> l = BuilderFactory.BINARY_LIST.build(data);
                return SetFromList.of(l);
            }
            
            @Override
            public String toString() {
                return "Set<byte[]>";
            }
        };
        BINARY_MAP = new Builder<Map<byte[], byte[]>>() {
            @Override
            public Map<byte[], byte[]> build(final Object data) {
                final List<byte[]> flatHash = (List<byte[]>)data;
                final Map<byte[], byte[]> hash = new JedisByteHashMap();
                final Iterator<byte[]> iterator = flatHash.iterator();
                while (iterator.hasNext()) {
                    hash.put(iterator.next(), iterator.next());
                }
                return hash;
            }
            
            @Override
            public String toString() {
                return "Map<byte[], byte[]>";
            }
        };
        STRING = new Builder<String>() {
            @Override
            public String build(final Object data) {
                return (data == null) ? null : SafeEncoder.encode((byte[])data);
            }
            
            @Override
            public String toString() {
                return "String";
            }
        };
        STRING_LIST = new Builder<List<String>>() {
            @Override
            public List<String> build(final Object data) {
                if (null == data) {
                    return null;
                }
                return (List)((List)data).stream().map(BuilderFactory.STRING::build).collect(Collectors.toList());
            }
            
            @Override
            public String toString() {
                return "List<String>";
            }
        };
        STRING_SET = new Builder<Set<String>>() {
            @Override
            public Set<String> build(final Object data) {
                if (null == data) {
                    return null;
                }
                return (Set)((List)data).stream().map(BuilderFactory.STRING::build).collect(Collectors.toSet());
            }
            
            @Override
            public String toString() {
                return "Set<String>";
            }
        };
        STRING_ORDERED_SET = new Builder<Set<String>>() {
            @Override
            public Set<String> build(final Object data) {
                if (null == data) {
                    return null;
                }
                return (Set)((List)data).stream().map(BuilderFactory.STRING::build).collect(Collectors.toCollection(LinkedHashSet::new));
            }
            
            @Override
            public String toString() {
                return "Set<String>";
            }
        };
        STRING_MAP = new Builder<Map<String, String>>() {
            @Override
            public Map<String, String> build(final Object data) {
                final List<byte[]> flatHash = (List<byte[]>)data;
                final Map<String, String> hash = new HashMap<String, String>(flatHash.size() / 2, 1.0f);
                final Iterator<byte[]> iterator = flatHash.iterator();
                while (iterator.hasNext()) {
                    hash.put(SafeEncoder.encode(iterator.next()), SafeEncoder.encode(iterator.next()));
                }
                return hash;
            }
            
            @Override
            public String toString() {
                return "Map<String, String>";
            }
        };
        KEYED_LIST_ELEMENT = new Builder<KeyedListElement>() {
            @Override
            public KeyedListElement build(final Object data) {
                if (data == null) {
                    return null;
                }
                final List<byte[]> l = (List<byte[]>)data;
                return new KeyedListElement(l.get(0), l.get(1));
            }
            
            @Override
            public String toString() {
                return "KeyedListElement";
            }
        };
        KEYED_STRING_LIST = new Builder<KeyValue<String, List<String>>>() {
            @Override
            public KeyValue<String, List<String>> build(final Object data) {
                if (data == null) {
                    return null;
                }
                final List<byte[]> l = (List<byte[]>)data;
                return new KeyValue<String, List<String>>(BuilderFactory.STRING.build(l.get(0)), BuilderFactory.STRING_LIST.build(l.get(1)));
            }
            
            @Override
            public String toString() {
                return "KeyValue<String, List<String>>";
            }
        };
        KEYED_STRING_LIST_LIST = new Builder<List<KeyValue<String, List<String>>>>() {
            @Override
            public List<KeyValue<String, List<String>>> build(final Object data) {
                final List<Object> list = (List<Object>)data;
                return list.stream().map((Function<? super Object, ?>)BuilderFactory.KEYED_STRING_LIST::build).collect((Collector<? super Object, ?, List<KeyValue<String, List<String>>>>)Collectors.toList());
            }
        };
        KEYED_BINARY_LIST = new Builder<KeyValue<byte[], List<byte[]>>>() {
            @Override
            public KeyValue<byte[], List<byte[]>> build(final Object data) {
                if (data == null) {
                    return null;
                }
                final List<byte[]> l = (List<byte[]>)data;
                return new KeyValue<byte[], List<byte[]>>(BuilderFactory.BINARY.build(l.get(0)), BuilderFactory.BINARY_LIST.build(l.get(1)));
            }
            
            @Override
            public String toString() {
                return "KeyValue<byte[], List<byte[]>>";
            }
        };
        TUPLE = new Builder<Tuple>() {
            @Override
            public Tuple build(final Object data) {
                final List<byte[]> l = (List<byte[]>)data;
                if (l.isEmpty()) {
                    return null;
                }
                return new Tuple(l.get(0), BuilderFactory.DOUBLE.build(l.get(1)));
            }
            
            @Override
            public String toString() {
                return "Tuple";
            }
        };
        KEYED_ZSET_ELEMENT = new Builder<KeyedZSetElement>() {
            @Override
            public KeyedZSetElement build(final Object data) {
                final List<byte[]> l = (List<byte[]>)data;
                if (l.isEmpty()) {
                    return null;
                }
                return new KeyedZSetElement(l.get(0), l.get(1), BuilderFactory.DOUBLE.build(l.get(2)));
            }
            
            @Override
            public String toString() {
                return "KeyedZSetElement";
            }
        };
        TUPLE_LIST = new Builder<List<Tuple>>() {
            @Override
            public List<Tuple> build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<byte[]> l = (List<byte[]>)data;
                final List<Tuple> result = new ArrayList<Tuple>(l.size() / 2);
                final Iterator<byte[]> iterator = l.iterator();
                while (iterator.hasNext()) {
                    result.add(new Tuple(iterator.next(), BuilderFactory.DOUBLE.build(iterator.next())));
                }
                return result;
            }
            
            @Override
            public String toString() {
                return "List<Tuple>";
            }
        };
        TUPLE_ZSET = new Builder<Set<Tuple>>() {
            @Override
            public Set<Tuple> build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<byte[]> l = (List<byte[]>)data;
                final Set<Tuple> result = new LinkedHashSet<Tuple>(l.size() / 2, 1.0f);
                final Iterator<byte[]> iterator = l.iterator();
                while (iterator.hasNext()) {
                    result.add(new Tuple(iterator.next(), BuilderFactory.DOUBLE.build(iterator.next())));
                }
                return result;
            }
            
            @Override
            public String toString() {
                return "ZSet<Tuple>";
            }
        };
        TUPLE_LIST_FROM_PAIRS = new Builder<List<Tuple>>() {
            @Override
            public List<Tuple> build(final Object data) {
                if (data == null) {
                    return null;
                }
                return (List)((List)data).stream().map(o -> o).map(p -> BuilderFactory.TUPLE.build(p)).collect(Collectors.toList());
            }
            
            @Override
            public String toString() {
                return "List<Tuple>";
            }
        };
        KEYED_TUPLE_LIST = new Builder<KeyValue<String, List<Tuple>>>() {
            @Override
            public KeyValue<String, List<Tuple>> build(final Object data) {
                if (data == null) {
                    return null;
                }
                final List<Object> l = (List<Object>)data;
                return new KeyValue<String, List<Tuple>>(BuilderFactory.STRING.build(l.get(0)), BuilderFactory.TUPLE_LIST_FROM_PAIRS.build(l.get(1)));
            }
            
            @Override
            public String toString() {
                return "KeyValue<String, List<Tuple>>";
            }
        };
        BINARY_KEYED_TUPLE_LIST = new Builder<KeyValue<byte[], List<Tuple>>>() {
            @Override
            public KeyValue<byte[], List<Tuple>> build(final Object data) {
                if (data == null) {
                    return null;
                }
                final List<Object> l = (List<Object>)data;
                return new KeyValue<byte[], List<Tuple>>(BuilderFactory.BINARY.build(l.get(0)), BuilderFactory.TUPLE_LIST_FROM_PAIRS.build(l.get(1)));
            }
            
            @Override
            public String toString() {
                return "KeyValue<byte[], List<Tuple>>";
            }
        };
        SCAN_RESPONSE = new Builder<ScanResult<String>>() {
            @Override
            public ScanResult<String> build(final Object data) {
                final List<Object> result = (List<Object>)data;
                final String newcursor = new String(result.get(0));
                final List<byte[]> rawResults = result.get(1);
                final List<String> results = new ArrayList<String>(rawResults.size());
                for (final byte[] bs : rawResults) {
                    results.add(SafeEncoder.encode(bs));
                }
                return new ScanResult<String>(newcursor, results);
            }
        };
        HSCAN_RESPONSE = new Builder<ScanResult<Map.Entry<String, String>>>() {
            @Override
            public ScanResult<Map.Entry<String, String>> build(final Object data) {
                final List<Object> result = (List<Object>)data;
                final String newcursor = new String(result.get(0));
                final List<byte[]> rawResults = result.get(1);
                final List<Map.Entry<String, String>> results = new ArrayList<Map.Entry<String, String>>(rawResults.size() / 2);
                final Iterator<byte[]> iterator = rawResults.iterator();
                while (iterator.hasNext()) {
                    results.add(new AbstractMap.SimpleEntry<String, String>(SafeEncoder.encode(iterator.next()), SafeEncoder.encode(iterator.next())));
                }
                return new ScanResult<Map.Entry<String, String>>(newcursor, results);
            }
        };
        SSCAN_RESPONSE = new Builder<ScanResult<String>>() {
            @Override
            public ScanResult<String> build(final Object data) {
                final List<Object> result = (List<Object>)data;
                final String newcursor = new String(result.get(0));
                final List<byte[]> rawResults = result.get(1);
                final List<String> results = new ArrayList<String>(rawResults.size());
                for (final byte[] bs : rawResults) {
                    results.add(SafeEncoder.encode(bs));
                }
                return new ScanResult<String>(newcursor, results);
            }
        };
        ZSCAN_RESPONSE = new Builder<ScanResult<Tuple>>() {
            @Override
            public ScanResult<Tuple> build(final Object data) {
                final List<Object> result = (List<Object>)data;
                final String newcursor = new String(result.get(0));
                final List<byte[]> rawResults = result.get(1);
                final List<Tuple> results = new ArrayList<Tuple>(rawResults.size() / 2);
                final Iterator<byte[]> iterator = rawResults.iterator();
                while (iterator.hasNext()) {
                    results.add(new Tuple(iterator.next(), BuilderFactory.DOUBLE.build(iterator.next())));
                }
                return new ScanResult<Tuple>(newcursor, results);
            }
        };
        SCAN_BINARY_RESPONSE = new Builder<ScanResult<byte[]>>() {
            @Override
            public ScanResult<byte[]> build(final Object data) {
                final List<Object> result = (List<Object>)data;
                final byte[] newcursor = result.get(0);
                final List<byte[]> rawResults = result.get(1);
                return new ScanResult<byte[]>(newcursor, rawResults);
            }
        };
        HSCAN_BINARY_RESPONSE = new Builder<ScanResult<Map.Entry<byte[], byte[]>>>() {
            @Override
            public ScanResult<Map.Entry<byte[], byte[]>> build(final Object data) {
                final List<Object> result = (List<Object>)data;
                final byte[] newcursor = result.get(0);
                final List<byte[]> rawResults = result.get(1);
                final List<Map.Entry<byte[], byte[]>> results = new ArrayList<Map.Entry<byte[], byte[]>>(rawResults.size() / 2);
                final Iterator<byte[]> iterator = rawResults.iterator();
                while (iterator.hasNext()) {
                    results.add(new AbstractMap.SimpleEntry<byte[], byte[]>(iterator.next(), iterator.next()));
                }
                return new ScanResult<Map.Entry<byte[], byte[]>>(newcursor, results);
            }
        };
        SSCAN_BINARY_RESPONSE = new Builder<ScanResult<byte[]>>() {
            @Override
            public ScanResult<byte[]> build(final Object data) {
                final List<Object> result = (List<Object>)data;
                final byte[] newcursor = result.get(0);
                final List<byte[]> rawResults = result.get(1);
                return new ScanResult<byte[]>(newcursor, rawResults);
            }
        };
        PUBSUB_NUMSUB_MAP = new Builder<Map<String, Long>>() {
            @Override
            public Map<String, Long> build(final Object data) {
                final List<Object> flatHash = (List<Object>)data;
                final Map<String, Long> hash = new HashMap<String, Long>(flatHash.size() / 2, 1.0f);
                final Iterator<Object> iterator = flatHash.iterator();
                while (iterator.hasNext()) {
                    hash.put(SafeEncoder.encode(iterator.next()), iterator.next());
                }
                return hash;
            }
            
            @Override
            public String toString() {
                return "PUBSUB_NUMSUB_MAP<String, String>";
            }
        };
        GEO_COORDINATE_LIST = new Builder<List<GeoCoordinate>>() {
            @Override
            public List<GeoCoordinate> build(final Object data) {
                if (null == data) {
                    return null;
                }
                return this.interpretGeoposResult((List<Object>)data);
            }
            
            @Override
            public String toString() {
                return "List<GeoCoordinate>";
            }
            
            private List<GeoCoordinate> interpretGeoposResult(final List<Object> responses) {
                final List<GeoCoordinate> responseCoordinate = new ArrayList<GeoCoordinate>(responses.size());
                for (final Object response : responses) {
                    if (response == null) {
                        responseCoordinate.add(null);
                    }
                    else {
                        final List<Object> respList = (List<Object>)response;
                        final GeoCoordinate coord = new GeoCoordinate(BuilderFactory.DOUBLE.build(respList.get(0)), BuilderFactory.DOUBLE.build(respList.get(1)));
                        responseCoordinate.add(coord);
                    }
                }
                return responseCoordinate;
            }
        };
        GEORADIUS_WITH_PARAMS_RESULT = new Builder<List<GeoRadiusResponse>>() {
            @Override
            public List<GeoRadiusResponse> build(final Object data) {
                if (data == null) {
                    return null;
                }
                final List<Object> objectList = (List<Object>)data;
                final List<GeoRadiusResponse> responses = new ArrayList<GeoRadiusResponse>(objectList.size());
                if (objectList.isEmpty()) {
                    return responses;
                }
                if (objectList.get(0) instanceof List) {
                    for (final Object obj : objectList) {
                        final List<Object> informations = (List<Object>)obj;
                        final GeoRadiusResponse resp = new GeoRadiusResponse(informations.get(0));
                        for (int size = informations.size(), idx = 1; idx < size; ++idx) {
                            final Object info = informations.get(idx);
                            if (info instanceof List) {
                                final List<Object> coord = (List<Object>)info;
                                resp.setCoordinate(new GeoCoordinate(BuilderFactory.DOUBLE.build(coord.get(0)), BuilderFactory.DOUBLE.build(coord.get(1))));
                            }
                            else if (info instanceof Long) {
                                resp.setRawScore(BuilderFactory.LONG.build(info));
                            }
                            else {
                                resp.setDistance(BuilderFactory.DOUBLE.build(info));
                            }
                        }
                        responses.add(resp);
                    }
                }
                else {
                    for (final Object obj2 : objectList) {
                        responses.add(new GeoRadiusResponse((byte[])obj2));
                    }
                }
                return responses;
            }
            
            @Override
            public String toString() {
                return "GeoRadiusWithParamsResult";
            }
        };
        COMMAND_DOCS_RESPONSE = new Builder<Map<String, CommandDocument>>() {
            @Override
            public Map<String, CommandDocument> build(final Object data) {
                if (data == null) {
                    return null;
                }
                final List<Object> list = (List<Object>)data;
                final Map<String, CommandDocument> map = new HashMap<String, CommandDocument>(list.size() / 2, 1.0f);
                int i = 0;
                while (i < list.size()) {
                    final String name = BuilderFactory.STRING.build(list.get(i++));
                    final CommandDocument doc = CommandDocument.COMMAND_DOCUMENT_BUILDER.build(list.get(i++));
                    map.put(name, doc);
                }
                return map;
            }
        };
        COMMAND_INFO_RESPONSE = new Builder<Map<String, CommandInfo>>() {
            @Override
            public Map<String, CommandInfo> build(final Object data) {
                if (data == null) {
                    return null;
                }
                final List<Object> rawList = (List<Object>)data;
                final Map<String, CommandInfo> map = new HashMap<String, CommandInfo>(rawList.size());
                for (final Object rawCommandInfo : rawList) {
                    if (rawCommandInfo == null) {
                        continue;
                    }
                    final List<Object> commandInfo = (List<Object>)rawCommandInfo;
                    final String name = BuilderFactory.STRING.build(commandInfo.get(0));
                    final CommandInfo info = CommandInfo.COMMAND_INFO_BUILDER.build(commandInfo);
                    map.put(name, info);
                }
                return map;
            }
        };
        MODULE_LIST = new Builder<List<Module>>() {
            @Override
            public List<Module> build(final Object data) {
                if (data == null) {
                    return null;
                }
                final List<List<Object>> objectList = (List<List<Object>>)data;
                final List<Module> responses = new ArrayList<Module>(objectList.size());
                if (objectList.isEmpty()) {
                    return responses;
                }
                for (final List<Object> moduleResp : objectList) {
                    final Module m = new Module(SafeEncoder.encode(moduleResp.get(1)), moduleResp.get(3).intValue());
                    responses.add(m);
                }
                return responses;
            }
            
            @Override
            public String toString() {
                return "List<Module>";
            }
        };
        ACCESS_CONTROL_USER = new Builder<AccessControlUser>() {
            @Override
            public AccessControlUser build(final Object data) {
                if (data == null) {
                    return null;
                }
                final List<Object> objectList = (List<Object>)data;
                if (objectList.isEmpty()) {
                    return null;
                }
                final AccessControlUser accessControlUser = new AccessControlUser();
                final List<Object> flags = objectList.get(1);
                for (final Object f : flags) {
                    accessControlUser.addFlag(SafeEncoder.encode((byte[])f));
                }
                final List<Object> passwords = objectList.get(3);
                for (final Object p : passwords) {
                    accessControlUser.addPassword(SafeEncoder.encode((byte[])p));
                }
                accessControlUser.setCommands(SafeEncoder.encode(objectList.get(5)));
                final boolean withSelectors = objectList.size() >= 12;
                if (!withSelectors) {
                    final List<Object> keys = objectList.get(7);
                    for (final Object k : keys) {
                        accessControlUser.addKey(SafeEncoder.encode((byte[])k));
                    }
                    if (objectList.size() >= 10) {
                        final List<Object> channels = objectList.get(9);
                        for (final Object channel : channels) {
                            accessControlUser.addChannel(SafeEncoder.encode((byte[])channel));
                        }
                    }
                }
                else {
                    accessControlUser.addKeys(SafeEncoder.encode(objectList.get(7)));
                    accessControlUser.addChannels(SafeEncoder.encode(objectList.get(9)));
                }
                return accessControlUser;
            }
            
            @Override
            public String toString() {
                return "AccessControlUser";
            }
        };
        ACCESS_CONTROL_LOG_ENTRY_LIST = new Builder<List<AccessControlLogEntry>>() {
            private final Map<String, Builder> mappingFunctions = this.createDecoderMap();
            
            private Map<String, Builder> createDecoderMap() {
                final Map<String, Builder> tempMappingFunctions = new HashMap<String, Builder>();
                tempMappingFunctions.put("count", BuilderFactory.LONG);
                tempMappingFunctions.put("reason", BuilderFactory.STRING);
                tempMappingFunctions.put("context", BuilderFactory.STRING);
                tempMappingFunctions.put("object", BuilderFactory.STRING);
                tempMappingFunctions.put("username", BuilderFactory.STRING);
                tempMappingFunctions.put("age-seconds", BuilderFactory.STRING);
                tempMappingFunctions.put("client-info", BuilderFactory.STRING);
                return tempMappingFunctions;
            }
            
            @Override
            public List<AccessControlLogEntry> build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<AccessControlLogEntry> list = new ArrayList<AccessControlLogEntry>();
                final List<List<Object>> logEntries = (List<List<Object>>)data;
                for (final List<Object> logEntryData : logEntries) {
                    final Iterator<Object> logEntryDataIterator = logEntryData.iterator();
                    final AccessControlLogEntry accessControlLogEntry = new AccessControlLogEntry(createMapFromDecodingFunctions(logEntryDataIterator, this.mappingFunctions));
                    list.add(accessControlLogEntry);
                }
                return list;
            }
            
            @Override
            public String toString() {
                return "List<AccessControlLogEntry>";
            }
        };
        STREAM_ENTRY_ID = new Builder<StreamEntryID>() {
            @Override
            public StreamEntryID build(final Object data) {
                if (null == data) {
                    return null;
                }
                final String id = SafeEncoder.encode((byte[])data);
                return new StreamEntryID(id);
            }
            
            @Override
            public String toString() {
                return "StreamEntryID";
            }
        };
        STREAM_ENTRY_ID_LIST = new Builder<List<StreamEntryID>>() {
            @Override
            public List<StreamEntryID> build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<Object> objectList = (List<Object>)data;
                final List<StreamEntryID> responses = new ArrayList<StreamEntryID>(objectList.size());
                if (!objectList.isEmpty()) {
                    for (final Object object : objectList) {
                        responses.add(BuilderFactory.STREAM_ENTRY_ID.build(object));
                    }
                }
                return responses;
            }
        };
        STREAM_ENTRY = new Builder<StreamEntry>() {
            @Override
            public StreamEntry build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<Object> objectList = (List<Object>)data;
                if (objectList.isEmpty()) {
                    return null;
                }
                final String entryIdString = SafeEncoder.encode(objectList.get(0));
                final StreamEntryID entryID = new StreamEntryID(entryIdString);
                final List<byte[]> hash = objectList.get(1);
                final Iterator<byte[]> hashIterator = hash.iterator();
                final Map<String, String> map = new HashMap<String, String>(hash.size() / 2, 1.0f);
                while (hashIterator.hasNext()) {
                    map.put(SafeEncoder.encode(hashIterator.next()), SafeEncoder.encode(hashIterator.next()));
                }
                return new StreamEntry(entryID, map);
            }
            
            @Override
            public String toString() {
                return "StreamEntry";
            }
        };
        STREAM_ENTRY_LIST = new Builder<List<StreamEntry>>() {
            @Override
            public List<StreamEntry> build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<ArrayList<Object>> objectList = (List<ArrayList<Object>>)data;
                final List<StreamEntry> responses = new ArrayList<StreamEntry>(objectList.size() / 2);
                if (objectList.isEmpty()) {
                    return responses;
                }
                for (final ArrayList<Object> res : objectList) {
                    if (res == null) {
                        responses.add(null);
                    }
                    else {
                        final String entryIdString = SafeEncoder.encode(res.get(0));
                        final StreamEntryID entryID = new StreamEntryID(entryIdString);
                        final List<byte[]> hash = res.get(1);
                        if (hash == null) {
                            responses.add(new StreamEntry(entryID, null));
                        }
                        else {
                            final Iterator<byte[]> hashIterator = hash.iterator();
                            final Map<String, String> map = new HashMap<String, String>(hash.size() / 2, 1.0f);
                            while (hashIterator.hasNext()) {
                                map.put(SafeEncoder.encode(hashIterator.next()), SafeEncoder.encode(hashIterator.next()));
                            }
                            responses.add(new StreamEntry(entryID, map));
                        }
                    }
                }
                return responses;
            }
            
            @Override
            public String toString() {
                return "List<StreamEntry>";
            }
        };
        STREAM_AUTO_CLAIM_RESPONSE = new Builder<Map.Entry<StreamEntryID, List<StreamEntry>>>() {
            @Override
            public Map.Entry<StreamEntryID, List<StreamEntry>> build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<Object> objectList = (List<Object>)data;
                return new AbstractMap.SimpleEntry<StreamEntryID, List<StreamEntry>>(BuilderFactory.STREAM_ENTRY_ID.build(objectList.get(0)), BuilderFactory.STREAM_ENTRY_LIST.build(objectList.get(1)));
            }
            
            @Override
            public String toString() {
                return "Map.Entry<StreamEntryID, List<StreamEntry>>";
            }
        };
        STREAM_AUTO_CLAIM_ID_RESPONSE = new Builder<Map.Entry<StreamEntryID, List<StreamEntryID>>>() {
            @Override
            public Map.Entry<StreamEntryID, List<StreamEntryID>> build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<Object> objectList = (List<Object>)data;
                return new AbstractMap.SimpleEntry<StreamEntryID, List<StreamEntryID>>(BuilderFactory.STREAM_ENTRY_ID.build(objectList.get(0)), BuilderFactory.STREAM_ENTRY_ID_LIST.build(objectList.get(1)));
            }
            
            @Override
            public String toString() {
                return "Map.Entry<StreamEntryID, List<StreamEntryID>>";
            }
        };
        STREAM_READ_RESPONSE = new Builder<List<Map.Entry<String, List<StreamEntry>>>>() {
            @Override
            public List<Map.Entry<String, List<StreamEntry>>> build(final Object data) {
                if (data == null) {
                    return null;
                }
                final List<Object> streams = (List<Object>)data;
                final List<Map.Entry<String, List<StreamEntry>>> result = new ArrayList<Map.Entry<String, List<StreamEntry>>>(streams.size());
                for (final Object streamObj : streams) {
                    final List<Object> stream = (List<Object>)streamObj;
                    final String streamId = SafeEncoder.encode(stream.get(0));
                    final List<StreamEntry> streamEntries = BuilderFactory.STREAM_ENTRY_LIST.build(stream.get(1));
                    result.add(new AbstractMap.SimpleEntry<String, List<StreamEntry>>(streamId, streamEntries));
                }
                return result;
            }
            
            @Override
            public String toString() {
                return "List<Entry<String, List<StreamEntry>>>";
            }
        };
        STREAM_PENDING_ENTRY_LIST = new Builder<List<StreamPendingEntry>>() {
            @Override
            public List<StreamPendingEntry> build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<Object> streamsEntries = (List<Object>)data;
                final List<StreamPendingEntry> result = new ArrayList<StreamPendingEntry>(streamsEntries.size());
                for (final Object streamObj : streamsEntries) {
                    final List<Object> stream = (List<Object>)streamObj;
                    final String id = SafeEncoder.encode(stream.get(0));
                    final String consumerName = SafeEncoder.encode(stream.get(1));
                    final long idleTime = BuilderFactory.LONG.build(stream.get(2));
                    final long deliveredTimes = BuilderFactory.LONG.build(stream.get(3));
                    result.add(new StreamPendingEntry(new StreamEntryID(id), consumerName, idleTime, deliveredTimes));
                }
                return result;
            }
            
            @Override
            public String toString() {
                return "List<StreamPendingEntry>";
            }
        };
        STREAM_INFO = new Builder<StreamInfo>() {
            Map<String, Builder> mappingFunctions = this.createDecoderMap();
            
            private Map<String, Builder> createDecoderMap() {
                final Map<String, Builder> tempMappingFunctions = new HashMap<String, Builder>();
                tempMappingFunctions.put("last-generated-id", BuilderFactory.STREAM_ENTRY_ID);
                tempMappingFunctions.put("first-entry", BuilderFactory.STREAM_ENTRY);
                tempMappingFunctions.put("length", BuilderFactory.LONG);
                tempMappingFunctions.put("radix-tree-keys", BuilderFactory.LONG);
                tempMappingFunctions.put("radix-tree-nodes", BuilderFactory.LONG);
                tempMappingFunctions.put("last-entry", BuilderFactory.STREAM_ENTRY);
                tempMappingFunctions.put("groups", BuilderFactory.LONG);
                return tempMappingFunctions;
            }
            
            @Override
            public StreamInfo build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<Object> streamsEntries = (List<Object>)data;
                final Iterator<Object> iterator = streamsEntries.iterator();
                return new StreamInfo(createMapFromDecodingFunctions(iterator, this.mappingFunctions));
            }
            
            @Override
            public String toString() {
                return "StreamInfo";
            }
        };
        STREAM_GROUP_INFO_LIST = new Builder<List<StreamGroupInfo>>() {
            Map<String, Builder> mappingFunctions = this.createDecoderMap();
            
            private Map<String, Builder> createDecoderMap() {
                final Map<String, Builder> tempMappingFunctions = new HashMap<String, Builder>();
                tempMappingFunctions.put("name", BuilderFactory.STRING);
                tempMappingFunctions.put("consumers", BuilderFactory.LONG);
                tempMappingFunctions.put("pending", BuilderFactory.LONG);
                tempMappingFunctions.put("last-delivered-id", BuilderFactory.STREAM_ENTRY_ID);
                return tempMappingFunctions;
            }
            
            @Override
            public List<StreamGroupInfo> build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<StreamGroupInfo> list = new ArrayList<StreamGroupInfo>();
                final List<Object> streamsEntries = (List<Object>)data;
                for (final List<Object> groupInfo : streamsEntries) {
                    final Iterator<Object> groupInfoIterator = groupInfo.iterator();
                    final StreamGroupInfo streamGroupInfo = new StreamGroupInfo(createMapFromDecodingFunctions(groupInfoIterator, this.mappingFunctions));
                    list.add(streamGroupInfo);
                }
                return list;
            }
            
            @Override
            public String toString() {
                return "List<StreamGroupInfo>";
            }
        };
        STREAM_CONSUMERS_INFO_LIST = new Builder<List<StreamConsumersInfo>>() {
            Map<String, Builder> mappingFunctions = this.createDecoderMap();
            
            private Map<String, Builder> createDecoderMap() {
                final Map<String, Builder> tempMappingFunctions = new HashMap<String, Builder>();
                tempMappingFunctions.put("name", BuilderFactory.STRING);
                tempMappingFunctions.put("idle", BuilderFactory.LONG);
                tempMappingFunctions.put("pending", BuilderFactory.LONG);
                tempMappingFunctions.put("last-delivered-id", BuilderFactory.STRING);
                return tempMappingFunctions;
            }
            
            @Override
            public List<StreamConsumersInfo> build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<StreamConsumersInfo> list = new ArrayList<StreamConsumersInfo>();
                final List<Object> streamsEntries = (List<Object>)data;
                for (final List<Object> groupInfo : streamsEntries) {
                    final Iterator<Object> consumerInfoIterator = groupInfo.iterator();
                    final StreamConsumersInfo streamGroupInfo = new StreamConsumersInfo(createMapFromDecodingFunctions(consumerInfoIterator, this.mappingFunctions));
                    list.add(streamGroupInfo);
                }
                return list;
            }
            
            @Override
            public String toString() {
                return "List<StreamConsumersInfo>";
            }
        };
        STREAM_CONSUMER_FULL_INFO_LIST = new Builder<List<StreamConsumerFullInfo>>() {
            final Map<String, Builder> mappingFunctions = this.createDecoderMap();
            
            private Map<String, Builder> createDecoderMap() {
                final Map<String, Builder> tempMappingFunctions = new HashMap<String, Builder>();
                tempMappingFunctions.put("name", BuilderFactory.STRING);
                tempMappingFunctions.put("seen-time", BuilderFactory.LONG);
                tempMappingFunctions.put("pel-count", BuilderFactory.LONG);
                tempMappingFunctions.put("pending", BuilderFactory.ENCODED_OBJECT_LIST);
                return tempMappingFunctions;
            }
            
            @Override
            public List<StreamConsumerFullInfo> build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<StreamConsumerFullInfo> list = new ArrayList<StreamConsumerFullInfo>();
                final List<Object> streamsEntries = (List<Object>)data;
                for (final Object streamsEntry : streamsEntries) {
                    final List<Object> consumerInfoList = (List<Object>)streamsEntry;
                    final Iterator<Object> consumerInfoIterator = consumerInfoList.iterator();
                    final StreamConsumerFullInfo consumerInfo = new StreamConsumerFullInfo(createMapFromDecodingFunctions(consumerInfoIterator, this.mappingFunctions));
                    list.add(consumerInfo);
                }
                return list;
            }
            
            @Override
            public String toString() {
                return "List<StreamConsumerFullInfo>";
            }
        };
        STREAM_GROUP_FULL_INFO_LIST = new Builder<List<StreamGroupFullInfo>>() {
            final Map<String, Builder> mappingFunctions = this.createDecoderMap();
            
            private Map<String, Builder> createDecoderMap() {
                final Map<String, Builder> tempMappingFunctions = new HashMap<String, Builder>();
                tempMappingFunctions.put("name", BuilderFactory.STRING);
                tempMappingFunctions.put("consumers", BuilderFactory.STREAM_CONSUMER_FULL_INFO_LIST);
                tempMappingFunctions.put("pending", BuilderFactory.ENCODED_OBJECT_LIST);
                tempMappingFunctions.put("last-delivered-id", BuilderFactory.STREAM_ENTRY_ID);
                tempMappingFunctions.put("pel-count", BuilderFactory.LONG);
                return tempMappingFunctions;
            }
            
            @Override
            public List<StreamGroupFullInfo> build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<StreamGroupFullInfo> list = new ArrayList<StreamGroupFullInfo>();
                final List<Object> streamsEntries = (List<Object>)data;
                for (final Object streamsEntry : streamsEntries) {
                    final List<Object> groupInfo = (List<Object>)streamsEntry;
                    final Iterator<Object> groupInfoIterator = groupInfo.iterator();
                    final StreamGroupFullInfo groupFullInfo = new StreamGroupFullInfo(createMapFromDecodingFunctions(groupInfoIterator, this.mappingFunctions));
                    list.add(groupFullInfo);
                }
                return list;
            }
            
            @Override
            public String toString() {
                return "List<StreamGroupFullInfo>";
            }
        };
        STREAM_INFO_FULL = new Builder<StreamFullInfo>() {
            final Map<String, Builder> mappingFunctions = this.createDecoderMap();
            
            private Map<String, Builder> createDecoderMap() {
                final Map<String, Builder> tempMappingFunctions = new HashMap<String, Builder>();
                tempMappingFunctions.put("last-generated-id", BuilderFactory.STREAM_ENTRY_ID);
                tempMappingFunctions.put("length", BuilderFactory.LONG);
                tempMappingFunctions.put("radix-tree-keys", BuilderFactory.LONG);
                tempMappingFunctions.put("radix-tree-nodes", BuilderFactory.LONG);
                tempMappingFunctions.put("groups", BuilderFactory.STREAM_GROUP_FULL_INFO_LIST);
                tempMappingFunctions.put("entries", BuilderFactory.STREAM_ENTRY_LIST);
                return tempMappingFunctions;
            }
            
            @Override
            public StreamFullInfo build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<Object> streamsEntries = (List<Object>)data;
                final Iterator<Object> iterator = streamsEntries.iterator();
                return new StreamFullInfo(createMapFromDecodingFunctions(iterator, this.mappingFunctions));
            }
            
            @Override
            public String toString() {
                return "StreamFullInfo";
            }
        };
        STREAM_PENDING_SUMMARY = new Builder<StreamPendingSummary>() {
            @Override
            public StreamPendingSummary build(final Object data) {
                if (null == data) {
                    return null;
                }
                final List<Object> objectList = (List<Object>)data;
                final long total = BuilderFactory.LONG.build(objectList.get(0));
                final String minId = SafeEncoder.encode(objectList.get(1));
                final String maxId = SafeEncoder.encode(objectList.get(2));
                final List<List<Object>> consumerObjList = objectList.get(3);
                final Map<String, Long> map = new HashMap<String, Long>(consumerObjList.size());
                for (final List<Object> consumerObj : consumerObjList) {
                    map.put(SafeEncoder.encode(consumerObj.get(0)), Long.parseLong(SafeEncoder.encode(consumerObj.get(1))));
                }
                return new StreamPendingSummary(total, new StreamEntryID(minId), new StreamEntryID(maxId), map);
            }
            
            @Override
            public String toString() {
                return "StreamPendingSummary";
            }
        };
        STR_ALGO_LCS_RESULT_BUILDER = new Builder<LCSMatchResult>() {
            @Override
            public LCSMatchResult build(final Object data) {
                if (data == null) {
                    return null;
                }
                if (data instanceof byte[]) {
                    return new LCSMatchResult(BuilderFactory.STRING.build(data));
                }
                if (data instanceof Long) {
                    return new LCSMatchResult(BuilderFactory.LONG.build(data));
                }
                long len = 0L;
                final List<LCSMatchResult.MatchedPosition> matchedPositions = new ArrayList<LCSMatchResult.MatchedPosition>();
                final List<Object> objectList = (List<Object>)data;
                if ("matches".equalsIgnoreCase(BuilderFactory.STRING.build(objectList.get(0)))) {
                    final List<Object> matches = objectList.get(1);
                    for (final Object obj : matches) {
                        if (obj instanceof List) {
                            final List<Object> positions = (List<Object>)obj;
                            final LCSMatchResult.Position a = new LCSMatchResult.Position(BuilderFactory.LONG.build(positions.get(0).get(0)), BuilderFactory.LONG.build(positions.get(0).get(1)));
                            final LCSMatchResult.Position b = new LCSMatchResult.Position(BuilderFactory.LONG.build(positions.get(1).get(0)), BuilderFactory.LONG.build(positions.get(1).get(1)));
                            long matchLen = 0L;
                            if (positions.size() >= 3) {
                                matchLen = BuilderFactory.LONG.build(positions.get(2));
                            }
                            matchedPositions.add(new LCSMatchResult.MatchedPosition(a, b, matchLen));
                        }
                    }
                }
                if ("len".equalsIgnoreCase(BuilderFactory.STRING.build(objectList.get(2)))) {
                    len = BuilderFactory.LONG.build(objectList.get(3));
                }
                return new LCSMatchResult(matchedPositions, len);
            }
        };
        STRING_MAP_FROM_PAIRS = new Builder<Map<String, String>>() {
            @Override
            public Map<String, String> build(final Object data) {
                final List<Object> list = (List<Object>)data;
                final Map<String, String> map = new HashMap<String, String>(list.size());
                for (final Object object : list) {
                    final List<byte[]> flat = (List<byte[]>)object;
                    map.put(SafeEncoder.encode(flat.get(0)), (flat.get(1) != null) ? SafeEncoder.encode(flat.get(1)) : null);
                }
                return map;
            }
            
            @Override
            public String toString() {
                return "Map<String, String>";
            }
        };
        LIBRARY_LIST = new Builder<List<LibraryInfo>>() {
            @Override
            public List<LibraryInfo> build(final Object data) {
                final List<Object> list = (List<Object>)data;
                return list.stream().map(o -> LibraryInfo.LIBRARY_BUILDER.build(o)).collect((Collector<? super Object, ?, List<LibraryInfo>>)Collectors.toList());
            }
        };
        JSON_TYPE = new Builder<Class<?>>() {
            @Override
            public Class<?> build(final Object data) {
                if (data == null) {
                    return null;
                }
                final String s;
                final String str = s = BuilderFactory.STRING.build(data);
                switch (s) {
                    case "null": {
                        return null;
                    }
                    case "boolean": {
                        return Boolean.TYPE;
                    }
                    case "integer": {
                        return Integer.TYPE;
                    }
                    case "number": {
                        return Float.TYPE;
                    }
                    case "string": {
                        return String.class;
                    }
                    case "object": {
                        return Object.class;
                    }
                    case "array": {
                        return List.class;
                    }
                    default: {
                        throw new JedisException("Unknown type: " + str);
                    }
                }
            }
            
            @Override
            public String toString() {
                return "Class<?>";
            }
        };
        JSON_TYPE_LIST = new Builder<List<Class<?>>>() {
            @Override
            public List<Class<?>> build(final Object data) {
                final List<Object> list = (List<Object>)data;
                final List<Class<?>> classes = new ArrayList<Class<?>>(list.size());
                for (final Object elem : list) {
                    try {
                        classes.add(BuilderFactory.JSON_TYPE.build(elem));
                    }
                    catch (final JedisException je) {
                        classes.add(null);
                    }
                }
                return classes;
            }
        };
        JSON_OBJECT = new Builder<Object>() {
            @Override
            public Object build(final Object data) {
                if (data == null) {
                    return null;
                }
                if (!(data instanceof byte[])) {
                    return data;
                }
                final String str = BuilderFactory.STRING.build(data);
                if (str.charAt(0) == '{') {
                    try {
                        return new JSONObject(str);
                    }
                    catch (final Exception ex) {
                        return str;
                    }
                }
                if (str.charAt(0) == '[') {
                    try {
                        return new JSONArray(str);
                    }
                    catch (final Exception ex2) {}
                }
                return str;
            }
        };
        JSON_ARRAY = new Builder<JSONArray>() {
            @Override
            public JSONArray build(final Object data) {
                if (data == null) {
                    return null;
                }
                return new JSONArray((String)BuilderFactory.STRING.build(data));
            }
        };
        JSON_ARRAY_LIST = new Builder<List<JSONArray>>() {
            @Override
            public List<JSONArray> build(final Object data) {
                if (data == null) {
                    return null;
                }
                final List<Object> list = (List<Object>)data;
                return list.stream().map(o -> BuilderFactory.JSON_ARRAY.build(o)).collect((Collector<? super Object, ?, List<JSONArray>>)Collectors.toList());
            }
        };
        STRING_LIST_LIST = new Builder<List<List<String>>>() {
            @Override
            public List<List<String>> build(final Object data) {
                if (null == data) {
                    return null;
                }
                return (List)((List)data).stream().map(BuilderFactory.STRING_LIST::build).collect(Collectors.toList());
            }
            
            @Override
            public String toString() {
                return "List<List<String>>";
            }
        };
        ENCODED_OBJECT_LIST_LIST = new Builder<List<List<Object>>>() {
            @Override
            public List<List<Object>> build(final Object data) {
                if (null == data) {
                    return null;
                }
                return (List)((List)data).stream().map(BuilderFactory.ENCODED_OBJECT_LIST::build).collect(Collectors.toList());
            }
            
            @Override
            public String toString() {
                return "List<List<Object>>";
            }
        };
        SEARCH_AGGREGATION_RESULT = new Builder<AggregationResult>() {
            @Override
            public AggregationResult build(final Object data) {
                return new AggregationResult(data);
            }
        };
        SEARCH_AGGREGATION_RESULT_WITH_CURSOR = new Builder<AggregationResult>() {
            @Override
            public AggregationResult build(final Object data) {
                final List<Object> list = (List<Object>)data;
                return new AggregationResult(list.get(0), list.get(1));
            }
        };
        SEARCH_SYNONYM_GROUPS = new Builder<Map<String, List<String>>>() {
            @Override
            public Map<String, List<String>> build(final Object data) {
                final List<Object> list = (List<Object>)data;
                final Map<String, List<String>> dump = new HashMap<String, List<String>>(list.size() / 2, 1.0f);
                for (int i = 0; i < list.size(); i += 2) {
                    dump.put(BuilderFactory.STRING.build(list.get(i)), BuilderFactory.STRING_LIST.build(list.get(i + 1)));
                }
                return dump;
            }
        };
        TIMESERIES_ELEMENT = new Builder<TSElement>() {
            @Override
            public TSElement build(final Object data) {
                final List<Object> list = (List<Object>)data;
                if (list == null || list.isEmpty()) {
                    return null;
                }
                return new TSElement(BuilderFactory.LONG.build(list.get(0)), BuilderFactory.DOUBLE.build(list.get(1)));
            }
        };
        TIMESERIES_ELEMENT_LIST = new Builder<List<TSElement>>() {
            @Override
            public List<TSElement> build(final Object data) {
                return (List)((List)data).stream().map(pairObject -> pairObject).map(pairList -> new TSElement(BuilderFactory.LONG.build(pairList.get(0)), BuilderFactory.DOUBLE.build(pairList.get(1)))).collect(Collectors.toList());
            }
        };
        TIMESERIES_MRANGE_RESPONSE = new Builder<List<TSKeyedElements>>() {
            @Override
            public List<TSKeyedElements> build(final Object data) {
                return (List)((List)data).stream().map(tsObject -> tsObject).map(tsList -> new TSKeyedElements(BuilderFactory.STRING.build(tsList.get(0)), BuilderFactory.STRING_MAP_FROM_PAIRS.build(tsList.get(1)), BuilderFactory.TIMESERIES_ELEMENT_LIST.build(tsList.get(2)))).collect(Collectors.toList());
            }
        };
        TIMESERIES_MGET_RESPONSE = new Builder<List<TSKeyValue<TSElement>>>() {
            @Override
            public List<TSKeyValue<TSElement>> build(final Object data) {
                return (List)((List)data).stream().map(tsObject -> tsObject).map(tsList -> new TSKeyValue(BuilderFactory.STRING.build(tsList.get(0)), BuilderFactory.STRING_MAP_FROM_PAIRS.build(tsList.get(1)), BuilderFactory.TIMESERIES_ELEMENT.build(tsList.get(2)))).collect(Collectors.toList());
            }
        };
        BLOOM_SCANDUMP_RESPONSE = new Builder<Map.Entry<Long, byte[]>>() {
            @Override
            public Map.Entry<Long, byte[]> build(final Object data) {
                final List<Object> list = (List<Object>)data;
                return new KeyValue<Long, byte[]>(BuilderFactory.LONG.build(list.get(0)), BuilderFactory.BINARY.build(list.get(1)));
            }
        };
    }
    
    protected static class SetFromList<E> extends AbstractSet<E> implements Serializable
    {
        private static final long serialVersionUID = -2850347066962734052L;
        private final List<E> list;
        
        private SetFromList(final List<E> list) {
            this.list = list;
        }
        
        @Override
        public void clear() {
            this.list.clear();
        }
        
        @Override
        public int size() {
            return this.list.size();
        }
        
        @Override
        public boolean isEmpty() {
            return this.list.isEmpty();
        }
        
        @Override
        public boolean contains(final Object o) {
            return this.list.contains(o);
        }
        
        @Override
        public boolean remove(final Object o) {
            return this.list.remove(o);
        }
        
        @Override
        public boolean add(final E e) {
            return !this.contains(e) && this.list.add(e);
        }
        
        @Override
        public Iterator<E> iterator() {
            return this.list.iterator();
        }
        
        @Override
        public Object[] toArray() {
            return this.list.toArray();
        }
        
        @Override
        public <T> T[] toArray(final T[] a) {
            return this.list.toArray(a);
        }
        
        @Override
        public String toString() {
            return this.list.toString();
        }
        
        @Override
        public int hashCode() {
            return this.list.hashCode();
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o == null) {
                return false;
            }
            if (o == this) {
                return true;
            }
            if (!(o instanceof Set)) {
                return false;
            }
            final Collection<?> c = (Collection<?>)o;
            return c.size() == this.size() && this.containsAll(c);
        }
        
        @Override
        public boolean containsAll(final Collection<?> c) {
            return this.list.containsAll(c);
        }
        
        @Override
        public boolean removeAll(final Collection<?> c) {
            return this.list.removeAll(c);
        }
        
        @Override
        public boolean retainAll(final Collection<?> c) {
            return this.list.retainAll(c);
        }
        
        protected static <E> SetFromList<E> of(final List<E> list) {
            if (list == null) {
                return null;
            }
            return new SetFromList<E>(list);
        }
    }
}
