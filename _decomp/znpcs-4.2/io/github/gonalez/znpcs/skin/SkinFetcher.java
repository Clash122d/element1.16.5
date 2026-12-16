// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.skin;

import java.util.concurrent.Executors;
import java.io.Reader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.net.URLEncoder;
import java.io.DataOutputStream;
import java.net.URL;
import java.net.HttpURLConnection;
import com.google.gson.JsonObject;
import java.util.concurrent.CompletableFuture;
import com.google.gson.JsonParser;
import java.util.concurrent.ExecutorService;

public class SkinFetcher
{
    private static final ExecutorService SKIN_EXECUTOR_SERVICE;
    private static final JsonParser JSON_PARSER;
    private final SkinFetcherBuilder builder;
    
    public SkinFetcher(final SkinFetcherBuilder builder) {
        this.builder = builder;
    }
    
    public CompletableFuture<JsonObject> doReadSkin(final SkinFetcherResult skinFetcherResult) {
        final CompletableFuture<JsonObject> completableFuture = new CompletableFuture<JsonObject>();
        SkinFetcher.SKIN_EXECUTOR_SERVICE.submit(() -> {
            try {
                final HttpURLConnection connection = (HttpURLConnection)new URL(this.builder.getAPIServer().getURL() + this.getData()).openConnection();
                connection.setRequestMethod(this.builder.getAPIServer().getMethod());
                if (this.builder.isUrlType()) {
                    connection.setDoOutput(true);
                    final DataOutputStream outputStream = new DataOutputStream(connection.getOutputStream());
                    try {
                        outputStream.writeBytes("url=" + URLEncoder.encode(this.builder.getData(), "UTF-8"));
                        outputStream.close();
                    }
                    catch (final Throwable throwable) {
                        try {
                            outputStream.close();
                        }
                        catch (final Throwable throwable2) {
                            throwable.addSuppressed(throwable2);
                        }
                        throw throwable;
                    }
                }
                try (final Reader reader = new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8)) {
                    completableFuture.complete(SkinFetcher.JSON_PARSER.parse(reader).getAsJsonObject());
                }
                finally {
                    connection.disconnect();
                }
            }
            catch (final Throwable throwable5) {
                completableFuture.completeExceptionally(throwable5);
            }
            return;
        });
        completableFuture.whenComplete((response, throwable) -> {
            if (completableFuture.isCompletedExceptionally()) {
                skinFetcherResult.onDone(null, throwable);
            }
            else {
                final JsonObject jsonObject = response.getAsJsonObject(this.builder.getAPIServer().getValueKey());
                final JsonObject properties = jsonObject.getAsJsonObject(this.builder.getAPIServer().getSignatureKey());
                skinFetcherResult.onDone(new String[] { properties.get("value").getAsString(), properties.get("signature").getAsString() }, null);
            }
            return;
        });
        return completableFuture;
    }
    
    private String getData() {
        return this.builder.isProfileType() ? ("/" + this.builder.getData()) : "";
    }
    
    static {
        SKIN_EXECUTOR_SERVICE = Executors.newCachedThreadPool();
        JSON_PARSER = new JsonParser();
    }
}
