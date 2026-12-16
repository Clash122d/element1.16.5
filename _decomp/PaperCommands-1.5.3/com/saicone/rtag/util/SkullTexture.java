// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.util;

import java.lang.reflect.Method;
import org.bukkit.Material;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.net.URL;
import com.google.gson.JsonObject;
import java.util.Base64;
import com.google.gson.JsonElement;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import java.util.function.Consumer;
import com.google.common.cache.Cache;
import java.lang.invoke.MethodHandle;
import org.bukkit.inventory.ItemStack;

public class SkullTexture
{
    private static final String USER_API = "https://api.mojang.com/users/profiles/minecraft/";
    private static final String SESSION_API = "https://sessionserver.mojang.com/session/minecraft/profile/";
    private static final String INVALID_TEXTURE = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDZiYTYzMzQ0ZjQ5ZGQxYzRmNTQ4OGU5MjZiZjNkOWUyYjI5OTE2YTZjNTBkNjEwYmI0MGE1MjczZGM4YzgyIn19fQ==";
    private static final String LOADING_TEXTURE = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzI0MzE5MTFmNDE3OGI0ZDJiNDEzYWE3ZjVjNzhhZTQ0NDdmZTkyNDY5NDNjMzFkZjMxMTYzYzBlMDQzZTBkNiJ9fX0=";
    private static final ItemStack PLAYER_HEAD;
    private static final MethodHandle newResolvableProfile;
    private static final MethodHandle getProfile;
    private static final MethodHandle setProfile;
    private static final MethodHandle getValue;
    private static final Cache<String, String> TEXTURE_CACHE;
    
    SkullTexture() {
    }
    
    public static ItemStack getTexturedHead(final String texture) {
        return setTexture(new ItemStack(SkullTexture.PLAYER_HEAD), getTextureValue(texture));
    }
    
    public static ItemStack getTexturedHead(final String texture, final Consumer<ItemStack> callback) {
        if (callback == null) {
            return getTexturedHead(texture);
        }
        return setTexture(new ItemStack(SkullTexture.PLAYER_HEAD), getTextureValue(texture, value -> callback.accept(setTexture(new ItemStack(SkullTexture.PLAYER_HEAD), value))));
    }
    
    public static ItemStack setTexture(final ItemStack head, final String texture) throws IllegalArgumentException {
        final GameProfile profile = new GameProfile(UUID.randomUUID(), "null");
        profile.getProperties().put((Object)"textures", (Object)new Property("textures", getTextureValue(texture)));
        final ItemMeta meta = head.getItemMeta();
        if (!(meta instanceof SkullMeta)) {
            throw new IllegalArgumentException("The provided item isn't a player head");
        }
        try {
            if (SkullTexture.newResolvableProfile != null) {
                SkullTexture.setProfile.invoke(meta, SkullTexture.newResolvableProfile.invoke(profile));
            }
            else {
                SkullTexture.setProfile.invoke(meta, profile);
            }
        }
        catch (final Throwable t) {
            t.printStackTrace();
        }
        head.setItemMeta(meta);
        return head;
    }
    
    public static String getTextureValue(final String texture) {
        return getTextureValue(texture, null);
    }
    
    public static String getTextureValue(final String texture, final Consumer<String> callback) {
        String cachedTexture = (String)SkullTexture.TEXTURE_CACHE.getIfPresent((Object)texture);
        if (cachedTexture != null) {
            return cachedTexture;
        }
        if (texture.length() <= 20) {
            cachedTexture = getPlayerTexture(texture, texture, null, callback);
        }
        else if (texture.length() == 36) {
            cachedTexture = getPlayerTexture(texture, null, UUID.fromString(texture), callback);
        }
        else if (texture.length() == 64) {
            cachedTexture = parseTextureUrl("http://textures.minecraft.net/texture/" + texture);
        }
        else if (texture.startsWith("http")) {
            cachedTexture = parseTextureUrl(texture);
        }
        else {
            cachedTexture = texture;
        }
        SkullTexture.TEXTURE_CACHE.put((Object)texture, (Object)cachedTexture);
        return cachedTexture;
    }
    
    private static String getPlayerTexture(final String key, final String name, final UUID uuid, final Consumer<String> callback) {
        final Player player = (name != null) ? Bukkit.getPlayer(name) : Bukkit.getPlayer(uuid);
        if (player != null && player.isOnline()) {
            try {
                final GameProfile profile = SkullTexture.getProfile.invoke(player);
                for (final Property texture : profile.getProperties().get((Object)"textures")) {
                    if (texture != null) {
                        try {
                            return SkullTexture.getValue.invoke(texture);
                        }
                        catch (final Throwable t) {
                            throw new RuntimeException("Cannot get texture value from Property object");
                        }
                    }
                }
            }
            catch (final Throwable t2) {
                new RuntimeException("Error when getting online player texture of '" + player.getName() + "', trying to get from Mojang API... ", t2).printStackTrace();
            }
        }
        new Thread(() -> {
            final String texture2 = computePlayerTexture(key, (name != null) ? name : Bukkit.getOfflinePlayer(uuid).getName());
            if (callback != null) {
                callback.accept(texture2);
            }
            return;
        }).start();
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzI0MzE5MTFmNDE3OGI0ZDJiNDEzYWE3ZjVjNzhhZTQ0NDdmZTkyNDY5NDNjMzFkZjMxMTYzYzBlMDQzZTBkNiJ9fX0=";
    }
    
