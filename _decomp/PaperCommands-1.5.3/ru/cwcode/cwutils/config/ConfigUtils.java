// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.config;

import ru.cwcode.cwutils.messages.Message;
import ru.cwcode.cwutils.collections.EnumUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.LinkedHashMap;
import java.util.Map;
import java.io.IOException;
import com.destroystokyo.paper.profile.PlayerProfile;
import java.util.Iterator;
import ru.cwcode.cwutils.items.ItemBuilder;
import org.bukkit.enchantments.Enchantment;
import com.destroystokyo.paper.profile.ProfileProperty;
import java.util.UUID;
import org.bukkit.potion.PotionEffectType;
import java.util.Arrays;
import ru.cwcode.cwutils.items.ItemBuilderFactory;
import net.kyori.adventure.audience.Audience;
import org.bukkit.Bukkit;
import ru.cwcode.cwutils.messages.PaperMessage;
import ru.cwcode.cwutils.server.PaperServerUtils;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import java.util.List;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import net.kyori.adventure.text.Component;

@Deprecated(forRemoval = true)
public class ConfigUtils
{
    public static String getPath(final String root, final String... keys) {
        final StringBuilder path = new StringBuilder(root);
        for (final String key : keys) {
            path.append(".");
            path.append(key);
        }
        return path.toString();
    }
    
    public static Component getComponent(final String json) {
        Component component;
        if (json == null || json.isEmpty()) {
            component = Component.text("\u041f\u0440\u0435\u0434\u043c\u0435\u0442");
        }
        else {
            try {
                if (json.matches("^\\{.*}$")) {
                    component = GsonComponentSerializer.gson().deserialize((Object)json);
                }
                else {
                    component = LegacyComponentSerializer.legacyAmpersand().deserialize(json.replace("§", "&"));
                }
            }
            catch (final Exception exception) {
                component = Component.text(json).style(Style.style(TextColor.color(255, 255, 255)));
            }
        }
        return component.decoration(TextDecoration.ITALIC, TextDecoration.State.FALSE);
    }
    
    public static Component[] getComponents(final List<String> json) {
        Component[] components;
        if (json.isEmpty()) {
            components = new Component[] { Component.text("\u041f\u0440\u0435\u0434\u043c\u0435\u0442").decoration(TextDecoration.ITALIC, TextDecoration.State.FALSE) };
        }
        else {
            components = new Component[json.size()];
            for (int i = 0; i < json.size(); ++i) {
                try {
                    if (json.get(i).matches("^\\{.*}$")) {
                        components[i] = GsonComponentSerializer.gson().deserialize((Object)json.get(i)).decoration(TextDecoration.ITALIC, TextDecoration.State.FALSE);
                    }
                    else {
                        components[i] = LegacyComponentSerializer.legacyAmpersand().deserialize(json.get(i).replace("§", "&")).decoration(TextDecoration.ITALIC, TextDecoration.State.FALSE);
                    }
                }
                catch (final Exception exception) {
                    components[i] = Component.text(json.get(i)).style(Style.style(TextColor.color(255, 255, 255))).decoration(TextDecoration.ITALIC, TextDecoration.State.FALSE);
                }
            }
        }
        return components;
    }
    
