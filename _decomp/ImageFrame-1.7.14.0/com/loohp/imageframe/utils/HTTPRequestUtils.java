// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.utils;

import java.net.HttpURLConnection;
import java.io.ByteArrayOutputStream;
import java.net.URLConnection;
import java.io.InputStream;
import org.json.simple.parser.ParseException;
import java.io.IOException;
import org.json.simple.parser.JSONParser;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import javax.net.ssl.HttpsURLConnection;
import java.net.URL;
import org.json.simple.JSONObject;

public class HTTPRequestUtils
{
    public static JSONObject getJSONResponse(final String link) {
        try {
            final URL url = new URL(link);
            final HttpsURLConnection connection = (HttpsURLConnection)url.openConnection();
            connection.setUseCaches(false);
            connection.setDefaultUseCaches(false);
            connection.addRequestProperty("User-Agent", "Mozilla/5.0");
            connection.addRequestProperty("Cache-Control", "no-cache, no-store, must-revalidate");
            connection.addRequestProperty("Pragma", "no-cache");
            if (connection.getResponseCode() == 200) {
                try (final BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
                    final String reply = reader.lines().collect(Collectors.joining());
                    return (JSONObject)new JSONParser().parse(reply);
                }
            }
            return null;
        }
        catch (final IOException | ParseException e) {
            return null;
        }
    }
    
    public static InputStream getInputStream(final String link) throws IOException {
        final URLConnection connection = new URL(link).openConnection();
        connection.setUseCaches(false);
        connection.setDefaultUseCaches(false);
        connection.addRequestProperty("User-Agent", "Mozilla/5.0");
        connection.addRequestProperty("Cache-Control", "no-cache, no-store, must-revalidate");
        connection.addRequestProperty("Pragma", "no-cache");
        return connection.getInputStream();
    }
    
    public static byte[] download(final String link) throws IOException {
        try (final InputStream is = getInputStream(link)) {
            final ByteArrayOutputStream baos = new ByteArrayOutputStream();
            final byte[] byteChunk = new byte[4096];
            int n;
            while ((n = is.read(byteChunk)) > 0) {
                baos.write(byteChunk, 0, n);
            }
            return baos.toByteArray();
        }
    }
    
    public static long getContentSize(final String link) {
        try {
            final URLConnection connection = new URL(link).openConnection();
            connection.setUseCaches(false);
            connection.setDefaultUseCaches(false);
            connection.addRequestProperty("User-Agent", "Mozilla/5.0");
            connection.addRequestProperty("Cache-Control", "no-cache, no-store, must-revalidate");
            connection.addRequestProperty("Pragma", "no-cache");
            if (connection instanceof HttpURLConnection) {
                ((HttpURLConnection)connection).setRequestMethod("HEAD");
            }
            return connection.getContentLengthLong();
        }
        catch (final IOException e) {
            return -1L;
        }
    }
    
    public static String getContentType(final String link) {
        try {
            final URLConnection connection = new URL(link).openConnection();
            connection.setUseCaches(false);
            connection.setDefaultUseCaches(false);
            connection.addRequestProperty("User-Agent", "Mozilla/5.0");
            connection.addRequestProperty("Cache-Control", "no-cache, no-store, must-revalidate");
            connection.addRequestProperty("Pragma", "no-cache");
            if (connection instanceof HttpURLConnection) {
                ((HttpURLConnection)connection).setRequestMethod("HEAD");
            }
            return connection.getContentType();
        }
        catch (final IOException e) {
            return "";
        }
    }
}
