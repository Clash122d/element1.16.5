// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Items;

import net.Zrips.CMILib.Messages.CMIMessages;
import org.bukkit.plugin.Plugin;
import net.Zrips.CMILib.FileHandler.ConfigReader;
import java.io.File;
import org.bukkit.inventory.Recipe;
import com.Zrips.CMI.Modules.Skin.CMISkin;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.Player;
import java.util.regex.Matcher;
import net.Zrips.CMILib.Enchants.CMIEnchantment;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.potion.PotionData;
import org.bukkit.inventory.meta.PotionMeta;
import net.Zrips.CMILib.Colors.CMIChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.event.inventory.InventoryType;
import net.Zrips.CMILib.NBT.CMINBT;
import com.Zrips.CMI.CMI;
import org.bukkit.inventory.meta.ItemMeta;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import org.bukkit.Bukkit;
import java.util.UUID;
import org.bukkit.inventory.meta.SkullMeta;
import java.util.List;
import java.util.Collections;
import net.Zrips.CMILib.CMILibConfig;
import net.Zrips.CMILib.Entities.CMIEntityType;
import java.util.regex.Pattern;
import java.util.Iterator;
import org.bukkit.potion.PotionType;
import net.Zrips.CMILib.Version.Version;
import org.bukkit.inventory.ItemStack;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Material;
import java.util.HashMap;
import net.Zrips.CMILib.CMILib;

public class ItemManager
{
    private CMILib plugin;
    static HashMap<Material, CMIMaterial> byRealMaterial;
    static HashMap<Integer, CMIMaterial> byId;
    static HashMap<String, CMIMaterial> byName;
    ConcurrentHashMap<String, ItemStack> headCache;
    
    public ItemManager(final CMILib plugin) {
        this.headCache = new ConcurrentHashMap<String, ItemStack>();
        this.plugin = plugin;
    }
    
    @Deprecated
    public HashMap<Integer, CMIMaterial> idMap() {
        return ItemManager.byId;
    }
    
    public HashMap<String, CMIMaterial> NameMap() {
        return ItemManager.byName;
    }
    
    public void load() {
        ItemManager.byRealMaterial.clear();
        for (final CMIMaterial one : CMIMaterial.values()) {
            if (one != null) {
                if (!Version.isCurrentEqualOrHigher(Version.v1_13_R1) || !one.isLegacy()) {
                    one.updateMaterial();
                    final Material mat = one.getMaterial();
                    if (mat != null) {
                        final short data = one.getLegacyData();
                        final Integer legacyId = one.getLegacyId();
                        final String cmiName = one.getName().replace("_", "").replace(" ", "").toLowerCase();
                        final String materialName = one.toString().replace("_", "").replace(" ", "").toLowerCase();
                        String mojangName = null;
                        try {
                            if (Version.isCurrentEqualOrLower(Version.v1_14_R1) || mat.isItem()) {
                                mojangName = this.plugin.getReflectionManager().getItemMinecraftName(new ItemStack(mat));
                            }
                        }
                        catch (final Exception | Error e) {
                            e.printStackTrace();
                        }
                        if (mojangName == null) {
                            mojangName = mat.toString();
                        }
                        mojangName = ((mojangName == null) ? mat.toString().replace("_", "").replace(" ", "").toLowerCase() : mojangName.replace("_", "").replace(" ", "").toLowerCase());
                        if (one.isCanHavePotionType()) {
                            for (final PotionType potType : PotionType.values()) {
                                ItemManager.byName.put(cmiName + ":" + potType.toString().toLowerCase(), one);
                            }
                        }
                        if (ItemManager.byName.containsKey(cmiName) && Version.isCurrentEqualOrLower(Version.v1_13_R1)) {
                            ItemManager.byName.put(cmiName + ":" + data, one);
                        }
                        else {
                            ItemManager.byName.put(cmiName, one);
                        }
                        ItemManager.byName.put(materialName, one);
                        if (Version.isCurrentEqualOrLower(Version.v1_13_R1) && !ItemManager.byName.containsKey(cmiName + ":" + data)) {
                            ItemManager.byName.put(cmiName + ":" + data, one);
                        }
                        if (!one.getLegacyNames().isEmpty()) {
                            for (final String oneL : one.getLegacyNames()) {
                                final String legacyName = oneL.replace("_", "").replace(" ", "").toLowerCase();
                                if (Version.isCurrentEqualOrLower(Version.v1_13_R1) && (ItemManager.byName.containsKey(legacyName) || data > 0)) {
                                    ItemManager.byName.put(legacyName + ":" + data, one);
                                }
                                ItemManager.byName.put(legacyName, one);
                            }
                        }
                        if (ItemManager.byName.containsKey(mojangName) && Version.isCurrentEqualOrLower(Version.v1_13_R1)) {
                            ItemManager.byName.put(mojangName + ":" + data, one);
                        }
                        else {
                            ItemManager.byName.put(mojangName, one);
                        }
                        if (Version.isCurrentEqualOrLower(Version.v1_13_R1)) {
                            final Integer id = one.getId();
                            if (ItemManager.byName.containsKey(String.valueOf(id)) || data > 0) {
                                ItemManager.byName.put(id + ":" + data, one);
                            }
                            else {
                                ItemManager.byName.put(String.valueOf(id), one);
                            }
                            if (!ItemManager.byId.containsKey(id)) {
                                ItemManager.byId.put(id, one);
                            }
                            if (!ItemManager.byId.containsKey(one.getLegacyId())) {
                                ItemManager.byId.put(one.getLegacyId(), one);
                            }
                            if (one.getLegacyData() == 0) {
                                ItemManager.byId.put(one.getLegacyId(), one);
                            }
                            if (ItemManager.byName.containsKey(String.valueOf(legacyId)) || data > 0) {
                                ItemManager.byName.put(legacyId + ":" + data, one);
                            }
                            else {
                                ItemManager.byName.put(String.valueOf(legacyId), one);
                            }
                        }
                        ItemManager.byRealMaterial.put(mat, one);
                    }
                }
            }
        }
    }
    
