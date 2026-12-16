// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.nms.legacy;

import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.net.URL;
import com.mojang.authlib.properties.Property;
import us.ajg0702.leaderboards.libs.snakeyaml.external.biz.base64Coder.Base64Coder;
import com.mojang.authlib.GameProfile;
import java.util.Base64;
import com.google.gson.JsonObject;
import com.google.gson.Gson;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import java.util.UUID;
import java.lang.reflect.InvocationTargetException;
import us.ajg0702.leaderboards.libs.utils.spigot.VersionSupport;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class HeadUtils
{
    private VersionedHeadUtils versionedHeadUtils;
    private final Logger logger;
    Map<String, CachedData<String>> skinCache;
    final long lastClear;
    final HashMap<String, String> urlCache;
    final HashMap<String, Long> urlLastget;
    
    public HeadUtils(final Logger logger) {
        this.versionedHeadUtils = null;
        this.skinCache = new HashMap<String, CachedData<String>>();
        this.lastClear = System.currentTimeMillis();
        this.urlCache = new HashMap<String, String>();
        this.urlLastget = new HashMap<String, Long>();
        this.logger = logger;
        if (VersionSupport.getMinorVersion() >= 19) {
            try {
                this.versionedHeadUtils = (VersionedHeadUtils)Class.forName("us.ajg0702.leaderboards.nms.nms19.HeadUtils19").getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            }
            catch (final InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException e) {
                logger.warning("Unable to find 1.19 nms class: " + e.getMessage());
            }
        }
    }
    
    public VersionedHeadUtils getVersionedHeadUtils() {
        return this.versionedHeadUtils;
    }
    
    public ItemStack getHeadItem(final UUID uuid, final String name) {
        ItemStack skull = null;
        if (VersionSupport.getMinorVersion() <= 12) {
            skull = new ItemStack(Material.valueOf("SKULL_ITEM"), 1, (short)3);
        }
        else if (VersionSupport.getMinorVersion() > 12) {
            skull = new ItemStack(Material.PLAYER_HEAD, 1);
        }
        final String value = this.getHeadValue(Bukkit.getOfflinePlayer(uuid).getName());
        if (value.equals("")) {
            return skull;
        }
        final UUID hashAsId = new UUID(value.hashCode(), value.hashCode());
        return Bukkit.getUnsafe().modifyItemStack(skull, "{SkullOwner:{Id:\"" + hashAsId + "\",Properties:{textures:[{Value:\"" + value + "\"}]}}}");
    }
    
    public String getHeadValue(final String name) {
        if (System.currentTimeMillis() - this.lastClear > 5400000.0) {
            this.skinCache = new HashMap<String, CachedData<String>>();
        }
        if (this.skinCache.containsKey(name) && this.skinCache.get(name).getTimeSince() < 300000.0) {
            return this.skinCache.get(name).getData();
        }
        final String result = this.getURLContent("https://api.mojang.com/users/profiles/minecraft/" + name);
        final Gson g = new Gson();
        JsonObject jObj = (JsonObject)g.fromJson(result, (Class)JsonObject.class);
        if (jObj == null || jObj.get("id") == null) {
            return "";
        }
        final String uuid = jObj.get("id").toString().replace("\"", "");
        final String signature = this.getURLContent("https://sessionserver.mojang.com/session/minecraft/profile/" + uuid);
        jObj = (JsonObject)g.fromJson(signature, (Class)JsonObject.class);
        if (jObj == null || jObj.get("id") == null) {
            return "";
        }
        final String value = jObj.getAsJsonArray("properties").get(0).getAsJsonObject().get("value").getAsString();
        final String decoded = new String(Base64.getDecoder().decode(value));
        jObj = (JsonObject)g.fromJson(decoded, (Class)JsonObject.class);
        final String skin = jObj.getAsJsonObject("textures").getAsJsonObject("SKIN").get("url").getAsString();
        final byte[] skinByte = ("{\"textures\":{\"SKIN\":{\"url\":\"" + skin + "\"}}}").getBytes();
        final String finalSkin = new String(Base64.getEncoder().encode(skinByte));
        this.skinCache.put(name, new CachedData<String>(finalSkin));
        return finalSkin;
    }
    
    public static GameProfile getNonPlayerProfile(final String skinURL) {
        final GameProfile newSkinProfile = new GameProfile(UUID.randomUUID(), (String)null);
        newSkinProfile.getProperties().put((Object)"textures", (Object)new Property("textures", Base64Coder.encodeString("{textures:{SKIN:{url:\"" + skinURL + "\"}}}")));
        return newSkinProfile;
    }
    
    private String getURLContent(final String urlStr) {
        if (this.urlLastget.containsKey(urlStr) && System.currentTimeMillis() - this.urlLastget.get(urlStr) < 300000.0) {
            return this.urlCache.get(urlStr);
        }
        BufferedReader in = null;
        final StringBuilder sb = new StringBuilder();
        try {
            final URL url = new URL(urlStr);
            in = new BufferedReader(new InputStreamReader(url.openStream(), StandardCharsets.UTF_8));
            String str;
            while ((str = in.readLine()) != null) {
                sb.append(str);
            }
        }
        catch (final Exception ex) {}
        finally {
            try {
                if (in != null) {
                    in.close();
                }
            }
            catch (final IOException ex2) {}
        }
        final String r = sb.toString();
        this.urlCache.put(urlStr, r);
        this.urlLastget.put(urlStr, System.currentTimeMillis());
        return r;
    }
}
