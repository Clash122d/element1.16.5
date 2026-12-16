// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.json;

import org.json.JSONArray;
import java.util.List;
import me.yic.xc_libs.redis.jedis.Response;

public interface RedisJsonPipelineCommands
{
    default Response<String> jsonSet(final String key, final Object object) {
        return this.jsonSet(key, Path2.ROOT_PATH, object);
    }
    
    default Response<String> jsonSetWithEscape(final String key, final Object object) {
        return this.jsonSetWithEscape(key, Path2.ROOT_PATH, object);
    }
    
    default Response<String> jsonSetLegacy(final String key, final Object pojo) {
        return this.jsonSet(key, Path.ROOT_PATH, pojo);
    }
    
    default Response<String> jsonSet(final String key, final Object object, final JsonSetParams params) {
        return this.jsonSet(key, Path2.ROOT_PATH, object, params);
    }
    
    default Response<String> jsonSetWithEscape(final String key, final Object object, final JsonSetParams params) {
        return this.jsonSetWithEscape(key, Path2.ROOT_PATH, object, params);
    }
    
    default Response<String> jsonSetLegacy(final String key, final Object pojo, final JsonSetParams params) {
        return this.jsonSet(key, Path.ROOT_PATH, pojo, params);
    }
    
    Response<String> jsonSet(final String p0, final Path2 p1, final Object p2);
    
    Response<String> jsonSetWithEscape(final String p0, final Path2 p1, final Object p2);
    
    Response<String> jsonSet(final String p0, final Path p1, final Object p2);
    
    Response<String> jsonSet(final String p0, final Path2 p1, final Object p2, final JsonSetParams p3);
    
    Response<String> jsonSetWithEscape(final String p0, final Path2 p1, final Object p2, final JsonSetParams p3);
    
    Response<String> jsonSet(final String p0, final Path p1, final Object p2, final JsonSetParams p3);
    
    Response<Object> jsonGet(final String p0);
    
     <T> Response<T> jsonGet(final String p0, final Class<T> p1);
    
    Response<Object> jsonGet(final String p0, final Path2... p1);
    
    Response<Object> jsonGet(final String p0, final Path... p1);
    
     <T> Response<T> jsonGet(final String p0, final Class<T> p1, final Path... p2);
    
    default Response<List<JSONArray>> jsonMGet(final String... keys) {
        return this.jsonMGet(Path2.ROOT_PATH, keys);
    }
    
    default <T> Response<List<T>> jsonMGet(final Class<T> clazz, final String... keys) {
        return this.jsonMGet(Path.ROOT_PATH, clazz, keys);
    }
    
    Response<List<JSONArray>> jsonMGet(final Path2 p0, final String... p1);
    
     <T> Response<List<T>> jsonMGet(final Path p0, final Class<T> p1, final String... p2);
    
    Response<Long> jsonDel(final String p0);
    
    Response<Long> jsonDel(final String p0, final Path2 p1);
    
    Response<Long> jsonDel(final String p0, final Path p1);
    
    Response<Long> jsonClear(final String p0);
    
    Response<Long> jsonClear(final String p0, final Path2 p1);
    
    Response<Long> jsonClear(final String p0, final Path p1);
    
    Response<List<Boolean>> jsonToggle(final String p0, final Path2 p1);
    
    Response<String> jsonToggle(final String p0, final Path p1);
    
    Response<Class<?>> jsonType(final String p0);
    
    Response<List<Class<?>>> jsonType(final String p0, final Path2 p1);
    
    Response<Class<?>> jsonType(final String p0, final Path p1);
    
    Response<Long> jsonStrAppend(final String p0, final Object p1);
    
    Response<List<Long>> jsonStrAppend(final String p0, final Path2 p1, final Object p2);
    
    Response<Long> jsonStrAppend(final String p0, final Path p1, final Object p2);
    
    Response<Long> jsonStrLen(final String p0);
    
    Response<List<Long>> jsonStrLen(final String p0, final Path2 p1);
    
    Response<Long> jsonStrLen(final String p0, final Path p1);
    
    Response<JSONArray> jsonNumIncrBy(final String p0, final Path2 p1, final double p2);
    
    Response<Double> jsonNumIncrBy(final String p0, final Path p1, final double p2);
    
    Response<List<Long>> jsonArrAppend(final String p0, final Path2 p1, final Object... p2);
    
    Response<List<Long>> jsonArrAppendWithEscape(final String p0, final Path2 p1, final Object... p2);
    
    Response<Long> jsonArrAppend(final String p0, final Path p1, final Object... p2);
    
    Response<List<Long>> jsonArrIndex(final String p0, final Path2 p1, final Object p2);
    
    Response<List<Long>> jsonArrIndexWithEscape(final String p0, final Path2 p1, final Object p2);
    
    Response<Long> jsonArrIndex(final String p0, final Path p1, final Object p2);
    
    Response<List<Long>> jsonArrInsert(final String p0, final Path2 p1, final int p2, final Object... p3);
    
    Response<List<Long>> jsonArrInsertWithEscape(final String p0, final Path2 p1, final int p2, final Object... p3);
    
    Response<Long> jsonArrInsert(final String p0, final Path p1, final int p2, final Object... p3);
    
    Response<Object> jsonArrPop(final String p0);
    
     <T> Response<T> jsonArrPop(final String p0, final Class<T> p1);
    
    Response<List<Object>> jsonArrPop(final String p0, final Path2 p1);
    
    Response<Object> jsonArrPop(final String p0, final Path p1);
    
     <T> Response<T> jsonArrPop(final String p0, final Class<T> p1, final Path p2);
    
    Response<List<Object>> jsonArrPop(final String p0, final Path2 p1, final int p2);
    
    Response<Object> jsonArrPop(final String p0, final Path p1, final int p2);
    
     <T> Response<T> jsonArrPop(final String p0, final Class<T> p1, final Path p2, final int p3);
    
    Response<Long> jsonArrLen(final String p0);
    
    Response<List<Long>> jsonArrLen(final String p0, final Path2 p1);
    
    Response<Long> jsonArrLen(final String p0, final Path p1);
    
    Response<List<Long>> jsonArrTrim(final String p0, final Path2 p1, final int p2, final int p3);
    
    Response<Long> jsonArrTrim(final String p0, final Path p1, final int p2, final int p3);
}