    public static ItemStack loadItemStack(final File file, final YamlConfiguration config, final String path) {
        String full_path = getPath(path, ItemStackConstituents.type.name());
        final String item_type_name = config.getString(full_path, "dirt").toUpperCase();
        Material item_type = Material.matchMaterial(item_type_name);
        if (item_type == null || (!PaperServerUtils.isVersionBefore1_16_5() && item_type.isAir()) || item_type.equals((Object)Material.AIR)) {
            item_type = Material.DIRT;
            PaperMessage.getInstance("§c[§4" + path + "§c]: \u043f\u0440\u0435\u0434\u043c\u0435\u0442 §4" + item_type_name + "§c \u043d\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442!").send((Audience)Bukkit.getConsoleSender());
        }
        full_path = getPath(path, ItemStackConstituents.amount.name());
        final int item_amount = Math.max(Math.min(config.getInt(full_path, 1), 64), 1);
        final ItemStack item = new ItemStack(item_type, item_amount);
        final ItemBuilder itemFactory = ItemBuilderFactory.of(item);
        full_path = getPath(path, ItemStackConstituents.name.name());
        if (config.contains(full_path)) {
            final Component item_name = getComponent(config.getString(full_path));
            itemFactory.name(item_name);
        }
        full_path = getPath(path, ItemStackConstituents.lore.name());
        if (config.contains(full_path)) {
            final Component[] item_lore = getComponents(config.getStringList(full_path));
            itemFactory.description(Arrays.asList(item_lore));
        }
        full_path = getPath(path, ItemStackConstituents.model.name());
        if (config.contains(full_path)) {
            final int model = Math.max(config.getInt(full_path, 0), 0);
            itemFactory.model(model);
        }
        if (itemFactory.isPotionMeta() && config.contains(getPath(path, ItemStackConstituents.effects.name()))) {
            for (String potion_effect : config.getConfigurationSection(getPath(path, ItemStackConstituents.effects.name())).getKeys(false)) {
                final PotionEffectType effect_type = PotionEffectType.getByName(potion_effect.toUpperCase());
                if (effect_type != null) {
                    final int duration = Math.max(config.getInt(getPath(path, ItemStackConstituents.effects.name(), potion_effect, "duration"), 1), 1) * 20;
                    final int level = Math.max(config.getInt(getPath(path, ItemStackConstituents.effects.name(), potion_effect, "level"), 1), 1) - 1;
                    itemFactory.customEffect(effect_type, duration, level);
                }
                else {
                    PaperMessage.getInstance("§c[§4" + path + "§c]: \u044d\u0444\u0444\u0435\u043a\u0442 §4" + potion_effect + "§c \u043d\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442!").send((Audience)Bukkit.getConsoleSender());
                }
            }
        }
        if (itemFactory.isSkullMeta()) {
            full_path = getPath(path, ItemStackConstituents.head_base64.name());
            if (config.contains(full_path)) {
                final String base64 = config.getString(full_path, "null");
                full_path = getPath(path, ItemStackConstituents.head_uuid.name());
                UUID uuid = null;
                if (config.contains(full_path)) {
                    try {
                        uuid = UUID.fromString(config.getString(full_path, "null"));
                    }
                    catch (final Exception ex) {}
                }
                if (uuid == null) {
                    uuid = UUID.randomUUID();
                    config.set(full_path, (Object)uuid.toString());
                    saveConfig(file, config);
                }
                final PlayerProfile profile = Bukkit.createProfile(uuid, "Head");
                profile.getProperties().add(new ProfileProperty("textures", base64));
                itemFactory.playerProfile(profile);
            }
        }
        if (config.contains(getPath(path, ItemStackConstituents.enchantments.name()))) {
            for (String enchantment_name : config.getConfigurationSection(getPath(path, ItemStackConstituents.enchantments.name())).getKeys(false)) {
                final Enchantment enchantment = Enchantment.getByName(enchantment_name);
                if (enchantment != null) {
                    final int level2 = Math.max(config.getInt(getPath(path, ItemStackConstituents.enchantments.name(), enchantment_name), 1), 1);
                    itemFactory.enchantment(enchantment, level2);
                }
                else {
                    PaperMessage.getInstance("§c[§4" + path + "§c]: \u0437\u0430\u0447\u0430\u0440\u043e\u0432\u0430\u043d\u0438\u0435 §4" + enchantment_name + "§c \u043d\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442!");
                }
            }
        }
        return itemFactory.build();
    }
    
    public static boolean saveConfig(final File file, final YamlConfiguration config) {
        try {
            config.save(file);
            return true;
        }
        catch (final IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static Map<String, Object> serialize(final Object instance) {
        final Map<String, Object> map = new LinkedHashMap<String, Object>();
        final Field[] fields = instance.getClass().getFields();
        for (int length = fields.length, i = 0; i < length; ++i) {
            final Field field = fields[i];
            if (!Modifier.isTransient(field.getModifiers())) {
                final String key = field.getName();
                try {
                    if (!field.canAccess(instance)) {
                        field.setAccessible(true);
                    }
                    final Object value = field.get(instance);
                    map.put(key, value);
                }
                catch (final Exception ex) {
                    PaperMessage.getInstance("§c\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0441\u043e\u0445\u0440\u0430\u043d\u0438\u0442\u044c \u043f\u043e\u043b\u0435 §4" + key).send((Audience)Bukkit.getConsoleSender());
                }
            }
        }
        return map;
    }
    
    public static void deserialize(final Object instance, final Map<String, Object> map) {
        for (final Field field : instance.getClass().getFields()) {
            if (!Modifier.isTransient(field.getModifiers())) {
                final String key = field.getName();
                if (map.containsKey(key)) {
                    setField(instance, key, map.get(key));
                }
            }
        }
    }
    
    public static void setField(final Object instance, final String key, Object value) {
        try {
            final Field field = instance.getClass().getField(key);
            if (!field.canAccess(instance)) {
                field.setAccessible(true);
            }
            if (field.getType().isEnum()) {
                value = EnumUtils.getEnumInstance(EnumUtils.getEnumValues(field.getType()), String.valueOf(value)).orElse(null);
            }
            if (field.getType().isAssignableFrom(Message.class)) {
                value = new PaperMessage(String.valueOf(value));
            }
            field.set(instance, value);
        }
        catch (final Exception ex) {
            PaperMessage.getInstance("§c\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0437\u0430\u0433\u0440\u0443\u0437\u0438\u0442\u044c \u043f\u043e\u043b\u0435 §4" + key).send((Audience)Bukkit.getConsoleSender());
        }
    }
}
