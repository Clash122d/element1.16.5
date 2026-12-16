// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.util;

import net.citizensnpcs.api.event.CitizensSerialiseMetaEvent;
import java.io.OutputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;
import java.io.ByteArrayOutputStream;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.attribute.Attribute;
import org.bukkit.inventory.meta.Repairable;
import org.bukkit.inventory.meta.CrossbowMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionData;
import org.bukkit.potion.PotionType;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.inventory.meta.BannerMeta;
import net.citizensnpcs.api.CitizensAPI;
import java.util.UUID;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.block.BlockState;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.inventory.meta.MapMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.BookMeta;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.inventory.ItemFlag;
import java.io.IOException;
import org.bukkit.event.Event;
import net.citizensnpcs.api.event.CitizensDeserialiseMetaEvent;
import org.bukkit.Bukkit;
import org.bukkit.inventory.meta.ItemMeta;
import java.io.InputStream;
import org.bukkit.util.io.BukkitObjectInputStream;
import java.io.ByteArrayInputStream;
import com.google.common.io.BaseEncoding;
import org.bukkit.FireworkEffect;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.inventory.ItemStack;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import java.util.List;
import com.google.common.collect.Lists;
import org.bukkit.Color;
import java.util.Iterator;
import org.bukkit.block.banner.Pattern;
import org.bukkit.block.banner.PatternType;
import org.bukkit.DyeColor;
import org.bukkit.block.Banner;

public class ItemStorage
{
    private static boolean SUPPORT_OWNING_PLAYER;
    private static boolean SUPPORTS_1_14_API;
    private static boolean SUPPORTS_ATTRIBUTES;
    private static boolean SUPPORTS_CUSTOM_MODEL_DATA;
    
    private static void deserialiseBanner(final DataKey root, final Banner meta) {
        if (root.keyExists("banner.basecolor")) {
            meta.setBaseColor(DyeColor.valueOf(root.getString("banner.basecolor")));
        }
        if (root.keyExists("banner.patterns")) {
            for (final DataKey sub : root.getRelative("banner.patterns").getIntegerSubKeys()) {
                final Pattern pattern = new Pattern(DyeColor.valueOf(sub.getString("color")), PatternType.getByIdentifier(sub.getString("type")));
                meta.addPattern(pattern);
            }
        }
    }
    
    private static Iterable<Color> deserialiseColors(final DataKey key) {
        final List<Color> colors = Lists.newArrayList();
        for (final DataKey sub : key.getIntegerSubKeys()) {
            colors.add(Color.fromRGB(sub.getInt("rgb")));
        }
        return colors;
    }
    
    private static Enchantment deserialiseEnchantment(final String string) {
        Enchantment enchantment = null;
        if (SpigotUtil.isUsing1_13API()) {
            enchantment = Enchantment.getByKey(NamespacedKey.minecraft(string.toLowerCase()));
        }
        if (enchantment == null) {
            enchantment = Enchantment.getByName(string);
        }
        return enchantment;
    }
    
    private static Map<Enchantment, Integer> deserialiseEnchantments(final DataKey root, final ItemStack res) {
        final Map<Enchantment, Integer> enchantments = new HashMap<Enchantment, Integer>();
        for (final DataKey subKey : root.getSubKeys()) {
            final Enchantment enchantment = deserialiseEnchantment(subKey.name());
            if (enchantment != null) {
                enchantments.put(enchantment, subKey.getInt(""));
            }
        }
        return enchantments;
    }
    
    private static FireworkEffect deserialiseFireworkEffect(final DataKey key) {
        final FireworkEffect.Builder effect = FireworkEffect.builder();
        effect.flicker(key.getBoolean("flicker"));
        effect.trail(key.getBoolean("trail"));
        effect.with(FireworkEffect.Type.valueOf(key.getString("type")));
        effect.withColor((Iterable)deserialiseColors(key.getRelative("colors")));
        effect.withFade((Iterable)deserialiseColors(key.getRelative("fadecolors")));
        return effect.build();
    }
    
