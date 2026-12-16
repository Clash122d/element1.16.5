// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.otros;

import pk.ajneb97.versiones.V1_8_R1;
import pk.ajneb97.versiones.V1_8_R2;
import pk.ajneb97.versiones.V1_8_R3;
import pk.ajneb97.versiones.V1_9_R1;
import pk.ajneb97.versiones.V1_9_R2;
import pk.ajneb97.versiones.V1_10;
import pk.ajneb97.versiones.V1_11;
import pk.ajneb97.versiones.V1_12;
import pk.ajneb97.versiones.V1_13;
import pk.ajneb97.versiones.V1_13_R2;
import pk.ajneb97.versiones.V1_14;
import pk.ajneb97.versiones.V1_15;
import pk.ajneb97.versiones.V1_16;
import pk.ajneb97.versiones.V1_16_R2;
import pk.ajneb97.versiones.V1_16_R3;
import pk.ajneb97.versiones.V1_17;
import pk.ajneb97.versiones.V1_18_R1;
import pk.ajneb97.versiones.V1_18_R2;
import pk.ajneb97.versiones.V1_19_R1;
import pk.ajneb97.versiones.V1_19_R2;
import org.bukkit.DyeColor;
import java.util.Iterator;
import java.util.ArrayList;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.Color;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.ItemFlag;
import java.util.List;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import pk.ajneb97.managers.JugadorManager;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;

public class Utilidades
{
    public static boolean isLegacy() {
        return !Bukkit.getVersion().contains("1.13") && !Bukkit.getVersion().contains("1.14") && !Bukkit.getVersion().contains("1.15") && !Bukkit.getVersion().contains("1.16") && !Bukkit.getVersion().contains("1.17") && !Bukkit.getVersion().contains("1.18") && !Bukkit.getVersion().contains("1.19");
    }
    
    public static boolean isNew() {
        return Bukkit.getVersion().contains("1.16") || Bukkit.getVersion().contains("1.17") || Bukkit.getVersion().contains("1.18") || Bukkit.getVersion().contains("1.19");
    }
    
    public static String getCooldown(final String kit, final Player jugador, final FileConfiguration kitConfig, final FileConfiguration config, final JugadorManager jManager) {
        final long timecooldown = jManager.getCooldown(jugador, kit);
        final long millis = System.currentTimeMillis();
        if (!kitConfig.contains("Kits." + kit + ".cooldown")) {
            return "no_existe";
        }
        final String cooldownconfig = kitConfig.getString("Kits." + kit + ".cooldown");
        final long cooldown = Long.valueOf(cooldownconfig);
        final long cooldownmil = cooldown * 1000L;
        final long espera = millis - timecooldown;
        final long esperaDiv = espera / 1000L;
        long esperatotalseg = cooldown - esperaDiv;
        long esperatotalmin = esperatotalseg / 60L;
        long esperatotalhour = esperatotalmin / 60L;
        final long esperatotalday = esperatotalhour / 24L;
        if (timecooldown + cooldownmil > millis && timecooldown != 0L) {
            if (esperatotalseg > 59L) {
                esperatotalseg -= 60L * esperatotalmin;
            }
            String time = String.valueOf(esperatotalseg) + config.getString("Messages.seconds");
            if (esperatotalmin > 59L) {
                esperatotalmin -= 60L * esperatotalhour;
            }
            if (esperatotalmin > 0L) {
                time = String.valueOf(esperatotalmin) + config.getString("Messages.minutes") + " " + time;
            }
            if (esperatotalhour > 24L) {
                esperatotalhour -= 24L * esperatotalday;
            }
            if (esperatotalhour > 0L) {
                time = String.valueOf(esperatotalhour) + config.getString("Messages.hours") + " " + time;
            }
            if (esperatotalday > 0L) {
                time = String.valueOf(esperatotalday) + config.getString("Messages.days") + " " + time;
            }
            return time;
        }
        return "ready";
    }
    
    public static ItemStack getItem(final String id, final int amount, final String skulldata) {
        String[] idsplit = new String[2];
        int DataValue = 0;
        ItemStack stack = null;
        if (id.contains(":")) {
            idsplit = id.split(":");
            final String stringDataValue = idsplit[1];
            DataValue = Integer.valueOf(stringDataValue);
            final Material mat = Material.getMaterial(idsplit[0].toUpperCase());
            stack = new ItemStack(mat, amount, (short)DataValue);
        }
        else {
            final Material mat2 = Material.getMaterial(id.toUpperCase());
            stack = new ItemStack(mat2, amount);
        }
        if (!skulldata.isEmpty()) {
            final String[] sep = skulldata.split(";");
            stack = setSkull(stack, sep[0], sep[1]);
        }
        return stack;
    }
    
