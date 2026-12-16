// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.update;

import com.viaversion.viaversion.util.GsonUtil;
import com.viaversion.viaversion.libs.gson.JsonObject;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Locale;
import com.viaversion.viaversion.libs.gson.JsonParseException;
import java.io.IOException;
import java.util.logging.Level;
import com.viaversion.viaversion.util.Pair;
import com.viaversion.viaversion.api.Via;
import java.util.UUID;

public final class UpdateUtil
{
    private static final String PREFIX = "§a§l[ViaVersion] §a";
    private static final String URL = "https://update.viaversion.com/";
    private static final String PLUGIN = "ViaVersion/";
    
    public static void sendUpdateMessage(final UUID uuid) {
        Via.getPlatform().runAsync(() -> {
            final Pair<Level, String> message = getUpdateMessage(false);
            if (message != null) {
                Via.getPlatform().runSync(() -> Via.getPlatform().sendMessage(uuid, "§a§l[ViaVersion] §a" + (String)message.value()));
            }
        });
    }
    
    public static void sendUpdateMessage() {
        Via.getPlatform().runAsync(() -> {
            final Pair<Level, String> message = getUpdateMessage(true);
            if (message != null) {
                Via.getPlatform().runSync(() -> Via.getPlatform().getLogger().log(message.key(), message.value()));
            }
        });
    }
    
    private static Pair<Level, String> getUpdateMessage(final boolean console) {
        if (Via.getPlatform().getPluginVersion().equals("${version}")) {
            return new Pair<Level, String>(Level.WARNING, "You are using a debug/custom version, consider updating.");
        }
        String newestString;
        try {
            newestString = getNewestVersion();
        }
        catch (final IOException | JsonParseException ignored) {
            return console ? new Pair<Level, String>(Level.WARNING, "Could not check for updates, check your connection.") : null;
        }
        Version current;
        try {
            current = new Version(Via.getPlatform().getPluginVersion());
        }
        catch (final IllegalArgumentException e) {
            return new Pair<Level, String>(Level.INFO, "You are using a custom version, consider updating.");
        }
        final Version newest = new Version(newestString);
        if (current.compareTo(newest) < 0) {
            return new Pair<Level, String>(Level.WARNING, "There is a newer plugin version available: " + newest + ", you're on: " + current);
        }
        if (!console || current.compareTo(newest) == 0) {
            return null;
        }
        final String tag = current.getTag().toLowerCase(Locale.ROOT);
        if (tag.endsWith("dev") || tag.endsWith("snapshot")) {
            return new Pair<Level, String>(Level.INFO, "You are running a development version of the plugin, please report any bugs to GitHub.");
        }
        return new Pair<Level, String>(Level.WARNING, "You are running a newer version of the plugin than is released!");
    }
    
    private static String getNewestVersion() throws IOException {
        final URL url = new URL("https://update.viaversion.com/ViaVersion/");
        final HttpURLConnection connection = (HttpURLConnection)url.openConnection();
        connection.setUseCaches(false);
        connection.addRequestProperty("User-Agent", "ViaVersion " + Via.getPlatform().getPluginVersion() + " " + Via.getPlatform().getPlatformName());
        connection.addRequestProperty("Accept", "application/json");
        connection.setDoOutput(true);
        final StringBuilder builder = new StringBuilder();
        try (final BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
            String input;
            while ((input = reader.readLine()) != null) {
                builder.append(input);
            }
        }
        final JsonObject statistics = GsonUtil.getGson().fromJson(builder.toString(), JsonObject.class);
        return statistics.get("name").getAsString();
    }
}
