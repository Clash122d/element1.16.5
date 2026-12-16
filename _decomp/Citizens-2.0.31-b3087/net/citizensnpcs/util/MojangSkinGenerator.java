// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.util;

import java.util.concurrent.Executors;
import java.util.concurrent.ExecutionException;
import java.io.IOException;
import org.json.simple.parser.JSONParser;
import com.google.common.io.CharStreams;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import net.citizensnpcs.api.util.Messaging;
import java.io.DataOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.simple.JSONObject;
import java.util.concurrent.ExecutorService;

public class MojangSkinGenerator
{
    private static final ExecutorService EXECUTOR;
    
    public static JSONObject generateFromPNG(final byte[] png, final boolean slim) throws InterruptedException, ExecutionException {
        return MojangSkinGenerator.EXECUTOR.submit(() -> {
            DataOutputStream out = null;
            BufferedReader reader = null;
            try {
                new URL("https://api.mineskin.org/generate/upload" + (slim ? "?model=slim" : ""));
                final URL url;
                final URL target = url;
                final HttpURLConnection con = (HttpURLConnection)target.openConnection();
                con.setRequestMethod("POST");
                con.setDoOutput(true);
                con.setRequestProperty("User-Agent", "Citizens/2.0");
                con.setRequestProperty("Cache-Control", "no-cache");
                con.setRequestProperty("Content-Type", "multipart/form-data;boundary=*****");
                con.setConnectTimeout(1000);
                con.setReadTimeout(30000);
                out = new DataOutputStream(con.getOutputStream());
                out.writeBytes("--*****\r\n");
                out.writeBytes("Content-Disposition: form-data; name=\"file\"; filename=\"skin.png\"\r\n");
                out.writeBytes("Content-Type: image/png\r\n\r\n");
                out.write(png);
                out.writeBytes("\r\n");
                out.writeBytes("--*****\r\n");
                out.writeBytes("Content-Disposition: form-data; name=\"name\";\r\n\r\n\r\n");
                if (slim) {
                    out.writeBytes("--*****\r\n");
                    out.writeBytes("Content-Disposition: form-data; name=\"variant\";\r\n\r\n");
                    out.writeBytes("slim\r\n");
                }
                out.writeBytes("--*****--\r\n");
                out.flush();
                out.close();
                if (con.getResponseCode() != 200) {
                    if (Messaging.isDebugging()) {
                        new BufferedReader(new InputStreamReader(con.getErrorStream()));
                        final BufferedReader bufferedReader;
                        reader = bufferedReader;
                        Messaging.log(new String(CharStreams.toString((Readable)reader)));
                    }
                    final Object o;
                    return (JSONObject)o;
                }
                else {
                    new BufferedReader(new InputStreamReader(con.getInputStream()));
                    final BufferedReader bufferedReader2;
                    reader = bufferedReader2;
                    final JSONObject output = (JSONObject)new JSONParser().parse((Reader)reader);
                    final JSONObject data = (JSONObject)output.get((Object)"data");
                    con.disconnect();
                    return;
                }
            }
            finally {
                if (out != null) {
                    try {
                        out.close();
                    }
                    catch (final IOException ex) {}
                }
                if (reader != null) {
                    try {
                        reader.close();
                    }
                    catch (final IOException ex2) {}
                }
            }
        }).get();
    }
    
    public static JSONObject generateFromURL(final String url, final boolean slim) throws InterruptedException, ExecutionException {
        return MojangSkinGenerator.EXECUTOR.submit(() -> {
            DataOutputStream out = null;
            BufferedReader reader = null;
            try {
                final URL target = new URL("https://api.mineskin.org/generate/url");
                final HttpURLConnection con = (HttpURLConnection)target.openConnection();
                con.setRequestMethod("POST");
                con.setDoOutput(true);
                con.setRequestProperty("User-Agent", "Citizens/2.0");
                con.setRequestProperty("Cache-Control", "no-cache");
                con.setRequestProperty("Accept", "application/json");
                con.setRequestProperty("Content-Type", "application/json");
                con.setConnectTimeout(1000);
                con.setReadTimeout(30000);
                out = new DataOutputStream(con.getOutputStream());
                final JSONObject req = new JSONObject();
                req.put((Object)"url", (Object)url);
                req.put((Object)"name", (Object)"");
                if (slim) {
                    req.put((Object)"variant", (Object)"slim");
                }
                out.writeBytes(req.toJSONString().replace("\\", ""));
                out.close();
                if (con.getResponseCode() != 200) {
                    if (Messaging.isDebugging()) {
                        new BufferedReader(new InputStreamReader(con.getErrorStream()));
                        final BufferedReader bufferedReader;
                        reader = bufferedReader;
                        Messaging.log(new String(CharStreams.toString((Readable)reader)));
                    }
                    final Object o;
                    return (JSONObject)o;
                }
                else {
                    new BufferedReader(new InputStreamReader(con.getInputStream()));
                    final BufferedReader bufferedReader2;
                    reader = bufferedReader2;
                    final JSONObject output = (JSONObject)new JSONParser().parse((Reader)reader);
                    final JSONObject data = (JSONObject)output.get((Object)"data");
                    con.disconnect();
                    return;
                }
            }
            finally {
                if (out != null) {
                    try {
                        out.close();
                    }
                    catch (final IOException ex) {}
                }
                if (reader != null) {
                    try {
                        reader.close();
                    }
                    catch (final IOException ex2) {}
                }
            }
        }).get();
    }
    
    static {
        EXECUTOR = Executors.newSingleThreadExecutor();
    }
}
