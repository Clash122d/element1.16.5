// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.config.parsers.item;

import lombok.Generated;
import org.bukkit.potion.PotionType;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionData;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;
import java.util.logging.Logger;

public final class TrippedArrowParser
{
    public static void handleTrippedArrow(final Logger logger, final ItemStack itemStack, final ConfigurationSection itemSection) {
        final ConfigurationSection trippedEffects = itemSection.getConfigurationSection("tripped-arrow-effects");
        if (trippedEffects == null) {
            logger.warning("§f[§6Config§f] [§6ItemStackParser§f] §c\u041d\u0435 \u043e\u0431\u043d\u0430\u0440\u0443\u0436\u0435\u043d\u0430 \u0441\u0435\u043a\u0446\u0438\u044f \u043a\u043e\u043d\u0444\u0438\u0433\u0430 §6tripped-arrow-effects §f| \u0421\u0442\u0440\u0435\u043b\u0430 \u043d\u0435 \u0431\u0443\u0434\u0435\u0442 \u0438\u043c\u0435\u0442\u044c \u044d\u0444\u0444\u0435\u043a\u0442\u043e\u0432 | \u043f\u0443\u0442\u044c: %s".formatted(itemSection.getCurrentPath()));
            return;
        }
        final Set<PotionData> potionDataSet = parsePotionData(logger, trippedEffects);
        final PotionMeta meta = (PotionMeta)itemStack.getItemMeta();
        if (meta == null) {
            return;
        }
        for (final PotionData potionData : potionDataSet) {
            meta.setBasePotionData(potionData);
        }
        itemStack.setItemMeta((ItemMeta)meta);
    }
    
    private static Set<PotionData> parsePotionData(final Logger logger, final ConfigurationSection trippedEffects) {
        final Set<PotionData> potionDataSet = new HashSet<PotionData>();
        for (final String potionTypeKey : trippedEffects.getKeys(false)) {
            final PotionData potionData = parsePotionData(logger, trippedEffects, potionTypeKey);
            if (potionData == null) {
                continue;
            }
            potionDataSet.add(potionData);
        }
        return potionDataSet;
    }
    
    private static PotionData parsePotionData(final Logger logger, final ConfigurationSection trippedEffects, final String potionTypeKey) {
        final PotionType potionType = parsePotionType(logger, trippedEffects, potionTypeKey);
        if (potionType == null) {
            return null;
        }
        final ConfigurationSection potionTypeSection = trippedEffects.getConfigurationSection(potionTypeKey);
        if (potionTypeSection == null) {
            return null;
        }
        final boolean isUpgraded = potionTypeSection.getBoolean("long-duration", false);
        final boolean isExtended = potionTypeSection.getBoolean("second-level", false);
        if (isUpgraded && !potionType.isUpgradeable()) {
            logger.warning("§f[§6Config§f] [§6ItemStackParser§f] §c\u042d\u0444\u0444\u0435\u043a\u0442 \u0441\u0442\u0440\u0435\u043b\u044b §6%s §c\u043d\u0435 \u043c\u043e\u0436\u0435\u0442 \u0438\u043c\u0435\u0442\u044c \u0431\u043e\u043b\u0435\u0435 \u0432\u044b\u0441\u043e\u043a\u0443\u044e \u0434\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c §f| \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 §6slong-duration §f\u043d\u0430 §6false §f| \u041f\u0440\u043e\u0432\u0435\u0440\u044c\u0442\u0435 org.bukkit.potion.PotionType | \u043f\u0443\u0442\u044c: %s".formatted(potionType.name(), potionTypeSection.getCurrentPath()));
            return null;
        }
        if (isExtended && !potionType.isExtendable()) {
            logger.warning("§f[§6Config§f] [§6ItemStackParser§f] §c\u042d\u0444\u0444\u0435\u043a\u0442 \u0441\u0442\u0440\u0435\u043b\u044b §6%s §c\u043d\u0435 \u043c\u043e\u0436\u0435\u0442 \u0431\u044b\u0442\u044c \u0443\u043b\u0443\u0447\u0448\u0435\u043d \u0434\u043e §bII §c\u0443\u0440\u043e\u0432\u043d\u044f  §f| \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 §6second-level §f\u043d\u0430 §6false §f| \u041f\u0440\u043e\u0432\u0435\u0440\u044c\u0442\u0435 org.bukkit.potion.PotionType | \u043f\u0443\u0442\u044c: %s".formatted(potionType.name(), potionTypeSection.getCurrentPath()));
            return null;
        }
        return new PotionData(potionType, isExtended, isUpgraded);
    }
    
    private static PotionType parsePotionType(final Logger logger, final ConfigurationSection trippedEffects, final String potionTypeKey) {
        PotionType potionType;
        try {
            potionType = PotionType.valueOf(potionTypeKey);
        }
        catch (final IllegalArgumentException e) {
            logger.warning("§f[§6Config§f] [§6ItemStackParser§f] §c\u041d\u0435\u0438\u0437\u0432\u0435\u0441\u0442\u043d\u044b\u0439 \u0442\u0438\u043f \u044d\u0444\u0444\u0435\u043a\u0442\u0430 §6%s §f| \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u044d\u0444\u0444\u0435\u043a\u0442\u044b \u0438\u0437 org.bukkit.potion.PotionType | \u043f\u0443\u0442\u044c: %s".formatted(potionTypeKey, trippedEffects.getCurrentPath()));
            return null;
        }
        return potionType;
    }
    
    @Generated
    private TrippedArrowParser() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    @Generated
    @Override
    public String toString() {
        return "TrippedArrowParser()";
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        return o == this || o instanceof TrippedArrowParser;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int result = 1;
        return 1;
    }
}
