// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud.utils;

import lombok.Generated;
import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import java.util.Base64;
import org.bukkit.Bukkit;
import java.util.UUID;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public final class HeadUtil
{
    @Deprecated
    public static ItemStack getHeadByName(final String playerName) {
        if (playerName == null || playerName.isEmpty()) {
            throw new IllegalArgumentException("Signature is null or empty");
        }
        final ItemStack itemStack = new ItemStack(Material.PLAYER_HEAD, 1);
        final SkullMeta skullMeta = (SkullMeta)itemStack.getItemMeta();
        skullMeta.setOwner(playerName);
        itemStack.setItemMeta((ItemMeta)skullMeta);
        return itemStack;
    }
    
    public static ItemStack getHeadByTextures(final String signature) {
        if (signature == null || signature.isEmpty()) {
            throw new IllegalArgumentException("Signature is null or empty");
        }
        final String texture = "https://textures.minecraft.net/texture/" + signature;
        final ItemStack item = new ItemStack(Material.PLAYER_HEAD, 1);
        final SkullMeta skullMeta = (SkullMeta)item.getItemMeta();
        final PlayerProfile pp = Bukkit.createProfile(UUID.randomUUID(), "");
        final byte[] encodedData = Base64.getEncoder().encode(String.format("{textures:{SKIN:{url:\"%s\"}}}", texture).getBytes());
        pp.setProperty(new ProfileProperty("textures", new String(encodedData)));
        skullMeta.setPlayerProfile(pp);
        item.setItemMeta((ItemMeta)skullMeta);
        return item;
    }
    
    public static ItemStack getHeadByValue(final String value) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Signature is null or empty");
        }
        final ItemStack head = new ItemStack(Material.PLAYER_HEAD, 1);
        final PlayerProfile pp = Bukkit.createProfile(UUID.randomUUID(), "");
        pp.setProperty(new ProfileProperty("textures", value));
        final SkullMeta skullMeta = (SkullMeta)head.getItemMeta();
        skullMeta.setPlayerProfile(pp);
        head.setItemMeta((ItemMeta)skullMeta);
        return head;
    }
    
    @Generated
    private HeadUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