    private static void deserialiseMeta(final DataKey root, final ItemStack res) {
        if (root.keyExists("encoded-meta")) {
            final byte[] raw = BaseEncoding.base64().decode((CharSequence)root.getString("encoded-meta"));
            try {
                final BukkitObjectInputStream inp = new BukkitObjectInputStream((InputStream)new ByteArrayInputStream(raw));
                final ItemMeta meta = (ItemMeta)inp.readObject();
                res.setItemMeta(meta);
                Bukkit.getPluginManager().callEvent((Event)new CitizensDeserialiseMetaEvent(root, res));
                return;
            }
            catch (final IOException e1) {
                e1.printStackTrace();
            }
            catch (final ClassNotFoundException e2) {
                e2.printStackTrace();
            }
        }
        if (ItemStorage.SUPPORTS_CUSTOM_MODEL_DATA) {
            try {
                if (root.keyExists("custommodel")) {
                    final ItemMeta meta2 = ensureMeta(res);
                    meta2.setCustomModelData(Integer.valueOf(root.getInt("custommodel")));
                    res.setItemMeta(meta2);
                }
            }
            catch (final Throwable t) {
                ItemStorage.SUPPORTS_CUSTOM_MODEL_DATA = false;
            }
        }
        if (root.keyExists("flags")) {
            final ItemMeta meta2 = ensureMeta(res);
            for (final DataKey key : root.getRelative("flags").getIntegerSubKeys()) {
                meta2.addItemFlags(new ItemFlag[] { ItemFlag.valueOf(key.getString("")) });
            }
            res.setItemMeta(meta2);
        }
        if (root.keyExists("lore")) {
            final ItemMeta meta2 = ensureMeta(res);
            final List<String> lore = Lists.newArrayList();
            for (final DataKey key2 : root.getRelative("lore").getIntegerSubKeys()) {
                lore.add(key2.getString(""));
            }
            meta2.setLore((List)lore);
            res.setItemMeta(meta2);
        }
        if (root.keyExists("displayname")) {
            final ItemMeta meta2 = ensureMeta(res);
            meta2.setDisplayName(root.getString("displayname"));
            res.setItemMeta(meta2);
        }
        if (root.keyExists("firework")) {
            final FireworkMeta meta3 = ensureMeta(res);
            for (final DataKey sub : root.getRelative("firework.effects").getIntegerSubKeys()) {
                meta3.addEffect(deserialiseFireworkEffect(sub));
            }
            meta3.setPower(root.getInt("firework.power"));
            res.setItemMeta((ItemMeta)meta3);
        }
        if (root.keyExists("book")) {
            final BookMeta meta4 = ensureMeta(res);
            for (final DataKey sub : root.getRelative("book.pages").getIntegerSubKeys()) {
                meta4.addPage(new String[] { sub.getString("") });
            }
            meta4.setTitle(root.getString("book.title"));
            meta4.setAuthor(root.getString("book.author"));
            res.setItemMeta((ItemMeta)meta4);
        }
        if (root.keyExists("armor")) {
            final LeatherArmorMeta meta5 = ensureMeta(res);
            meta5.setColor(Color.fromRGB(root.getInt("armor.color")));
            res.setItemMeta((ItemMeta)meta5);
        }
        if (root.keyExists("map")) {
            final MapMeta meta6 = ensureMeta(res);
            meta6.setScaling(root.getBoolean("map.scaling"));
            res.setItemMeta((ItemMeta)meta6);
        }
        if (root.keyExists("blockstate")) {
            final BlockStateMeta meta7 = ensureMeta(res);
            if (root.keyExists("blockstate.banner")) {
                final Banner banner = (Banner)meta7.getBlockState();
                deserialiseBanner(root.getRelative("blockstate"), banner);
                banner.update(true);
                meta7.setBlockState((BlockState)banner);
            }
            res.setItemMeta((ItemMeta)meta7);
        }
        if (root.keyExists("enchantmentstorage")) {
            final EnchantmentStorageMeta meta8 = ensureMeta(res);
            for (final DataKey key : root.getRelative("enchantmentstorage").getSubKeys()) {
                meta8.addStoredEnchant(deserialiseEnchantment(key.name()), key.getInt(""), true);
            }
            res.setItemMeta((ItemMeta)meta8);
        }
        if (root.keyExists("skull")) {
            final SkullMeta meta9 = ensureMeta(res);
            if (ItemStorage.SUPPORT_OWNING_PLAYER) {
                try {
                    meta9.getOwningPlayer();
                }
                catch (final Throwable t2) {
                    ItemStorage.SUPPORT_OWNING_PLAYER = false;
                }
            }
            if (root.keyExists("skull.uuid") && ItemStorage.SUPPORT_OWNING_PLAYER) {
                final OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(UUID.fromString(root.getString("skull.uuid")));
                meta9.setOwningPlayer(offlinePlayer);
            }
            else if (root.keyExists("skull.owner") && !root.getString("skull.owner").isEmpty()) {
                meta9.setOwner(root.getString("skull.owner", ""));
            }
            if (root.keyExists("skull.texture") && !root.getString("skull.texture").isEmpty()) {
                CitizensAPI.getNMSHelper().setTexture(root.getString("skull.texture", ""), meta9);
            }
            res.setItemMeta((ItemMeta)meta9);
        }
        if (root.keyExists("banner")) {
            final BannerMeta meta10 = ensureMeta(res);
            if (root.keyExists("banner.basecolor")) {
                meta10.setBaseColor(DyeColor.valueOf(root.getString("banner.basecolor")));
            }
            if (root.keyExists("banner.patterns")) {
                for (final DataKey sub : root.getRelative("banner.patterns").getIntegerSubKeys()) {
                    final Pattern pattern = new Pattern(DyeColor.valueOf(sub.getString("color")), PatternType.getByIdentifier(sub.getString("type")));
                    meta10.addPattern(pattern);
                }
            }
            res.setItemMeta((ItemMeta)meta10);
        }
        if (root.keyExists("potion")) {
            final PotionMeta meta11 = ensureMeta(res);
            try {
                final PotionData data = new PotionData(PotionType.valueOf(root.getString("potion.data.type")), root.getBoolean("potion.data.extended"), root.getBoolean("potion.data.upgraded"));
                meta11.setBasePotionData(data);
            }
            catch (final Throwable t3) {}
            for (final DataKey sub : root.getRelative("potion.effects").getIntegerSubKeys()) {
                final int duration = sub.getInt("duration");
                final int amplifier = sub.getInt("amplifier");
                final PotionEffectType type = PotionEffectType.getByName(sub.getString("type"));
                final boolean ambient = sub.getBoolean("ambient");
                meta11.addCustomEffect(new PotionEffect(type, duration, amplifier, ambient), true);
            }
            res.setItemMeta((ItemMeta)meta11);
        }
        if (root.keyExists("crossbow") && ItemStorage.SUPPORTS_1_14_API) {
            CrossbowMeta meta12 = null;
            try {
                meta12 = ensureMeta(res);
            }
            catch (final Throwable t2) {
                ItemStorage.SUPPORTS_1_14_API = false;
            }
            if (meta12 != null) {
                for (final DataKey key : root.getRelative("crossbow.projectiles").getSubKeys()) {
                    meta12.addChargedProjectile(loadItemStack(key));
                }
                res.setItemMeta((ItemMeta)meta12);
            }
        }
        if (root.keyExists("repaircost") && res.getItemMeta() instanceof Repairable) {
            final ItemMeta meta2 = ensureMeta(res);
            ((Repairable)meta2).setRepairCost(root.getInt("repaircost"));
            res.setItemMeta(meta2);
        }
        if (root.keyExists("attributes") && ItemStorage.SUPPORTS_ATTRIBUTES) {
            final ItemMeta meta2 = ensureMeta(res);
            try {
                for (final DataKey attr : root.getRelative("attributes").getSubKeys()) {
                    final Attribute attribute = Attribute.valueOf(attr.name());
                    for (final DataKey modifier : attr.getIntegerSubKeys()) {
                        final UUID uuid = UUID.fromString(modifier.getString("uuid"));
                        final String name = modifier.getString("name");
                        final double amount = modifier.getDouble("amount");
                        final AttributeModifier.Operation operation = AttributeModifier.Operation.valueOf(modifier.getString("operation"));
                        final EquipmentSlot slot = modifier.keyExists("slot") ? EquipmentSlot.valueOf(modifier.getString("slot")) : null;
                        meta2.addAttributeModifier(attribute, new AttributeModifier(uuid, name, amount, operation, slot));
                    }
                }
            }
            catch (final Throwable e3) {
                ItemStorage.SUPPORTS_ATTRIBUTES = false;
            }
            res.setItemMeta(meta2);
        }
        final ItemMeta meta2 = res.getItemMeta();
        if (meta2 != null) {
            try {
                meta2.setUnbreakable(root.getBoolean("unbreakable", false));
            }
            catch (final Throwable t4) {}
            res.setItemMeta(meta2);
        }
        Bukkit.getPluginManager().callEvent((Event)new CitizensDeserialiseMetaEvent(root, res));
    }
    
