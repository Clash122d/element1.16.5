// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.config.parsers.item;

import lombok.Generated;
import java.util.Iterator;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.configuration.ConfigurationSection;
import splug.slib.utils.items.ItemStackBuilder;
import java.util.logging.Logger;

public final class ItemFlagParser
{
    public static void handleItemFlags(final Logger logger, final ItemStackBuilder itemStackBuilder, final ConfigurationSection itemSection) {
        final ConfigurationSection itemFlagsSection = itemSection.getConfigurationSection("item-flags");
        if (itemFlagsSection == null) {
            return;
        }
        for (final String itemFlagName : itemFlagsSection.getKeys(false)) {
            ItemFlag itemFlag;
            try {
                itemFlag = ItemFlag.valueOf(itemFlagName);
            }
            catch (final IllegalArgumentException e) {
                logger.warning("§f[§6Config§f] [§6ItemStackParser§f] §c\u041d\u0435\u043a\u043e\u0440\u0440\u0435\u043a\u0442\u043d\u044b\u0439 \u0442\u0438\u043f itemflag §6%s §f| \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u0438\u0437 org.bukkit.inventory.ItemFlag §f| \u043f\u0443\u0442\u044c: %s".formatted(itemFlagName, itemFlagsSection.getCurrentPath()));
                continue;
            }
            itemStackBuilder.itemFlags(itemFlag);
        }
    }
    
    @Generated
    private ItemFlagParser() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    @Generated
    @Override
    public String toString() {
        return "ItemFlagParser()";
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        return o == this || o instanceof ItemFlagParser;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int result = 1;
        return 1;
    }
}
