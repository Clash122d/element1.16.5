// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import com.google.gson.GsonBuilder;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.io.File;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import java.util.concurrent.ConcurrentHashMap;
import com.google.gson.JsonElement;
import java.util.Iterator;
import java.util.HashMap;
import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.Map;
import java.util.UUID;
import com.google.gson.Gson;

public class IFPlayer
{
    public static final Gson GSON;
    private final IFPlayerManager manager;
    private final UUID uuid;
    private final Map<IFPlayerPreference<?>, Object> preferences;
    
    public static IFPlayer create(final IFPlayerManager manager, final UUID player) throws Exception {
        final IFPlayer ifPlayer = new IFPlayer(manager, player, Collections.emptyMap());
        ifPlayer.save();
        return ifPlayer;
    }
    
    public static IFPlayer load(final IFPlayerManager manager, final JsonObject json) {
        final UUID uuid = UUID.fromString(json.get("uuid").getAsString());
        final Map<IFPlayerPreference<?>, Object> preferences = new HashMap<IFPlayerPreference<?>, Object>();
        final JsonObject preferenceJson = json.get("preferences").getAsJsonObject();
        for (final IFPlayerPreference<?> preference : IFPlayerPreference.values()) {
            final JsonElement element = preferenceJson.get(preference.getJsonName());
            if (element != null) {
                preferences.put(preference, preference.getDeserializer().apply(element));
            }
        }
        return new IFPlayer(manager, uuid, preferences);
    }
    
    private IFPlayer(final IFPlayerManager manager, final UUID uuid, final Map<IFPlayerPreference<?>, ?> preferences) {
        this.manager = manager;
        this.uuid = uuid;
        this.preferences = new ConcurrentHashMap<IFPlayerPreference<?>, Object>(preferences);
    }
    
    public OfflinePlayer getLocalPlayer() {
        return Bukkit.getOfflinePlayer(this.uuid);
    }
    
    public String getName() {
        return this.getLocalPlayer().getName();
    }
    
    public UUID getUniqueId() {
        return this.uuid;
    }
    
    public Object getPreference(final IFPlayerPreference<?> preference) {
        return this.preferences.computeIfAbsent(preference, k -> preference.getDefaultValue(this));
    }
    
    public <T> T getPreference(final IFPlayerPreference<?> preference, final Class<T> type) {
        return (T)this.preferences.computeIfAbsent(preference, k -> preference.getDefaultValue(this, type));
    }
    
    public void setPreference(final IFPlayerPreference<?> preference, final Object value) {
        this.preferences.put(preference, value);
    }
    
    public void save() throws Exception {
        this.manager.getDataFolder().mkdirs();
        final File file = new File(this.manager.getDataFolder(), this.uuid + ".json");
        final JsonObject json = new JsonObject();
        json.addProperty("uuid", this.uuid.toString());
        final JsonObject preferenceJson = new JsonObject();
        for (final Map.Entry<IFPlayerPreference<?>, Object> entry : this.preferences.entrySet()) {
            final IFPlayerPreference<?> preference = entry.getKey();
            preferenceJson.add(preference.getJsonName(), (JsonElement)preference.getSerializer(Object.class).apply(entry.getValue()));
        }
        json.add("preferences", (JsonElement)preferenceJson);
        try (final PrintWriter pw = new PrintWriter(new OutputStreamWriter(Files.newOutputStream(file.toPath(), new OpenOption[0]), StandardCharsets.UTF_8))) {
            pw.println(IFPlayer.GSON.toJson((JsonElement)json));
            pw.flush();
        }
    }
    
    static {
        GSON = new GsonBuilder().setPrettyPrinting().serializeNulls().create();
    }
}
