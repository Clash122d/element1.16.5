// 
// Decompiled by Procyon v0.6.0
// 

package me.element.customdeathmessages.other;

import java.lang.reflect.InvocationTargetException;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.GameProfile;
import java.util.Base64;
import java.net.URISyntaxException;
import java.net.URI;
import org.bukkit.SkullType;
import org.bukkit.block.Skull;
import org.bukkit.block.Block;
import org.bukkit.Bukkit;
import me.element.customdeathmessages.enums.VersionEnums;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import me.element.customdeathmessages.CustomDeathMessages;
import java.util.UUID;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import java.lang.reflect.Method;
import java.lang.reflect.Field;

public class SkullCreator
{
    private static boolean warningPosted;
    private static Field blockProfileField;
    private static Method metaSetProfileMethod;
    private static Field metaProfileField;
    
    private SkullCreator() {
    }
    
    public static ItemStack createSkull() {
        checkLegacy();
        try {
            return new ItemStack(Material.valueOf("PLAYER_HEAD"));
        }
        catch (final IllegalArgumentException e) {
            return new ItemStack(Material.valueOf("SKULL_ITEM"), 1, (short)3);
        }
    }
    
    @Deprecated
    public static ItemStack itemFromName(final String name) {
        return itemWithName(createSkull(), name);
    }
    
    public static ItemStack itemFromUuid(final UUID id, final CustomDeathMessages plugin) {
        return itemWithUuid(createSkull(), id, plugin);
    }
    
    public static ItemStack itemFromUrl(final String url) {
        return itemWithUrl(createSkull(), url);
    }
    
    public static ItemStack itemFromBase64(final String base64) {
        return itemWithBase64(createSkull(), base64);
    }
    
    @Deprecated
    public static ItemStack itemWithName(final ItemStack item, final String name) {
        notNull(item, "item");
        notNull(name, "name");
        final SkullMeta meta = (SkullMeta)item.getItemMeta();
        meta.setOwner(name);
        item.setItemMeta((ItemMeta)meta);
        return item;
    }
    
    public static ItemStack itemWithUuid(final ItemStack item, final UUID id, final CustomDeathMessages plugin) {
        notNull(item, "item");
        notNull(id, "id");
        final SkullMeta meta = (SkullMeta)item.getItemMeta();
        if (plugin.getServerVersion().getVersionInt() >= VersionEnums.VERSION_113.getVersionInt()) {
            meta.setOwningPlayer(Bukkit.getOfflinePlayer(id));
        }
        else {
            meta.setOwner(Bukkit.getPlayer(id).getName());
        }
        item.setItemMeta((ItemMeta)meta);
        return item;
    }
    
    public static ItemStack itemWithUrl(final ItemStack item, final String url) {
        notNull(item, "item");
        notNull(url, "url");
        return itemWithBase64(item, urlToBase64(url));
    }
    
    public static ItemStack itemWithBase64(final ItemStack item, final String base64) {
        notNull(item, "item");
        notNull(base64, "base64");
        if (!(item.getItemMeta() instanceof SkullMeta)) {
            return null;
        }
        final SkullMeta meta = (SkullMeta)item.getItemMeta();
        mutateItemMeta(meta, base64);
        item.setItemMeta((ItemMeta)meta);
        return item;
    }
    
    @Deprecated
    public static void blockWithName(final Block block, final String name) {
        notNull(block, "block");
        notNull(name, "name");
        final Skull state = (Skull)block.getState();
        state.setOwningPlayer(Bukkit.getOfflinePlayer(name));
        state.update(false, false);
    }
    
    public static void blockWithUuid(final Block block, final UUID id) {
        notNull(block, "block");
        notNull(id, "id");
        setToSkull(block);
        final Skull state = (Skull)block.getState();
        state.setOwningPlayer(Bukkit.getOfflinePlayer(id));
        state.update(false, false);
    }
    
    public static void blockWithUrl(final Block block, final String url) {
        notNull(block, "block");
        notNull(url, "url");
        blockWithBase64(block, urlToBase64(url));
    }
    
    public static void blockWithBase64(final Block block, final String base64) {
        notNull(block, "block");
        notNull(base64, "base64");
        setToSkull(block);
        final Skull state = (Skull)block.getState();
        mutateBlockState(state, base64);
        state.update(false, false);
    }
    
    private static void setToSkull(final Block block) {
        checkLegacy();
        try {
            block.setType(Material.valueOf("PLAYER_HEAD"), false);
        }
        catch (final IllegalArgumentException e) {
            block.setType(Material.valueOf("SKULL"), false);
            final Skull state = (Skull)block.getState();
            state.setSkullType(SkullType.PLAYER);
            state.update(false, false);
        }
    }
    
    private static void notNull(final Object o, final String name) {
        if (o == null) {
            throw new NullPointerException(name + " should not be null!");
        }
    }
    
    private static String urlToBase64(final String url) {
        URI actualUrl;
        try {
            actualUrl = new URI(url);
        }
        catch (final URISyntaxException e) {
            throw new RuntimeException(e);
        }
        final String toEncode = "{\"textures\":{\"SKIN\":{\"url\":\"" + actualUrl.toString() + "\"}}}";
        return Base64.getEncoder().encodeToString(toEncode.getBytes());
    }
    
    private static GameProfile makeProfile(final String b64) {
        final UUID id = new UUID(b64.substring(b64.length() - 20).hashCode(), b64.substring(b64.length() - 10).hashCode());
        final GameProfile profile = new GameProfile(id, "aaaaa");
        profile.getProperties().put((Object)"textures", (Object)new Property("textures", b64));
        return profile;
    }
    
    private static void mutateBlockState(final Skull block, final String b64) {
        try {
            if (SkullCreator.blockProfileField == null) {
                (SkullCreator.blockProfileField = block.getClass().getDeclaredField("profile")).setAccessible(true);
            }
            SkullCreator.blockProfileField.set(block, makeProfile(b64));
        }
        catch (final NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }
    
    private static void mutateItemMeta(final SkullMeta meta, final String b64) {
        try {
            if (SkullCreator.metaSetProfileMethod == null) {
                (SkullCreator.metaSetProfileMethod = meta.getClass().getDeclaredMethod("setProfile", GameProfile.class)).setAccessible(true);
            }
            SkullCreator.metaSetProfileMethod.invoke(meta, makeProfile(b64));
        }
        catch (final NoSuchMethodException | IllegalAccessException | InvocationTargetException ex) {
            try {
                if (SkullCreator.metaProfileField == null) {
                    (SkullCreator.metaProfileField = meta.getClass().getDeclaredField("profile")).setAccessible(true);
                }
                SkullCreator.metaProfileField.set(meta, makeProfile(b64));
            }
            catch (final NoSuchFieldException | IllegalAccessException ex2) {
                ex2.printStackTrace();
            }
        }
    }
    
    private static void checkLegacy() {
        try {
            Material.class.getDeclaredField("PLAYER_HEAD");
            Material.valueOf("SKULL");
            if (!SkullCreator.warningPosted) {
                Bukkit.getLogger().info("[CustomDeathMessages] Modern API versions may have issues with player skulls. (Should work as expected however)");
                SkullCreator.warningPosted = true;
            }
        }
        catch (final NoSuchFieldException | IllegalArgumentException ex) {}
    }
    
    static {
        SkullCreator.warningPosted = false;
    }
}
