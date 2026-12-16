// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.config.parsers.item;

import lombok.Generated;
import java.util.List;
import java.util.HashSet;
import java.util.Set;
import org.bukkit.attribute.Attribute;
import java.util.UUID;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.attribute.AttributeModifier;
import java.util.Iterator;
import org.bukkit.configuration.ConfigurationSection;
import splug.slib.utils.items.ItemStackBuilder;
import java.util.logging.Logger;

public final class AttributeModifiersParser
{
    public static void handleAttributeModifiers(final Logger logger, final ItemStackBuilder itemStackBuilder, final ConfigurationSection itemSection) {
        final ConfigurationSection attributesSection = itemSection.getConfigurationSection("attribute-modifiers");
        if (attributesSection == null) {
            return;
        }
        for (final String attributeName : attributesSection.getKeys(false)) {
            final ConfigurationSection attributeSection = attributesSection.getConfigurationSection(attributeName);
            if (attributeSection == null) {
                continue;
            }
            parseAttributeSection(logger, itemStackBuilder, attributeSection);
        }
    }
    
    private static void parseAttributeSection(final Logger logger, final ItemStackBuilder itemStackBuilder, final ConfigurationSection attributeSection) {
        final Attribute attribute = parseAttribute(logger, attributeSection);
        if (attribute == null) {
            return;
        }
        final Double modifier = parseModifier(logger, attributeSection);
        if (modifier == null) {
            return;
        }
        final AttributeModifier.Operation operation = parseOperation(logger, attributeSection);
        if (operation == null) {
            return;
        }
        final Set<EquipmentSlot> equipmentSlots = parseEquipmentSlots(logger, attributeSection);
        if (equipmentSlots.isEmpty()) {
            final AttributeModifier attributeModifier = new AttributeModifier(attribute.name(), (double)modifier, operation);
            itemStackBuilder.attributeModifier(attribute, attributeModifier);
            return;
        }
        for (final EquipmentSlot equipmentSlot : equipmentSlots) {
            final AttributeModifier attributeModifier2 = new AttributeModifier(UUID.randomUUID(), attribute.name(), (double)modifier, operation, equipmentSlot);
            itemStackBuilder.attributeModifier(attribute, attributeModifier2);
        }
    }
    
    private static Double parseModifier(final Logger logger, final ConfigurationSection attributeSection) {
        final double modifier = attributeSection.getDouble("modifier");
        if (modifier == 0.0) {
            logger.warning("§f[§6Config§f] [§6ItemStackParser§f] §f\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d 0 \u043c\u043e\u0434\u0438\u0444\u0438\u043a\u0430\u0442\u043e\u0440(§cmodifier§f) \u0434\u043b\u044f §6%s §f| \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u0431\u043e\u043b\u044c\u0448\u0435 0 §f| \u043f\u0443\u0442\u044c: %s".formatted(attributeSection.getName(), attributeSection.getCurrentPath()));
            return null;
        }
        return modifier;
    }
    
    private static Attribute parseAttribute(final Logger logger, final ConfigurationSection attributeSection) {
        Attribute attribute;
        try {
            attribute = Attribute.valueOf(attributeSection.getName());
        }
        catch (final IllegalArgumentException e) {
            logger.warning("§f[§6Config§f] [§6ItemStackParser§f] §c\u041d\u0435\u043a\u043e\u0440\u0440\u0435\u043a\u0442\u043d\u044b\u0439 \u0442\u0438\u043f attribute §6%s §f| \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u0438\u0437 org.bukkit.attribute.Attribute §f| \u043f\u0443\u0442\u044c: %s".formatted(attributeSection.getName(), attributeSection.getCurrentPath()));
            return null;
        }
        return attribute;
    }
    
    private static AttributeModifier.Operation parseOperation(final Logger logger, final ConfigurationSection attributeSection) {
        final String operationName = attributeSection.getString("modify-type", "default");
        AttributeModifier.Operation operation;
        try {
            operation = AttributeModifier.Operation.valueOf(operationName);
        }
        catch (final IllegalArgumentException e) {
            logger.warning("§f[§6Config§f] [§6ItemStackParser§f] §c\u041d\u0435\u043a\u043e\u0440\u0440\u0435\u043a\u0442\u043d\u044b\u0439 \u0442\u0438\u043f Operation(§6modify-type§c) §6%s §f| \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u0438\u0437 org.bukkit.attribute.AttributeModifier.Operation §f| \u043f\u0443\u0442\u044c: %s".formatted(operationName, attributeSection.getCurrentPath()));
            return null;
        }
        return operation;
    }
    
    private static Set<EquipmentSlot> parseEquipmentSlots(final Logger logger, final ConfigurationSection attributeSection) {
        final Set<EquipmentSlot> out = new HashSet<EquipmentSlot>();
        final List<String> slotsSection = attributeSection.getStringList("equipments-slots");
        for (final String slotName : slotsSection) {
            EquipmentSlot equipmentSlot;
            try {
                equipmentSlot = EquipmentSlot.valueOf(slotName);
            }
            catch (final IllegalArgumentException e) {
                logger.warning("§f[§6Config§f] [§6ItemStackParser§f] §c\u041d\u0435\u043a\u043e\u0440\u0440\u0435\u043a\u0442\u043d\u044b\u0439 \u0442\u0438\u043f EquipmentSlot §6%s §f| \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u0438\u0437 org.bukkit.inventory.EquipmentSlot §f| \u043f\u0443\u0442\u044c: %s".formatted(slotName, attributeSection.getCurrentPath()));
                continue;
            }
            out.add(equipmentSlot);
        }
        return out;
    }
    
    @Generated
    private AttributeModifiersParser() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    @Generated
    @Override
    public String toString() {
        return "AttributeModifiersParser()";
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        return o == this || o instanceof AttributeModifiersParser;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int result = 1;
        return 1;
    }
}
