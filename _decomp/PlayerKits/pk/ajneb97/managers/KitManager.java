// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.managers;

import org.bukkit.command.CommandSender;
import org.bukkit.inventory.PlayerInventory;
import pk.ajneb97.InventarioJugador;
import net.milkbowl.vault.economy.Economy;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Sound;
import org.bukkit.OfflinePlayer;
import pk.ajneb97.PlayerKits;
import org.bukkit.block.BlockState;
import org.bukkit.block.banner.PatternType;
import org.bukkit.DyeColor;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionType;
import pk.ajneb97.otros.MensajesUtils;
import me.clip.placeholderapi.PlaceholderAPI;
import java.util.Set;
import java.util.Iterator;
import org.bukkit.potion.PotionData;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.block.Banner;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.block.banner.Pattern;
import org.bukkit.inventory.meta.BannerMeta;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.inventory.meta.FireworkMeta;
import net.md_5.bungee.chat.ComponentSerializer;
import net.md_5.bungee.api.chat.BaseComponent;
import java.util.Collection;
import org.bukkit.inventory.meta.BookMeta;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.SpawnEggMeta;
import org.bukkit.Bukkit;
import org.bukkit.potion.PotionEffect;
import org.bukkit.inventory.meta.PotionMeta;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import java.util.ArrayList;
import pk.ajneb97.otros.Utilidades;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.configuration.file.FileConfiguration;

public class KitManager
{
    public static boolean save(final String kitName, final FileConfiguration configKits, final FileConfiguration config, final Player jugador) {
        final ItemStack[] contents = jugador.getInventory().getContents();
        int c = 1;
        for (int i = 0; i < contents.length; ++i) {
            if (contents[i] != null && !contents[i].getType().equals((Object)Material.AIR)) {
                final String path = "Kits." + kitName + ".Items." + c;
                saveItem(contents[i], configKits, path, config);
                ++c;
            }
        }
        if (c == 1) {
            return false;
        }
        final int slot = Utilidades.getSlotDisponible(configKits, config);
        if (slot != -1) {
            configKits.set("Kits." + kitName + ".slot", (Object)slot);
        }
        configKits.set("Kits." + kitName + ".display_item", (Object)"IRON_SWORD");
        configKits.set("Kits." + kitName + ".display_name", (Object)("&6&l" + kitName + " &aKit"));
        List<String> lore = new ArrayList<String>();
        lore.add("&7This is a description of the kit.");
        lore.add("&7You can add multiples &alines&7.");
        configKits.set("Kits." + kitName + ".display_lore", (Object)lore);
        configKits.set("Kits." + kitName + ".cooldown", (Object)3600);
        configKits.set("Kits." + kitName + ".permission", (Object)("playerkits.kit." + kitName));
        configKits.set("Kits." + kitName + ".noPermissionsItem.display_item", (Object)"BARRIER");
        configKits.set("Kits." + kitName + ".noPermissionsItem.display_name", (Object)("&6&l" + kitName + " &aKit"));
        lore = new ArrayList<String>();
        lore.add("&cYou don't have permissions to claim");
        lore.add("&cthis kit.");
        configKits.set("Kits." + kitName + ".noPermissionsItem.display_lore", (Object)lore);
        return true;
    }
    
