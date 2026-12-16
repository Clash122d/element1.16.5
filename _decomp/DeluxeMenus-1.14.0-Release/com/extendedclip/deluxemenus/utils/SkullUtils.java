// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.utils;

import org.jetbrains.annotations.Nullable;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.bukkit.profile.PlayerTextures;
import java.net.MalformedURLException;
import java.net.URL;
import com.mojang.authlib.properties.Property;
import java.util.UUID;
import org.bukkit.OfflinePlayer;
import org.bukkit.Bukkit;
import java.lang.reflect.Field;
import com.mojang.authlib.GameProfile;
import org.bukkit.profile.PlayerProfile;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import com.extendedclip.deluxemenus.DeluxeMenus;
import org.bukkit.inventory.ItemStack;
import java.util.Base64;
import org.jetbrains.annotations.NotNull;
import com.google.gson.Gson;

public class SkullUtils
{
    private static final Gson GSON;
    
    @NotNull
    public static String getEncoded(@NotNull final String url) {
        final byte[] encodedData = Base64.getEncoder().encode(String.format("{textures:{SKIN:{url:\"%s\"}}}", "https://textures.minecraft.net/texture/" + url).getBytes());
        return new String(encodedData);
    }
    
    @NotNull
    public static ItemStack getSkullByBase64EncodedTextureUrl(@NotNull final String base64Url) {
        final ItemStack head = DeluxeMenus.getInstance().getHead().clone();
        if (base64Url.isEmpty()) {
            return head;
        }
        final SkullMeta headMeta = (SkullMeta)head.getItemMeta();
        if (headMeta == null) {
            return head;
        }
        if (VersionHelper.HAS_PLAYER_PROFILES) {
            final PlayerProfile profile = getPlayerProfile(base64Url);
            headMeta.setOwnerProfile(profile);
            head.setItemMeta((ItemMeta)headMeta);
            return head;
        }
        final GameProfile profile2 = getGameProfile(base64Url);
        try {
            final Field profileField = headMeta.getClass().getDeclaredField("profile");
            profileField.setAccessible(true);
            profileField.set(headMeta, profile2);
        }
        catch (final NoSuchFieldException | IllegalArgumentException | IllegalAccessException exception) {
            exception.printStackTrace();
        }
        head.setItemMeta((ItemMeta)headMeta);
        return head;
    }
    
    @NotNull
    public static ItemStack getSkullByName(@NotNull final String playerName) {
        final ItemStack head = DeluxeMenus.getInstance().getHead().clone();
        if (playerName.isEmpty()) {
            return head;
        }
        final SkullMeta headMeta = (SkullMeta)head.getItemMeta();
        if (headMeta == null) {
            return head;
        }
        final OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(playerName);
        if (!VersionHelper.IS_SKULL_OWNER_LEGACY) {
            headMeta.setOwningPlayer(offlinePlayer);
        }
        else {
            headMeta.setOwner(offlinePlayer.getName());
        }
        head.setItemMeta((ItemMeta)headMeta);
        return head;
    }
    
    @NotNull
    private static GameProfile getGameProfile(@NotNull final String base64Url) {
        final GameProfile profile = new GameProfile(UUID.randomUUID(), "");
        profile.getProperties().put((Object)"textures", (Object)new Property("textures", base64Url));
        return profile;
    }
    
    @NotNull
    private static PlayerProfile getPlayerProfile(@NotNull final String base64Url) {
        final PlayerProfile profile = Bukkit.createPlayerProfile(UUID.randomUUID());
        final String decodedBase64 = decodeSkinUrl(base64Url);
        if (decodedBase64 == null) {
            return profile;
        }
        final PlayerTextures textures = profile.getTextures();
        try {
            textures.setSkin(new URL(decodedBase64));
        }
        catch (final MalformedURLException exception) {
            DeluxeMenus.printStacktrace("Something went horribly wrong trying to create basehead URL", exception);
        }
        profile.setTextures(textures);
        return profile;
    }
    
    @Nullable
    private static String decodeSkinUrl(@NotNull final String base64Texture) {
        final String decoded = new String(Base64.getDecoder().decode(base64Texture));
        final JsonObject object = (JsonObject)SkullUtils.GSON.fromJson(decoded, (Class)JsonObject.class);
        final JsonElement textures = object.get("textures");
        if (textures == null) {
            return null;
        }
        final JsonElement skin = textures.getAsJsonObject().get("SKIN");
        if (skin == null) {
            return null;
        }
        final JsonElement url = skin.getAsJsonObject().get("url");
        return (url == null) ? null : url.getAsString();
    }
    
    static {
        GSON = new Gson();
    }
}
