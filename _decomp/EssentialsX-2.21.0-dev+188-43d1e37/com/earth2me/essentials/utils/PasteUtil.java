// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.utils;

import java.util.concurrent.Executors;
import java.io.OutputStream;
import java.util.Iterator;
import java.io.Reader;
import com.google.common.io.CharStreams;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import com.google.common.base.Charsets;
import java.util.zip.GZIPOutputStream;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.net.URL;
import java.net.HttpURLConnection;
import java.util.concurrent.CompletableFuture;
import java.util.List;
import com.google.gson.Gson;
import java.util.concurrent.ExecutorService;

public final class PasteUtil
{
    private static final String PASTE_URL = "https://pastes.dev/";
    private static final String PASTE_UPLOAD_URL = "https://api.pastes.dev/post";
    private static final ExecutorService PASTE_EXECUTOR_SERVICE;
    private static final Gson GSON;
    
    private PasteUtil() {
    }
    
    public static CompletableFuture<PasteResult> createPaste(final List<PasteFile> pages) {
        final CompletableFuture<PasteResult> future = new CompletableFuture<PasteResult>();
        PasteUtil.PASTE_EXECUTOR_SERVICE.submit(() -> {
            try {
                final HttpURLConnection connection = (HttpURLConnection)new URL("https://api.pastes.dev/post").openConnection();
                connection.setRequestMethod("POST");
                connection.setDoInput(true);
                connection.setDoOutput(true);
                connection.setRequestProperty("User-Agent", "EssentialsX plugin");
                connection.setRequestProperty("Content-Type", "text/json");
                connection.setRequestProperty("Content-Encoding", "gzip");
                final JsonObject body = new JsonObject();
                final JsonArray files = new JsonArray();
                pages.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final PasteFile page = iterator.next();
                    final JsonObject file = new JsonObject();
                    final JsonObject content = new JsonObject();
                    file.addProperty("name", page.getName());
                    content.addProperty("format", "text");
                    content.addProperty("value", page.getContents());
                    file.add("content", (JsonElement)content);
                    files.add((JsonElement)file);
                }
                body.add("files", (JsonElement)files);
                try (final OutputStream os = new GZIPOutputStream(connection.getOutputStream())) {
                    os.write(body.toString().getBytes(Charsets.UTF_8));
                }
                if (connection.getResponseCode() >= 400) {
                    new Error(CharStreams.toString((Readable)new InputStreamReader(connection.getErrorStream(), StandardCharsets.UTF_8)));
                    final Error ex;
                    future.completeExceptionally(ex);
                }
                else {
                    final JsonObject object = (JsonObject)PasteUtil.GSON.fromJson((Reader)new InputStreamReader(connection.getInputStream(), Charsets.UTF_8), (Class)JsonObject.class);
                    final String pasteId = object.get("key").getAsString();
                    final String pasteUrl = "https://pastes.dev/" + pasteId;
                    connection.disconnect();
                    final PasteResult result = new PasteResult(pasteId, pasteUrl, null);
                    future.complete(result);
                }
            }
            catch (final Exception e) {
                future.completeExceptionally(e);
            }
            return;
        });
        return future;
    }
    
    static {
        PASTE_EXECUTOR_SERVICE = Executors.newSingleThreadExecutor();
        GSON = new Gson();
    }
    
    public static class PasteFile
    {
        private final String name;
        private final String contents;
        
        public PasteFile(final String name, final String contents) {
            this.name = name;
            this.contents = contents;
        }
        
        public String getName() {
            return this.name;
        }
        
        public String getContents() {
            return this.contents;
        }
    }
    
    public static class PasteResult
    {
        private final String pasteId;
        private final String pasteUrl;
        private final String deletionKey;
        
        protected PasteResult(final String pasteId, final String pasteUrl, final String deletionKey) {
            this.pasteId = pasteId;
            this.pasteUrl = pasteUrl;
            this.deletionKey = deletionKey;
        }
        
        public String getPasteUrl() {
            return this.pasteUrl;
        }
        
        public String getDeletionKey() {
            return this.deletionKey;
        }
        
        public String getPasteId() {
            return this.pasteId;
        }
    }
}
