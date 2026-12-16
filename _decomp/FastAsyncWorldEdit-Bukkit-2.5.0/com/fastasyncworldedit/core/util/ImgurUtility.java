// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.net.HttpURLConnection;
import java.util.Base64;
import com.google.gson.JsonObject;
import com.google.gson.Gson;
import com.fastasyncworldedit.core.internal.io.FastByteArrayOutputStream;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.FileInputStream;
import java.net.URL;
import java.io.File;

public class ImgurUtility
{
    public static final String CLIENT_ID = "50e34b65351eb07";
    
    public static URL uploadImage(final File file) throws IOException {
        return uploadImage(new FileInputStream(file));
    }
    
    public static URL uploadImage(InputStream inputStream) throws IOException {
        inputStream = new BufferedInputStream(inputStream);
        final FastByteArrayOutputStream baos = new FastByteArrayOutputStream(32767);
        int i;
        while ((i = inputStream.read()) != -1) {
            baos.write(i);
        }
        baos.flush();
        return uploadImage(baos.toByteArray());
    }
    
    public static URL uploadImage(final byte[] image) throws IOException {
        final String json = getImgurContent("50e34b65351eb07", image);
        final Gson gson = new Gson();
        final JsonObject obj = (JsonObject)gson.fromJson(json, (Class)JsonObject.class);
        final JsonObject data = obj.get("data").getAsJsonObject();
        final String link = data.get("link").getAsString();
        return new URL(link);
    }
    
    public static String getImgurContent(final String clientID, final byte[] image) throws IOException {
        final String imageString = Base64.getEncoder().encodeToString(image);
        final URL url = new URL("https://api.imgur.com/3/image");
        final HttpURLConnection conn = (HttpURLConnection)url.openConnection();
        final String data = URLEncoder.encode("image", StandardCharsets.UTF_8) + "=" + URLEncoder.encode(imageString, StandardCharsets.UTF_8);
        conn.setDoOutput(true);
        conn.setDoInput(true);
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Authorization", "Client-ID " + clientID);
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        conn.connect();
        String stb;
        try (final OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream())) {
            wr.write(data);
            wr.flush();
            try (final BufferedReader rd = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                stb = rd.lines().map(line -> line).collect((Collector<? super Object, ?, String>)Collectors.joining());
            }
        }
        return stb;
    }
}