    public static String computePlayerTexture(final String name) {
        return computePlayerTexture(name, name);
    }
    
    public static String computePlayerTexture(final String key, final String name) {
        String texture = requestTextureUrl(name);
        if (texture != null) {
            texture = parseTextureUrl(texture);
            SkullTexture.TEXTURE_CACHE.put((Object)key, (Object)texture);
            return texture;
        }
        SkullTexture.TEXTURE_CACHE.put((Object)key, (Object)"eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDZiYTYzMzQ0ZjQ5ZGQxYzRmNTQ4OGU5MjZiZjNkOWUyYjI5OTE2YTZjNTBkNjEwYmI0MGE1MjczZGM4YzgyIn19fQ==");
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDZiYTYzMzQ0ZjQ5ZGQxYzRmNTQ4OGU5MjZiZjNkOWUyYjI5OTE2YTZjNTBkNjEwYmI0MGE1MjczZGM4YzgyIn19fQ==";
    }
    
    public static String requestTextureUrl(final String name) {
        final JsonObject user = urlJson("https://api.mojang.com/users/profiles/minecraft/" + name);
        if (user != null && user.has("id")) {
            final String uuid = user.get("id").getAsString();
            final JsonObject session = urlJson("https://sessionserver.mojang.com/session/minecraft/profile/" + uuid);
            if (session != null) {
                for (final JsonElement element : session.getAsJsonArray("properties")) {
                    final JsonObject property = element.getAsJsonObject();
                    if (property.get("name").getAsString().equals("textures")) {
                        final String value = property.get("value").getAsString();
                        final JsonObject texture = parseJsonObject(new String(Base64.getDecoder().decode(value)));
                        if (texture != null) {
                            return texture.get("textures").getAsJsonObject().get("SKIN").getAsJsonObject().get("url").getAsString();
                        }
                        continue;
                    }
                }
            }
        }
        return null;
    }
    
    private static JsonObject urlJson(final String url) {
        final String text = urlText(url);
        if (text.isBlank()) {
            return null;
        }
        return parseJsonObject(text);
    }
    
    private static String urlText(final String url) {
        try (final InputStream stream = new URL(url).openStream()) {
            return new String(stream.readAllBytes());
        }
        catch (final Exception e) {
            return "";
        }
    }
    
    private static String parseTextureUrl(final String url) {
        return new String(Base64.getEncoder().encode(("{\"textures\":{\"SKIN\":{\"url\":\"" + url + "\"}}}").getBytes()));
    }
    
    private static JsonObject parseJsonObject(final String text) {
        try {
            return new JsonParser().parse(text).getAsJsonObject();
        }
        catch (final Throwable t) {
            t.printStackTrace();
            return null;
        }
    }
    
    static {
        TEXTURE_CACHE = CacheBuilder.newBuilder().expireAfterAccess(3L, TimeUnit.HOURS).build();
        if (ServerInstance.Release.FLAT) {
            PLAYER_HEAD = new ItemStack(Material.PLAYER_HEAD);
        }
        else {
            PLAYER_HEAD = new ItemStack(Material.getMaterial("SKULL_ITEM"), 1, (short)3);
        }
        MethodHandle new$ResolvableProfile = null;
        MethodHandle get$profile = null;
        MethodHandle set$profile = null;
        MethodHandle get$value = null;
        try {
            EasyLookup.addOBCClass("entity.CraftPlayer");
            EasyLookup.addOBCClass("inventory.CraftMetaSkull");
            if (ServerInstance.Release.COMPONENT) {
                EasyLookup.addNMSClass("world.item.component.ResolvableProfile");
            }
            get$profile = EasyLookup.method("CraftPlayer", "getProfile", GameProfile.class, new Object[0]);
            if (ServerInstance.MAJOR_VERSION >= 15) {
                for (final Method method : EasyLookup.classOf("CraftMetaSkull").getDeclaredMethods()) {
                    if (method.getName().equals("setProfile") && method.getParameters().length == 1) {
                        if (method.getParameters()[0].getType().getSimpleName().equals("ResolvableProfile")) {
                            new$ResolvableProfile = EasyLookup.constructor("ResolvableProfile", GameProfile.class);
                        }
                        set$profile = EasyLookup.unreflectMethod(method);
                    }
                }
            }
            else {
                set$profile = EasyLookup.unreflectSetter("CraftMetaSkull", "profile");
            }
            String value = "value";
            for (final Method method2 : Property.class.getDeclaredMethods()) {
                if (method2.getName().equals("getValue")) {
                    value = "getValue";
                    break;
                }
            }
            get$value = EasyLookup.method(Property.class, value, String.class, new Object[0]);
        }
        catch (final NoSuchFieldException | IllegalAccessException | ClassNotFoundException | NoSuchMethodException e) {
            e.printStackTrace();
        }
        newResolvableProfile = new$ResolvableProfile;
        getProfile = get$profile;
        setProfile = set$profile;
        getValue = get$value;
    }
}
