// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Skins;

import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.net.HttpURLConnection;
import java.util.Iterator;
import java.io.InputStream;
import java.io.IOException;
import com.mojang.authlib.properties.Property;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import com.mojang.authlib.GameProfile;
import net.Zrips.CMILib.FileHandler.ConfigReader;
import net.Zrips.CMILib.CMILib;
import java.util.List;
import java.util.UUID;
import java.util.HashMap;

public class SkinManager
{
    public HashMap<UUID, CMISkin> skinCacheByUUID;
    public HashMap<String, CMISkin> skinCacheByName;
    protected HashMap<String, List<String>> preFetchNames;
    protected HashMap<String, UUID> preFetchUUIDs;
    CMILib plugin;
    private long SkinUpdateTimer;
    private long SkinRequestFrequency;
    Long lastUpdateRequest;
    boolean saving;
    
    public SkinManager(final CMILib plugin) {
        this.skinCacheByUUID = new HashMap<UUID, CMISkin>();
        this.skinCacheByName = new HashMap<String, CMISkin>();
        this.preFetchNames = new HashMap<String, List<String>>();
        this.preFetchUUIDs = new HashMap<String, UUID>();
        this.SkinUpdateTimer = 60L;
        this.SkinRequestFrequency = 60L;
        this.lastUpdateRequest = 0L;
        this.saving = false;
        this.plugin = plugin;
    }
    
    public void loadConfig() {
        final ConfigReader cfg = this.plugin.getConfigManager().getConfigFile();
        cfg.addComment("Skins.SkinUpdateTimer", "Defines time in minutes how often we want to update skin information from online Mojang servers", "Keep in mind that your server can only send 1 request every minute, so keep it at a decent amount, hour or more", "So if you have this set to 1 hour, then player skin information will be updated if player old skin information is older then 1 hour", "This only triggers when player joins server or changes skin manually");
        this.SkinUpdateTimer = cfg.get("Skins.SkinUpdateTimer", 1320);
        this.SkinUpdateTimer = ((this.SkinUpdateTimer < 5L) ? 5L : this.SkinUpdateTimer);
        cfg.addComment("Skins.SkinRequestFrequency", "Defines time in minutes how often we want to send requests to Mojang servers", "This is to limit amount of requests in specific time to avoid clutter with possible requests");
        this.SkinRequestFrequency = cfg.get("Skins.SkinRequestFrequency", 10);
        this.SkinRequestFrequency = ((this.SkinRequestFrequency < 1L) ? 1L : this.SkinRequestFrequency);
    }
    
    public void removeSkinFromCache(final String playerName) {
        final CMISkin skin = this.skinCacheByName.remove(playerName);
        if (skin != null) {
            this.skinCacheByUUID.remove(skin.getUuid());
        }
    }
    
    public void removeSkinFromCache(final UUID uuid) {
        final CMISkin skin = this.skinCacheByUUID.remove(uuid);
        if (skin != null) {
            this.skinCacheByName.remove(skin.getName());
        }
    }
    