    public static void saveItem(final ItemStack item, final FileConfiguration kitConfig, final String path, final FileConfiguration config) {
        final Material id = item.getType();
        int datavalue = 0;
        final int amount = item.getAmount();
        String idtext = new StringBuilder().append(id).toString();
        if (Utilidades.isLegacy()) {
            if (id == Material.POTION) {
                datavalue = item.getDurability();
            }
            else {
                datavalue = item.getData().getData();
            }
        }
        if ((id.name().contains("POTION") || id.name().equals("TIPPED_ARROW")) && item.getItemMeta() instanceof PotionMeta) {
            final PotionMeta meta = (PotionMeta)item.getItemMeta();
            if (meta.hasCustomEffects()) {
                final List<PotionEffect> efectos = meta.getCustomEffects();
                final List<String> lista = new ArrayList<String>();
                for (int i = 0; i < efectos.size(); ++i) {
                    final String tipo = efectos.get(i).getType().getName();
                    final int amplifier = efectos.get(i).getAmplifier();
                    final int duracion = efectos.get(i).getDuration();
                    lista.add(String.valueOf(tipo) + ";" + amplifier + ";" + duracion);
                }
                kitConfig.set(String.valueOf(path) + ".potion-effects", (Object)lista);
            }
            if (!Bukkit.getVersion().contains("1.8")) {
                if (!Bukkit.getVersion().contains("1.9") && meta.hasColor()) {
                    kitConfig.set(String.valueOf(path) + ".potion-color", (Object)new StringBuilder(String.valueOf(meta.getColor().asRGB())).toString());
                }
                final PotionData data = meta.getBasePotionData();
                kitConfig.set(String.valueOf(path) + ".potion-type", (Object)new StringBuilder().append(data.getType()).toString());
                kitConfig.set(String.valueOf(path) + ".potion-upgraded", (Object)new StringBuilder(String.valueOf(data.isUpgraded())).toString());
                kitConfig.set(String.valueOf(path) + ".potion-extended", (Object)new StringBuilder(String.valueOf(data.isExtended())).toString());
            }
        }
        if ((Bukkit.getVersion().contains("1.11") || Bukkit.getVersion().contains("1.12")) && id == Material.valueOf("MONSTER_EGG")) {
            final SpawnEggMeta eggMeta = (SpawnEggMeta)item.getItemMeta();
            datavalue = eggMeta.getSpawnedType().getTypeId();
        }
        if (id == Material.LEATHER_BOOTS || id == Material.LEATHER_HELMET || id == Material.LEATHER_LEGGINGS || id == Material.LEATHER_CHESTPLATE) {
            final LeatherArmorMeta meta2 = (LeatherArmorMeta)item.getItemMeta();
            final int color = meta2.getColor().asRGB();
            kitConfig.set(String.valueOf(path) + ".color", (Object)color);
        }
        if (id == Material.ENCHANTED_BOOK) {
            final EnchantmentStorageMeta meta3 = (EnchantmentStorageMeta)item.getItemMeta();
            final Map<Enchantment, Integer> enchants = meta3.getStoredEnchants();
            final List<String> enchantsList = new ArrayList<String>();
            for (final Map.Entry<Enchantment, Integer> entry : enchants.entrySet()) {
                enchantsList.add(String.valueOf(entry.getKey().getName()) + ";" + (int)entry.getValue());
            }
            kitConfig.set(String.valueOf(path) + ".book-enchants", (Object)enchantsList);
        }
        if (id == Material.WRITTEN_BOOK) {
            final BookMeta meta4 = (BookMeta)item.getItemMeta();
            final String author = meta4.getAuthor();
            final String title = meta4.getTitle();
            String generation = null;
            List<String> pages = new ArrayList<String>();
            if (!Bukkit.getVersion().contains("1.12") && Utilidades.isLegacy()) {
                pages = new ArrayList<String>(meta4.getPages());
            }
            else {
                if (meta4.getGeneration() != null) {
                    generation = meta4.getGeneration().name();
                }
                for (final BaseComponent[] page : meta4.spigot().getPages()) {
                    pages.add(ComponentSerializer.toString(page));
                }
            }
            kitConfig.set(String.valueOf(path) + ".book-generation", (Object)generation);
            kitConfig.set(String.valueOf(path) + ".book-author", (Object)author);
            kitConfig.set(String.valueOf(path) + ".book-title", (Object)title);
            kitConfig.set(String.valueOf(path) + ".book-pages", (Object)pages);
        }
        if (id.name().equals("FIREWORK") || id.name().equals("FIREWORK_ROCKET")) {
            final FireworkMeta meta5 = (FireworkMeta)item.getItemMeta();
            final List<FireworkEffect> efectos2 = meta5.getEffects();
            final List<String> effectList = new ArrayList<String>();
            for (final FireworkEffect e : efectos2) {
                String linea = String.valueOf(e.getType().name()) + ";";
                final List<Color> colores = e.getColors();
                String lineaColores = "";
                for (int j = 0; j < colores.size(); ++j) {
                    if (colores.size() <= j + 1) {
                        lineaColores = String.valueOf(lineaColores) + colores.get(j).asRGB() + ";";
                    }
                    else {
                        lineaColores = String.valueOf(lineaColores) + colores.get(j).asRGB() + ",";
                    }
                }
                final List<Color> coloresFade = e.getFadeColors();
                String lineaColoresFade = "";
                for (int k = 0; k < coloresFade.size(); ++k) {
                    if (coloresFade.size() <= k + 1) {
                        lineaColoresFade = String.valueOf(lineaColoresFade) + coloresFade.get(k).asRGB();
                    }
                    else {
                        lineaColoresFade = String.valueOf(lineaColoresFade) + coloresFade.get(k).asRGB() + ",";
                    }
                }
                linea = String.valueOf(linea) + lineaColores + lineaColoresFade + ";" + e.hasFlicker() + ";" + e.hasTrail();
                effectList.add(linea);
            }
            kitConfig.set(String.valueOf(path) + ".firework-effects", (Object)effectList);
            kitConfig.set(String.valueOf(path) + ".firework-power", (Object)new StringBuilder(String.valueOf(meta5.getPower())).toString());
        }
        boolean esBanner = false;
        boolean esEscudo = false;
        if (!Utilidades.isLegacy()) {
            if (id.name().contains("BANNER") && !id.name().contains("PATTERN")) {
                esBanner = true;
            }
            else if (id == Material.SHIELD) {
                esEscudo = true;
            }
        }
        else if (id == Material.valueOf("BANNER")) {
            esBanner = true;
        }
        else if (!Bukkit.getVersion().contains("1.8") && id == Material.SHIELD) {
            esEscudo = true;
        }
        if (esBanner) {
            final BannerMeta meta6 = (BannerMeta)item.getItemMeta();
            final List<Pattern> patterns = meta6.getPatterns();
            String patternsPath = "";
            for (final Pattern p : patterns) {
                patternsPath = String.valueOf(patternsPath) + ";" + p.getColor().name() + ":" + p.getPattern().name();
            }
            if (patternsPath.startsWith(";")) {
                patternsPath = patternsPath.replaceFirst(";", "");
            }
            kitConfig.set(String.valueOf(path) + ".banner-pattern", (Object)patternsPath);
        }
        else if (esEscudo) {
            final BlockStateMeta meta7 = (BlockStateMeta)item.getItemMeta();
            if (meta7.hasBlockState()) {
                final Banner banner = (Banner)meta7.getBlockState();
                final List<Pattern> patterns2 = banner.getPatterns();
                String patternsPath2 = "";
                for (final Pattern p2 : patterns2) {
                    patternsPath2 = String.valueOf(patternsPath2) + ";" + p2.getColor().name() + ":" + p2.getPattern().name();
                }
                if (patternsPath2.startsWith(";")) {
                    patternsPath2 = patternsPath2.replaceFirst(";", "");
                }
                kitConfig.set(String.valueOf(path) + ".banner-pattern", (Object)patternsPath2);
                if (Utilidades.isLegacy()) {
                    kitConfig.set(String.valueOf(path) + ".banner-color", (Object)banner.getBaseColor().name());
                }
                else {
                    kitConfig.set(String.valueOf(path) + ".banner-color", (Object)banner.getType().name());
                }
            }
        }
        final Utilidades u = new Utilidades();
        if (!Utilidades.isLegacy()) {
            if (id == Material.getMaterial("PLAYER_HEAD")) {
                Utilidades.guardarSkull(item, kitConfig, path, "");
            }
        }
        else if (id == Material.valueOf("SKULL_ITEM") && datavalue == 3) {
            Utilidades.guardarSkull(item, kitConfig, path, "");
            idtext = "SKULL_ITEM";
        }
        Utilidades.guardarAttributes(item, kitConfig, path);
        Utilidades.guardarNBT(item, kitConfig, path);
        if (datavalue != 0 && Utilidades.isLegacy()) {
            idtext = String.valueOf(idtext) + ":" + datavalue;
        }
        kitConfig.set(String.valueOf(path) + ".id", (Object)new StringBuilder(String.valueOf(idtext)).toString());
        kitConfig.set(String.valueOf(path) + ".amount", (Object)new StringBuilder(String.valueOf(amount)).toString());
        if (!Utilidades.isLegacy()) {
            kitConfig.set(String.valueOf(path) + ".durability", (Object)new StringBuilder(String.valueOf(item.getDurability())).toString());
        }
        if (item.hasItemMeta()) {
            if (item.getItemMeta().hasDisplayName()) {
                final String name = item.getItemMeta().getDisplayName().replaceAll("\\xa7", "&");
                kitConfig.set(String.valueOf(path) + ".name", (Object)name);
            }
            if (item.getItemMeta().hasLore()) {
                final List<String> lore = item.getItemMeta().getLore();
                for (int l = 0; l < lore.size(); ++l) {
                    lore.set(l, lore.get(l).replaceAll("\\xa7", "&"));
                }
                kitConfig.set(String.valueOf(path) + ".lore", (Object)lore);
            }
            if (item.getItemMeta().hasEnchants()) {
                final Map<Enchantment, Integer> e2 = item.getEnchantments();
                final String pathench = String.valueOf(path) + ".enchants";
                final List<String> enchantments = new ArrayList<String>();
                for (final Map.Entry<Enchantment, Integer> entry2 : e2.entrySet()) {
                    final String enchant = entry2.getKey().getName();
                    final int level = entry2.getValue();
                    final String juntos = String.valueOf(enchant) + ";" + level;
                    enchantments.add(juntos);
                }
                kitConfig.set(pathench, (Object)enchantments);
            }
            final Set<ItemFlag> flags = item.getItemMeta().getItemFlags();
            if (flags != null && !flags.isEmpty()) {
                final List<ItemFlag> listflags = new ArrayList<ItemFlag>();
                final List<String> stringflags = new ArrayList<String>();
                listflags.addAll(flags);
                for (int m = 0; m < flags.size(); ++m) {
                    stringflags.add(listflags.get(m).name());
                }
                kitConfig.set(String.valueOf(path) + ".hide-flags", (Object)stringflags);
            }
            if (Utilidades.getUnbreakable(item)) {
                kitConfig.set(String.valueOf(path) + ".unbreakable", (Object)"true");
            }
            else {
                kitConfig.set(String.valueOf(path) + ".unbreakable", (Object)"false");
            }
            if (Utilidades.isNew() && item.getItemMeta().hasCustomModelData()) {
                kitConfig.set(String.valueOf(path) + ".custom_model_data", (Object)new StringBuilder(String.valueOf(item.getItemMeta().getCustomModelData())).toString());
            }
        }
    }
    
