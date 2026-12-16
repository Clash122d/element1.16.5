// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.config.parsers.item;

import lombok.Generated;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.configuration.ConfigurationSection;
import splug.slib.utils.items.ItemStackBuilder;
import java.util.logging.Logger;

public final class LeatherRGBParser
{
    public static ItemStack handleRGB(final Logger logger, final ItemStackBuilder itemStackBuilder, final ConfigurationSection itemSection) {
        if (!itemStackBuilder.materialNameContainsString("LEATHER") || !itemStackBuilder.equalsMaterial(Material.POTION, Material.TIPPED_ARROW, Material.SPLASH_POTION, Material.LINGERING_POTION)) {
            return itemStackBuilder.build();
        }
        final String rgbCode = itemSection.getString("rgb");
        if (rgbCode == null) {
            return itemStackBuilder.build();
        }
        final String[] colors = rgbCode.split(", ");
        if (colors.length != 3) {
            logger.warning("§f[§6Config§f] [§6ItemStackParser§f] §c\u041d\u0435\u0432\u0435\u0440\u043d\u044b\u0439 \u0444\u043e\u0440\u043c\u0430\u0442 R§aG§9B §6%s §f| \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0444\u043e\u0440\u043c\u0430\u0442 -> rgb: §cred§f, §agreen§f, §9blue §f| \u043f\u0443\u0442\u044c: %s".formatted(rgbCode, itemSection.getCurrentPath()));
            return itemStackBuilder.build();
        }
        int red;
        int green;
        int blue;
        try {
            red = Integer.parseInt(colors[0]);
            green = Integer.parseInt(colors[1]);
            blue = Integer.parseInt(colors[2]);
        }
        catch (final NumberFormatException e) {
            logger.warning("§f[§6Config§f] [§6ItemStackParser§f] §c\u041e\u0448\u0438\u0431\u043a\u0430 \u043f\u0440\u0438 \u043e\u0431\u0440\u0430\u0431\u043e\u0442\u043a\u0435 \u0447\u0438\u0441\u043b\u0430 §6rgb-\u043a\u043e\u0434\u0430 §f| §6\u043a\u043e\u0434-\u043e\u0448\u0438\u0431\u043a\u0438: §f%s §f| \u043f\u0443\u0442\u044c: %s".formatted(e.getMessage(), itemSection.getCurrentPath()));
            return itemStackBuilder.build();
        }
        return itemStackBuilder.build(red, green, blue);
    }
    
    @Generated
    private LeatherRGBParser() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    @Generated
    @Override
    public String toString() {
        return "LeatherRGBParser()";
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        return o == this || o instanceof LeatherRGBParser;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int result = 1;
        return 1;
    }
}
