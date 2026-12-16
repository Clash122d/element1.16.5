// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.basehead;

import com.mojang.authlib.properties.Property;
import java.util.UUID;
import java.lang.reflect.Field;
import com.mojang.authlib.GameProfile;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Material;
import org.by1337.bmenu.BMenuApi;
import org.bukkit.inventory.ItemStack;

public class BaseHeadHook
{
    public static ItemStack getItem(final String argument) {
        if (argument == null) {
            BMenuApi.getMessage().error("material is null!");
            return new ItemStack(Material.PLAYER_HEAD);
        }
        if (argument.startsWith("basehead-")) {
            try {
                return SkullUtils.getSkull(argument.replace("basehead-", ""));
            }
            catch (final Exception exception) {
                BMenuApi.getMessage().error("Something went wrong while trying to get base64 head: " + argument, (Throwable)exception);
                return new ItemStack(Material.PLAYER_HEAD);
            }
        }
        try {
            return new ItemStack(Material.valueOf(argument));
        }
        catch (final IllegalArgumentException e) {
            BMenuApi.getMessage().error((Throwable)e);
            return new ItemStack(Material.DIRT);
        }
    }
    
    public static class SkullUtils
    {
        @NotNull
        public static ItemStack getSkull(@NotNull final String skinUrl) {
            final ItemStack head = new ItemStack(Material.PLAYER_HEAD);
            if (skinUrl.isEmpty()) {
                return head;
            }
            final SkullMeta headMeta = (SkullMeta)head.getItemMeta();
            if (headMeta == null) {
                return head;
            }
            final GameProfile profile = getGameProfile(skinUrl);
            try {
                final Field profileField = headMeta.getClass().getDeclaredField("profile");
                profileField.setAccessible(true);
                profileField.set(headMeta, profile);
            }
            catch (final NoSuchFieldException | IllegalArgumentException | IllegalAccessException e) {
                BMenuApi.getMessage().error((Throwable)e);
            }
            head.setItemMeta((ItemMeta)headMeta);
            return head;
        }
        
        @NotNull
        public static GameProfile getGameProfile(@NotNull final String url) {
            final GameProfile profile = new GameProfile(UUID.randomUUID(), (String)null);
            profile.getProperties().put((Object)"textures", (Object)new Property("textures", url));
            return profile;
        }
    }
}