    public static ItemStack getDisplayItem(final FileConfiguration kits, final String path) {
        ItemStack item = getItem(kits.getString(String.valueOf(path) + ".display_item"), 1, "");
        ItemMeta meta = item.getItemMeta();
        if (kits.contains(String.valueOf(path) + ".display_name")) {
            meta.setDisplayName(MensajesUtils.getMensajeColor(kits.getString(String.valueOf(path) + ".display_name")));
        }
        if (kits.contains(String.valueOf(path) + ".display_lore")) {
            final List<String> lore = kits.getStringList(String.valueOf(path) + ".display_lore");
            for (int i = 0; i < lore.size(); ++i) {
                lore.set(i, MensajesUtils.getMensajeColor(lore.get(i)));
            }
            meta.setLore((List)lore);
        }
        meta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS });
        item.setItemMeta(meta);
        if (kits.contains(String.valueOf(path) + ".display_item_leathercolor")) {
            final LeatherArmorMeta meta2 = (LeatherArmorMeta)meta;
            final int color = Integer.valueOf(kits.getString(String.valueOf(path) + ".display_item_leathercolor"));
            meta2.setColor(Color.fromRGB(color));
            item.setItemMeta((ItemMeta)meta2);
        }
        if (kits.contains(String.valueOf(path) + ".display_item_custom_model_data")) {
            final int customModelData = kits.getInt(String.valueOf(path) + ".display_item_custom_model_data");
            meta = item.getItemMeta();
            meta.setCustomModelData(Integer.valueOf(customModelData));
            item.setItemMeta(meta);
        }
        item = setUnbreakable(item);
        if (kits.contains(String.valueOf(path) + ".display_item_skulldata")) {
            final String[] skulldata = kits.getString(String.valueOf(path) + ".display_item_skulldata").split(";");
            item = setSkull(item, skulldata[0], skulldata[1]);
        }
        return item;
    }
    
    public static int getSlotDisponible(final FileConfiguration kitConfig, final FileConfiguration config) {
        final ArrayList<Integer> slotsOcupados = new ArrayList<Integer>();
        if (kitConfig.contains("Kits")) {
            for (final String path : kitConfig.getConfigurationSection("Kits").getKeys(false)) {
                if (kitConfig.contains("Kits." + path + ".slot")) {
                    final int slotOcupado = Integer.valueOf(kitConfig.getString("Kits." + path + ".slot"));
                    slotsOcupados.add(slotOcupado);
                }
            }
        }
        if (config.contains("Config.Inventory")) {
            for (final String key : config.getConfigurationSection("Config.Inventory").getKeys(false)) {
                final int slotOcupado = Integer.valueOf(key);
                slotsOcupados.add(slotOcupado);
            }
        }
        for (int slotsMaximos = Integer.valueOf(config.getString("Config.inventorySize")), i = 0; i < slotsMaximos; ++i) {
            if (!slotsOcupados.contains(i)) {
                return i;
            }
        }
        return -1;
    }
    
    public static DyeColor getBannerColor(final String mainColor) {
        final String fixed = mainColor.replace("_BANNER", "");
        return DyeColor.valueOf(fixed);
    }
    
    public static void guardarSkullDisplay(final ItemStack item, final FileConfiguration config, final String path) {
        final String packageName = Bukkit.getServer().getClass().getPackage().getName();
        if (packageName.contains("1_19_R2")) {
            final V1_19_R2 u = new V1_19_R2();
            u.guardarSkullDisplay(item, path, config);
        }
        else if (packageName.contains("1_19_R1")) {
            final V1_19_R1 u2 = new V1_19_R1();
            u2.guardarSkullDisplay(item, path, config);
        }
        else if (packageName.contains("1_18_R2")) {
            final V1_18_R2 u3 = new V1_18_R2();
            u3.guardarSkullDisplay(item, path, config);
        }
        else if (packageName.contains("1_18_R1")) {
            final V1_18_R1 u4 = new V1_18_R1();
            u4.guardarSkullDisplay(item, path, config);
        }
        else if (packageName.contains("1_17_R1")) {
            final V1_17 u5 = new V1_17();
            u5.guardarSkullDisplay(item, path, config);
        }
        else if (packageName.contains("1_16_R3")) {
            final V1_16_R3 u6 = new V1_16_R3();
            u6.guardarSkullDisplay(item, path, config);
        }
        else if (packageName.contains("1_16_R2")) {
            final V1_16_R2 u7 = new V1_16_R2();
            u7.guardarSkullDisplay(item, path, config);
        }
        else if (packageName.contains("1_16_R1")) {
            final V1_16 u8 = new V1_16();
            u8.guardarSkullDisplay(item, path, config);
        }
        else if (packageName.contains("1_15_R1")) {
            final V1_15 u9 = new V1_15();
            u9.guardarSkullDisplay(item, path, config);
        }
        else if (packageName.contains("1_14_R1")) {
            final V1_14 u10 = new V1_14();
            u10.guardarSkullDisplay(item, path, config);
        }
        else if (packageName.contains("1_13_R2")) {
            final V1_13_R2 u11 = new V1_13_R2();
            u11.guardarSkullDisplay(item, path, config);
        }
        else if (packageName.contains("1_13_R1")) {
            final V1_13 u12 = new V1_13();
            u12.guardarSkullDisplay(item, path, config);
        }
        else if (packageName.contains("1_12_R1")) {
            final V1_12 u13 = new V1_12();
            u13.guardarSkullDisplay(item, path, config);
        }
        else if (packageName.contains("1_11_R1")) {
            final V1_11 u14 = new V1_11();
            u14.guardarSkullDisplay(item, path, config);
        }
        else if (packageName.contains("1_10_R1")) {
            final V1_10 u15 = new V1_10();
            u15.guardarSkullDisplay(item, path, config);
        }
        else if (packageName.contains("1_9_R2")) {
            final V1_9_R2 u16 = new V1_9_R2();
            u16.guardarSkullDisplay(item, path, config);
        }
        else if (packageName.contains("1_9_R1")) {
            final V1_9_R1 u17 = new V1_9_R1();
            u17.guardarSkullDisplay(item, path, config);
        }
        else if (packageName.contains("1_8_R3")) {
            final V1_8_R3 u18 = new V1_8_R3();
            u18.guardarSkullDisplay(item, path, config);
        }
        else if (packageName.contains("1_8_R2")) {
            final V1_8_R2 u19 = new V1_8_R2();
            u19.guardarSkullDisplay(item, path, config);
        }
        else if (packageName.contains("1_8_R1")) {
            final V1_8_R1 u20 = new V1_8_R1();
            u20.guardarSkullDisplay(item, path, config);
        }
    }
    
    public static void guardarSkull(final ItemStack item, final FileConfiguration config, final String path, final String nombreJugador) {
        final String packageName = Bukkit.getServer().getClass().getPackage().getName();
        if (packageName.contains("1_19_R2")) {
            final V1_19_R2 u = new V1_19_R2();
            u.guardarSkull(item, path, config, nombreJugador);
        }
        else if (packageName.contains("1_19_R1")) {
            final V1_19_R1 u2 = new V1_19_R1();
            u2.guardarSkull(item, path, config, nombreJugador);
        }
        else if (packageName.contains("1_18_R2")) {
            final V1_18_R2 u3 = new V1_18_R2();
            u3.guardarSkull(item, path, config, nombreJugador);
        }
        else if (packageName.contains("1_18_R1")) {
            final V1_18_R1 u4 = new V1_18_R1();
            u4.guardarSkull(item, path, config, nombreJugador);
        }
        else if (packageName.contains("1_17_R1")) {
            final V1_17 u5 = new V1_17();
            u5.guardarSkull(item, path, config, nombreJugador);
        }
        else if (packageName.contains("1_16_R3")) {
            final V1_16_R3 u6 = new V1_16_R3();
            u6.guardarSkull(item, path, config, nombreJugador);
        }
        else if (packageName.contains("1_16_R2")) {
            final V1_16_R2 u7 = new V1_16_R2();
            u7.guardarSkull(item, path, config, nombreJugador);
        }
        else if (packageName.contains("1_16_R1")) {
            final V1_16 u8 = new V1_16();
            u8.guardarSkull(item, path, config, nombreJugador);
        }
        else if (packageName.contains("1_15_R1")) {
            final V1_15 u9 = new V1_15();
            u9.guardarSkull(item, path, config, nombreJugador);
        }
        else if (packageName.contains("1_14_R1")) {
            final V1_14 u10 = new V1_14();
            u10.guardarSkull(item, path, config, nombreJugador);
        }
        else if (packageName.contains("1_13_R2")) {
            final V1_13_R2 u11 = new V1_13_R2();
            u11.guardarSkull(item, path, config, nombreJugador);
        }
        else if (packageName.contains("1_13_R1")) {
            final V1_13 u12 = new V1_13();
            u12.guardarSkull(item, path, config, nombreJugador);
        }
        else if (packageName.contains("1_12_R1")) {
            final V1_12 u13 = new V1_12();
            u13.guardarSkull(item, path, config, nombreJugador);
        }
        else if (packageName.contains("1_11_R1")) {
            final V1_11 u14 = new V1_11();
            u14.guardarSkull(item, path, config, nombreJugador);
        }
        else if (packageName.contains("1_10_R1")) {
            final V1_10 u15 = new V1_10();
            u15.guardarSkull(item, path, config, nombreJugador);
        }
        else if (packageName.contains("1_9_R2")) {
            final V1_9_R2 u16 = new V1_9_R2();
            u16.guardarSkull(item, path, config, nombreJugador);
        }
        else if (packageName.contains("1_9_R1")) {
            final V1_9_R1 u17 = new V1_9_R1();
            u17.guardarSkull(item, path, config, nombreJugador);
        }
        else if (packageName.contains("1_8_R3")) {
            final V1_8_R3 u18 = new V1_8_R3();
            u18.guardarSkull(item, path, config, nombreJugador);
        }
        else if (packageName.contains("1_8_R2")) {
            final V1_8_R2 u19 = new V1_8_R2();
            u19.guardarSkull(item, path, config, nombreJugador);
        }
        else if (packageName.contains("1_8_R1")) {
            final V1_8_R1 u20 = new V1_8_R1();
            u20.guardarSkull(item, path, config, nombreJugador);
        }
    }
    
    public static void guardarAttributes(final ItemStack item, final FileConfiguration config, final String path) {
        final String packageName = Bukkit.getServer().getClass().getPackage().getName();
        if (packageName.contains("1_19_R2")) {
            final V1_19_R2 u = new V1_19_R2();
            u.guardarAttributes(item, path, config);
        }
        else if (packageName.contains("1_19_R1")) {
            final V1_19_R1 u2 = new V1_19_R1();
            u2.guardarAttributes(item, path, config);
        }
        else if (packageName.contains("1_18_R2")) {
            final V1_18_R2 u3 = new V1_18_R2();
            u3.guardarAttributes(item, path, config);
        }
        else if (packageName.contains("1_18_R1")) {
            final V1_18_R1 u4 = new V1_18_R1();
            u4.guardarAttributes(item, path, config);
        }
        else if (packageName.contains("1_17_R1")) {
            final V1_17 u5 = new V1_17();
            u5.guardarAttributes(item, path, config);
        }
        else if (packageName.contains("1_16_R3")) {
            final V1_16_R3 u6 = new V1_16_R3();
            u6.guardarAttributes(item, path, config);
        }
        else if (packageName.contains("1_16_R2")) {
            final V1_16_R2 u7 = new V1_16_R2();
            u7.guardarAttributes(item, path, config);
        }
        else if (packageName.contains("1_16_R1")) {
            final V1_16 u8 = new V1_16();
            u8.guardarAttributes(item, path, config);
        }
        else if (packageName.contains("1_15_R1")) {
            final V1_15 u9 = new V1_15();
            u9.guardarAttributes(item, path, config);
        }
        else if (packageName.contains("1_14_R1")) {
            final V1_14 u10 = new V1_14();
            u10.guardarAttributes(item, path, config);
        }
        else if (packageName.contains("1_13_R2")) {
            final V1_13_R2 u11 = new V1_13_R2();
            u11.guardarAttributes(item, path, config);
        }
        else if (packageName.contains("1_13_R1")) {
            final V1_13 u12 = new V1_13();
            u12.guardarAttributes(item, path, config);
        }
        else if (packageName.contains("1_12_R1")) {
            final V1_12 u13 = new V1_12();
            u13.guardarAttributes(item, path, config);
        }
        else if (packageName.contains("1_11_R1")) {
            final V1_11 u14 = new V1_11();
            u14.guardarAttributes(item, path, config);
        }
        else if (packageName.contains("1_10_R1")) {
            final V1_10 u15 = new V1_10();
            u15.guardarAttributes(item, path, config);
        }
        else if (packageName.contains("1_9_R2")) {
            final V1_9_R2 u16 = new V1_9_R2();
            u16.guardarAttributes(item, path, config);
        }
        else if (packageName.contains("1_9_R1")) {
            final V1_9_R1 u17 = new V1_9_R1();
            u17.guardarAttributes(item, path, config);
        }
        else if (packageName.contains("1_8_R3")) {
            final V1_8_R3 u18 = new V1_8_R3();
            u18.guardarAttributes(item, path, config);
        }
        else if (packageName.contains("1_8_R2")) {
            final V1_8_R2 u19 = new V1_8_R2();
            u19.guardarAttributes(item, path, config);
        }
        else if (packageName.contains("1_8_R1")) {
            final V1_8_R1 u20 = new V1_8_R1();
            u20.guardarAttributes(item, path, config);
        }
    }
    
    public static void guardarNBT(final ItemStack item, final FileConfiguration config, final String path) {
        final String packageName = Bukkit.getServer().getClass().getPackage().getName();
        if (packageName.contains("1_19_R2")) {
            final V1_19_R2 u = new V1_19_R2();
            u.guardarNBT(item, path, config);
        }
        else if (packageName.contains("1_19_R1")) {
            final V1_19_R1 u2 = new V1_19_R1();
            u2.guardarNBT(item, path, config);
        }
        else if (packageName.contains("1_18_R2")) {
            final V1_18_R2 u3 = new V1_18_R2();
            u3.guardarNBT(item, path, config);
        }
        else if (packageName.contains("1_18_R1")) {
            final V1_18_R1 u4 = new V1_18_R1();
            u4.guardarNBT(item, path, config);
        }
        else if (packageName.contains("1_17_R1")) {
            final V1_17 u5 = new V1_17();
            u5.guardarNBT(item, path, config);
        }
        else if (packageName.contains("1_16_R3")) {
            final V1_16_R3 u6 = new V1_16_R3();
            u6.guardarNBT(item, path, config);
        }
        else if (packageName.contains("1_16_R2")) {
            final V1_16_R2 u7 = new V1_16_R2();
            u7.guardarNBT(item, path, config);
        }
        else if (packageName.contains("1_16_R1")) {
            final V1_16 u8 = new V1_16();
            u8.guardarNBT(item, path, config);
        }
        else if (packageName.contains("1_15_R1")) {
            final V1_15 u9 = new V1_15();
            u9.guardarNBT(item, path, config);
        }
        else if (packageName.contains("1_14_R1")) {
            final V1_14 u10 = new V1_14();
            u10.guardarNBT(item, path, config);
        }
        else if (packageName.contains("1_13_R2")) {
            final V1_13_R2 u11 = new V1_13_R2();
            u11.guardarNBT(item, path, config);
        }
        else if (packageName.contains("1_13_R1")) {
            final V1_13 u12 = new V1_13();
            u12.guardarNBT(item, path, config);
        }
        else if (packageName.contains("1_12_R1")) {
            final V1_12 u13 = new V1_12();
            u13.guardarNBT(item, path, config);
        }
        else if (packageName.contains("1_11_R1")) {
            final V1_11 u14 = new V1_11();
            u14.guardarNBT(item, path, config);
        }
        else if (packageName.contains("1_10_R1")) {
            final V1_10 u15 = new V1_10();
            u15.guardarNBT(item, path, config);
        }
        else if (packageName.contains("1_9_R2")) {
            final V1_9_R2 u16 = new V1_9_R2();
            u16.guardarNBT(item, path, config);
        }
        else if (packageName.contains("1_9_R1")) {
            final V1_9_R1 u17 = new V1_9_R1();
            u17.guardarNBT(item, path, config);
        }
        else if (packageName.contains("1_8_R3")) {
            final V1_8_R3 u18 = new V1_8_R3();
            u18.guardarNBT(item, path, config);
        }
        else if (packageName.contains("1_8_R2")) {
            final V1_8_R2 u19 = new V1_8_R2();
            u19.guardarNBT(item, path, config);
        }
        else if (packageName.contains("1_8_R1")) {
            final V1_8_R1 u20 = new V1_8_R1();
            u20.guardarNBT(item, path, config);
        }
    }
    
    public static ItemStack setUnbreakable(final ItemStack item) {
        final String packageName = Bukkit.getServer().getClass().getPackage().getName();
        if (packageName.contains("1_19_R2")) {
            final V1_19_R2 u = new V1_19_R2();
            final ItemStack stack = u.setUnbreakable(item);
            return stack;
        }
        if (packageName.contains("1_19_R1")) {
            final V1_19_R1 u2 = new V1_19_R1();
            final ItemStack stack = u2.setUnbreakable(item);
            return stack;
        }
        if (packageName.contains("1_18_R2")) {
            final V1_18_R2 u3 = new V1_18_R2();
            final ItemStack stack = u3.setUnbreakable(item);
            return stack;
        }
        if (packageName.contains("1_18_R1")) {
            final V1_18_R1 u4 = new V1_18_R1();
            final ItemStack stack = u4.setUnbreakable(item);
            return stack;
        }
        if (packageName.contains("1_17_R1")) {
            final V1_17 u5 = new V1_17();
            final ItemStack stack = u5.setUnbreakable(item);
            return stack;
        }
        if (packageName.contains("1_16_R3")) {
            final V1_16_R3 u6 = new V1_16_R3();
            final ItemStack stack = u6.setUnbreakable(item);
            return stack;
        }
        if (packageName.contains("1_16_R2")) {
            final V1_16_R2 u7 = new V1_16_R2();
            final ItemStack stack = u7.setUnbreakable(item);
            return stack;
        }
        if (packageName.contains("1_16_R1")) {
            final V1_16 u8 = new V1_16();
            final ItemStack stack = u8.setUnbreakable(item);
            return stack;
        }
        if (packageName.contains("1_15_R1")) {
            final V1_15 u9 = new V1_15();
            final ItemStack stack = u9.setUnbreakable(item);
            return stack;
        }
        if (packageName.contains("1_14_R1")) {
            final V1_14 u10 = new V1_14();
            final ItemStack stack = u10.setUnbreakable(item);
            return stack;
        }
        if (packageName.contains("1_13_R2")) {
            final V1_13_R2 u11 = new V1_13_R2();
            final ItemStack stack = u11.setUnbreakable(item);
            return stack;
        }
        if (packageName.contains("1_13_R1")) {
            final V1_13 u12 = new V1_13();
            final ItemStack stack = u12.setUnbreakable(item);
            return stack;
        }
        if (packageName.contains("1_12_R1")) {
            final V1_12 u13 = new V1_12();
            final ItemStack stack = u13.setUnbreakable(item);
            return stack;
        }
        if (packageName.contains("1_11_R1")) {
            final V1_11 u14 = new V1_11();
            final ItemStack stack = u14.setUnbreakable(item);
            return stack;
        }
        if (packageName.contains("1_10_R1")) {
            final V1_10 u15 = new V1_10();
            final ItemStack stack = u15.setUnbreakable(item);
            return stack;
        }
        if (packageName.contains("1_9_R2")) {
            final V1_9_R2 u16 = new V1_9_R2();
            final ItemStack stack = u16.setUnbreakable(item);
            return stack;
        }
        if (packageName.contains("1_9_R1")) {
            final V1_9_R1 u17 = new V1_9_R1();
            final ItemStack stack = u17.setUnbreakable(item);
            return stack;
        }
        if (packageName.contains("1_8_R3")) {
            final V1_8_R3 u18 = new V1_8_R3();
            final ItemStack stack = u18.setUnbreakable(item);
            return stack;
        }
        if (packageName.contains("1_8_R2")) {
            final V1_8_R2 u19 = new V1_8_R2();
            final ItemStack stack = u19.setUnbreakable(item);
            return stack;
        }
        if (packageName.contains("1_8_R1")) {
            final V1_8_R1 u20 = new V1_8_R1();
            final ItemStack stack = u20.setUnbreakable(item);
            return stack;
        }
        return item;
    }
    
    public static boolean getUnbreakable(final ItemStack item) {
        final String packageName = Bukkit.getServer().getClass().getPackage().getName();
        if (packageName.contains("1_19_R2")) {
            final V1_19_R2 u = new V1_19_R2();
            final boolean bol = u.getUnbreakable(item);
            return bol;
        }
        if (packageName.contains("1_19_R1")) {
            final V1_19_R1 u2 = new V1_19_R1();
            final boolean bol = u2.getUnbreakable(item);
            return bol;
        }
        if (packageName.contains("1_18_R2")) {
            final V1_18_R2 u3 = new V1_18_R2();
            final boolean bol = u3.getUnbreakable(item);
            return bol;
        }
        if (packageName.contains("1_18_R1")) {
            final V1_18_R1 u4 = new V1_18_R1();
            final boolean bol = u4.getUnbreakable(item);
            return bol;
        }
        if (packageName.contains("1_17_R1")) {
            final V1_17 u5 = new V1_17();
            final boolean bol = u5.getUnbreakable(item);
            return bol;
        }
        if (packageName.contains("1_16_R3")) {
            final V1_16_R3 u6 = new V1_16_R3();
            final boolean bol = u6.getUnbreakable(item);
            return bol;
        }
        if (packageName.contains("1_16_R2")) {
            final V1_16_R2 u7 = new V1_16_R2();
            final boolean bol = u7.getUnbreakable(item);
            return bol;
        }
        if (packageName.contains("1_16_R1")) {
            final V1_16 u8 = new V1_16();
            final boolean bol = u8.getUnbreakable(item);
            return bol;
        }
        if (packageName.contains("1_15_R1")) {
            final V1_15 u9 = new V1_15();
            final boolean bol = u9.getUnbreakable(item);
            return bol;
        }
        if (packageName.contains("1_14_R1")) {
            final V1_14 u10 = new V1_14();
            final boolean bol = u10.getUnbreakable(item);
            return bol;
        }
        if (packageName.contains("1_13_R2")) {
            final V1_13_R2 u11 = new V1_13_R2();
            final boolean bol = u11.getUnbreakable(item);
            return bol;
        }
        if (packageName.contains("1_13_R1")) {
            final V1_13 u12 = new V1_13();
            final boolean bol = u12.getUnbreakable(item);
            return bol;
        }
        if (packageName.contains("1_12_R1")) {
            final V1_12 u13 = new V1_12();
            final boolean bol = u13.getUnbreakable(item);
            return bol;
        }
        if (packageName.contains("1_11_R1")) {
            final V1_11 u14 = new V1_11();
            final boolean bol = u14.getUnbreakable(item);
            return bol;
        }
        if (packageName.contains("1_10_R1")) {
            final V1_10 u15 = new V1_10();
            final boolean bol = u15.getUnbreakable(item);
            return bol;
        }
        if (packageName.contains("1_9_R2")) {
            final V1_9_R2 u16 = new V1_9_R2();
            final boolean bol = u16.getUnbreakable(item);
            return bol;
        }
        if (packageName.contains("1_9_R1")) {
            final V1_9_R1 u17 = new V1_9_R1();
            final boolean bol = u17.getUnbreakable(item);
            return bol;
        }
        if (packageName.contains("1_8_R3")) {
            final V1_8_R3 u18 = new V1_8_R3();
            final boolean bol = u18.getUnbreakable(item);
            return bol;
        }
        if (packageName.contains("1_8_R2")) {
            final V1_8_R2 u19 = new V1_8_R2();
            final boolean bol = u19.getUnbreakable(item);
            return bol;
        }
        if (packageName.contains("1_8_R1")) {
            final V1_8_R1 u20 = new V1_8_R1();
            final boolean bol = u20.getUnbreakable(item);
            return bol;
        }
        return false;
    }
    
    public static ItemStack setSkull(final ItemStack crafteos, final String path, final FileConfiguration config) {
        final String packageName = Bukkit.getServer().getClass().getPackage().getName();
        if (packageName.contains("1_19_R2")) {
            final V1_19_R2 u = new V1_19_R2();
            final ItemStack stack = u.setSkull(crafteos, path, config);
            return stack;
        }
        if (packageName.contains("1_19_R1")) {
            final V1_19_R1 u2 = new V1_19_R1();
            final ItemStack stack = u2.setSkull(crafteos, path, config);
            return stack;
        }
        if (packageName.contains("1_18_R2")) {
            final V1_18_R2 u3 = new V1_18_R2();
            final ItemStack stack = u3.setSkull(crafteos, path, config);
            return stack;
        }
        if (packageName.contains("1_18_R1")) {
            final V1_18_R1 u4 = new V1_18_R1();
            final ItemStack stack = u4.setSkull(crafteos, path, config);
            return stack;
        }
        if (packageName.contains("1_17_R1")) {
            final V1_17 u5 = new V1_17();
            final ItemStack stack = u5.setSkull(crafteos, path, config);
            return stack;
        }
        if (packageName.contains("1_16_R3")) {
            final V1_16_R3 u6 = new V1_16_R3();
            final ItemStack stack = u6.setSkull(crafteos, path, config);
            return stack;
        }
        if (packageName.contains("1_16_R2")) {
            final V1_16_R2 u7 = new V1_16_R2();
            final ItemStack stack = u7.setSkull(crafteos, path, config);
            return stack;
        }
        if (packageName.contains("1_16_R1")) {
            final V1_16 u8 = new V1_16();
            final ItemStack stack = u8.setSkull(crafteos, path, config);
            return stack;
        }
        if (packageName.contains("1_15_R1")) {
            final V1_15 u9 = new V1_15();
            final ItemStack stack = u9.setSkull(crafteos, path, config);
            return stack;
        }
        if (packageName.contains("1_14_R1")) {
            final V1_14 u10 = new V1_14();
            final ItemStack stack = u10.setSkull(crafteos, path, config);
            return stack;
        }
        if (packageName.contains("1_13_R2")) {
            final V1_13_R2 u11 = new V1_13_R2();
            final ItemStack stack = u11.setSkull(crafteos, path, config);
            return stack;
        }
        if (packageName.contains("1_13_R1")) {
            final V1_13 u12 = new V1_13();
            final ItemStack stack = u12.setSkull(crafteos, path, config);
            return stack;
        }
        if (packageName.contains("1_12_R1")) {
            final V1_12 u13 = new V1_12();
            final ItemStack stack = u13.setSkull(crafteos, path, config);
            return stack;
        }
        if (packageName.contains("1_11_R1")) {
            final V1_11 u14 = new V1_11();
            final ItemStack stack = u14.setSkull(crafteos, path, config);
            return stack;
        }
        if (packageName.contains("1_10_R1")) {
            final V1_10 u15 = new V1_10();
            final ItemStack stack = u15.setSkull(crafteos, path, config);
            return stack;
        }
        if (packageName.contains("1_9_R2")) {
            final V1_9_R2 u16 = new V1_9_R2();
            final ItemStack stack = u16.setSkull(crafteos, path, config);
            return stack;
        }
        if (packageName.contains("1_9_R1")) {
            final V1_9_R1 u17 = new V1_9_R1();
            final ItemStack stack = u17.setSkull(crafteos, path, config);
            return stack;
        }
        if (packageName.contains("1_8_R3")) {
            final V1_8_R3 u18 = new V1_8_R3();
            final ItemStack stack = u18.setSkull(crafteos, path, config);
            return stack;
        }
        if (packageName.contains("1_8_R2")) {
            final V1_8_R2 u19 = new V1_8_R2();
            final ItemStack stack = u19.setSkull(crafteos, path, config);
            return stack;
        }
        if (packageName.contains("1_8_R1")) {
            final V1_8_R1 u20 = new V1_8_R1();
            final ItemStack stack = u20.setSkull(crafteos, path, config);
            return stack;
        }
        return null;
    }
    
    public static ItemStack setNBT(final ItemStack item, final FileConfiguration config, final String key) {
        final String packageName = Bukkit.getServer().getClass().getPackage().getName();
        if (packageName.contains("1_19_R2")) {
            final V1_19_R2 u = new V1_19_R2();
            final ItemStack stack = u.setNBT(item, key, config);
            return stack;
        }
        if (packageName.contains("1_19_R1")) {
            final V1_19_R1 u2 = new V1_19_R1();
            final ItemStack stack = u2.setNBT(item, key, config);
            return stack;
        }
        if (packageName.contains("1_18_R2")) {
            final V1_18_R2 u3 = new V1_18_R2();
            final ItemStack stack = u3.setNBT(item, key, config);
            return stack;
        }
        if (packageName.contains("1_18_R1")) {
            final V1_18_R1 u4 = new V1_18_R1();
            final ItemStack stack = u4.setNBT(item, key, config);
            return stack;
        }
        if (packageName.contains("1_17_R1")) {
            final V1_17 u5 = new V1_17();
            final ItemStack stack = u5.setNBT(item, key, config);
            return stack;
        }
        if (packageName.contains("1_16_R3")) {
            final V1_16_R3 u6 = new V1_16_R3();
            final ItemStack stack = u6.setNBT(item, key, config);
            return stack;
        }
        if (packageName.contains("1_16_R2")) {
            final V1_16_R2 u7 = new V1_16_R2();
            final ItemStack stack = u7.setNBT(item, key, config);
            return stack;
        }
        if (packageName.contains("1_16_R1")) {
            final V1_16 u8 = new V1_16();
            final ItemStack stack = u8.setNBT(item, key, config);
            return stack;
        }
        if (packageName.contains("1_15_R1")) {
            final V1_15 u9 = new V1_15();
            final ItemStack stack = u9.setNBT(item, key, config);
            return stack;
        }
        if (packageName.contains("1_14_R1")) {
            final V1_14 u10 = new V1_14();
            final ItemStack stack = u10.setNBT(item, key, config);
            return stack;
        }
        if (packageName.contains("1_13_R2")) {
            final V1_13_R2 u11 = new V1_13_R2();
            final ItemStack stack = u11.setNBT(item, key, config);
            return stack;
        }
        if (packageName.contains("1_13_R1")) {
            final V1_13 u12 = new V1_13();
            final ItemStack stack = u12.setNBT(item, key, config);
            return stack;
        }
        if (packageName.contains("1_12_R1")) {
            final V1_12 u13 = new V1_12();
            final ItemStack stack = u13.setNBT(item, key, config);
            return stack;
        }
        if (packageName.contains("1_11_R1")) {
            final V1_11 u14 = new V1_11();
            final ItemStack stack = u14.setNBT(item, key, config);
            return stack;
        }
        if (packageName.contains("1_10_R1")) {
            final V1_10 u15 = new V1_10();
            final ItemStack stack = u15.setNBT(item, key, config);
            return stack;
        }
        if (packageName.contains("1_9_R2")) {
            final V1_9_R2 u16 = new V1_9_R2();
            final ItemStack stack = u16.setNBT(item, key, config);
            return stack;
        }
        if (packageName.contains("1_9_R1")) {
            final V1_9_R1 u17 = new V1_9_R1();
            final ItemStack stack = u17.setNBT(item, key, config);
            return stack;
        }
        if (packageName.contains("1_8_R3")) {
            final V1_8_R3 u18 = new V1_8_R3();
            final ItemStack stack = u18.setNBT(item, key, config);
            return stack;
        }
        if (packageName.contains("1_8_R2")) {
            final V1_8_R2 u19 = new V1_8_R2();
            final ItemStack stack = u19.setNBT(item, key, config);
            return stack;
        }
        if (packageName.contains("1_8_R1")) {
            final V1_8_R1 u20 = new V1_8_R1();
            final ItemStack stack = u20.setNBT(item, key, config);
            return stack;
        }
        return null;
    }
    
    public static ItemStack setAttributes(final ItemStack item, final FileConfiguration config, final String key) {
        final String packageName = Bukkit.getServer().getClass().getPackage().getName();
        if (packageName.contains("1_19_R2")) {
            final V1_19_R2 u = new V1_19_R2();
            final ItemStack stack = u.setAttributes(item, key, config);
            return stack;
        }
        if (packageName.contains("1_19_R1")) {
            final V1_19_R1 u2 = new V1_19_R1();
            final ItemStack stack = u2.setAttributes(item, key, config);
            return stack;
        }
        if (packageName.contains("1_18_R2")) {
            final V1_18_R2 u3 = new V1_18_R2();
            final ItemStack stack = u3.setAttributes(item, key, config);
            return stack;
        }
        if (packageName.contains("1_18_R1")) {
            final V1_18_R1 u4 = new V1_18_R1();
            final ItemStack stack = u4.setAttributes(item, key, config);
            return stack;
        }
        if (packageName.contains("1_17_R1")) {
            final V1_17 u5 = new V1_17();
            final ItemStack stack = u5.setAttributes(item, key, config);
            return stack;
        }
        if (packageName.contains("1_16_R3")) {
            final V1_16_R3 u6 = new V1_16_R3();
            final ItemStack stack = u6.setAttributes(item, key, config);
            return stack;
        }
        if (packageName.contains("1_16_R2")) {
            final V1_16_R2 u7 = new V1_16_R2();
            final ItemStack stack = u7.setAttributes(item, key, config);
            return stack;
        }
        if (packageName.contains("1_16_R1")) {
            final V1_16 u8 = new V1_16();
            final ItemStack stack = u8.setAttributes(item, key, config);
            return stack;
        }
        if (packageName.contains("1_15_R1")) {
            final V1_15 u9 = new V1_15();
            final ItemStack stack = u9.setAttributes(item, key, config);
            return stack;
        }
        if (packageName.contains("1_14_R1")) {
            final V1_14 u10 = new V1_14();
            final ItemStack stack = u10.setAttributes(item, key, config);
            return stack;
        }
        if (packageName.contains("1_13_R2")) {
            final V1_13_R2 u11 = new V1_13_R2();
            final ItemStack stack = u11.setAttributes(item, key, config);
            return stack;
        }
        if (packageName.contains("1_13_R1")) {
            final V1_13 u12 = new V1_13();
            final ItemStack stack = u12.setAttributes(item, key, config);
            return stack;
        }
        if (packageName.contains("1_12_R1")) {
            final V1_12 u13 = new V1_12();
            final ItemStack stack = u13.setAttributes(item, key, config);
            return stack;
        }
        if (packageName.contains("1_11_R1")) {
            final V1_11 u14 = new V1_11();
            final ItemStack stack = u14.setAttributes(item, key, config);
            return stack;
        }
        if (packageName.contains("1_10_R1")) {
            final V1_10 u15 = new V1_10();
            final ItemStack stack = u15.setAttributes(item, key, config);
            return stack;
        }
        if (packageName.contains("1_9_R2")) {
            final V1_9_R2 u16 = new V1_9_R2();
            final ItemStack stack = u16.setAttributes(item, key, config);
            return stack;
        }
        if (packageName.contains("1_9_R1")) {
            final V1_9_R1 u17 = new V1_9_R1();
            final ItemStack stack = u17.setAttributes(item, key, config);
            return stack;
        }
        if (packageName.contains("1_8_R3")) {
            final V1_8_R3 u18 = new V1_8_R3();
            final ItemStack stack = u18.setAttributes(item, key, config);
            return stack;
        }
        if (packageName.contains("1_8_R2")) {
            final V1_8_R2 u19 = new V1_8_R2();
            final ItemStack stack = u19.setAttributes(item, key, config);
            return stack;
        }
        if (packageName.contains("1_8_R1")) {
            final V1_8_R1 u20 = new V1_8_R1();
            final ItemStack stack = u20.setAttributes(item, key, config);
            return stack;
        }
        return null;
    }
    
    public static ItemStack setSkull(final ItemStack item, final String id, final String textura) {
        final String packageName = Bukkit.getServer().getClass().getPackage().getName();
        if (packageName.contains("1_19_R2")) {
            final V1_19_R2 u = new V1_19_R2();
            return u.setSkullSinID(item, textura);
        }
        if (packageName.contains("1_19_R1")) {
            final V1_19_R1 u2 = new V1_19_R1();
            return u2.setSkullSinID(item, textura);
        }
        if (packageName.contains("1_18_R2")) {
            final V1_18_R2 u3 = new V1_18_R2();
            return u3.setSkullSinID(item, textura);
        }
        if (packageName.contains("1_18_R1")) {
            final V1_18_R1 u4 = new V1_18_R1();
            return u4.setSkullSinID(item, textura);
        }
        if (packageName.contains("1_17_R1")) {
            final V1_17 u5 = new V1_17();
            return u5.setSkullSinID(item, textura);
        }
        if (packageName.contains("1_16_R3")) {
            final V1_16_R3 u6 = new V1_16_R3();
            return u6.setSkullSinID(item, textura);
        }
        if (packageName.contains("1_16_R2")) {
            final V1_16_R2 u7 = new V1_16_R2();
            return u7.setSkullSinID(item, textura);
        }
        if (packageName.contains("1_16_R1")) {
            final V1_16 u8 = new V1_16();
            return u8.setSkullSinID(item, textura);
        }
        if (packageName.contains("1_15_R1")) {
            final V1_15 u9 = new V1_15();
            return u9.setSkull(item, id, textura);
        }
        if (packageName.contains("1_14_R1")) {
            final V1_14 u10 = new V1_14();
            return u10.setSkull(item, id, textura);
        }
        if (packageName.contains("1_13_R2")) {
            final V1_13_R2 u11 = new V1_13_R2();
            return u11.setSkull(item, id, textura);
        }
        if (packageName.contains("1_13_R1")) {
            final V1_13 u12 = new V1_13();
            return u12.setSkull(item, id, textura);
        }
        if (packageName.contains("1_12_R1")) {
            final V1_12 u13 = new V1_12();
            return u13.setSkull(item, id, textura);
        }
        if (packageName.contains("1_11_R1")) {
            final V1_11 u14 = new V1_11();
            return u14.setSkull(item, id, textura);
        }
        if (packageName.contains("1_10_R1")) {
            final V1_10 u15 = new V1_10();
            return u15.setSkull(item, id, textura);
        }
        if (packageName.contains("1_9_R2")) {
            final V1_9_R2 u16 = new V1_9_R2();
            return u16.setSkull(item, id, textura);
        }
        if (packageName.contains("1_9_R1")) {
            final V1_9_R1 u17 = new V1_9_R1();
            return u17.setSkull(item, id, textura);
        }
        if (packageName.contains("1_8_R3")) {
            final V1_8_R3 u18 = new V1_8_R3();
            return u18.setSkull(item, id, textura);
        }
        if (packageName.contains("1_8_R2")) {
            final V1_8_R2 u19 = new V1_8_R2();
            return u19.setSkull(item, id, textura);
        }
        if (packageName.contains("1_8_R1")) {
            final V1_8_R1 u20 = new V1_8_R1();
            return u20.setSkull(item, id, textura);
        }
        return null;
    }
}
