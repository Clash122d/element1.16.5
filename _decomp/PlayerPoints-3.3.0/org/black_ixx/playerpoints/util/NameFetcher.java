// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.util;

import com.google.gson.stream.JsonReader;
import java.io.IOException;
import com.google.gson.stream.JsonWriter;
import com.google.gson.TypeAdapter;
import java.lang.reflect.Type;
import com.google.gson.GsonBuilder;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.HttpURLConnection;
import java.util.Collections;
import org.black_ixx.playerpoints.PlayerPoints;
import org.black_ixx.playerpoints.manager.DataManager;
import org.bukkit.Bukkit;
import java.util.concurrent.ExecutionException;
import com.google.gson.Gson;
import java.util.UUID;
import com.google.common.cache.Cache;

public final class NameFetcher
{
    private static final Cache<UUID, String> UUID_NAME_LOOKUP;
    private static final Gson gson;
    private static final String NAME_URL = "https://api.mojang.com/user/profiles/%s/names";
    
    public static String getName(final UUID uuid) {
        try {
            return (String)NameFetcher.UUID_NAME_LOOKUP.get((Object)uuid, () -> fetch(uuid));
        }
        catch (final ExecutionException e) {
            e.printStackTrace();
            return "Unknown";
        }
    }
    
    private static String fetch(final UUID uuid) {
        final Player onlinePlayer = Bukkit.getPlayer(uuid);
        if (onlinePlayer != null) {
            return onlinePlayer.getName();
        }
        final DataManager dataManager = PlayerPoints.getInstance().getManager(DataManager.class);
        String name = dataManager.lookupCachedUsername(uuid);
        if (name != null) {
            NameFetcher.UUID_NAME_LOOKUP.put((Object)uuid, (Object)name);
            return name;
        }
        final OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(uuid);
        name = offlinePlayer.getName();
        if (name != null) {
            NameFetcher.UUID_NAME_LOOKUP.put((Object)uuid, (Object)name);
            dataManager.updateCachedUsernames(Collections.singletonMap(uuid, name));
            return name;
        }
        try {
            final HttpURLConnection connection = (HttpURLConnection)new URL(String.format("https://api.mojang.com/user/profiles/%s/names", UUIDTypeAdapter.fromUUID(uuid))).openConnection();
            connection.setReadTimeout(5000);
            try (final Reader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
                final NameResponse[] names = (NameResponse[])NameFetcher.gson.fromJson(reader, (Class)NameResponse[].class);
                name = names[names.length - 1].getName();
                NameFetcher.UUID_NAME_LOOKUP.put((Object)uuid, (Object)name);
                dataManager.updateCachedUsernames(Collections.singletonMap(uuid, name));
                return name;
            }
        }
        catch (final Exception e) {
            NameFetcher.UUID_NAME_LOOKUP.put((Object)uuid, (Object)"Unknown");
            return "Unknown";
        }
    }
    
    static {
        UUID_NAME_LOOKUP = CacheBuilder.newBuilder().expireAfterAccess(30L, TimeUnit.MINUTES).build();
        gson = new GsonBuilder().registerTypeAdapter((Type)UUID.class, (Object)new UUIDTypeAdapter()).create();
    }
    
    private static class NameResponse
    {
        private String name;
        
        public String getName() {
            return this.name;
        }
    }
    
    private static class UUIDTypeAdapter extends TypeAdapter<UUID>
    {
        public void write(final JsonWriter out, final UUID value) throws IOException {
            out.value(fromUUID(value));
        }
        
        public UUID read(final JsonReader in) throws IOException {
            return fromString(in.nextString());
        }
        
        public static String fromUUID(final UUID value) {
            return value.toString().replace("-", "");
        }
        
        public static UUID fromString(final String input) {
            return UUID.fromString(input.replaceFirst("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5"));
        }
    }
}
