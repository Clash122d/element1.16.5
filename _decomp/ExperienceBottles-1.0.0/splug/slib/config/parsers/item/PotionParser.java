// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.config.parsers.item;

import org.bukkit.potion.PotionType;
import java.util.Iterator;
import java.util.Set;
import org.bukkit.potion.PotionData;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;
import java.util.logging.Logger;

public class PotionParser
{
    public static void handlePotion(final Logger logger, final ItemStack itemStack, final ConfigurationSection itemSection) {
        final PotionMeta potionMeta = (PotionMeta)itemStack.getItemMeta();
        if (potionMeta == null) {
            return;
        }
        final PotionData potionData = parsePotionData(logger, itemSection.getConfigurationSection("potion-data"));
        if (potionData == null) {
            return;
        }
        potionMeta.setBasePotionData(potionData);
        final Set<PotionEffect> potionEffects = PotionEffectParser.parse(itemSection, logger);
        for (final PotionEffect potionEffect : potionEffects) {
            potionMeta.addCustomEffect(potionEffect, true);
        }
        itemStack.setItemMeta((ItemMeta)potionMeta);
    }
    
    public static PotionData parsePotionData(final Logger logger, final ConfigurationSection section) {
        if (section == null) {
            return null;
        }
        final String potionTypeKey = section.getString("potion-type");
        PotionType potionType;
        try {
            potionType = PotionType.valueOf(potionTypeKey);
        }
        catch (final IllegalArgumentException e) {
            logger.warning("§f[§6Config§f] [§6PotionParser§f] §c\u041d\u0435\u043a\u043e\u0440\u0440\u0435\u043a\u0442\u043d\u044b\u0439 \u0442\u0438\u043f \u0437\u0435\u043b\u044c\u044f §6%s §f| \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u0438\u0437 org.bukkit.potion.PotionType §f| \u043f\u0443\u0442\u044c: %s".formatted(potionTypeKey, section.getCurrentPath()));
            return null;
        }
        final boolean extended = section.getBoolean("extended", false);
        final boolean upgraded = section.getBoolean("upgraded", false);
        if (extended && !potionType.isExtendable()) {
            logger.warning("§f[§6Config§f] [§6PotionParser§f] §c\u0422\u0438\u043f \u0437\u0435\u043b\u044c\u044f §6%s §c\u043d\u0435 \u043c\u043e\u0436\u0435\u0442 \u0438\u043c\u0435\u0442\u044c \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 §6extended: true §f| \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 §6false §f| \u043f\u0443\u0442\u044c: %s".formatted(potionTypeKey, section.getCurrentPath()));
            return null;
        }
        if (upgraded && !potionType.isUpgradeable()) {
            logger.warning("§f[§6Config§f] [§6PotionParser§f] §c\u0422\u0438\u043f \u0437\u0435\u043b\u044c\u044f §6%s §c\u043d\u0435 \u043c\u043e\u0436\u0435\u0442 \u0438\u043c\u0435\u0442\u044c \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 §6upgraded: true §f| \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 §6false §f| \u043f\u0443\u0442\u044c: %s".formatted(potionTypeKey, section.getCurrentPath()));
            return null;
        }
        return new PotionData(potionType, extended, upgraded);
    }
}
