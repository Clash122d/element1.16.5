// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy;

import org.bukkit.Material;
import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import org.bukkit.Bukkit;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.OfflinePlayer;
import org.bukkit.inventory.ItemStack;
import java.util.UUID;

public class SkullCreator
{
    private static final boolean newerApi;
    
    public static ItemStack itemFromUuid(final UUID id) {
        final ItemStack item = getPlayerSkullItem();
        return itemWithUuid(item, id);
    }
    
    public static ItemStack itemFromOfflinePlayer(final OfflinePlayer player) {
        final ItemStack item = getPlayerSkullItem();
        return ItemBuilder.editMeta(item, meta -> meta.setOwningPlayer(player));
    }
    
    public static ItemStack itemWithUuid(final ItemStack item, final UUID id) {
        item.setItemMeta((ItemMeta)metaWithUuid(item.getItemMeta(), id));
        return item;
    }
    
    public static SkullMeta metaWithUuid(final ItemMeta meta, final UUID id) {
        final SkullMeta skullMeta = (SkullMeta)meta;
        skullMeta.setOwningPlayer(Bukkit.getOfflinePlayer(id));
        return skullMeta;
    }
    
    public static ItemStack itemFromBase64(final String base64) {
        final ItemStack item = getPlayerSkullItem();
        return itemWithBase64(item, base64);
    }
    
    public static ItemStack itemWithBase64(final ItemStack item, final String base64) {
        final UUID hashAsId = new UUID(base64.hashCode(), base64.hashCode());
        if (Environment.majorMinecraftVersion() < 16) {
            return Bukkit.getUnsafe().modifyItemStack(item, "{SkullOwner:{Id:\"" + hashAsId + "\",Properties:{textures:[{Value:\"" + base64 + "\"}]}}}");
        }
        if (Environment.majorMinecraftVersion() < 20) {
            final long m = hashAsId.getMostSignificantBits();
            final long l = hashAsId.getLeastSignificantBits();
            final int[] id = { (int)l, (int)(l >> 32), (int)m, (int)(m >> 32) };
            return Bukkit.getUnsafe().modifyItemStack(item, "{SkullOwner:{Id:[I;" + id[0] + "," + id[1] + "," + id[2] + "," + id[3] + "],Properties:{textures:[{Value:\"" + base64 + "\"}]}}}");
        }
        if (!Environment.paper()) {
            throw new UnsupportedOperationException("Cannot set skull textures on Spigot 1.20.6+, requires Paper API");
        }
        final PlayerProfile profile = Bukkit.createProfile(hashAsId, "");
        profile.setProperty(new ProfileProperty("textures", base64));
        return ItemBuilder.editMeta(item, meta -> meta.setPlayerProfile(profile));
    }
    
    private static boolean newerApi() {
        try {
            Material.valueOf("PLAYER_HEAD");
            return true;
        }
        catch (final IllegalArgumentException e) {
            return false;
        }
    }
    
    private static ItemStack getPlayerSkullItem() {
        if (SkullCreator.newerApi) {
            return new ItemStack(Material.valueOf("PLAYER_HEAD"));
        }
        return new ItemStack(Material.valueOf("SKULL_ITEM"), 1, (short)3);
    }
    
    static {
        newerApi = newerApi();
    }
}
