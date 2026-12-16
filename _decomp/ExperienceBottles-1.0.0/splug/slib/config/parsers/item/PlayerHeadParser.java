// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.config.parsers.item;

import lombok.Generated;
import java.lang.reflect.Field;
import org.bukkit.inventory.meta.ItemMeta;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;
import java.util.logging.Logger;

public final class PlayerHeadParser
{
    public static void handlePlayerHead(final Logger logger, final ItemStack itemStack, final ConfigurationSection itemSection) {
        final String texture = itemSection.getString("player-head-texture");
        if (texture == null) {
            logger.warning("§f[§6Config§f] [§6ItemStackParser§f] §c\u041d\u0435 \u043e\u0431\u043d\u0430\u0440\u0443\u0436\u0435\u043d\u043e \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u043a\u043e\u043d\u0444\u0438\u0433\u0430 §6player-head-texture §f| \u0413\u043e\u043b\u043e\u0432\u0430 \u0431\u0443\u0434\u0435\u0442 \u0438\u043c\u0435\u0442\u044c \u043e\u0431\u044b\u0447\u043d\u0443\u044e \u0442\u0435\u043a\u0441\u0442\u0443\u0440\u0443 | \u043f\u0443\u0442\u044c: %s".formatted(itemSection.getCurrentPath()));
            return;
        }
        final SkullMeta skullMeta = (SkullMeta)itemStack.getItemMeta();
        if (skullMeta == null) {
            return;
        }
        final GameProfile profile = new GameProfile(UUID.randomUUID(), (String)null);
        profile.getProperties().put((Object)"textures", (Object)new Property("textures", texture));
        try {
            final Field profileField = skullMeta.getClass().getDeclaredField("profile");
            profileField.setAccessible(true);
            profileField.set(skullMeta, profile);
        }
        catch (final NoSuchFieldException | IllegalAccessException exception) {
            logger.warning("§f[§6Config§f] [§6ItemStackParser§f] §c\u041f\u0440\u0438 \u043e\u0431\u0440\u0430\u0431\u043e\u0442\u043a\u0435 \u0433\u043e\u043b\u043e\u0432\u044b \u043f\u0440\u043e\u0438\u0437\u043e\u0448\u0435\u043b \u043f\u0438**\u0435\u0446 §f| \u0413\u043e\u043b\u043e\u0432\u0430 \u0431\u0443\u0434\u0435\u0442 \u0438\u043c\u0435\u0442\u044c \u043e\u0431\u044b\u0447\u043d\u0443\u044e \u0442\u0435\u043a\u0441\u0442\u0443\u0440\u0443 | \u043f\u0443\u0442\u044c: %s | \u043e\u0448\u0438\u0431\u043a\u0430: §c%s".formatted(itemSection.getCurrentPath(), exception.getMessage()));
        }
        itemStack.setItemMeta((ItemMeta)skullMeta);
    }
    
    @Generated
    private PlayerHeadParser() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerHeadParser()";
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        return o == this || o instanceof PlayerHeadParser;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int result = 1;
        return 1;
    }
}
