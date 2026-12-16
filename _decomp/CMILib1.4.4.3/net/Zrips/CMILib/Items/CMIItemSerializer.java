// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Items;

import java.text.DecimalFormat;
import org.bukkit.Color;
import org.bukkit.entity.EntityType;
import java.util.Map;
import org.bukkit.inventory.meta.trim.TrimPattern;
import org.bukkit.inventory.meta.trim.TrimMaterial;
import org.bukkit.inventory.meta.trim.ArmorTrim;
import org.bukkit.inventory.meta.ArmorMeta;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import net.Zrips.CMILib.Container.LeatherAnimationType;
import org.bukkit.Art;
import net.Zrips.CMILib.Attributes.AttSlot;
import net.Zrips.CMILib.Attributes.AttributeType;
import net.Zrips.CMILib.Attributes.Attribute;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionType;
import org.bukkit.potion.PotionData;
import org.bukkit.inventory.meta.PotionMeta;
import net.Zrips.CMILib.Container.CMIText;
import net.Zrips.CMILib.Container.CMINumber;
import org.bukkit.command.CommandSender;
import java.util.Calendar;
import java.text.SimpleDateFormat;
import org.bukkit.enchantments.Enchantment;
import java.util.Iterator;
import org.bukkit.entity.Player;
import java.util.regex.Matcher;
import net.Zrips.CMILib.Enchants.CMIEnchantment;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import net.Zrips.CMILib.Colors.CMIChatColor;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import java.util.UUID;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import net.Zrips.CMILib.Version.Version;
import java.util.List;
import java.util.Collections;
import net.Zrips.CMILib.CMILibConfig;
import net.Zrips.CMILib.Entities.CMIEntityType;
import net.Zrips.CMILib.CMILib;
import net.Zrips.CMILib.Skins.CMISkin;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Bukkit;
import org.bukkit.event.inventory.InventoryType;
import net.Zrips.CMILib.NBT.CMINBT;
import java.util.Random;
import java.text.NumberFormat;
import org.bukkit.inventory.ItemStack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

public class CMIItemSerializer
{
    static String prefix;
    static String suffix;
    static Pattern pname;
    static Pattern plore;
    static Pattern pcolor;
    static Pattern penchant;
    static Pattern pmodel;
    private static ConcurrentHashMap<String, ItemStack> headCache;
    private static final Pattern ownExpresion;
    private static final Pattern ptr;
    private static final Pattern datePattern;
    private static final Pattern randomPattern;
    private static final NumberFormat nummberFormatter;
    private static Random random;
    private static String tempReplacer;
    
    private static int getOperation(final String value) {
        final String lowerCase;
        final String simplified = lowerCase = value.replace("_", "").toLowerCase();
        switch (lowerCase) {
            case "add": {
                return 0;
            }
            case "multiplybase": {
                return 1;
            }
            case "multiply": {
                return 2;
            }
            default: {
                try {
                    return Integer.parseInt(value);
                }
                catch (final NumberFormatException ex) {
                    return -1;
                }
                break;
            }
        }
    }
    
    private static void set(final String id, ItemStack lskull, final String playerName, final CMIAsyncHead ahead) {
        final CMINBT nbt = new CMINBT(lskull);
        lskull = (ItemStack)nbt.setString("SkullOwner.Name", playerName);
        Bukkit.createInventory((InventoryHolder)null, InventoryType.CHEST, "").addItem(new ItemStack[] { lskull });
        final SkullMeta smeta = (SkullMeta)lskull.getItemMeta();
        lskull.setItemMeta((ItemMeta)smeta);
        CMIItemSerializer.headCache.put(id, lskull);
        if (ahead != null) {
            ahead.afterAsyncUpdate(lskull);
        }
    }
    
    private static ItemStack applySkin(final CMISkin skin, final ItemStack lskull) {
        if (skin == null) {
            return lskull;
        }
        return CMILib.getInstance().getReflectionManager().setSkullTexture(lskull, skin.getName(), skin.getSkin());
    }
    