    public static ItemStack getItem(final FileConfiguration kitConfig, final String path, final FileConfiguration config, final Player jugador) {
        final String id = kitConfig.getString(String.valueOf(path) + ".id");
        final int IDint = 0;
        int DataValue = 0;
        String[] idsplit = new String[2];
        boolean placeholderAPI = false;
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            placeholderAPI = true;
        }
        idsplit = id.split(":");
        List<String> lore = new ArrayList<String>();
        if (kitConfig.contains(String.valueOf(path) + ".lore")) {
            lore = kitConfig.getStringList(String.valueOf(path) + ".lore");
            for (int i = 0; i < lore.size(); ++i) {
                if (placeholderAPI) {
                    final String nueva = MensajesUtils.getMensajeColor(PlaceholderAPI.setPlaceholders(jugador, (String)lore.get(i)).replace("%player%", jugador.getName()));
                    lore.set(i, nueva);
                }
                else {
                    lore.set(i, MensajesUtils.getMensajeColor(lore.get(i).replace("%player%", jugador.getName())));
                }
            }
        }
        List<String> enchants = new ArrayList<String>();
        enchants = kitConfig.getStringList(String.valueOf(path) + ".enchants");
        List<String> flags = new ArrayList<String>();
        flags = kitConfig.getStringList(String.valueOf(path) + ".hide-flags");
        final String pathamount = String.valueOf(path) + ".amount";
        int pathamountInt = 1;
        if (kitConfig.contains(pathamount)) {
            pathamountInt = Integer.valueOf(kitConfig.getString(pathamount));
        }
        ItemStack crafteos = Utilidades.getItem(id, pathamountInt, "");
        final String pathdurability = String.valueOf(path) + ".durability";
        if (!Utilidades.isLegacy() && kitConfig.contains(pathdurability)) {
            crafteos.setDurability((short)Short.valueOf(kitConfig.getString(pathdurability)));
        }
        if ((crafteos.getType().name().contains("POTION") || crafteos.getType().name().contains("TIPPED_ARROW")) && crafteos.getItemMeta() instanceof PotionMeta) {
            final PotionMeta meta = (PotionMeta)crafteos.getItemMeta();
            if (!Bukkit.getVersion().contains("1.8")) {
                final boolean isUpgraded = Boolean.valueOf(kitConfig.getString(String.valueOf(path) + ".potion-upgraded"));
                final boolean isExtended = Boolean.valueOf(kitConfig.getString(String.valueOf(path) + ".potion-extended"));
                final PotionType type = PotionType.valueOf(kitConfig.getString(String.valueOf(path) + ".potion-type"));
                meta.setBasePotionData(new PotionData(type, isExtended, isUpgraded));
                final String pathColor = String.valueOf(path) + ".potion-color";
                if (kitConfig.contains(pathColor)) {
                    meta.setColor(Color.fromRGB((int)Integer.valueOf(kitConfig.getString(pathColor))));
                }
            }
            final String pathefectos = String.valueOf(path) + ".potion-effects";
            if (kitConfig.contains(pathefectos)) {
                final List<String> efectos = kitConfig.getStringList(pathefectos);
                for (int j = 0; j < efectos.size(); ++j) {
                    final String[] separados = efectos.get(j).split(";");
                    final String tipoPocion = separados[0];
                    final int amplifier = Integer.valueOf(separados[1]);
                    final int duracion = Integer.valueOf(separados[2]);
                    meta.addCustomEffect(new PotionEffect(PotionEffectType.getByName(tipoPocion), duracion, amplifier), false);
                }
            }
            crafteos.setItemMeta((ItemMeta)meta);
        }
        if (id.contains(":") && (idsplit[0].equals("383") || idsplit[0].equals("MONSTER_EGG")) && (Bukkit.getVersion().contains("1.11") || Bukkit.getVersion().contains("1.12"))) {
            final String stringDataValue = idsplit[1];
            DataValue = Integer.valueOf(stringDataValue);
            crafteos = new ItemStack(Material.valueOf("MONSTER_EGG"), pathamountInt);
            final SpawnEggMeta eggMeta = (SpawnEggMeta)crafteos.getItemMeta();
            eggMeta.setSpawnedType(EntityType.fromId(DataValue));
            crafteos.setItemMeta((ItemMeta)eggMeta);
        }
        final String colorpath = String.valueOf(path) + ".color";
        if (kitConfig.contains(colorpath)) {
            final int color = Integer.valueOf(kitConfig.getString(colorpath));
            final LeatherArmorMeta meta2 = (LeatherArmorMeta)crafteos.getItemMeta();
            meta2.setColor(Color.fromRGB(color));
            crafteos.setItemMeta((ItemMeta)meta2);
        }
        final String book_enchants = String.valueOf(path) + ".book-enchants";
        if (kitConfig.contains(book_enchants)) {
            final List<String> bookEnchantsList = kitConfig.getStringList(book_enchants);
            final EnchantmentStorageMeta meta3 = (EnchantmentStorageMeta)crafteos.getItemMeta();
            for (int k = 0; k < bookEnchantsList.size(); ++k) {
                final String[] sep = bookEnchantsList.get(k).split(";");
                final String nombre = sep[0];
                final int nivel = Integer.valueOf(sep[1]);
                meta3.addStoredEnchant(Enchantment.getByName(nombre), nivel, true);
            }
            crafteos.setItemMeta((ItemMeta)meta3);
        }
        final String book_properties = String.valueOf(path) + ".book-title";
        if (kitConfig.contains(book_properties)) {
            final BookMeta meta4 = (BookMeta)crafteos.getItemMeta();
            final String author = kitConfig.getString(String.valueOf(path) + ".book-author");
            final String title = kitConfig.getString(String.valueOf(path) + ".book-title");
            String generation = null;
            if (kitConfig.contains(String.valueOf(path) + ".book-generation")) {
                generation = kitConfig.getString(String.valueOf(path) + ".book-generation");
            }
            final List<String> pages = kitConfig.getStringList(String.valueOf(path) + ".book-pages");
            if (!Bukkit.getVersion().contains("1.12") && Utilidades.isLegacy()) {
                meta4.setPages((List)new ArrayList(pages));
            }
            else {
                final ArrayList<BaseComponent[]> pagesBaseComponent = new ArrayList<BaseComponent[]>();
                for (final String page : pages) {
                    pagesBaseComponent.add(ComponentSerializer.parse(page));
                }
                meta4.spigot().setPages((List)pagesBaseComponent);
                if (generation != null && !generation.isEmpty()) {
                    meta4.setGeneration(BookMeta.Generation.valueOf(generation));
                }
            }
            meta4.setAuthor(author);
            meta4.setTitle(title);
            crafteos.setItemMeta((ItemMeta)meta4);
        }
        final String firework_effects = String.valueOf(path) + ".firework-effects";
        if (kitConfig.contains(firework_effects)) {
            final List<String> fireworkEffectsList = kitConfig.getStringList(firework_effects);
            final FireworkMeta meta5 = (FireworkMeta)crafteos.getItemMeta();
            for (int l = 0; l < fireworkEffectsList.size(); ++l) {
                final String[] sep2 = fireworkEffectsList.get(l).split(";");
                final String type2 = sep2[0];
                final String[] colores = sep2[1].split(",");
                final List<Color> coloresList = new ArrayList<Color>();
                for (int c = 0; c < colores.length; ++c) {
                    coloresList.add(Color.fromRGB((int)Integer.valueOf(colores[c])));
                }
                final List<Color> coloresListFade = new ArrayList<Color>();
                if (!sep2[2].equals("")) {
                    final String[] coloresFade = sep2[2].split(",");
                    for (int c2 = 0; c2 < coloresFade.length; ++c2) {
                        coloresListFade.add(Color.fromRGB((int)Integer.valueOf(coloresFade[c2])));
                    }
                }
                final boolean flicker = Boolean.valueOf(sep2[3]);
                final boolean trail = Boolean.valueOf(sep2[4]);
                meta5.addEffect(FireworkEffect.builder().flicker(flicker).trail(trail).with(FireworkEffect.Type.valueOf(type2)).withColor((Iterable)coloresList).withFade((Iterable)coloresListFade).build());
            }
            final int power = Integer.valueOf(kitConfig.getString(String.valueOf(path) + ".firework-power"));
            meta5.setPower(power);
            crafteos.setItemMeta((ItemMeta)meta5);
        }
        if (kitConfig.contains(String.valueOf(path) + ".banner-pattern")) {
            boolean esBanner = false;
            boolean esEscudo = false;
            if (!Utilidades.isLegacy()) {
                if (crafteos.getType().name().contains("BANNER")) {
                    esBanner = true;
                }
                else if (crafteos.getType() == Material.SHIELD) {
                    esEscudo = true;
                }
            }
            else if (crafteos.getType() == Material.valueOf("BANNER")) {
                esBanner = true;
            }
            else if (!Bukkit.getVersion().contains("1.8") && crafteos.getType() == Material.SHIELD) {
                esEscudo = true;
            }
            if (esBanner) {
                final BannerMeta meta6 = (BannerMeta)crafteos.getItemMeta();
                final List<Pattern> patterns = new ArrayList<Pattern>();
                final String patternsPath = kitConfig.getString(String.valueOf(path) + ".banner-pattern");
                if (!patternsPath.equals("")) {
                    final String[] patternsSeparados = patternsPath.split(";");
                    for (int m = 0; m < patternsSeparados.length; ++m) {
                        final String[] lineaSep = patternsSeparados[m].split(":");
                        final String tipoB = lineaSep[1];
                        final String colorB = lineaSep[0];
                        patterns.add(new Pattern(DyeColor.valueOf(colorB), PatternType.valueOf(tipoB)));
                    }
                    meta6.setPatterns((List)patterns);
                }
                crafteos.setItemMeta((ItemMeta)meta6);
            }
            else if (esEscudo) {
                final BlockStateMeta meta7 = (BlockStateMeta)crafteos.getItemMeta();
                final Banner banner = (Banner)meta7.getBlockState();
                if (Utilidades.isLegacy()) {
                    final String mainColor = kitConfig.getString(String.valueOf(path) + ".banner-color");
                    banner.setBaseColor(DyeColor.valueOf(mainColor));
                }
                else {
                    final String mainColor = kitConfig.getString(String.valueOf(path) + ".banner-color");
                    banner.setBaseColor(Utilidades.getBannerColor(mainColor));
                }
                final String patternsPath = kitConfig.getString(String.valueOf(path) + ".banner-pattern");
                if (!patternsPath.equals("")) {
                    final String[] patternsSeparados = patternsPath.split(";");
                    for (int m = 0; m < patternsSeparados.length; ++m) {
                        final String[] lineaSep = patternsSeparados[m].split(":");
                        final String tipoB = lineaSep[1];
                        final String colorB = lineaSep[0];
                        banner.addPattern(new Pattern(DyeColor.valueOf(colorB), PatternType.valueOf(tipoB)));
                    }
                }
                banner.update();
                meta7.setBlockState((BlockState)banner);
                crafteos.setItemMeta((ItemMeta)meta7);
            }
        }
        final String unbreakablepath = String.valueOf(path) + ".unbreakable";
        final ItemMeta crafteosMeta = crafteos.getItemMeta();
        if (kitConfig.contains(String.valueOf(path) + ".name")) {
            if (placeholderAPI) {
                final String nombre = MensajesUtils.getMensajeColor(kitConfig.getString(String.valueOf(path) + ".name"));
                final String nueva2 = PlaceholderAPI.setPlaceholders(jugador, nombre).replace("%player%", jugador.getName());
                crafteosMeta.setDisplayName(nueva2);
            }
            else {
                crafteosMeta.setDisplayName(MensajesUtils.getMensajeColor(kitConfig.getString(String.valueOf(path) + ".name").replace("%player%", jugador.getName())));
            }
        }
        crafteosMeta.setLore((List)lore);
        for (int l = 0; l < enchants.size(); ++l) {
            String[] split = new String[2];
            split = enchants.get(l).split(";");
            int level = 0;
            if (split[1].contains("-")) {
                String[] corte = new String[2];
                corte = split[1].split("-");
                final int min = level = Integer.valueOf(corte[0]);
            }
            else {
                level = Integer.valueOf(split[1]);
            }
            crafteosMeta.addEnchant(Enchantment.getByName(split[0]), level, true);
        }
        for (int l = 0; l < flags.size(); ++l) {
            crafteosMeta.addItemFlags(new ItemFlag[] { ItemFlag.valueOf((String)flags.get(l)) });
        }
        if (Utilidades.isNew() && kitConfig.contains(String.valueOf(path) + ".custom_model_data")) {
            final int customModelData = Integer.valueOf(kitConfig.getString(String.valueOf(path) + ".custom_model_data"));
            crafteosMeta.setCustomModelData(Integer.valueOf(customModelData));
        }
        crafteos.setItemMeta(crafteosMeta);
        if (kitConfig.contains(unbreakablepath) && kitConfig.getString(unbreakablepath).equals("true")) {
            crafteos = Utilidades.setUnbreakable(crafteos);
        }
        if (idsplit[0].equals("PLAYER_HEAD") || id.equals("SKULL_ITEM:3")) {
            crafteos = Utilidades.setSkull(crafteos, path, kitConfig);
        }
        if (kitConfig.contains(String.valueOf(path) + ".attributes")) {
            crafteos = Utilidades.setAttributes(crafteos, kitConfig, path);
        }
        if (kitConfig.contains(String.valueOf(path) + ".nbt")) {
            crafteos = Utilidades.setNBT(crafteos, kitConfig, path);
        }
        return crafteos;
    }
    
    public static void claimKit(final Player jugador, final String kit, final PlayerKits plugin, final boolean message, final boolean ignoreValues, final boolean comprandoKit) {
        final FileConfiguration config = plugin.getConfig();
        final FileConfiguration configKits = plugin.getKits();
        final JugadorManager jManager = plugin.getJugadorManager();
        final String prefix = config.getString("Messages.prefix");
        if (!ignoreValues) {
            if (configKits.contains("Kits." + kit + ".one_time") && configKits.getString("Kits." + kit + ".one_time").equals("true") && jManager.isOneTime(jugador, kit)) {
                jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.oneTimeError")));
                errorSonido(jugador, config);
                return;
            }
            if (configKits.contains("Kits." + kit + ".permission") && !jugador.hasPermission(configKits.getString("Kits." + kit + ".permission"))) {
                jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.kitNoPermissions")));
                errorSonido(jugador, config);
                return;
            }
            if (configKits.contains("Kits." + kit + ".cooldown")) {
                final String cooldown = Utilidades.getCooldown(kit, jugador, configKits, config, jManager);
                if (!cooldown.equals("ready")) {
                    jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.cooldownError").replace("%time%", cooldown)));
                    errorSonido(jugador, config);
                    return;
                }
            }
            if (!comprandoKit && configKits.contains("Kits." + kit + ".price") && !jManager.isBuyed(jugador, kit)) {
                final double price = Double.valueOf(configKits.getString("Kits." + kit + ".price"));
                if (Bukkit.getServer().getPluginManager().getPlugin("Vault") != null) {
                    final Economy econ = plugin.getEconomy();
                    final double balance = econ.getBalance((OfflinePlayer)jugador);
                    if (balance < price) {
                        jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.noMoneyError").replace("%current_money%", new StringBuilder(String.valueOf(balance)).toString()).replace("%required_money%", new StringBuilder(String.valueOf(price)).toString())));
                        errorSonido(jugador, config);
                        return;
                    }
                    final InventarioJugador inv = plugin.getInventarioJugador(jugador.getName());
                    int pag = -1;
                    if (inv != null) {
                        pag = inv.getPagina();
                    }
                    InventarioConfirmacionDinero.crearInventario(jugador, plugin, price, kit, pag);
                    return;
                }
            }
        }
        final String version = Bukkit.getServer().getVersion();
        ItemStack[] contents = null;
        if (version.contains("1.8")) {
            contents = jugador.getInventory().getContents();
        }
        else {
            contents = jugador.getInventory().getStorageContents();
        }
        int espaciosUsados = 0;
        for (int i = 0; i < contents.length; ++i) {
            if (contents[i] != null && !contents[i].getType().equals((Object)Material.AIR)) {
                ++espaciosUsados;
            }
        }
        final PlayerInventory invJ = jugador.getInventory();
        final int espaciosLibres = 36 - espaciosUsados;
        int cantidadItems = 0;
        String itemCabeza = null;
        String itemPechera = null;
        String itemPantalones = null;
        String itemBotas = null;
        String itemOffhand = null;
        if (configKits.contains("Kits." + kit + ".Items")) {
            for (final String j : configKits.getConfigurationSection("Kits." + kit + ".Items").getKeys(false)) {
                final String name = configKits.getString("Kits." + kit + ".Items." + j + ".id");
                if (configKits.contains("Kits." + kit + ".auto_armor") && configKits.getString("Kits." + kit + ".auto_armor").equals("true")) {
                    if (name.contains("_HELMET") && itemCabeza == null && (invJ.getHelmet() == null || invJ.getHelmet().getType().equals((Object)Material.AIR))) {
                        itemCabeza = j;
                        continue;
                    }
                    if (name.contains("_CHESTPLATE") && itemPechera == null && (invJ.getChestplate() == null || invJ.getChestplate().getType().equals((Object)Material.AIR))) {
                        itemPechera = j;
                        continue;
                    }
                    if (name.contains("_LEGGINGS") && itemPantalones == null && (invJ.getLeggings() == null || invJ.getLeggings().getType().equals((Object)Material.AIR))) {
                        itemPantalones = j;
                        continue;
                    }
                    if (name.contains("_BOOTS") && itemBotas == null && (invJ.getBoots() == null || invJ.getBoots().getType().equals((Object)Material.AIR))) {
                        itemBotas = j;
                        continue;
                    }
                    if ((name.equals("SKULL_ITEM") || name.equals("PLAYER_HEAD")) && itemCabeza == null && (invJ.getHelmet() == null || invJ.getHelmet().getType().equals((Object)Material.AIR))) {
                        itemCabeza = j;
                        continue;
                    }
                    if (!version.contains("1.8") && name.equals("ELYTRA") && itemPechera == null && (invJ.getChestplate() == null || invJ.getChestplate().getType().equals((Object)Material.AIR))) {
                        itemPechera = j;
                        continue;
                    }
                }
                if (configKits.contains("Kits." + kit + ".Items." + j + ".offhand") && configKits.getString("Kits." + kit + ".Items." + j + ".offhand").equals("true") && itemOffhand == null && (invJ.getItemInOffHand() == null || invJ.getItemInOffHand().getType().equals((Object)Material.AIR))) {
                    itemOffhand = j;
                }
                else {
                    ++cantidadItems;
                }
            }
        }
        final boolean tirarItems = Boolean.valueOf(config.getString("Config.drop_items_if_full_inventory"));
        final boolean ejecutarComandosPrimero = Boolean.valueOf(config.getString("Config.commands_before_items"));
        if (espaciosLibres < cantidadItems && !tirarItems) {
            jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.noSpaceError")));
            errorSonido(jugador, config);
            return;
        }
        if (!ignoreValues) {
            if (comprandoKit && configKits.contains("Kits." + kit + ".price") && !jManager.isBuyed(jugador, kit)) {
                final double price2 = Double.valueOf(configKits.getString("Kits." + kit + ".price"));
                if (Bukkit.getServer().getPluginManager().getPlugin("Vault") != null) {
                    final Economy econ2 = plugin.getEconomy();
                    econ2.withdrawPlayer((OfflinePlayer)jugador, price2);
                }
                if (configKits.contains("Kits." + kit + ".one_time_buy") && configKits.getString("Kits." + kit + ".one_time_buy").equals("true")) {
                    jManager.setBuyed(jugador, kit);
                    return;
                }
            }
            if (configKits.contains("Kits." + kit + ".cooldown") && !jugador.isOp() && !jugador.hasPermission("playerkits.admin") && !jugador.hasPermission("playerkits.bypasscooldown")) {
                final long millis = System.currentTimeMillis();
                jManager.setCooldown(jugador, kit, millis);
            }
            if (configKits.contains("Kits." + kit + ".one_time") && configKits.getString("Kits." + kit + ".one_time").equals("true") && !jugador.isOp() && !jugador.hasPermission("playerkits.admin")) {
                jManager.setOneTime(jugador, kit);
            }
            if (!config.getString("Config.kit_claim_sound").equals("none")) {
                final String[] separados = config.getString("Config.kit_claim_sound").split(";");
                try {
                    final Sound sound = Sound.valueOf(separados[0]);
                    jugador.playSound(jugador.getLocation(), sound, (float)Float.valueOf(separados[1]), (float)Float.valueOf(separados[2]));
                }
                catch (final Exception ex) {
                    Bukkit.getConsoleSender().sendMessage(ChatColor.translateAlternateColorCodes('&', String.valueOf(PlayerKits.nombrePlugin) + "&7Sound Name: &c" + separados[0] + " &7is not valid. Change the name of the sound corresponding to your Minecraft version."));
                }
            }
        }
        if (ejecutarComandosPrimero) {
            ejecutarComandos(configKits, kit, jugador);
        }
        if (configKits.contains("Kits." + kit + ".Items")) {
            for (final String k : configKits.getConfigurationSection("Kits." + kit + ".Items").getKeys(false)) {
                final String path = "Kits." + kit + ".Items." + k;
                final ItemStack item = getItem(configKits, path, config, jugador);
                if (itemCabeza != null && k.equals(itemCabeza)) {
                    invJ.setHelmet(item);
                }
                else if (itemPechera != null && k.equals(itemPechera)) {
                    invJ.setChestplate(item);
                }
                else if (itemPantalones != null && k.equals(itemPantalones)) {
                    invJ.setLeggings(item);
                }
                else if (itemBotas != null && k.equals(itemBotas)) {
                    invJ.setBoots(item);
                }
                else if (itemOffhand != null && k.equals(itemOffhand)) {
                    invJ.setItemInOffHand(item);
                }
                else if (tirarItems && jugador.getInventory().firstEmpty() == -1) {
                    jugador.getWorld().dropItemNaturally(jugador.getLocation(), item);
                }
                else {
                    jugador.getInventory().addItem(new ItemStack[] { item });
                }
            }
        }
        if (!ejecutarComandosPrimero) {
            ejecutarComandos(configKits, kit, jugador);
        }
        if (message) {
            final String kitReceived = config.getString("Messages.kitReceived").replace("%name%", kit);
            if (!kitReceived.equals("") && !kitReceived.isEmpty()) {
                jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + kitReceived));
            }
        }
        if (config.getString("Config.close_inventory_on_claim").equals("true")) {
            jugador.closeInventory();
        }
    }
    
    public static void errorSonido(final Player jugador, final FileConfiguration config) {
        if (config.getString("Config.kit_error_sound").equals("none")) {
            return;
        }
        final String[] separados = config.getString("Config.kit_error_sound").split(";");
        try {
            final Sound sound = Sound.valueOf(separados[0]);
            jugador.playSound(jugador.getLocation(), sound, (float)Float.valueOf(separados[1]), (float)Float.valueOf(separados[2]));
        }
        catch (final Exception ex) {
            Bukkit.getConsoleSender().sendMessage(ChatColor.translateAlternateColorCodes('&', String.valueOf(PlayerKits.nombrePlugin) + "&7Sound Name: &c" + separados[0] + " &7is not valid. Change the name of the sound corresponding to your Minecraft version."));
        }
    }
    
    public static boolean getArmadura(final ItemStack item) {
        final String name = item.getType().name();
        return name.contains("_HELMET") || name.contains("_CHESTPLATE") || name.contains("_LEGGINGS") || name.contains("_BOOTS");
    }
    
    public static void ejecutarComandos(final FileConfiguration configKits, final String kit, final Player jugador) {
        if (configKits.contains("Kits." + kit + ".Commands")) {
            final List<String> comandos = configKits.getStringList("Kits." + kit + ".Commands");
            final CommandSender consola = (CommandSender)Bukkit.getServer().getConsoleSender();
            for (int i = 0; i < comandos.size(); ++i) {
                if (comandos.get(i).startsWith("msg %player% ")) {
                    final String mensaje = comandos.get(i).replace("msg %player% ", "");
                    jugador.sendMessage(MensajesUtils.getMensajeColor(mensaje));
                }
                else {
                    final String comandoAEnviar = comandos.get(i).replace("%player%", jugador.getName());
                    Bukkit.dispatchCommand(consola, comandoAEnviar);
                }
            }
        }
    }
}
