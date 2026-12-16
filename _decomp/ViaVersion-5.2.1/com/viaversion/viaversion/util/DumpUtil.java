// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import java.util.Iterator;
import com.viaversion.viaversion.libs.gson.JsonArray;
import java.util.List;
import java.util.HashSet;
import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.TreeMap;
import com.viaversion.viaversion.libs.gson.JsonElement;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import com.viaversion.viaversion.api.platform.ViaPlatform;
import java.io.InvalidObjectException;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.google.common.io.CharStreams;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import com.viaversion.viaversion.libs.gson.GsonBuilder;
import java.io.IOException;
import java.util.logging.Level;
import java.net.URL;
import java.net.HttpURLConnection;
import com.viaversion.viaversion.dump.DumpTemplate;
import java.util.stream.Collector;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.LinkedHashSet;
import java.util.function.Function;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.Set;
import com.viaversion.viaversion.api.Via;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;

public final class DumpUtil
{
    public static CompletableFuture<String> postDump(final UUID playerToSample) {
        final ProtocolVersion protocolVersion = Via.getAPI().getServerVersion().lowestSupportedProtocolVersion();
        final ViaPlatform<?> platform = Via.getPlatform();
        final com.viaversion.viaversion.dump.VersionInfo version = new com.viaversion.viaversion.dump.VersionInfo(System.getProperty("java.version"), System.getProperty("os.name"), protocolVersion.getVersion(), protocolVersion.getName(), Via.getManager().getProtocolManager().getSupportedVersions().stream().map((Function<? super Object, ?>)ProtocolVersion::toString).collect((Collector<? super Object, ?, Set<String>>)Collectors.toCollection((Supplier<R>)LinkedHashSet::new)), platform.getPlatformName(), platform.getPlatformVersion(), platform.getPluginVersion(), VersionInfo.getImplementationVersion(), Via.getManager().getSubPlatforms());
        final Map<String, Object> configuration = ((Config)Via.getConfig()).getValues();
        final DumpTemplate template = new DumpTemplate(version, configuration, platform.getDump(), Via.getManager().getInjector().getDump(), getPlayerSample(playerToSample));
        final CompletableFuture<String> result = new CompletableFuture<String>();
        platform.runAsync(() -> {
            HttpURLConnection con;
            try {
                con = (HttpURLConnection)new URL("https://dump.viaversion.com/documents").openConnection();
            }
            catch (final IOException e) {
                platform.getLogger().log(Level.SEVERE, "Error when opening connection to ViaVersion dump service", e);
                result.completeExceptionally(new DumpException(DumpErrorType.CONNECTION, e));
                return;
            }
            try {
                con.setRequestProperty("Content-Type", "application/json");
                con.addRequestProperty("User-Agent", "ViaVersion-" + platform.getPlatformName() + "/" + version.pluginVersion());
                con.setRequestMethod("POST");
                con.setDoOutput(true);
                try (final OutputStream out = con.getOutputStream()) {
                    out.write(new GsonBuilder().setPrettyPrinting().create().toJson(template).getBytes(StandardCharsets.UTF_8));
                }
                if (con.getResponseCode() == 429) {
                    result.completeExceptionally(new DumpException(DumpErrorType.RATE_LIMITED));
                }
                else {
                    String rawOutput;
                    try (final InputStream inputStream = con.getInputStream()) {
                        rawOutput = CharStreams.toString((Readable)new InputStreamReader(inputStream));
                    }
                    final JsonObject output = GsonUtil.getGson().fromJson(rawOutput, JsonObject.class);
                    if (!output.has("key")) {
                        throw new InvalidObjectException("Key is not given in Hastebin output");
                    }
                    else {
                        result.complete(urlForId(output.get("key").getAsString()));
                    }
                }
            }
            catch (final Exception e2) {
                platform.getLogger().log(Level.SEVERE, "Error when posting ViaVersion dump", e2);
                result.completeExceptionally(new DumpException(DumpErrorType.POST, e2));
                printFailureInfo(con);
            }
            return;
        });
        return result;
    }
    
    private static void printFailureInfo(final HttpURLConnection connection) {
        try {
            if (connection.getResponseCode() < 200 || connection.getResponseCode() > 400) {
                final InputStream errorStream = connection.getErrorStream();
                try {
                    final String rawOutput = CharStreams.toString((Readable)new InputStreamReader(errorStream));
                    Via.getPlatform().getLogger().log(Level.SEVERE, "Page returned: " + rawOutput);
                    if (errorStream != null) {
                        errorStream.close();
                    }
                }
                catch (final Throwable t) {
                    if (errorStream != null) {
                        try {
                            errorStream.close();
                        }
                        catch (final Throwable exception) {
                            t.addSuppressed(exception);
                        }
                    }
                    throw t;
                }
            }
        }
        catch (final IOException e) {
            Via.getPlatform().getLogger().log(Level.SEVERE, "Failed to capture further info", e);
        }
    }
    
    public static String urlForId(final String id) {
        return String.format("https://dump.viaversion.com/%s", id);
    }
    
    private static JsonObject getPlayerSample(final UUID uuid) {
        final JsonObject playerSample = new JsonObject();
        final JsonObject versions = new JsonObject();
        playerSample.add("versions", versions);
        final Map<ProtocolVersion, Integer> playerVersions = new TreeMap<ProtocolVersion, Integer>(ProtocolVersion::compareTo);
        for (final UserConnection connection : Via.getManager().getConnectionManager().getConnections()) {
            final ProtocolVersion protocolVersion = connection.getProtocolInfo().protocolVersion();
            playerVersions.compute(protocolVersion, (v, num) -> (num != null) ? (num + 1) : 1);
        }
        for (final Map.Entry<ProtocolVersion, Integer> entry : playerVersions.entrySet()) {
            versions.addProperty(entry.getKey().getName(), entry.getValue());
        }
        final Set<List<String>> pipelines = new HashSet<List<String>>();
        if (uuid != null) {
            final UserConnection senderConnection = Via.getAPI().getConnection(uuid);
            if (senderConnection != null && senderConnection.getChannel() != null) {
                pipelines.add(senderConnection.getChannel().pipeline().names());
            }
        }
        for (final UserConnection connection2 : Via.getManager().getConnectionManager().getConnections()) {
            if (connection2.getChannel() == null) {
                continue;
            }
            final List<String> names = connection2.getChannel().pipeline().names();
            if (pipelines.add(names) && pipelines.size() == 3) {
                break;
            }
        }
        int i = 0;
        for (List<String> pipeline : pipelines) {
            final JsonArray senderPipeline = new JsonArray(pipeline.size());
            for (final String name : pipeline) {
                senderPipeline.add(name);
            }
            playerSample.add("pipeline-" + i++, (JsonElement)senderPipeline);
        }
        return playerSample;
    }
    
    public static final class DumpException extends RuntimeException
    {
        private final DumpErrorType errorType;
        
        private DumpException(final DumpErrorType errorType, final Throwable cause) {
            super(errorType.message(), cause);
            this.errorType = errorType;
        }
        
        private DumpException(final DumpErrorType errorType) {
            super(errorType.message());
            this.errorType = errorType;
        }
        
        public DumpErrorType errorType() {
            return this.errorType;
        }
    }
    
    public enum DumpErrorType
    {
        CONNECTION("Failed to dump, please check the console for more information"), 
        RATE_LIMITED("Please wait before creating another dump"), 
        POST("Failed to dump, please check the console for more information");
        
        private final String message;
        
        private DumpErrorType(final String message) {
            this.message = message;
        }
        
        public String message() {
            return this.message;
        }
    }
}
