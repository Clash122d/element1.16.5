// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import java.lang.reflect.Field;
import org.bukkit.inventory.meta.ItemMeta;
import it.emmerrei.mycommand.Main;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.inventory.ItemStack;

public class GetCustomHead
{
    public static ItemStack createSkull(final ItemStack head, final String url) {
        if (url.isEmpty()) {
            System.out.println("[MyCmd] The head texture requested doesn't exist");
            return head;
        }
        final SkullMeta headMeta = (SkullMeta)head.getItemMeta();
        final GameProfile profile = new GameProfile(UUID.randomUUID(), (String)null);
        profile.getProperties().put((Object)"textures", (Object)new Property("textures", url));
        try {
            final Field profileField = headMeta.getClass().getDeclaredField("profile");
            profileField.setAccessible(true);
            profileField.set(headMeta, profile);
        }
        catch (final NoSuchFieldException | IllegalArgumentException | IllegalAccessException ignored) {
            Main.instance.getLogger().info("ERR - " + ignored);
        }
        head.setItemMeta((ItemMeta)headMeta);
        return head;
    }
}