    private static CMIItemStack getItem(String name, final CMIAsyncHead ahead) {
        if (name == null) {
            return null;
        }
        CMIItemStack cm = null;
        if (name.toLowerCase().startsWith("minecraft:")) {
            name = name.substring("minecraft:".length(), name.length());
        }
        final String original = name;
        int amount = 0;
        CMIEntityType entityType = null;
        final Matcher match = CMIItemSerializer.ownExpresion.matcher(name);
        String tag = null;
        if (!match.find() && name.contains("{") && name.contains("}")) {
            final Matcher matcher = CMIItemSerializer.ptr.matcher(name);
            if (matcher.find()) {
                tag = matcher.group();
                name = name.replace(matcher.group(), "");
            }
            name = name.replace("  ", " ");
        }
        name = name.toLowerCase();
        if (name.contains("-")) {
            final String[] split = name.split("-");
            if (split.length > 1) {
                final String a = split[split.length - 1];
                try {
                    amount = Integer.parseInt(a);
                    name = name.substring(0, name.length() - (split[split.length - 1].length() + 1));
                }
                catch (final Exception ex) {}
            }
        }
        String subdata = null;
        if (name.contains(":") || name.contains("-")) {
            final CMIMaterial mat = CMILib.getInstance().getItemManager().NameMap().get(name);
            if (mat != null) {
                return new CMIItemStack(mat);
            }
            try {
                if (name.contains(":")) {
                    subdata = name.split(":")[1];
                }
                else {
                    subdata = name.split("-")[1];
                }
            }
            catch (final Throwable t) {}
        }
        if (subdata != null) {
            try {
                entityType = CMIEntityType.getById((short)Integer.parseInt(subdata));
            }
            catch (final Exception ex2) {}
            if (subdata.equalsIgnoreCase("random") && !CMILibConfig.mysterySpawners.isEmpty()) {
                Collections.shuffle(CMILibConfig.mysterySpawners);
                entityType = CMIEntityType.getByName(CMILibConfig.mysterySpawners.get(0));
            }
            else {
                entityType = CMIEntityType.getByName(subdata);
            }
            name = name.split(":")[0];
            name = name.split("-")[0];
        }
        final String lowerCase = name.toLowerCase();
        switch (lowerCase) {
            case "skull": {
                cm = CMIMaterial.SKELETON_SKULL.newCMIItemStack();
                break;
            }
            case "door": {
                cm = CMIMaterial.SPRUCE_DOOR.newCMIItemStack();
                break;
            }
            case "head":
            case "playerhead":
            case "player_head": {
                cm = CMIMaterial.PLAYER_HEAD.newCMIItemStack();
                if (!original.contains(":")) {
                    break;
                }
                final ItemStack old = CMIItemSerializer.headCache.get(original);
                if (old != null && (ahead == null || !ahead.isIgnoreCached())) {
                    cm.setItemStack(old);
                    break;
                }
                final String[] split2 = original.split(":");
                if (split2.length <= 1) {
                    break;
                }
                final String d = split2[1];
                ItemStack skull = null;
                if (d.length() > 36 || d.startsWith("eyJ0ZXh0dXJlcy")) {
                    String texture = d;
                    if (texture.contains("-")) {
                        try {
                            final String[] sp = texture.split("-");
                            Double.parseDouble(sp[sp.length - 1]);
                            texture = texture.substring(0, texture.length() - 1 - sp[sp.length - 1].length());
                        }
                        catch (final Throwable t2) {}
                    }
                    skull = CMIItemStack.getHead(texture);
                    if (ahead != null && skull != null) {
                        CMIItemSerializer.headCache.put(original, skull);
                    }
                    cm.setItemStack(skull);
                    break;
                }
                final ItemStack skull2 = CMIMaterial.PLAYER_HEAD.newItemStack();
                SkullMeta skullMeta = (SkullMeta)skull2.getItemMeta();
                if (Version.isCurrentEqualOrHigher(Version.v1_20_R1)) {
                    final CMIEntityType type = CMIEntityType.getByName(d);
                    if (type != null) {
                        skullMeta = (SkullMeta)type.getHead().getItemMeta();
                        skull2.setItemMeta((ItemMeta)skullMeta);
                        cm.setItemStack(skull2);
                        subdata = null;
                        break;
                    }
                    if (ahead != null) {
                        ahead.setAsyncHead(true);
                    }
                    CMIScheduler.runTaskAsynchronously(() -> {
                        final CMISkin skin = CMILib.getInstance().getSkinManager().getSkin(d);
                        final ItemStack s = applySkin(skin, skull);
                        final CMINBT nbt = new CMINBT(s);
                        if (skin != null) {
                            nbt.setString("SkullOwner.Name", skin.getName());
                        }
                        if (ahead != null) {
                            ahead.afterAsyncUpdate(s);
                        }
                        CMIItemSerializer.headCache.put(original, s);
                        return;
                    });
                    break;
                }
                else {
                    if (d.length() == 36) {
                        try {
                            final OfflinePlayer offPlayer = Bukkit.getOfflinePlayer(UUID.fromString(d));
                            if (offPlayer == null || offPlayer.getName() == null) {
                                if (ahead != null) {
                                    ahead.setAsyncHead(true);
                                }
                                CMIScheduler.runTaskAsynchronously(() -> {
                                    final OfflinePlayer offlineP = Bukkit.getOfflinePlayer(d);
                                    if (offlineP != null) {
                                        final ItemStack lskull = skull;
                                        final SkullMeta lskullMeta = (SkullMeta)lskull.getItemMeta();
                                        lskullMeta.setOwningPlayer(offlineP);
                                        lskull.setItemMeta((ItemMeta)lskullMeta);
                                        if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
                                            applySkin(CMILib.getInstance().getSkinManager().getSkin(d), lskull);
                                        }
                                        set(original, lskull, offlineP.getName(), ahead);
                                    }
                                    return;
                                });
                            }
                            else {
                                skullMeta.setOwningPlayer(offPlayer);
                                skull2.setItemMeta((ItemMeta)skullMeta);
                                cm.setItemStack(skull2);
                                if (ahead != null) {
                                    CMIItemSerializer.headCache.put(original, skull2);
                                }
                            }
                        }
                        catch (final Exception ex3) {}
                        break;
                    }
                    if (Version.isCurrentEqualOrHigher(Version.v1_16_R3)) {
                        if (((ahead != null && !ahead.isForce()) || ahead == null) && Bukkit.getPlayer(d) != null) {
                            final Player player = Bukkit.getPlayer(d);
                            skullMeta.setOwningPlayer((OfflinePlayer)player);
                            skull2.setItemMeta((ItemMeta)skullMeta);
                            if (ahead != null) {
                                ahead.setAsyncHead(true);
                                CMIScheduler.runTaskAsynchronously(() -> ahead.afterAsyncUpdate(skull));
                                CMIItemSerializer.headCache.put(original, skull2);
                            }
                        }
                        else {
                            final CMIEntityType type = CMIEntityType.getByName(d);
                            if (type != null) {
                                skullMeta = (SkullMeta)type.getHead().getItemMeta();
                                skull2.setItemMeta((ItemMeta)skullMeta);
                                cm.setItemStack(skull2);
                                subdata = null;
                            }
                            else {
                                if (ahead != null) {
                                    ahead.setAsyncHead(true);
                                }
                                CMIScheduler.runTaskAsynchronously(() -> {
                                    final OfflinePlayer offlineP2 = Bukkit.getOfflinePlayer(d);
                                    if (offlineP2 == null) {
                                        return;
                                    }
                                    else {
                                        final ItemStack lskull2 = skull;
                                        final SkullMeta lskullMeta2 = (SkullMeta)lskull2.getItemMeta();
                                        lskullMeta2.setOwningPlayer(offlineP2);
                                        lskull2.setItemMeta((ItemMeta)lskullMeta2);
                                        if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
                                            applySkin(CMILib.getInstance().getSkinManager().getSkin(d), lskull2);
                                        }
                                        set(original, lskull2, offlineP2.getName(), ahead);
                                        return;
                                    }
                                });
                            }
                        }
                    }
                    else {
                        skullMeta.setOwner(d);
                        skull2.setItemMeta((ItemMeta)skullMeta);
                        cm.setItemStack(skull2);
                        if (ahead != null) {
                            CMIItemSerializer.headCache.put(original, skull2);
                        }
                    }
                    if (ahead != null && ahead.isAsyncHead()) {
                        break;
                    }
                    skull2.setItemMeta((ItemMeta)skullMeta);
                    if (ahead != null) {
                        CMIItemSerializer.headCache.put(original, skull2);
                        break;
                    }
                    break;
                }
                break;
            }
        }
        CMIMaterial cmat = CMIMaterial.get((subdata == null) ? name : (name + ":" + subdata));
        if (cmat == null || cmat.isNone()) {
            cmat = CMIMaterial.get(name);
        }
        if (cmat != null && !cmat.isNone() && (cm == null || cm.getCMIType().isNone())) {
            cm = cmat.newCMIItemStack();
        }
        else {
            cmat = CMIMaterial.get((subdata == null) ? original : (original + ":" + subdata));
        }
        if (cmat != null && !cmat.equals(CMIMaterial.NONE) && (cm == null || cm.getCMIType().isNone())) {
            cm = cmat.newCMIItemStack();
        }
        if (cm == null) {
            try {
                final Material mat2 = Material.matchMaterial(original);
                if (mat2 != null && new CMIItemStack(mat2).getItemStack() != null) {
                    cm = new CMIItemStack(mat2);
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            if (cm == null) {
                try {
                    final Material mat2 = Material.matchMaterial(original.split(":", 2)[0]);
                    if (mat2 != null && (Version.isCurrentLower(Version.v1_13_R1) || (!CMIMaterial.get(mat2).isLegacy() && CMIMaterial.get(mat2) != CMIMaterial.NONE))) {
                        cm = new CMIItemStack(mat2);
                    }
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
            }
            if (cm == null) {
                try {
                    final Material mat2 = Material.matchMaterial(original.replace("-", "_"));
                    if (mat2 != null && new CMIItemStack(mat2).getItemStack() != null) {
                        cm = new CMIItemStack(mat2);
                    }
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
            }
        }
        if (cm != null && entityType != null) {
            cm.setEntityType(entityType);
        }
        CMIItemStack ncm = null;
        if (cm != null) {
            ncm = cm.clone();
        }
        if (ncm != null && tag != null) {
            ncm.setTag(CMIChatColor.translate(tag));
        }
        if (ncm != null && amount != 0) {
            ncm.setAmount(amount);
        }
        if (ncm == null || subdata == null) {
            return ncm;
        }
        if (ncm.getCMIType().isPotion() || ncm.getCMIType().equals(CMIMaterial.SPLASH_POTION) || ncm.getCMIType().equals(CMIMaterial.TIPPED_ARROW)) {
            applyPotionEffect(ncm, subdata.split("-"));
            return ncm;
        }
        if (ncm.getItemStack().getItemMeta() instanceof EnchantmentStorageMeta) {
            final EnchantmentStorageMeta meta = (EnchantmentStorageMeta)ncm.getItemStack().getItemMeta();
            final List<String> split3 = new ArrayList<String>();
            if (subdata.contains(";")) {
                split3.addAll(Arrays.asList(subdata.split(";")));
            }
            else {
                split3.add(subdata);
            }
            for (final String one : split3) {
                Enchantment type2 = null;
                Integer level = 1;
                if (one.contains("x")) {
                    try {
                        level = Integer.parseInt(one.split("x")[one.split("x").length - 1]);
                        type2 = CMIEnchantment.get(one.substring(0, one.length() - ("x" + level).length()));
                    }
                    catch (final Exception ex4) {}
                }
                else {
                    type2 = CMIEnchantment.get(one);
                }
                if (type2 == null) {
                    continue;
                }
                meta.addStoredEnchant(type2, (int)level, true);
            }
            ncm.getItemStack().setItemMeta((ItemMeta)meta);
        }
        return ncm;
    }
    
    private static String updateCustomVariables(String input) {
        Matcher m = CMIItemSerializer.datePattern.matcher(input);
        while (m.find()) {
            try {
                input = input.replace("%date/" + m.group(1) + "%", new SimpleDateFormat(m.group(1)).format(Calendar.getInstance().getTime()));
            }
            catch (final Exception e) {}
        }
        m = CMIItemSerializer.randomPattern.matcher(input);
        while (m.find()) {
            if (!m.group(1).contains("-")) {
                continue;
            }
            final Random rand = new Random(System.nanoTime());
            try {
                final String fromString = m.group(1).split("-")[0];
                final String toString = m.group(1).split("-")[1];
                double multy = 1.0;
                if (fromString.contains(".")) {
                    multy = (0xA ^ fromString.split("\\.")[1].length());
                }
                final int from = (int)(Double.parseDouble(fromString) * multy);
                final int to = (int)(Double.parseDouble(toString) * multy) + 1;
                if (from >= to) {
                    continue;
                }
                final double got = (rand.nextInt(to - from) + from) / multy;
                if (got - (int)got > 0.0) {
                    input = input.replace("%rand/" + m.group(1) + "%", CMIItemSerializer.nummberFormatter.format(got) + "");
                }
                else {
                    input = input.replace("%rand/" + m.group(1) + "%", (int)got + "");
                }
            }
            catch (final Exception e2) {}
        }
        return input;
    }
    
    public static CMIItemStack deserialize(final String input) {
        return deserialize(null, input, null);
    }
    
    public static CMIItemStack deserialize(final String input, final CMIAsyncHead ahead) {
        return deserialize(null, input, ahead);
    }
    
    public static CMIItemStack deserialize(final CommandSender sender, final String input) {
        return deserialize(sender, input, null);
    }
    
    public static CMIItemStack deserialize(final CommandSender sender, String input, final CMIAsyncHead ahead) {
        if (input == null) {
            return null;
        }
        input = input.replace(" ", "_");
        input = updateCustomVariables(input);
        String itemName = input.contains(";") ? input.split(";", 2)[0] : input;
        String tag = null;
        if (itemName.endsWith("}") && itemName.contains("{")) {
            tag = "{" + itemName.split("\\{", 2)[1];
            itemName = itemName.split("\\{", 2)[0];
        }
        final String itemNameUpdated = (itemName.contains("-") || itemName.toLowerCase().startsWith("head:") || itemName.toLowerCase().startsWith("player_head:")) ? itemName : itemName.replace(":", "-");
        final CMIItemStack cim = getItem(itemNameUpdated, ahead);
        if (cim == null) {
            return cim;
        }
        if (input.contains(";")) {
            final String extra = input.split(";", 2)[1];
            final List<String> temp = Arrays.asList(extra.split(CMIItemSerializer.suffix + ";"));
            CMIItemSerializer.tempReplacer = "|" + CMIItemSerializer.random.nextInt() + "|";
            final List<String> s = new ArrayList<String>();
            for (String one : temp) {
                one = one.replace(";;", CMIItemSerializer.tempReplacer);
                s.addAll(Arrays.asList(one.split(";")));
            }
            for (int i = 0; i < s.size(); ++i) {
                String one = s.get(i);
                if (i == s.size() - 1 && one.endsWith(CMIItemSerializer.suffix)) {
                    one = one.substring(0, one.length() - 1);
                }
                if (!applyAmount(cim, one)) {
                    if (!applySpecials(cim, one)) {
                        if (!applyEnchants(cim, one)) {
                            if (!applyColor(cim, one)) {
                                if (!Version.isCurrentEqualOrHigher(Version.v1_8_R1) || !applyFlags(cim, one)) {
                                    if (!Version.isCurrentEqualOrHigher(Version.v1_9_R1) || !applyAttributes(cim, one)) {
                                        if (!Version.isCurrentEqualOrHigher(Version.v1_16_R1) || !applyCustomModel(cim, one)) {
                                            if (Version.isCurrentEqualOrHigher(Version.v1_20_R1)) {
                                                if (applyTrim(cim, one)) {
                                                    continue;
                                                }
                                                if (applySherd(cim, one)) {
                                                    continue;
                                                }
                                            }
                                            if (!applyPainting(cim, one)) {
                                                if (!applyHorn(cim, one)) {
                                                    if (!applyPotionEffect(cim, one.split(":"))) {
                                                        if (!applyEntityType(cim, one)) {
                                                            if (!applyName(sender, cim, one)) {
                                                                if (applyLore(sender, cim, one)) {}
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (tag != null) {
            cim.setTag(CMIChatColor.translate(tag));
        }
        CMIItemSerializer.tempReplacer = null;
        return cim;
    }
    
    private static boolean applyEntityType(final CMIItemStack cim, final String value) {
        if (!cim.getCMIType().equals(CMIMaterial.SPAWNER)) {
            return false;
        }
        if (cim.getEntityType() != null) {
            return false;
        }
        final CMIEntityType type = CMIEntityType.getByName(value);
        if (type == null) {
            return false;
        }
        cim.setEntityType(type);
        return true;
    }
    
    private static boolean applyAmount(final CMIItemStack cim, final String value) {
        if (cim.getAmount() != 1) {
            return false;
        }
        try {
            cim.setAmount(CMINumber.clamp(Integer.parseInt(value), 1, 999));
            return true;
        }
        catch (final Throwable t) {
            return false;
        }
    }
    
    private static boolean applySpecials(final CMIItemStack cim, final String value) {
        final String lowerCase = value.toLowerCase();
        switch (lowerCase) {
            case "unbreakable": {
                cim.setItemStack((ItemStack)new CMINBT(cim.getItemStack()).setByte("Unbreakable", (Byte)1));
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    private static boolean applyName(final CommandSender sender, final CMIItemStack cim, final String value) {
        final Matcher nameMatch = CMIItemSerializer.pname.matcher(value);
        if (!nameMatch.find()) {
            return (!cim.getItemStack().hasItemMeta() || !cim.getItemStack().getItemMeta().hasDisplayName()) && !value.contains("\\\\n") && !value.contains("\\n") && subApplyName(sender, cim, value);
        }
        return subApplyName(sender, cim, value.substring(nameMatch.group().length()));
    }
    
    private static boolean subApplyName(final CommandSender sender, final CMIItemStack cim, String name) {
        name = CMIText.replaceUnderScoreSpace(name);
        name = CMILib.getInstance().getPlaceholderAPIManager().updatePlaceHolders((Player)((sender instanceof Player) ? sender : null), name);
        if (CMIItemSerializer.tempReplacer != null) {
            name = name.replace(CMIItemSerializer.tempReplacer, ";");
        }
        if (name == null) {
            return false;
        }
        cim.setDisplayName(name);
        return true;
    }
    
    private static boolean applyLore(final CommandSender sender, final CMIItemStack cim, final String value) {
        if (!cim.getLore().isEmpty()) {
            return false;
        }
        final Matcher loreMatch = CMIItemSerializer.plore.matcher(value);
        if (!loreMatch.find()) {
            return (!cim.getItemStack().hasItemMeta() || cim.getItemStack().getItemMeta().hasDisplayName()) && subApplyLore(sender, cim, value);
        }
        return subApplyLore(sender, cim, value.substring(loreMatch.group().length()));
    }
    
    private static boolean subApplyLore(final CommandSender sender, final CMIItemStack cim, String lore) {
        lore = CMIText.replaceUnderScoreSpace(lore);
        lore = CMILib.getInstance().getPlaceholderAPIManager().updatePlaceHolders((Player)((sender instanceof Player) ? sender : null), lore);
        if (CMIItemSerializer.tempReplacer != null) {
            lore = lore.replace(CMIItemSerializer.tempReplacer, ";");
        }
        if (lore != null) {
            lore = lore.replace("\\n", "\n");
            cim.setLore(Arrays.asList(lore.split("\\n")));
            return true;
        }
        return false;
    }
    
    private static boolean applyPotionEffect(final CMIItemStack cim, final String[] split) {
        if (!cim.getCMIType().isPotion() && !cim.getCMIType().equals(CMIMaterial.TIPPED_ARROW)) {
            return false;
        }
        PotionType potionType = null;
        Boolean upgraded = null;
        Boolean extended = null;
        for (final String one : split) {
            Label_0170: {
                if (potionType == null) {
                    final PotionEffectType type = CMIPotionEffect.get(one);
                    if (type != null) {
                        potionType = CMIPotionType.get(type);
                        if (potionType != null) {
                            break Label_0170;
                        }
                    }
                    potionType = CMIPotionType.get(one);
                    if (potionType != null) {
                        break Label_0170;
                    }
                }
                if (one.equalsIgnoreCase("true")) {
                    if (upgraded == null) {
                        upgraded = true;
                    }
                    else if (extended == null) {
                        extended = true;
                    }
                }
                else if (one.equalsIgnoreCase("false")) {
                    if (upgraded == null) {
                        upgraded = false;
                    }
                    else if (extended == null) {
                        extended = false;
                    }
                }
            }
        }
        if (potionType == null) {
            return false;
        }
        upgraded = (upgraded != null && upgraded);
        extended = (extended != null && extended);
        if (extended && upgraded) {
            extended = false;
        }
        final ItemStack item = cim.getItemStack();
        try {
            final PotionMeta meta = (PotionMeta)item.getItemMeta();
            if (CMIMaterial.TIPPED_ARROW.equals(CMIMaterial.get(item))) {
                if (!potionType.isExtendable()) {
                    extended = false;
                }
                if (!potionType.isUpgradeable()) {
                    upgraded = false;
                }
                meta.setBasePotionData(new PotionData(potionType, (boolean)extended, (boolean)upgraded));
            }
            else {
                meta.setBasePotionData(new PotionData(potionType, (boolean)extended, (boolean)upgraded));
            }
            item.setItemMeta((ItemMeta)meta);
            return true;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    private static boolean applyEnchants(final CMIItemStack cim, String value) {
        if (!value.contains(":")) {
            return false;
        }
        final Matcher mMatch = CMIItemSerializer.penchant.matcher(value);
        if (mMatch.find()) {
            value = value.substring(mMatch.group().length());
        }
        boolean added = false;
        for (final String OE : value.split(",")) {
            Label_0145: {
                if (OE.contains(":")) {
                    int level = 0;
                    final String[] split = OE.split(":", 2);
                    try {
                        level = Integer.parseInt(split[1]);
                    }
                    catch (final NumberFormatException e) {
                        break Label_0145;
                    }
                    final Enchantment enc = CMIEnchantment.get(split[0]);
                    if (enc != null) {
                        cim.addEnchant(enc, level);
                        added = true;
                    }
                }
            }
        }
        return added;
    }
    
    private static boolean applyAttributes(final CMIItemStack cim, final String value) {
        if (!value.contains(":")) {
            return false;
        }
        final List<Attribute> attList = new ArrayList<Attribute>();
        for (final String OE : value.split(",")) {
            final String[] split = OE.split(":");
            final AttributeType attribute = AttributeType.get(split[0]);
            AttSlot slot = null;
            double attributeMod = -1.0;
            int operation = -1;
            for (int ai = 1; ai < split.length; ++ai) {
                if (slot == null) {
                    slot = AttSlot.get(split[ai]);
                    if (slot != null) {
                        continue;
                    }
                }
                if (attributeMod == -1.0) {
                    try {
                        attributeMod = Double.parseDouble(split[ai]);
                        continue;
                    }
                    catch (final Throwable t) {}
                }
                if (operation == -1) {
                    operation = getOperation(split[ai]);
                }
            }
            Label_0224: {
                try {
                    attributeMod = Double.parseDouble(split[1]);
                }
                catch (final NumberFormatException e) {
                    break Label_0224;
                }
                if (attributeMod > 0.0) {
                    if (attribute != null && attributeMod != -1.0) {
                        attList.add(new Attribute(attribute, slot, attributeMod, CMINumber.clamp(operation, 0, 2)));
                    }
                }
            }
        }
        if (attList.isEmpty()) {
            return false;
        }
        cim.addAttributes(attList);
        return true;
    }
    
    private static boolean applyCustomModel(final CMIItemStack cim, final String value) {
        final Matcher mMatch = CMIItemSerializer.pmodel.matcher(value);
        if (!mMatch.find()) {
            return false;
        }
        final String f = value.substring(mMatch.group().length());
        try {
            final int data = Integer.parseInt(f);
            cim.setNbt("CustomModelData", data);
            return true;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return false;
        }
    }
    
    private static boolean applyPainting(final CMIItemStack cim, String value) {
        if (!cim.getCMIType().equals(CMIMaterial.PAINTING)) {
            return false;
        }
        value = value.replace("_", "");
        try {
            Art art = null;
            for (final Art one : Art.values()) {
                final String artName = one.toString().replace("_", "");
                if (artName.equalsIgnoreCase(value)) {
                    art = one;
                    break;
                }
            }
            if (art == null) {
                return false;
            }
            try {
                final CMINBT nbt = new CMINBT(cim.getItemStack());
                final CMINBT stag = new CMINBT(nbt.getCompound("EntityTag"));
                stag.setString("variant", "minecraft:" + art.toString().toLowerCase());
                cim.setItemStack((ItemStack)nbt.set("EntityTag", stag.getNbt()));
                return true;
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        catch (final Throwable t) {}
        return false;
    }
    
    private static boolean applyHorn(final CMIItemStack cim, String value) {
        if (!cim.getCMIType().equals(CMIMaterial.GOAT_HORN)) {
            return false;
        }
        value = value.replace("_", "");
        try {
            final CMIMusicInstrument instrument = CMIMusicInstrument.get(value);
            if (instrument == null) {
                return false;
            }
            try {
                cim.setNbt("instrument", "minecraft:" + instrument.toString().toLowerCase() + "_goat_horn");
                return true;
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        catch (final Throwable t) {}
        return false;
    }
    
    private static boolean applyColor(final CMIItemStack cim, String value) {
        if (!cim.getCMIType().isLeatherArmor()) {
            return false;
        }
        final Matcher mMatch = CMIItemSerializer.pcolor.matcher(value);
        if (mMatch.find()) {
            value = value.substring(mMatch.group().length());
        }
        final String[] split = value.split(",");
        CMIChatColor cmic = null;
        final int[] colors = new int[3];
        int ii = 0;
        for (String c : split) {
            Label_0196: {
                if (split.length == 3) {
                    try {
                        colors[ii] = Integer.parseInt(c);
                    }
                    catch (final Throwable e) {
                        break Label_0196;
                    }
                    ++ii;
                }
                else {
                    if (c.startsWith("#")) {
                        c = c.substring(1);
                    }
                    cmic = CMIChatColor.getByHex(c);
                    if (cmic == null) {
                        cmic = CMIChatColor.getByCustomName(c);
                    }
                    if (cmic == null && CMILib.getInstance().isCmiPresent()) {
                        final LeatherAnimationType custom = LeatherAnimationType.getByName(c);
                        if (custom != null) {
                            break Label_0196;
                        }
                    }
                    if (cmic == null) {
                        cmic = new CMIChatColor(c);
                    }
                }
            }
        }
        if (split.length == 3) {
            cmic = new CMIChatColor("temp", "z".charAt(0), colors[0], colors[1], colors[2]);
        }
        if (cmic == null || !cmic.isValid()) {
            return false;
        }
        final LeatherArmorMeta meta = (LeatherArmorMeta)cim.getItemStack().getItemMeta();
        meta.setColor(cmic.getRGBColor());
        cim.getItemStack().setItemMeta((ItemMeta)meta);
        return true;
    }
    
    private static boolean applyFlags(final CMIItemStack cim, final String value) {
        final List<ItemFlag> flags = new ArrayList<ItemFlag>();
        for (final String OE : value.split(",")) {
            final ItemFlag itemFlag = getitemFlag(OE);
            if (itemFlag != null) {
                flags.add(itemFlag);
            }
        }
        if (flags.isEmpty()) {
            return false;
        }
        int tagg = 0;
        for (final ItemFlag oneF : flags) {
            tagg |= getBitModifier(oneF);
        }
        for (final ItemFlag oneF : cim.getItemStack().getItemMeta().getItemFlags()) {
            tagg |= getBitModifier(oneF);
        }
        cim.getItemStack().setItemMeta(CMINBT.HideFlag(cim.getItemStack(), tagg).getItemMeta());
        return true;
    }
    
    private static boolean applySherd(final CMIItemStack cim, final String value) {
        if (!cim.getCMIType().equals(CMIMaterial.DECORATED_POT)) {
            return false;
        }
        final List<String> sherds = new ArrayList<String>();
        for (String oneSherd : value.split(",")) {
            if (!oneSherd.toLowerCase().endsWith("_pottery_sherd")) {
                oneSherd += "_pottery_sherd";
            }
            final CMIMaterial sherd = CMIMaterial.get(oneSherd);
            if (sherd.toString().endsWith("_SHERD")) {
                sherds.add("minecraft:" + sherd.toString().toLowerCase());
            }
        }
        sherds.subList(4, sherds.size()).clear();
        if (sherds.isEmpty()) {
            return false;
        }
        try {
            final CMINBT nbt = new CMINBT(cim.getItemStack());
            final CMINBT stag = new CMINBT(nbt.getCompound("BlockEntityTag"));
            stag.setStringList("sherds", sherds);
            cim.setItemStack((ItemStack)nbt.set("BlockEntityTag", stag.getNbt()));
            return true;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return false;
        }
    }
    
    private static boolean applyTrim(final CMIItemStack cim, final String value) {
        if (!cim.getCMIType().isArmor()) {
            return false;
        }
        final String[] split = value.split(":");
        if (split.length != 2) {
            return false;
        }
        try {
            final ItemMeta meta = cim.getItemStack().getItemMeta();
            final ArmorMeta ameta = (ArmorMeta)meta;
            final TrimMaterial trim = CMITrimMaterial.getByName(split[0]);
            final TrimPattern pattern = CMITrimPattern.getByName(split[1]);
            if (trim != null && pattern != null) {
                final ArmorTrim teim = new ArmorTrim(trim, pattern);
                ameta.setTrim(teim);
                cim.getItemStack().setItemMeta(meta);
                return true;
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public static String serialize(final ItemStack item) {
        final StringBuilder str = new StringBuilder();
        if (item == null) {
            return str.toString();
        }
        String material = "";
        final CMIMaterial cmim = CMIMaterial.get(item);
        material += cmim.toString();
        if (cmim.isPlayerHead()) {
            String base = null;
            try {
                final CMINBT nbt = new CMINBT(item);
                final List<String> ls = nbt.getList("SkullOwner.Properties.textures");
                if (ls != null) {
                    base = ls.get(0).split("Value:\"", 2)[1].split("\"", 2)[0];
                    final CMIEntityType entType = CMIEntityType.getByTexture(base);
                    if (entType != null) {
                        material = material + ":" + entType.toString();
                    }
                    else {
                        material = material + ":" + base;
                    }
                }
                else {
                    final int[] idArray = nbt.getIntArray("SkullOwner.Id");
                    if (idArray != null && idArray.length == 4) {
                        material = material + ":" + new UUID((long)idArray[0] << 32 | (long)idArray[1], (long)idArray[2] << 32 | (long)idArray[3]).toString();
                    }
                    else {
                        final String name = nbt.getString("SkullOwner.Name");
                        if (name != null) {
                            material = material + ":" + name;
                        }
                    }
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        else if (cmim.equals(CMIMaterial.SPAWNER) || cmim.isMonsterEgg()) {
            final EntityType t = new CMIItemStack(item).getEntityType();
            if (t != null) {
                material = material + ":" + t.toString();
            }
        }
        else if (cmim.isPotion() || item.getType().name().contains("TIPPED_ARROW")) {
            final PotionMeta potion = (PotionMeta)item.getItemMeta();
            try {
                if (potion != null && potion.getBasePotionData() != null && potion.getBasePotionData().getType() != null && potion.getBasePotionData().getType().getEffectType() != null) {
                    material = material + ":" + potion.getBasePotionData().getType().getEffectType().getName() + "-" + potion.getBasePotionData().isUpgraded() + "-" + potion.getBasePotionData().isExtended();
                }
            }
            catch (final NoSuchMethodError noSuchMethodError) {}
        }
        str.append(material);
        if (item.getAmount() > 1) {
            str.append("-" + item.getAmount());
        }
        final ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            if (meta.hasDisplayName()) {
                str.append(";n" + CMIItemSerializer.prefix);
                str.append(meta.getDisplayName().replace(" ", "_"));
                str.append(CMIItemSerializer.suffix);
            }
            if (meta.hasLore()) {
                final List<String> lore = meta.getLore();
                str.append(";l" + CMIItemSerializer.prefix);
                final StringBuilder l = new StringBuilder();
                for (final String one : lore) {
                    if (!l.toString().isEmpty()) {
                        l.append("\\n");
                    }
                    l.append(one.replace(" ", "_"));
                }
                str.append((CharSequence)l);
                str.append(CMIItemSerializer.suffix);
            }
            if (cmim.isLeatherArmor()) {
                try {
                    final LeatherArmorMeta leatherMeta = (LeatherArmorMeta)meta;
                    final Color color = leatherMeta.getColor();
                    str.append(";");
                    str.append(color.getRed() + "," + color.getGreen() + "," + color.getBlue());
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
            }
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_20_R1) && meta instanceof ArmorMeta) {
            final ArmorMeta ameta = (ArmorMeta)meta;
            if (ameta.hasTrim()) {
                final ArmorTrim trim = ameta.getTrim();
                str.append(";");
                str.append(trim.getMaterial().getKey().getKey().toLowerCase() + ":" + trim.getPattern().getKey().getKey().toLowerCase());
            }
        }
        final Map<Enchantment, Integer> enchants = item.getEnchantments();
        if (enchants != null && !enchants.isEmpty()) {
            str.append(";");
            final StringBuilder enchantS = new StringBuilder();
            for (final Map.Entry<Enchantment, Integer> e2 : enchants.entrySet()) {
                if (!enchantS.toString().isEmpty()) {
                    enchantS.append(",");
                }
                enchantS.append(CMIEnchantment.getName(e2.getKey()) + ":" + e2.getValue());
            }
            str.append(enchantS.toString());
        }
        return str.toString();
    }
    
    private static byte getBitModifier(final ItemFlag hideFlag) {
        return (byte)(1 << hideFlag.ordinal());
    }
    
    private static ItemFlag getitemFlag(String name) {
        name = name.replace("_", "");
        for (final ItemFlag one : ItemFlag.values()) {
            if (one.name().replace("_", "").equalsIgnoreCase(name)) {
                return one;
            }
        }
        return null;
    }
    
    public static String toOneLiner(final CMIItemStack item) {
        String liner = item.getType().toString();
        if (item.getCMIType().equals(CMIMaterial.SPAWNER) || item.getCMIType().isMonsterEgg()) {
            final EntityType t = item.getEntityType();
            if (t != null) {
                liner = liner + ":" + t.toString();
            }
        }
        else if (item.getCMIType().isPotion() || item.getType().name().contains("TIPPED_ARROW")) {
            final PotionMeta potion = (PotionMeta)item.getItemStack().getItemMeta();
            try {
                if (potion != null && potion.getBasePotionData() != null && potion.getBasePotionData().getType() != null && potion.getBasePotionData().getType().getEffectType() != null) {
                    liner = liner + ":" + potion.getBasePotionData().getType().getEffectType().getName() + "-" + potion.getBasePotionData().isUpgraded() + "-" + potion.getBasePotionData().isExtended();
                }
            }
            catch (final NoSuchMethodError noSuchMethodError) {}
        }
        else if (Version.isCurrentLower(Version.v1_13_R1)) {
            liner = liner + ":" + item.getData();
        }
        if (item.getItemStack().getItemMeta() instanceof EnchantmentStorageMeta) {
            final EnchantmentStorageMeta meta = (EnchantmentStorageMeta)item.getItemStack().getItemMeta();
            String s = "";
            for (final Map.Entry<Enchantment, Integer> one : meta.getStoredEnchants().entrySet()) {
                if (!s.isEmpty()) {
                    s += ";";
                }
                s = s + one.getKey().getName() + "x" + one.getValue();
            }
            for (final Map.Entry<Enchantment, Integer> one : meta.getEnchants().entrySet()) {
                if (!s.isEmpty()) {
                    s += ";";
                }
                s = s + one.getKey().getName() + "x" + one.getValue();
            }
            if (!s.isEmpty()) {
                liner = liner + ":" + s;
            }
        }
        if (item.getCMIType().isPlayerHead()) {
            String base = null;
            try {
                final CMINBT nbt = new CMINBT(item.getItemStack());
                final List<String> ls = nbt.getList("SkullOwner.Properties.textures");
                if (ls != null) {
                    base = ls.get(0).split("Value:\"", 2)[1].split("\"", 2)[0];
                    if (base != null && !base.isEmpty()) {
                        liner = liner + ":" + base;
                    }
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        return liner;
    }
    
    static {
        CMIItemSerializer.prefix = "{";
        CMIItemSerializer.suffix = "}";
        CMIItemSerializer.pname = Pattern.compile("^(?i)(name|n)\\" + CMIItemSerializer.prefix);
        CMIItemSerializer.plore = Pattern.compile("^(?i)(lore|l)\\" + CMIItemSerializer.prefix);
        CMIItemSerializer.pcolor = Pattern.compile("^(?i)(c)\\" + CMIItemSerializer.prefix);
        CMIItemSerializer.penchant = Pattern.compile("^(?i)(e)\\" + CMIItemSerializer.prefix);
        CMIItemSerializer.pmodel = Pattern.compile("^(?i)(custommodeldata|custommodel|cm|cmd)\\" + CMIItemSerializer.prefix);
        CMIItemSerializer.headCache = new ConcurrentHashMap<String, ItemStack>();
        ownExpresion = Pattern.compile("(;.+\\{)");
        ptr = Pattern.compile("(\\{).+(\\})");
        datePattern = Pattern.compile("\\%date/(.*?)\\%");
        randomPattern = Pattern.compile("\\%rand/(.*?)\\%");
        nummberFormatter = new DecimalFormat("#0.0");
        CMIItemSerializer.random = new Random();
        CMIItemSerializer.tempReplacer = null;
    }
}
