// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.json;

import org.json.JSONArray;
import java.util.List;

public interface RedisJsonCommands
{
    default String jsonSet(final String key, final Object object) {
        return this.jsonSet(key, Path2.ROOT_PATH, object);
    }
    
    default String jsonSetWithEscape(final String key, final Object object) {
        return this.jsonSetWithEscape(key, Path2.ROOT_PATH, object);
    }
    
    default String jsonSetLegacy(final String key, final Object pojo) {
        return this.jsonSet(key, Path.ROOT_PATH, pojo);
    }
    
    default String jsonSet(final String key, final Object object, final JsonSetParams params) {
        return this.jsonSet(key, Path2.ROOT_PATH, object, params);
    }
    
    default String jsonSetWithEscape(final String key, final Object object, final JsonSetParams params) {
        return this.jsonSetWithEscape(key, Path2.ROOT_PATH, object, params);
    }
    
    default String jsonSetLegacy(final String key, final Object pojo, final JsonSetParams params) {
        return this.jsonSet(key, Path.ROOT_PATH, pojo, params);
    }
    
    String jsonSet(final String p0, final Path2 p1, final Object p2);
    
    String jsonSetWithEscape(final String p0, final Path2 p1, final Object p2);
    
    String jsonSet(final String p0, final Path p1, final Object p2);
    
    String jsonSetWithPlainString(final String p0, final Path p1, final String p2);
    
    String jsonSet(final String p0, final Path2 p1, final Object p2, final JsonSetParams p3);
    
    String jsonSetWithEscape(final String p0, final Path2 p1, final Object p2, final JsonSetParams p3);
    
    String jsonSet(final String p0, final Path p1, final Object p2, final JsonSetParams p3);
    
    Object jsonGet(final String p0);
    
     <T> T jsonGet(final String p0, final Class<T> p1);
    
    Object jsonGet(final String p0, final Path2... p1);
    
    Object jsonGet(final String p0, final Path... p1);
    
    String jsonGetAsPlainString(final String p0, final Path p1);
    
     <T> T jsonGet(final String p0, final Class<T> p1, final Path... p2);
    
    default List<JSONArray> jsonMGet(final String... keys) {
        return this.jsonMGet(Path2.ROOT_PATH, keys);
    }
    
    default <T> List<T> jsonMGet(final Class<T> clazz, final String... keys) {
        return this.jsonMGet(Path.ROOT_PATH, clazz, keys);
    }
    
    List<JSONArray> jsonMGet(final Path2 p0, final String... p1);
    
     <T> List<T> jsonMGet(final Path p0, final Class<T> p1, final String... p2);
    
    long jsonDel(final String p0);
    
    long jsonDel(final String p0, final Path2 p1);
    
    long jsonDel(final String p0, final Path p1);
    
    long jsonClear(final String p0);
    
    long jsonClear(final String p0, final Path2 p1);
    
    long jsonClear(final String p0, final Path p1);
    
    List<Boolean> jsonToggle(final String p0, final Path2 p1);
    
    String jsonToggle(final String p0, final Path p1);
    
    Class<?> jsonType(final String p0);
    
    List<Class<?>> jsonType(final String p0, final Path2 p1);
    
    Class<?> jsonType(final String p0, final Path p1);
    
    long jsonStrAppend(final String p0, final Object p1);
    
    List<Long> jsonStrAppend(final String p0, final Path2 p1, final Object p2);
    
    long jsonStrAppend(final String p0, final Path p1, final Object p2);
    
    Long jsonStrLen(final String p0);
    
    List<Long> jsonStrLen(final String p0, final Path2 p1);
    
    Long jsonStrLen(final String p0, final Path p1);
    
    JSONArray jsonNumIncrBy(final String p0, final Path2 p1, final double p2);
    
    double jsonNumIncrBy(final String p0, final Path p1, final double p2);
    
    List<Long> jsonArrAppend(final String p0, final Path2 p1, final Object... p2);
    
    List<Long> jsonArrAppendWithEscape(final String p0, final Path2 p1, final Object... p2);
    
    Long jsonArrAppend(final String p0, final Path p1, final Object... p2);
    
    List<Long> jsonArrIndex(final String p0, final Path2 p1, final Object p2);
    
    List<Long> jsonArrIndexWithEscape(final String p0, final Path2 p1, final Object p2);
    
    long jsonArrIndex(final String p0, final Path p1, final Object p2);
    
    List<Long> jsonArrInsert(final String p0, final Path2 p1, final int p2, final Object... p3);
    
    List<Long> jsonArrInsertWithEscape(final String p0, final Path2 p1, final int p2, final Object... p3);
    
    long jsonArrInsert(final String p0, final Path p1, final int p2, final Object... p3);
    
    Object jsonArrPop(final String p0);
    
     <T> T jsonArrPop(final String p0, final Class<T> p1);
    
    List<Object> jsonArrPop(final String p0, final Path2 p1);
    
    Object jsonArrPop(final String p0, final Path p1);
    
     <T> T jsonArrPop(final String p0, final Class<T> p1, final Path p2);
    
    List<Object> jsonArrPop(final String p0, final Path2 p1, final int p2);
    
    Object jsonArrPop(final String p0, final Path p1, final int p2);
    
     <T> T jsonArrPop(final String p0, final Class<T> p1, final Path p2, final int p3);
    
    Long jsonArrLen(final String p0);
    
    List<Long> jsonArrLen(final String p0, final Path2 p1);
    
    Long jsonArrLen(final String p0, final Path p1);
    
    List<Long> jsonArrTrim(final String p0, final Path2 p1, final int p2, final int p3);
    
    Long jsonArrTrim(final String p0, final Path p1, final int p2, final int p3);
    
    Long jsonObjLen(final String p0);
    
    Long jsonObjLen(final String p0, final Path p1);
    
    List<Long> jsonObjLen(final String p0, final Path2 p1);
    
    List<String> jsonObjKeys(final String p0);
    
    List<String> jsonObjKeys(final String p0, final Path p1);
    
    List<List<String>> jsonObjKeys(final String p0, final Path2 p1);
    
    long jsonDebugMemory(final String p0);
    
    long jsonDebugMemory(final String p0, final Path p1);
    
    List<Long> jsonDebugMemory(final String p0, final Path2 p1);
    
    List<Object> jsonResp(final String p0);
    
    List<Object> jsonResp(final String p0, final Path p1);
    
    List<List<Object>> jsonResp(final String p0, final Path2 p1);
}