    @Deprecated
    public CMIItemStack getItem(final Material mat) {
        final CMIMaterial cmat = CMIMaterial.get(mat);
        if (cmat == null || cmat.equals(CMIMaterial.NONE)) {
            return null;
        }
        return new CMIItemStack(cmat);
    }
    
    public CMIItemStack getItem(final CMIMaterial mat) {
        if (mat == null || mat.equals(CMIMaterial.NONE)) {
            return null;
        }
        return new CMIItemStack(mat);
    }
    
    public CMIItemStack getItem(ItemStack item) {
        if (item == null) {
            item = new ItemStack(Material.AIR);
        }
        final CMIItemStack cm = this.getItem(CMIMaterial.get(item));
        if (cm == null) {
            return new CMIItemStack(item.getType());
        }
        cm.setItemStack(item);
        return cm;
    }
    
    public void clearHeadCache() {
        this.headCache.clear();
    }
    
    public CMIItemStack getItem(final String name) {
        return this.getItem(name, null);
    }
    
    public CMIItemStack getItem(String name, final CMIAsyncHead ahead) {
        if (name == null) {
            return null;
        }
        CMIItemStack cm = null;
        final String original = name.replace("minecraft:", "");
        name = name.replace("minecraft:", "");
        name = name.replace("_", "");
        Integer amount = null;
        CMIEntityType entityType = null;
        String tag = null;
        if (name.contains("{") && name.contains("}")) {
            final Pattern ptr = Pattern.compile("(\\{).+(\\})");
            final Matcher match = ptr.matcher(name);
            if (match.find()) {
                tag = match.group();
                name = name.replace(match.group(), "");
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
        if (name.contains(":")) {
            final CMIMaterial mat = ItemManager.byName.get(name);
            if (mat != null) {
                return new CMIItemStack(mat);
            }
            try {
                subdata = name.split(":")[1];
            }
            catch (final Throwable t) {}
        }
        if (name.contains(">")) {
            final String[] split2 = name.split(">");
            if (split2.length > 1) {
                final String a2 = name.split(">")[1];
                try {
                    amount = Integer.parseInt(a2);
                }
                catch (final Exception ex2) {}
            }
            name = name.split(">")[0];
        }
        short data = -999;
        Label_0507: {
            if (!name.contains(":")) {
                if (!name.contains("-")) {
                    break Label_0507;
                }
            }
            try {
                data = (short)Integer.parseInt(name.split(":")[1]);
            }
            catch (final Exception ex3) {}
            try {
                if (name.contains(":")) {
                    entityType = CMIEntityType.getByName(name.split(":")[1]);
                }
                else if (name.contains("-")) {
                    entityType = CMIEntityType.getByName(name.split("-")[1]);
                }
                if (entityType != null) {
                    data = (short)entityType.getId();
                }
                else if (name.split(":")[1].equalsIgnoreCase("random") && !CMILibConfig.mysterySpawners.isEmpty()) {
                    Collections.shuffle(CMILibConfig.mysterySpawners);
                    entityType = CMIEntityType.getByName(CMILibConfig.mysterySpawners.get(0));
                    if (entityType != null) {
                        data = (short)entityType.getId();
                    }
                }
            }
            catch (final Exception ex4) {}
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
            case "playerhead": {
                cm = CMIMaterial.PLAYER_HEAD.newCMIItemStack();
                data = 3;
                if (!original.contains(":")) {
                    break;
                }
                final ItemStack old = this.headCache.get(original);
                if (old != null && (ahead == null || !ahead.isIgnoreCached())) {
                    cm.setItemStack(old);
                    break;
                }
                final String[] split3 = original.split(":");
                if (split3.length <= 1) {
                    break;
                }
                final String d = split3[1];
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
                    this.headCache.put(original, skull);
                    cm.setItemStack(skull);
                    break;
                }
                final ItemStack skull2 = CMIMaterial.PLAYER_HEAD.newItemStack();
                SkullMeta skullMeta = (SkullMeta)skull2.getItemMeta();
                if (d.length() == 36) {
                    try {
                        final OfflinePlayer offPlayer = Bukkit.getOfflinePlayer(UUID.fromString(d));
                        if (offPlayer == null || offPlayer.getName() == null) {
                            if (ahead != null) {
                                ahead.setAsyncHead(true);
                            }
                            CMIScheduler.get().runTaskAsynchronously(() -> {
                                final OfflinePlayer offlineP = Bukkit.getOfflinePlayer(d);
                                if (offlineP != null) {
                                    ItemStack lskull = skull;
                                    final SkullMeta lskullMeta = (SkullMeta)lskull.getItemMeta();
                                    lskullMeta.setOwningPlayer(offlineP);
                                    lskull.setItemMeta((ItemMeta)lskullMeta);
                                    if (Version.isCurrentEqualOrHigher(Version.v1_17_R1) && CMILib.getInstance().isCmiPresent()) {
                                        final CMISkin skin = CMI.getInstance().getSkinManager().getSkin(d);
                                        if (skin != null) {
                                            lskull = CMILib.getInstance().getReflectionManager().setSkullTexture(lskull, offlineP.getName(), skin.getSkin());
                                            final SkullMeta lskullMeta2 = (SkullMeta)lskull.getItemMeta();
                                        }
                                    }
                                    final CMINBT nbt = new CMINBT(lskull);
                                    final ItemStack lskull2 = (ItemStack)nbt.setString("SkullOwner.Name", offlineP.getName());
                                    this.headCache.put(original, lskull2);
                                    Bukkit.createInventory((InventoryHolder)null, InventoryType.CHEST, "").addItem(new ItemStack[] { lskull2 });
                                    final SkullMeta smeta = (SkullMeta)lskull2.getItemMeta();
                                    lskull2.setItemMeta((ItemMeta)smeta);
                                    this.headCache.put(original, lskull2);
                                    if (ahead != null) {
                                        ahead.afterAsyncUpdate(lskull2);
                                    }
                                }
                                return;
                            });
                        }
                        else {
                            skullMeta.setOwningPlayer(offPlayer);
                            skull2.setItemMeta((ItemMeta)skullMeta);
                            cm.setItemStack(skull2);
                            this.headCache.put(original, skull2);
                        }
                    }
                    catch (final Exception ex5) {}
                    break;
                }
                if (Version.isCurrentEqualOrHigher(Version.v1_16_R3)) {
                    if (((ahead != null && !ahead.isForce()) || ahead == null) && Bukkit.getPlayer(d) != null) {
                        final Player player = Bukkit.getPlayer(d);
                        skullMeta.setOwningPlayer((OfflinePlayer)player);
                        skull2.setItemMeta((ItemMeta)skullMeta);
                        this.headCache.put(original, skull2);
                        if (ahead != null) {
                            ahead.afterAsyncUpdate(skull2);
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
                            CMIScheduler.get().runTaskAsynchronously(() -> {
                                final OfflinePlayer offlineP2 = Bukkit.getOfflinePlayer(d);
                                if (offlineP2 != null) {
                                    ItemStack lskull3 = skull;
                                    final SkullMeta lskullMeta3 = (SkullMeta)lskull3.getItemMeta();
                                    lskullMeta3.setOwningPlayer(offlineP2);
                                    lskull3.setItemMeta((ItemMeta)lskullMeta3);
                                    if (Version.isCurrentEqualOrHigher(Version.v1_17_R1) && CMILib.getInstance().isCmiPresent()) {
                                        final CMISkin skin2 = CMI.getInstance().getSkinManager().getSkin(offlineP2.getName());
                                        if (skin2 != null) {
                                            lskull3 = CMILib.getInstance().getReflectionManager().setSkullTexture(lskull3, offlineP2.getName(), skin2.getSkin());
                                            final SkullMeta lskullMeta4 = (SkullMeta)lskull3.getItemMeta();
                                        }
                                    }
                                    final CMINBT nbt2 = new CMINBT(lskull3);
                                    final ItemStack lskull4 = (ItemStack)nbt2.setString("SkullOwner.Name", offlineP2.getName());
                                    this.headCache.put(original, lskull4);
                                    Bukkit.createInventory((InventoryHolder)null, InventoryType.CHEST, "").addItem(new ItemStack[] { lskull4 });
                                    final SkullMeta smeta2 = (SkullMeta)lskull4.getItemMeta();
                                    lskull4.setItemMeta((ItemMeta)smeta2);
                                    this.headCache.put(original, lskull4);
                                    if (ahead != null) {
                                        ahead.afterAsyncUpdate(lskull4);
                                    }
                                }
                                return;
                            });
                        }
                    }
                }
                else {
                    skullMeta.setOwner(d);
                    skull2.setItemMeta((ItemMeta)skullMeta);
                    cm.setItemStack(skull2);
                    this.headCache.put(original, skull2);
                }
                if (ahead == null || !ahead.isAsyncHead()) {
                    skull2.setItemMeta((ItemMeta)skullMeta);
                    this.headCache.put(original, skull2);
                    break;
                }
                break;
            }
        }
        CMIMaterial cmat = CMIMaterial.get((subdata == null) ? name : (name + ":" + subdata));
        if (cmat == null || cmat.equals(CMIMaterial.NONE)) {
            cmat = CMIMaterial.get(name);
        }
        if (cmat != null && !cmat.equals(CMIMaterial.NONE) && (cm == null || cm.getCMIType().isNone())) {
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
                final Material match2 = Material.matchMaterial(original);
                if (match2 != null && new CMIItemStack(match2).getItemStack() != null) {
                    cm = new CMIItemStack(match2);
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            if (cm == null) {
                try {
                    final Material match2 = Material.matchMaterial(original.split(":", 2)[0]);
                    if (match2 != null && (Version.isCurrentLower(Version.v1_13_R1) || (!CMIMaterial.get(match2).isLegacy() && CMIMaterial.get(match2) != CMIMaterial.NONE))) {
                        cm = new CMIItemStack(match2);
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
        if (ncm != null && data != -999) {
            if (ncm.getMaxDurability() > 15) {
                ncm.setData((short)0);
            }
            else {
                ncm.setData(data);
            }
        }
        if (ncm != null && tag != null) {
            ncm.setTag(CMIChatColor.translate(tag));
        }
        if (ncm != null && amount != null) {
            ncm.setAmount(amount);
        }
        if (ncm != null && subdata != null) {
            if (ncm.getCMIType().isPotion() || ncm.getCMIType().equals(CMIMaterial.SPLASH_POTION) || ncm.getCMIType().equals(CMIMaterial.TIPPED_ARROW)) {
                Integer d2 = null;
                PotionEffectType type2 = null;
                Boolean upgraded = false;
                Boolean extended = false;
                final String[] split4 = subdata.split("-");
                try {
                    d2 = Integer.parseInt((split4.length > 0) ? split4[0] : subdata);
                    type2 = CMIPotionEffect.getById(d2);
                }
                catch (final Exception ex6) {}
                try {
                    final String n = ((split4.length > 0) ? split4[0] : subdata).replace("_", "");
                    if (type2 == null) {
                        type2 = CMIPotionEffect.get(n);
                    }
                    if (split4.length > 1) {
                        try {
                            upgraded = Boolean.parseBoolean(split4[1]);
                        }
                        catch (final Exception ex7) {}
                    }
                    if (split4.length > 2) {
                        try {
                            extended = Boolean.parseBoolean(split4[2]);
                        }
                        catch (final Exception ex8) {}
                    }
                    final ItemStack item = ncm.getItemStack();
                    if (extended && upgraded) {
                        extended = false;
                    }
                    final PotionMeta meta = (PotionMeta)item.getItemMeta();
                    final PotionType potionType = CMIPotionType.get(type2);
                    if (potionType != null) {
                        meta.setBasePotionData(new PotionData(potionType, (boolean)extended, (boolean)upgraded));
                    }
                    if (CMIMaterial.TIPPED_ARROW.equals(CMIMaterial.get(item)) && potionType != null) {
                        if (!potionType.isExtendable()) {
                            extended = false;
                        }
                        if (!potionType.isUpgradeable()) {
                            upgraded = false;
                        }
                        meta.setBasePotionData(new PotionData(potionType, (boolean)extended, (boolean)upgraded));
                    }
                    item.setItemMeta((ItemMeta)meta);
                }
                catch (final Exception e2) {
                    e2.printStackTrace();
                }
            }
            if (ncm.getItemStack().getItemMeta() instanceof EnchantmentStorageMeta) {
                final EnchantmentStorageMeta meta2 = (EnchantmentStorageMeta)ncm.getItemStack().getItemMeta();
                final List<String> split5 = new ArrayList<String>();
                if (subdata.contains(";")) {
                    split5.addAll(Arrays.asList(subdata.split(";")));
                }
                else {
                    split5.add(subdata);
                }
                for (final String one : split5) {
                    Enchantment type3 = null;
                    Integer level = 1;
                    if (one.contains("x")) {
                        try {
                            level = Integer.parseInt(one.split("x")[one.split("x").length - 1]);
                            type3 = CMIEnchantment.get(one.substring(0, one.length() - ("x" + level).length()));
                        }
                        catch (final Exception ex9) {}
                    }
                    else {
                        type3 = CMIEnchantment.get(one);
                    }
                    if (type3 == null) {
                        continue;
                    }
                    meta2.addStoredEnchant(type3, (int)level, true);
                }
                ncm.getItemStack().setItemMeta((ItemMeta)meta2);
            }
        }
        return ncm;
    }
    
    public List<Recipe> getAllRecipes() {
        final List<Recipe> results = new ArrayList<Recipe>();
        final Iterator<Recipe> iter = Bukkit.recipeIterator();
        while (iter.hasNext()) {
            final Recipe recipe = iter.next();
            results.add(recipe);
        }
        return results;
    }
    
    public List<Recipe> getRecipesFor(final ItemStack result) {
        final List<Recipe> results = new ArrayList<Recipe>();
        final Iterator<Recipe> iter = Bukkit.recipeIterator();
        while (iter.hasNext()) {
            final Recipe recipe = iter.next();
            final ItemStack stack = recipe.getResult();
            if (stack.getType() != result.getType()) {
                continue;
            }
            if (result.getDurability() != -1 && result.getDurability() != stack.getDurability()) {
                continue;
            }
            results.add(recipe);
        }
        return results;
    }
    
    public Material getMaterial(final String name) {
        final CMIItemStack cm = this.getItem(name);
        if (cm == null) {
            return Material.AIR;
        }
        return cm.getType();
    }
    
    public void loadLocale() {
        final String path = "Translations" + File.separator + "Items";
        final File cc = new File(CMILib.getInstance().getDataFolder(), path);
        if (!cc.isDirectory()) {
            cc.mkdir();
        }
        ConfigReader locale = null;
        try {
            locale = new ConfigReader((Plugin)CMILib.getInstance(), path + File.separator + "items_" + CMILibConfig.lang + ".yml");
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        if (locale == null && !CMILibConfig.lang.equalsIgnoreCase("EN")) {
            CMIMessages.consoleMessage("Failed to load item name (" + CMILibConfig.lang + ") locale file. Trying to default to EN version");
            try {
                locale = new ConfigReader((Plugin)CMILib.getInstance(), path + File.separator + "items_EN.yml");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        if (locale == null) {
            CMIMessages.consoleMessage("Failed to load item name locale file");
            return;
        }
        for (final CMIMaterial one : CMIMaterial.values()) {
            if (!one.isLegacy()) {
                if (!one.isNone()) {
                    final String name = locale.get(one.toString(), one.getName());
                    if (!name.equals(one.getName())) {
                        one.setTranslatedName(name);
                    }
                }
            }
        }
        locale.save();
    }
    
    static {
        ItemManager.byRealMaterial = new HashMap<Material, CMIMaterial>();
        ItemManager.byId = new HashMap<Integer, CMIMaterial>();
        ItemManager.byName = new HashMap<String, CMIMaterial>();
    }
}
