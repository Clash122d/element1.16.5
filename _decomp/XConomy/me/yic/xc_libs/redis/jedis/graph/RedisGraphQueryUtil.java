// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.graph;

import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.List;

public class RedisGraphQueryUtil
{
    public static final List<String> DUMMY_LIST;
    public static final Map<String, List<String>> DUMMY_MAP;
    public static final String COMPACT_STRING = "--COMPACT";
    public static final String TIMEOUT_STRING = "TIMEOUT";
    
    private RedisGraphQueryUtil() {
    }
    
    public static String prepareQuery(final String query, final Map<String, Object> params) {
        final StringBuilder sb = new StringBuilder("CYPHER ");
        for (final Map.Entry<String, Object> entry : params.entrySet()) {
            sb.append(entry.getKey()).append('=').append(valueToString(entry.getValue())).append(' ');
        }
        sb.append(query);
        return sb.toString();
    }
    
    private static String valueToString(final Object value) {
        if (value == null) {
            return "null";
        }
        if (value instanceof String) {
            return quoteString((String)value);
        }
        if (value instanceof Character) {
            return quoteString(((Character)value).toString());
        }
        if (value instanceof Object[]) {
            return arrayToString((Object[])value);
        }
        if (value instanceof List) {
            return arrayToString((List<Object>)value);
        }
        return value.toString();
    }
    
    private static String quoteString(final String str) {
        final StringBuilder sb = new StringBuilder(str.length() + 12);
        sb.append('\"');
        sb.append(str.replace("\"", "\\\""));
        sb.append('\"');
        return sb.toString();
    }
    
    private static String arrayToString(final Object[] arr) {
        return arrayToString(Arrays.asList(arr));
    }
    
    private static String arrayToString(final List<Object> arr) {
        final StringBuilder sb = new StringBuilder().append('[');
        sb.append(String.join(", ", (Iterable<? extends CharSequence>)arr.stream().map((Function<? super Object, ?>)RedisGraphQueryUtil::valueToString).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList())));
        sb.append(']');
        return sb.toString();
    }
    
    static {
        DUMMY_LIST = Collections.emptyList();
        DUMMY_MAP = Collections.emptyMap();
    }
}