    private static <T extends ItemMeta> T ensureMeta(final ItemStack stack) {
        if (!stack.hasItemMeta()) {
            stack.setItemMeta(Bukkit.getServer().getItemFactory().getItemMeta(stack.getType()));
        }
        return (T)stack.getItemMeta();
    }
    
    public static ItemStack loadItemStack(final DataKey root) {
        Material material = null;
        if (root.keyExists("type_key") && SpigotUtil.isUsing1_13API()) {
            final NamespacedKey key = new NamespacedKey(root.getString("type_namespace", "minecraft"), root.getString("type_key"));
            material = Material.getMaterial(key.getKey().toUpperCase(), false);
        }
        else {
            final String raw = root.getString("type", root.getString("id"));
            if (raw == null || raw.length() == 0) {
                return null;
            }
            material = (SpigotUtil.isUsing1_13API() ? Material.matchMaterial(raw, true) : Material.matchMaterial(raw));
        }
        if (material == null || material == Material.AIR) {
            return null;
        }
        final ItemStack res = new ItemStack(material, root.getInt("amount"), (short)root.getInt("durability", root.getInt("data", 0)));
        if (root.keyExists("mdata") && res.getData() != null) {
            res.getData().setData((byte)root.getInt("mdata"));
        }
        if (root.keyExists("enchantments")) {
            final Map<Enchantment, Integer> enchantments = deserialiseEnchantments(root.getRelative("enchantments"), res);
            res.addUnsafeEnchantments((Map)enchantments);
        }
        deserialiseMeta(root.getRelative("meta"), res);
        return res;
    }
    
