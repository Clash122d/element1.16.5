// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.assets;

import java.io.InputStream;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CompletableFuture;
import java.io.File;

public class AssetsDownloader
{
    public static final String SITE = "https://raw.githubusercontent.com/InventivetalentDev/minecraft-assets";
    public static final String LANG_PATH = "assets/minecraft/lang";
    
    public static CompletableFuture<File> downloadFrom(final String fullUrl, final File saveTo) {
        return CompletableFuture.supplyAsync(() -> {
            if (saveTo.exists()) {
                return saveTo;
            }
            else {
                final String data = parsePage(fullUrl);
                try {
                    Files.writeString(saveTo.toPath(), data, StandardCharsets.UTF_8, new OpenOption[0]);
                }
                catch (final IOException e) {
                    throw new RuntimeException(e);
                }
                return saveTo;
            }
        });
    }
    
    private static String parsePage(final String url) {
        HttpURLConnection connection = null;
        try {
            final URL url2 = new URL(url);
            connection = (HttpURLConnection)url2.openConnection();
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(15000);
            connection.setRequestMethod("GET");
            final int code = connection.getResponseCode();
            if (code == 200) {
                try (final InputStream inputStream = connection.getInputStream();
                     final BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
                    return String.join("\n", reader.lines().toList());
                }
            }
            throw new IOException("code: " + code + " Url: " + url);
        }
        catch (final IOException exception) {
            throw new RuntimeException(exception);
        }
        finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
}
