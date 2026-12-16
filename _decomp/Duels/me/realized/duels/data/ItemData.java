// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.data;

import org.bukkit.inventory.meta.ItemMeta;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JacksonException;
import java.io.IOException;
import org.bukkit.potion.PotionType;
import java.util.Arrays;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.inventory.meta.PotionMeta;
import me.realized.duels.util.EnumUtil;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.enchantments.Enchantment;
import java.util.Iterator;
import java.util.List;
import me.realized.duels.util.inventory.ItemBuilder;
import org.bukkit.Material;
import me.realized.duels.util.inventory.ItemUtil;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.TreeNode;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonNode;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import me.realized.duels.util.json.DefaultBasedDeserializer;
import me.realized.duels.util.compat.CompatUtil;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import me.realized.duels.util.collection.StreamUtil;
import me.realized.duels.util.yaml.YamlUtil;
import me.realized.duels.util.compat.Identifiers;
import org.bukkit.inventory.ItemStack;
import java.util.Map;

public class ItemData
{
    private Map<String, Object> item;
    
    private ItemData() {
    }
    
    private ItemData(ItemStack item) {
        item = Identifiers.removeIdentifier(item);
        final String dumped = YamlUtil.bukkitYamlDump(item);
        this.item = YamlUtil.yamlLoad(dumped);
    }
    
    public static ItemData fromItemStack(final ItemStack item) {
        return new ItemData(item);
    }
    
    private static void patchItemFlags(final Map<String, Object> item) {
        final Object meta = item.get("meta");
        if (meta instanceof Map) {
            final Map<String, Object> metaAsMap = (Map<String, Object>)meta;
            final Object itemFlags = metaAsMap.get("ItemFlags");
            if (itemFlags instanceof Iterable) {
                metaAsMap.put("ItemFlags", StreamUtil.asStream((Iterable<Object>)itemFlags).map((Function<? super Object, ?>)Object::toString).collect((Collector<? super Object, ?, Set<? super Object>>)Collectors.toSet()));
            }
        }
    }
    
    public ItemStack toItemStack(final boolean kitItem) {
        if (this.item == null || this.item.isEmpty()) {
            return null;
        }
        if (CompatUtil.isPre1_12()) {
            patchItemFlags(this.item);
        }
        final String dumped = YamlUtil.yamlDump(this.item);
        final ItemStack item = YamlUtil.bukkitYamlLoadAs(dumped, ItemStack.class);
        return kitItem ? Identifiers.addIdentifier(item) : item;
    }
    
    public ItemStack toItemStack() {
        return this.toItemStack(true);
    }
    
    public static class ItemDataDeserializer extends DefaultBasedDeserializer<ItemData>
    {
        private static boolean checkOldJson;
        
        public ItemDataDeserializer(final JsonDeserializer<?> defaultDeserializer) {
            super(ItemData.class, defaultDeserializer);
        }
        
        public ItemData deserialize(final JsonParser parser, final DeserializationContext context) throws IOException {
            JsonNode node = null;
            JsonParser actual = parser;
            if (ItemDataDeserializer.checkOldJson) {
                node = (JsonNode)parser.readValueAsTree();
                actual = parser.getCodec().treeAsTokens((TreeNode)node);
                actual.nextToken();
            }
            final ItemData data = (ItemData)this.defaultDeserializer.deserialize(actual, context);
            if (data.item != null) {
                ItemDataDeserializer.checkOldJson = false;
            }
            else if (node != null) {
                if (!node.isObject()) {
                    return null;
                }
                if (node.has("serializedItem")) {
                    return new ItemData(ItemUtil.itemFrom64(node.get("serializedItem").textValue()));
                }
                final String material = node.get("material").textValue();
                final int amount = node.has("amount") ? node.get("amount").intValue() : 1;
                final short damage = (short)(node.has("data") ? node.get("data").shortValue() : 0);
                final Material type = Material.getMaterial(material);
                if (type == null) {
                    return null;
                }
                final ItemBuilder builder = ItemBuilder.of(type, amount, damage);
                if (node.has("displayName")) {
                    builder.name(node.get("displayName").textValue());
                }
                if (node.has("lore")) {
                    builder.lore((List<String>)StreamUtil.asStream((Iterable<Object>)node.get("lore")).map((Function<? super Object, ?>)JsonNode::textValue).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                }
                if (node.has("enchantments")) {
                    final JsonNode enchantments = node.get("enchantments");
                    StreamUtil.asStream((Iterator<Object>)enchantments.fieldNames()).forEach(entry -> {
                        final Enchantment enchantment = Enchantment.getByName(entry);
                        if (enchantment == null) {
                            return;
                        }
                        else {
                            builder.enchant(enchantment, enchantments.get(entry).asInt());
                            return;
                        }
                    });
                }
                if (node.has("flags") && CompatUtil.hasItemFlag()) {
                    final JsonNode flags = node.get("flags");
                    StreamUtil.asStream((Iterable<Object>)flags).forEach(flagNode -> {
                        final ItemFlag flag = EnumUtil.getByName(flagNode.textValue(), ItemFlag.class);
                        if (flag == null) {
                            return;
                        }
                        else {
                            builder.editMeta(meta -> meta.addItemFlags(new ItemFlag[] { flag }));
                            return;
                        }
                    });
                }
                if (node.has("unbreakable") && node.get("unbreakable").booleanValue()) {
                    builder.unbreakable();
                }
                if (node.has("owner")) {
                    builder.head(node.get("owner").textValue());
                }
                if (node.has("color")) {
                    builder.leatherArmorColor(node.get("color").textValue());
                }
                if (node.has("effects")) {
                    final JsonNode effects = node.get("effects");
                    builder.editMeta(meta -> {
                        final PotionMeta potionMeta = (PotionMeta)meta;
                        StreamUtil.asStream((Iterator<Object>)effects.fieldNames()).forEach(entry -> {
                            final String[] split = effects.get(entry).textValue().split("-");
                            final int duration = Integer.parseInt(split[0]);
                            final int amplifier = Integer.parseInt(split[1]);
                            final PotionEffectType effectType = PotionEffectType.getByName(entry);
                            if (effectType != null) {
                                potionMeta.addCustomEffect(new PotionEffect(effectType, duration, amplifier), true);
                            }
                        });
                        return;
                    });
                }
                if (node.has("itemData") && !CompatUtil.isPre1_9()) {
                    final List<String> args = Arrays.asList(node.get("itemData").textValue().split("-"));
                    final PotionType potionType = EnumUtil.getByName(args.get(0), PotionType.class);
                    if (potionType != null) {
                        builder.potion(potionType, args.contains("extended"), args.contains("strong"));
                    }
                }
                if (node.has("attributeModifiers") && CompatUtil.hasAttributes()) {
                    final JsonNode attributes = node.get("attributeModifiers");
                    StreamUtil.asStream((Iterable<Object>)attributes).forEach(attributeNode -> builder.attribute(attributeNode.get("name").textValue(), attributeNode.get("operation").intValue(), attributeNode.get("amount").doubleValue(), attributeNode.has("slot") ? attributeNode.get("slot").textValue() : null));
                }
                return new ItemData(builder.build());
            }
            return data;
        }
        
        static {
            ItemDataDeserializer.checkOldJson = true;
        }
    }
}
