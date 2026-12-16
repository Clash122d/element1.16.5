// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import lonelibs.com.jayway.jsonpath.JsonPath;
import lonelibs.com.jayway.jsonpath.Option;
import lonelibs.com.jayway.jsonpath.spi.json.JsonProvider;
import lonelibs.com.jayway.jsonpath.DocumentContext;
import java.util.Map;
import lonelibs.com.alibaba.fastjson2.JSONWriter$Feature;
import lonelibs.com.alibaba.fastjson2.JSON;
import lonelibs.com.alibaba.fastjson2.JSONReader;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.io.File;
import java.util.Iterator;
import lonelibs.com.alibaba.fastjson2.JSONObject;
import lonelibs.com.alibaba.fastjson2.JSONArray;
import java.util.Set;
import lonelibs.com.jayway.jsonpath.ParseContext;
import lonelibs.com.jayway.jsonpath.Configuration;

public class sm
{
    private static final Configuration UY;
    private static final ParseContext UZ;
    private static final Set<Class<?>> Va;
    
    public static rl b(final JSONArray jsonArray) {
        return new rl(jsonArray.getFloat(0) / 16.0f, jsonArray.getFloat(1) / 16.0f, jsonArray.getFloat(2) / 16.0f);
    }
    
    public static double a(final JSONObject jsonObject, final String s, final double n) {
        if (!jsonObject.containsKey(s)) {
            return n;
        }
        return jsonObject.getDouble(s);
    }
    
    public static rl c(final JSONArray jsonArray) {
        return new rl(jsonArray.getFloat(0), jsonArray.getFloat(1), jsonArray.getFloat(2));
    }
    
    public static boolean b(final JSONObject jsonObject, final String s) {
        return a(jsonObject, s, false);
    }
    
    public static boolean a(final JSONObject jsonObject, final String s, final boolean b) {
        if (!jsonObject.containsKey(s)) {
            return b;
        }
        return jsonObject.getBoolean(s);
    }
    
    public static String a(final JSONObject jsonObject, final String s, final String s2) {
        if (!jsonObject.containsKey(s)) {
            return s2;
        }
        return jsonObject.getString(s);
    }
    
    public static String[] d(final JSONArray jsonArray) {
        final String[] array = new String[(jsonArray != null) ? jsonArray.size() : 0];
        if (jsonArray != null) {
            int n = 0;
            final Iterator iterator = jsonArray.iterator();
            while (iterator.hasNext()) {
                array[n++] = (String)iterator.next();
            }
        }
        return array;
    }
    
    public static JSONObject w(final File file) {
        try (final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Files.newInputStream(file.toPath(), new OpenOption[0]), StandardCharsets.UTF_8))) {
            return JSONReader.of((Reader)bufferedReader).readJSONObject();
        }
    }
    
    public static String g(final JSONObject jsonObject) {
        return JSON.toJSONString((Object)jsonObject);
    }
    
    public static JSONObject a(final JSONObject jsonObject, final String s, final JSONObject jsonObject2) {
        if (jsonObject.containsKey(s)) {
            return jsonObject.getJSONObject(s);
        }
        return jsonObject2;
    }
    
    public static JSONArray e(final JSONArray jsonArray) {
        return (JSONArray)JSON.copy((Object)jsonArray, new JSONWriter$Feature[0]);
    }
    
    public static void b(final JSONObject jsonObject, final JSONObject jsonObject2) {
        jsonObject.putAll((Map)jsonObject2);
    }
    
    public static DocumentContext h(final JSONObject jsonObject) {
        return sm.UZ.parse(jsonObject.toString());
    }
    
    public static boolean k(final Object o) {
        return o != JSONObject.class && o != JSONArray.class && sm.Va.contains(o.getClass());
    }
    
    public static String a(final JSONObject jsonObject, final boolean b, final boolean b2) {
        final String s = b2 ? JSON.toJSONString((Object)jsonObject, new JSONWriter$Feature[] { JSONWriter$Feature.MapSortField, JSONWriter$Feature.PrettyFormat }) : JSON.toJSONString((Object)jsonObject);
        return b ? aS.ar(s) : s;
    }
    
    static {
        Va = Set.of((Class[])new Class[] { Integer.TYPE, Long.TYPE, Short.TYPE, Float.TYPE, Double.TYPE, Byte.TYPE, Boolean.TYPE, Character.TYPE, Integer.class, Long.class, Short.class, Float.class, Double.class, Byte.class, Boolean.class, Character.class });
        UY = Configuration.builder().jsonProvider((JsonProvider)new sk()).options(new Option[] { Option.ALWAYS_RETURN_LIST, Option.SUPPRESS_EXCEPTIONS }).build();
        UZ = JsonPath.using(sm.UY);
    }
}