    public boolean setSkin(final GameProfile profile, final UUID uuid) {
        if (this.checkCache(profile, uuid)) {
            return true;
        }
        try {
            final HttpsURLConnection connection = (HttpsURLConnection)new URL(String.format("https://sessionserver.mojang.com/session/minecraft/profile/%s?unsigned=false", uuid.toString().replace("-", ""))).openConnection();
            if (connection.getResponseCode() == 200) {
                final InputStream stream = connection.getInputStream();
                final BufferedReader buffer = new BufferedReader(new InputStreamReader(stream));
                try {
                    String reply = buffer.readLine();
                    String lines = "";
                    final Iterator<String> iter = buffer.lines().iterator();
                    while (iter.hasNext()) {
                        lines += iter.next();
                    }
                    reply = lines.replace(" ", "");
                    if (!reply.contains("name")) {
                        return this.checkCache(profile, uuid);
                    }
                    final String playerName = reply.split("\"name\":\"")[1].split("\"")[0];
                    if (!reply.contains("value")) {
                        return this.checkCache(profile, uuid);
                    }
                    final String skin = reply.split("\"value\":\"")[1].split("\"")[0];
                    if (!reply.contains("signature")) {
                        return this.checkCache(profile, uuid);
                    }
                    final String signature = reply.split("\"signature\":\"")[1].split("\"")[0];
                    final CMISkin cmiSkin = new CMISkin(playerName, uuid, skin, signature);
                    cmiSkin.setLastUpdate(System.currentTimeMillis());
                    this.lastUpdateRequest = System.currentTimeMillis();
                    this.skinCacheByUUID.put(uuid, cmiSkin);
                    this.skinCacheByName.put(playerName, cmiSkin);
                    CMIScheduler.get().runTaskAsynchronously(new Runnable() {
                        @Override
                        public void run() {
                            if (!SkinManager.this.saving) {
                                SkinManager.this.save(cmiSkin);
                            }
                        }
                    });
                    if (profile != null) {
                        profile.getProperties().removeAll((Object)"textures");
                        profile.getProperties().put((Object)"textures", (Object)new Property("textures", skin, signature));
                    }
                }
                catch (final Throwable ex) {
                    ex.printStackTrace();
                }
                finally {
                    buffer.close();
                    stream.close();
                    connection.disconnect();
                }
                return true;
            }
            if (this.checkCache(profile, uuid)) {
                return true;
            }
            System.out.println("Connection could not be opened (Response code " + connection.getResponseCode() + ", " + connection.getResponseMessage() + ")");
            return false;
        }
        catch (final IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    private boolean checkCache(final GameProfile profile, final UUID uuid) {
        if (profile == null) {
            return false;
        }
        final CMISkin cache = this.skinCacheByUUID.get(uuid);
        if (cache != null && cache.getSkin() != null && cache.getSignature() != null && cache.getLastUpdate() + this.SkinUpdateTimer * 60L * 1000L > System.currentTimeMillis()) {
            profile.getProperties().removeAll((Object)"textures");
            profile.getProperties().put((Object)"textures", (Object)new Property("textures", cache.getSkin(), cache.getSignature()));
            return true;
        }
        return false;
    }
    
    public CMISkin getSkin(final String name) {
        if (name == null) {
            return null;
        }
        UUID onlineUUID = null;
        if (name.length() == 36) {
            onlineUUID = UUID.fromString(name);
        }
        else {
            final CMISkin cache = this.skinCacheByName.get(name);
            if (cache != null) {
                return cache;
            }
            if (!this.preFetchUUIDS().containsKey(name)) {
                onlineUUID = this.getUUID(name);
                this.preFetchUUIDS().put(name, onlineUUID);
            }
            else {
                onlineUUID = this.preFetchUUIDS().get(name);
            }
        }
        if (onlineUUID == null) {
            return null;
        }
        CMISkin cache = this.skinCacheByUUID.get(onlineUUID);
        if (cache != null) {
            return cache;
        }
        this.setSkin(null, onlineUUID);
        cache = this.skinCacheByUUID.get(onlineUUID);
        if (cache != null) {
            return cache;
        }
        return null;
    }
    
    public UUID getUUID(final String name) {
        final UUID cached = this.preFetchUUIDS().get(name);
        if (cached != null) {
            return cached;
        }
        final String target = "https://api.mojang.com/users/profiles/minecraft/" + name;
        final StringBuilder response = new StringBuilder();
        HttpURLConnection connection = null;
        try {
            final URL url = new URL(target);
            connection = (HttpURLConnection)url.openConnection();
            connection.setRequestMethod("GET");
            connection.setUseCaches(false);
            connection.setDoOutput(true);
            connection.connect();
            if (connection.getResponseCode() != 200) {
                return null;
            }
            final InputStream is = connection.getInputStream();
            final BufferedReader rd = new BufferedReader(new InputStreamReader(is));
            String line;
            while ((line = rd.readLine()) != null) {
                response.append(line);
                response.append('\r').append('\n');
            }
            rd.close();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
        UUID uuid = null;
        try {
            final Pattern pattern = Pattern.compile("(\")([a-zA-Z0-9]{32})(\")");
            final Matcher matcher = pattern.matcher(response.toString());
            if (matcher.find()) {
                uuid = UUID.fromString(matcher.group(2).replaceFirst("([0-9a-fA-F]{8})([0-9a-fA-F]{4})([0-9a-fA-F]{4})([0-9a-fA-F]{4})([0-9a-fA-F]+)", "$1-$2-$3-$4-$5"));
            }
        }
        catch (final Exception e2) {
            try {
                final String id = response.toString().split("\",\"")[0].split(":")[1].replace("\"", "").replaceFirst("([0-9a-fA-F]{8})([0-9a-fA-F]{4})([0-9a-fA-F]{4})([0-9a-fA-F]{4})([0-9a-fA-F]+)", "$1-$2-$3-$4-$5");
                uuid = UUID.fromString(id);
            }
            catch (final Exception ex) {}
        }
        return uuid;
    }
    
    public void save(final CMISkin skin) {
        this.saving = true;
        final File file = new File(this.plugin.getDataFolder(), "skinsCache.yml");
        if (!file.exists()) {
            try {
                file.createNewFile();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        final YamlConfiguration k = YamlConfiguration.loadConfiguration(file);
        final String uuid = skin.getUuid().toString();
        k.set(uuid + ".name", (Object)skin.getName());
        k.set(uuid + ".skin", (Object)skin.getSkin());
        k.set(uuid + ".signature", (Object)skin.getSignature());
        k.set(uuid + ".lastUpdate", (Object)((skin.getLastUpdate() == 0L) ? null : skin.getLastUpdate()));
        try {
            k.save(file);
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
        this.saving = false;
    }
    
    public void load() {
        try {
            final Long time = System.currentTimeMillis();
            final File file = new File(this.plugin.getDataFolder(), "skinsCache.yml");
            if (!file.exists()) {
                try {
                    file.createNewFile();
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
                return;
            }
            final YamlConfiguration k = YamlConfiguration.loadConfiguration(file);
            for (final String key : k.getKeys(false)) {
                final UUID uuid = UUID.fromString(key);
                if (uuid == null) {
                    continue;
                }
                final String name = k.getString(key + ".name");
                final String skin = k.getString(key + ".skin");
                final String signature = k.getString(key + ".signature");
                Long lastUpdate = 0L;
                if (k.isLong(key + ".lastUpdate")) {
                    lastUpdate = k.getLong(key + ".lastUpdate");
                }
                final CMISkin cmiSkin = new CMISkin(name, uuid, skin, signature);
                cmiSkin.setLastUpdate(lastUpdate);
                this.skinCacheByUUID.put(uuid, cmiSkin);
                this.skinCacheByName.put(name, cmiSkin);
            }
            this.plugin.loadMessage(this.skinCacheByUUID.size(), "skin cache entries", System.currentTimeMillis() - time);
        }
        catch (final Exception ex) {}
    }
    
    public HashMap<String, UUID> preFetchUUIDS() {
        return this.preFetchUUIDs;
    }
}
