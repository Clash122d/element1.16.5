// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.config.parsers.item;

import lombok.Generated;
import java.util.Iterator;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.configuration.ConfigurationSection;
import splug.slib.utils.items.ItemStackBuilder;
import java.util.logging.Logger;

public final class EnchantsParser
{
    public static void handleEnchants(final Logger logger, final ItemStackBuilder itemStackBuilder, final ConfigurationSection itemSection) {
        final ConfigurationSection enchantsSection = itemSection.getConfigurationSection("enchants");
        if (enchantsSection == null) {
            return;
        }
        for (final String enchantName : enchantsSection.getKeys(false)) {
            final Enchantment enchant = Enchantment.getByName(enchantName);
            if (enchant == null) {
                logger.warning("§f[§6Config§f] [§6ItemStackParser§f] §c\u041d\u0435\u043a\u043e\u0440\u0440\u0435\u043a\u0442\u043d\u044b\u0439 \u0442\u0438\u043f \u0437\u0430\u0447\u0430\u0440\u043e\u0432\u0430\u043d\u0438\u044f §6%s §f| \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u0438\u0437 org.bukkit.enchantments.Enchantment §f| \u043f\u0443\u0442\u044c: %s".formatted(enchantName, enchantsSection.getCurrentPath()));
            }
            else {
                final int enchantLevel = enchantsSection.getInt(enchantName);
                itemStackBuilder.enchant(enchant, enchantLevel);
            }
        }
    }
    
    @Generated
    private EnchantsParser() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    @Generated
    @Override
    public String toString() {
        return "EnchantsParser()";
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        return o == this || o instanceof EnchantsParser;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int result = 1;
        return 1;
    }
}