    private static void migrateForSave(final DataKey key) {
        key.removeKey("data");
        key.removeKey("id");
    }
    
    public static void saveItem(final DataKey key, ItemStack item) {
        if (item == null) {
            item = new ItemStack(Material.AIR);
        }
        migrateForSave(key);
        if (SpigotUtil.isUsing1_13API()) {
            if (!item.getType().getKey().getNamespace().equals("minecraft")) {
                key.setString("type_namespace", item.getType().getKey().getNamespace());
            }
            else {
                key.removeKey("type_namespace");
            }
            key.setString("type_key", item.getType().getKey().getKey());
        }
        else {
            key.setString("type", item.getType().name());
        }
        key.setInt("amount", item.getAmount());
        if (item.getDurability() != 0) {
            key.setInt("durability", item.getDurability());
        }
        else {
            key.removeKey("durability");
        }
        if (!SpigotUtil.isUsing1_13API() && item.getData() != null) {
            key.setInt("mdata", item.getData().getData());
        }
        else {
            key.removeKey("mdata");
        }
        if (item.hasItemMeta()) {
            final ItemMeta meta = item.getItemMeta();
            serialiseMeta(key.getRelative("meta"), meta);
        }
        else {
            key.removeKey("meta");
        }
        serialiseEnchantments(key.getRelative("enchantments"), item.getEnchantments());
    }
    
    private static void serialiseEnchantments(final DataKey key, final Map<Enchantment, Integer> enchantments) {
        for (final Map.Entry<Enchantment, Integer> enchantment : enchantments.entrySet()) {
            key.setInt(SpigotUtil.isUsing1_13API() ? enchantment.getKey().getKey().getKey() : enchantment.getKey().getName(), enchantment.getValue());
        }
    }
    
    private static void serialiseMeta(final DataKey key, final ItemMeta meta) {
        key.removeKey("encoded-meta");
        final ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {
            final BukkitObjectOutputStream bukkitOut = new BukkitObjectOutputStream((OutputStream)out);
            bukkitOut.writeObject((Object)meta);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        catch (final NullPointerException e2) {
            Messaging.severe("Spigot error when saving item meta: upgrade spigot");
            e2.printStackTrace();
            return;
        }
        final String encoded = BaseEncoding.base64().encode(out.toByteArray());
        key.setString("encoded-meta", encoded);
        Bukkit.getPluginManager().callEvent((Event)new CitizensSerialiseMetaEvent(key, meta));
    }
    
    static {
        ItemStorage.SUPPORT_OWNING_PLAYER = true;
        ItemStorage.SUPPORTS_1_14_API = true;
        ItemStorage.SUPPORTS_ATTRIBUTES = true;
        ItemStorage.SUPPORTS_CUSTOM_MODEL_DATA = true;
    }
}
