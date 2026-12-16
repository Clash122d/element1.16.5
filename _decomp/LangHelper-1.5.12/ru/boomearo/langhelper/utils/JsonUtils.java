// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.langhelper.utils;

import lombok.Generated;
import org.json.simple.JSONArray;
import org.json.simple.JSONValue;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.net.HttpURLConnection;
import org.json.simple.JSONObject;
import java.net.URL;

public final class JsonUtils
{
    public static JSONObject connectNormal(final URL url) throws IOException {
        final HttpURLConnection connection = (HttpURLConnection)url.openConnection();
        connection.setDoOutput(true);
        connection.setDoInput(true);
        connection.setUseCaches(false);
        connection.setRequestMethod("GET");
        connection.setRequestProperty("charset", "UTF-8");
        return connect(connection);
    }
    
    private static JSONObject connect(final HttpURLConnection connection) throws IOException {
        try {
            connection.connect();
            if (connection.getResponseCode() != 200) {
                return null;
            }
            try (final BufferedReader rd = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
                final StringBuilder response = new StringBuilder();
                String line;
                while ((line = rd.readLine()) != null) {
                    response.append(line);
                    response.append('\r');
                }
                connection.disconnect();
                final Object jsonObject = JSONValue.parse(response.toString());
                if (!(jsonObject instanceof JSONObject)) {
                    final JSONObject jsonObject2 = null;
                    rd.close();
                    return jsonObject2;
                }
                return (JSONObject)jsonObject;
            }
        }
        finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
    
    public static JSONObject getJsonObject(final Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof JSONObject)) {
            return null;
        }
        return (JSONObject)obj;
    }
    
    public static String getStringObject(final Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        return (String)obj;
    }
    
    public static Long getLongObject(final Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Number)) {
            return null;
        }
        return ((Number)obj).longValue();
    }
    
    public static Integer getIntegerObject(final Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Number)) {
            return null;
        }
        return ((Number)obj).intValue();
    }
    
    public static JSONArray getJsonArrayObject(final Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof JSONArray)) {
            return null;
        }
        return (JSONArray)obj;
    }
    
    @Generated
    private JsonUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
