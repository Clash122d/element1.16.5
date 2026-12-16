// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.config.parsers.item;

import lombok.Generated;
import java.util.logging.Logger;
import org.bukkit.Material;
import java.util.List;
import splug.slib.utils.items.ItemStackBuilder;
import splug.slib.config.parsers.item.exception.ItemStackParserException;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import lombok.NonNull;
import org.bukkit.configuration.ConfigurationSection;

public final class ItemStackParser
{
    @NonNull
    public static ItemStack parse(@NonNull final ConfigurationSection itemSection, final JavaPlugin plugin) {
        if (itemSection == null) {
            throw new NullPointerException("itemSection is marked non-null but is null");
        }
        final Material material = handleMaterial(plugin.getLogger(), itemSection);
        if (material == null) {
            throw new ItemStackParserException();
        }
        final ItemStackBuilder itemStackBuilder = ItemStackBuilder.of(material);
        itemStackBuilder.lore(itemSection.getStringList("lore")).displayName(itemSection.getString("display-name")).amount(itemSection.getInt("amount", 1)).unbreakable(itemSection.getBoolean("unbreakable", false)).customModelData(itemSection.getInt("custom-model-data")).localizedName(itemSection.getString("localized-name")).fakeEnchantment(itemSection.getBoolean("fake-enchant", false)).unStackable(itemSection.getBoolean("un-stackable", false));
        EnchantsParser.handleEnchants(plugin.getLogger(), itemStackBuilder, itemSection);
        ItemFlagParser.handleItemFlags(plugin.getLogger(), itemStackBuilder, itemSection);
        AttributeModifiersParser.handleAttributeModifiers(plugin.getLogger(), itemStackBuilder, itemSection);
        return handleOther(itemSection, plugin.getLogger(), itemStackBuilder);
    }
    
    private static Material handleMaterial(final Logger logger, final ConfigurationSection itemSection) {
        final String materialName = itemSection.getString("material");
        if (materialName == null) {
            invalidMaterial(logger, itemSection.getCurrentPath());
            return null;
        }
        final Material material = Material.getMaterial(materialName.toUpperCase());
        if (material == null) {
            invalidMaterial(logger, itemSection.getCurrentPath());
            return null;
        }
        return material;
    }
    
    private static void invalidMaterial(final Logger logger, final String sectionPath) {
        logger.warning("§f[§6Config§f] [§6ItemStackParser§f] §c\u041d\u0435\u043a\u043e\u0440\u0440\u0435\u043a\u0442\u043d\u044b\u0439 \u0442\u0438\u043f material §f| \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u0438\u0437 org.bukkit.Material §f| \u043f\u0443\u0442\u044c: %s".formatted(sectionPath));
    }
    
    private static ItemStack handleOther(final ConfigurationSection itemSection, final Logger logger, final ItemStackBuilder itemStackBuilder) {
        final ItemStack itemStack = LeatherRGBParser.handleRGB(logger, itemStackBuilder, itemSection);
        if (itemStack.getType().equals((Object)Material.TIPPED_ARROW)) {
            TrippedArrowParser.handleTrippedArrow(logger, itemStack, itemSection);
        }
        if (itemStack.getType().equals((Object)Material.PLAYER_HEAD)) {
            PlayerHeadParser.handlePlayerHead(logger, itemStack, itemSection);
        }
        if (itemStack.getType().name().contains("POTION")) {
            PotionParser.handlePotion(logger, itemStack, itemSection);
        }
        return itemStack;
    }
    
    @Generated
    private ItemStackParser() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    @Generated
    @Override
    public String toString() {
        return "ItemStackParser()";
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        return o == this || o instanceof ItemStackParser;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int result = 1;
        return 1;
    }
}
