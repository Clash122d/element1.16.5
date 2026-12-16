// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import java.util.HashMap;
import net.ess3.provider.ItemUnbreakableProvider;
import org.bukkit.block.BlockState;
import org.bukkit.block.Banner;
import org.bukkit.inventory.meta.BlockStateMeta;
import net.ess3.provider.BannerDataProvider;
import org.bukkit.inventory.meta.BannerMeta;
import org.bukkit.block.banner.PatternType;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.enchantments.Enchantment;
import net.ess3.provider.PotionMetaProvider;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.inventory.ItemFlag;
import com.earth2me.essentials.textreader.IText;
import org.bukkit.Color;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import java.util.Collection;
import com.earth2me.essentials.utils.NumberUtil;
import org.bukkit.Material;
import com.earth2me.essentials.textreader.BookPager;
import com.earth2me.essentials.textreader.BookInput;
import org.bukkit.inventory.meta.BookMeta;
import java.util.Locale;
import com.earth2me.essentials.utils.MaterialUtil;
import java.util.List;
import java.util.ArrayList;
import com.earth2me.essentials.utils.FormatUtil;
import org.bukkit.inventory.meta.FireworkEffectMeta;
import org.bukkit.inventory.meta.FireworkMeta;
import java.util.Arrays;
import com.google.common.base.Joiner;
import net.ess3.api.TranslatableException;
import java.util.logging.Level;
import com.earth2me.essentials.utils.VersionUtil;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import net.ess3.api.IEssentials;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.inventory.ItemStack;
import java.util.regex.Pattern;
import org.bukkit.FireworkEffect;
import org.bukkit.DyeColor;
import java.util.Map;

public class MetaItemStack
{
    private static final Map<String, DyeColor> colorMap;
    private static final Map<String, FireworkEffect.Type> fireworkShape;
    private static boolean useNewSkullMethod;
    private static final transient Pattern splitPattern;
    private static final transient Pattern hexPattern;
    private ItemStack stack;
    private FireworkEffect.Builder builder;
    private PotionEffectType pEffectType;
    private PotionEffect pEffect;
    private boolean validFirework;
    private boolean validFireworkCharge;
    private boolean validPotionEffect;
    private boolean validPotionDuration;
    private boolean validPotionPower;
    private boolean isSplashPotion;
    private boolean completePotion;
    private int power;
    private int duration;
    
    public MetaItemStack(final ItemStack stack) {
        this.builder = FireworkEffect.builder();
        this.validFirework = false;
        this.validFireworkCharge = false;
        this.validPotionEffect = false;
        this.validPotionDuration = false;
        this.validPotionPower = false;
        this.isSplashPotion = false;
        this.completePotion = false;
        this.power = 1;
        this.duration = 120;
        this.stack = stack.clone();
    }
    
    private static void setSkullOwner(final IEssentials ess, final ItemStack stack, final String owner) {
        if (!(stack.getItemMeta() instanceof SkullMeta)) {
            return;
        }
        final SkullMeta meta = (SkullMeta)stack.getItemMeta();
        if (MetaItemStack.useNewSkullMethod) {
            try {
                meta.setOwningPlayer(ess.getServer().getOfflinePlayer(owner));
                stack.setItemMeta((ItemMeta)meta);
                return;
            }
            catch (final NoSuchMethodError e) {
                MetaItemStack.useNewSkullMethod = false;
            }
        }
        meta.setOwner(owner);
        stack.setItemMeta((ItemMeta)meta);
    }
    
    public ItemStack getItemStack() {
        return this.stack;
    }
    
    public boolean isValidFirework() {
        return this.validFirework;
    }
    
    public boolean isValidPotion() {
        return this.validPotionEffect && this.validPotionDuration && this.validPotionPower;
    }
    
    public FireworkEffect.Builder getFireworkBuilder() {
        return this.builder;
    }
    
    public PotionEffect getPotionEffect() {
        return this.pEffect;
    }
    
    public boolean completePotion() {
        return this.completePotion;
    }
    
    private void resetPotionMeta() {
        this.pEffect = null;
        this.pEffectType = null;
        this.validPotionEffect = false;
        this.validPotionDuration = false;
        this.validPotionPower = false;
        this.isSplashPotion = false;
        this.completePotion = true;
    }
    
    public boolean canSpawn(final IEssentials ess) {
        if (VersionUtil.PRE_FLATTENING) {
            try {
                ess.getServer().getUnsafe().modifyItemStack(this.stack.clone(), "{}");
                return true;
            }
            catch (final NoSuchMethodError nsme) {
                return true;
            }
            catch (final Throwable npe) {
                if (ess.getSettings().isDebug()) {
                    ess.getLogger().log(Level.INFO, "Itemstack is invalid", npe);
                }
                return false;
            }
        }
        return this.stack.getType().isItem();
    }
    
    public void parseStringMeta(final CommandSource sender, final boolean allowUnsafe, final String[] string, final int fromArg, final IEssentials ess) throws Exception {
        final boolean nbtIsKill = VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_20_6_R01);
        if (string[fromArg].startsWith("{") && this.hasMetaPermission(sender, "vanilla", false, true, ess)) {
            if (nbtIsKill) {
                throw new TranslatableException("noMetaNbtKill", new Object[0]);
            }
            try {
                this.stack = ess.getServer().getUnsafe().modifyItemStack(this.stack, Joiner.on(' ').join((Iterable)Arrays.asList(string).subList(fromArg, string.length)));
                return;
            }
            catch (final NullPointerException npe) {
                if (ess.getSettings().isDebug()) {
                    ess.getLogger().log(Level.INFO, "Itemstack is invalid", npe);
                }
                return;
            }
            catch (final NoSuchMethodError nsme) {
                throw new TranslatableException(nsme, "noMetaJson", new Object[0]);
            }
            catch (final Throwable throwable) {
                throw new Exception(throwable.getMessage(), throwable);
            }
        }
        if (string[fromArg].startsWith("[") && this.hasMetaPermission(sender, "vanilla", false, true, ess)) {
            if (!nbtIsKill) {
                throw new TranslatableException("noMetaComponents", new Object[0]);
            }
            try {
                final String components = Joiner.on(' ').join((Iterable)Arrays.asList(string).subList(fromArg, string.length));
                this.stack = ess.getServer().getUnsafe().modifyItemStack(this.stack, this.stack.getType().getKey() + components);
                return;
            }
            catch (final NullPointerException npe) {
                if (ess.getSettings().isDebug()) {
                    ess.getLogger().log(Level.INFO, "Itemstack is invalid", npe);
                }
                return;
            }
            catch (final Throwable throwable) {
                throw new Exception(throwable.getMessage(), throwable);
            }
        }
        for (int i = fromArg; i < string.length; ++i) {
            this.addStringMeta(sender, allowUnsafe, string[i], ess);
        }
        if (this.validFirework) {
            if (!this.hasMetaPermission(sender, "firework", true, true, ess)) {
                throw new TranslatableException("noMetaFirework", new Object[0]);
            }
            final FireworkEffect effect = this.builder.build();
            final FireworkMeta fmeta = (FireworkMeta)this.stack.getItemMeta();
            fmeta.addEffect(effect);
            if (fmeta.getEffects().size() > 1 && !this.hasMetaPermission(sender, "firework-multiple", true, true, ess)) {
                throw new TranslatableException("multipleCharges", new Object[0]);
            }
            this.stack.setItemMeta((ItemMeta)fmeta);
        }
        if (this.validFireworkCharge) {
            if (!this.hasMetaPermission(sender, "firework", true, true, ess)) {
                throw new TranslatableException("noMetaFirework", new Object[0]);
            }
            final FireworkEffect effect = this.builder.build();
            final FireworkEffectMeta meta = (FireworkEffectMeta)this.stack.getItemMeta();
            meta.setEffect(effect);
            this.stack.setItemMeta((ItemMeta)meta);
        }
    }
    
    public void addStringMeta(final CommandSource sender, final boolean allowUnsafe, final String string, final IEssentials ess) throws Exception {
        final String[] split = MetaItemStack.splitPattern.split(string, 2);
        if (split.length < 1) {
            return;
        }
        if (split.length > 1 && split[0].equalsIgnoreCase("name") && this.hasMetaPermission(sender, "name", false, true, ess)) {
            final String displayName = FormatUtil.replaceFormat(split[1].replaceAll("(?<!\\\\)_", " ").replace("\\_", "_"));
            final ItemMeta meta = this.stack.getItemMeta();
            meta.setDisplayName(displayName);
            this.stack.setItemMeta(meta);
        }
        else if (split.length > 1 && (split[0].equalsIgnoreCase("lore") || split[0].equalsIgnoreCase("desc")) && this.hasMetaPermission(sender, "lore", false, true, ess)) {
            final List<String> lore = new ArrayList<String>();
            for (final String line : split[1].split("(?<!\\\\)\\|")) {
                lore.add(FormatUtil.replaceFormat(line.replaceAll("(?<!\\\\)_", " ").replace("\\_", "_").replace("\\|", "|")));
            }
            final ItemMeta meta = this.stack.getItemMeta();
            meta.setLore((List)lore);
            this.stack.setItemMeta(meta);
        }
        else if ((split[0].equalsIgnoreCase("custom-model-data") || split[0].equalsIgnoreCase("cmd")) && this.hasMetaPermission(sender, "custom-model-data", false, true, ess)) {
            if (VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_14_R01)) {
                final int value = (split.length <= 1) ? 0 : Integer.parseInt(split[1]);
                final ItemMeta meta = this.stack.getItemMeta();
                meta.setCustomModelData(Integer.valueOf(value));
                this.stack.setItemMeta(meta);
            }
        }
        else if (split[0].equalsIgnoreCase("unbreakable") && this.hasMetaPermission(sender, "unbreakable", false, true, ess)) {
            final boolean value2 = split.length <= 1 || Boolean.parseBoolean(split[1]);
            this.setUnbreakable(ess, this.stack, value2);
        }
        else if (split.length > 1 && (split[0].equalsIgnoreCase("player") || split[0].equalsIgnoreCase("owner")) && this.hasMetaPermission(sender, "head", false, true, ess)) {
            if (!MaterialUtil.isPlayerHead(this.stack)) {
                throw new TranslatableException("onlyPlayerSkulls", new Object[0]);
            }
            final String owner = split[1];
            setSkullOwner(ess, this.stack, owner);
        }
        else if (split.length > 1 && split[0].equalsIgnoreCase("book") && MaterialUtil.isEditableBook(this.stack.getType()) && (this.hasMetaPermission(sender, "book", true, true, ess) || this.hasMetaPermission(sender, "chapter-" + split[1].toLowerCase(Locale.ENGLISH), true, true, ess))) {
            final BookMeta meta2 = (BookMeta)this.stack.getItemMeta();
            final IText input = new BookInput("book", true, ess);
            final BookPager pager = new BookPager(input);
            if (this.stack.getType() == Material.WRITTEN_BOOK) {
                if (!meta2.hasAuthor()) {
                    meta2.setAuthor((sender == null) ? Console.getInstance().getDisplayName() : sender.getPlayer().getName());
                }
                if (!meta2.hasTitle()) {
                    final String title = FormatUtil.replaceFormat(split[1].replace('_', ' '));
                    meta2.setTitle((title.length() > 32) ? title.substring(0, 32) : title);
                }
            }
            final List<String> pages = pager.getPages(split[1]);
            meta2.setPages((List)pages);
            this.stack.setItemMeta((ItemMeta)meta2);
        }
        else if (split.length > 1 && split[0].equalsIgnoreCase("author") && this.stack.getType() == Material.WRITTEN_BOOK && this.hasMetaPermission(sender, "author", false, true, ess)) {
            final String author = FormatUtil.replaceFormat(split[1]);
            final BookMeta meta3 = (BookMeta)this.stack.getItemMeta();
            meta3.setAuthor(author);
            this.stack.setItemMeta((ItemMeta)meta3);
        }
        else if (split.length > 1 && split[0].equalsIgnoreCase("title") && this.stack.getType() == Material.WRITTEN_BOOK && this.hasMetaPermission(sender, "title", false, true, ess)) {
            final String title2 = FormatUtil.replaceFormat(split[1].replaceAll("(?<!\\\\)_", " ").replace("\\_", "_"));
            final BookMeta meta3 = (BookMeta)this.stack.getItemMeta();
            meta3.setTitle(title2);
            this.stack.setItemMeta((ItemMeta)meta3);
        }
        else if (split.length > 1 && split[0].startsWith("page") && split[0].length() > 4 && MaterialUtil.isEditableBook(this.stack.getType()) && this.hasMetaPermission(sender, "page", false, true, ess)) {
            final int page = NumberUtil.isInt(split[0].substring(4)) ? (Integer.parseInt(split[0].substring(4)) - 1) : 0;
            final BookMeta meta3 = (BookMeta)this.stack.getItemMeta();
            final List<String> pages2 = meta3.hasPages() ? new ArrayList<String>(meta3.getPages()) : new ArrayList<String>();
            final List<String> lines = new ArrayList<String>();
            for (final String line2 : split[1].split("(?<!\\\\)\\|")) {
                lines.add(FormatUtil.replaceFormat(line2.replaceAll("(?<!\\\\)_", " ").replace("\\_", "_").replace("\\|", "|")));
            }
            final String content = String.join("\n", lines);
            if (page >= pages2.size()) {
                for (int i = 0; i <= page - pages2.size(); ++i) {
                    pages2.add("");
                }
            }
            pages2.set(page, content);
            meta3.setPages((List)pages2);
            this.stack.setItemMeta((ItemMeta)meta3);
        }
        else if (split.length > 1 && split[0].equalsIgnoreCase("power") && MaterialUtil.isFirework(this.stack.getType()) && this.hasMetaPermission(sender, "firework-power", false, true, ess)) {
            final int power = NumberUtil.isInt(split[1]) ? Integer.parseInt(split[1]) : 0;
            final FireworkMeta meta4 = (FireworkMeta)this.stack.getItemMeta();
            meta4.setPower((power > 3) ? 4 : power);
            this.stack.setItemMeta((ItemMeta)meta4);
        }
        else if (split.length > 1 && split[0].equalsIgnoreCase("itemflags") && this.hasMetaPermission(sender, "itemflags", false, true, ess)) {
            this.addItemFlags(string);
        }
        else if (MaterialUtil.isFirework(this.stack.getType())) {
            if (!this.parseEnchantmentStrings(sender, allowUnsafe, split, ess)) {
                this.addFireworkMeta(sender, false, string, ess);
            }
        }
        else if (MaterialUtil.isFireworkCharge(this.stack.getType())) {
            if (!this.parseEnchantmentStrings(sender, allowUnsafe, split, ess)) {
                this.addChargeMeta(sender, false, string, ess);
            }
        }
        else if (MaterialUtil.isPotion(this.stack.getType())) {
            if (split[0].equalsIgnoreCase("power") || !this.parseEnchantmentStrings(sender, allowUnsafe, split, ess)) {
                this.addPotionMeta(sender, false, string, ess);
            }
        }
        else if (MaterialUtil.isBanner(this.stack.getType())) {
            if (!this.parseEnchantmentStrings(sender, allowUnsafe, split, ess)) {
                this.addBannerMeta(sender, false, string, ess);
            }
        }
        else if (split.length > 1 && (split[0].equalsIgnoreCase("color") || split[0].equalsIgnoreCase("colour")) && MaterialUtil.isLeatherArmor(this.stack.getType())) {
            final String[] color = split[1].split("[|,]");
            if (color.length == 1 && (NumberUtil.isInt(color[0]) || color[0].startsWith("#"))) {
                final LeatherArmorMeta meta5 = (LeatherArmorMeta)this.stack.getItemMeta();
                final String input2 = color[0];
                if (input2.startsWith("#")) {
                    meta5.setColor(Color.fromRGB((int)Integer.valueOf(input2.substring(1, 3), 16), (int)Integer.valueOf(input2.substring(3, 5), 16), (int)Integer.valueOf(input2.substring(5, 7), 16)));
                }
                else {
                    meta5.setColor(Color.fromRGB(Integer.parseInt(input2)));
                }
                this.stack.setItemMeta((ItemMeta)meta5);
            }
            else {
                if (color.length != 3) {
                    throw new TranslatableException("leatherSyntax", new Object[0]);
                }
                final int red = NumberUtil.isInt(color[0]) ? Integer.parseInt(color[0]) : 0;
                final int green = NumberUtil.isInt(color[1]) ? Integer.parseInt(color[1]) : 0;
                final int blue = NumberUtil.isInt(color[2]) ? Integer.parseInt(color[2]) : 0;
                final LeatherArmorMeta meta6 = (LeatherArmorMeta)this.stack.getItemMeta();
                meta6.setColor(Color.fromRGB(red, green, blue));
                this.stack.setItemMeta((ItemMeta)meta6);
            }
        }
        else {
            this.parseEnchantmentStrings(sender, allowUnsafe, split, ess);
        }
    }
    
    public void addItemFlags(final String string) throws Exception {
        final String[] separate = MetaItemStack.splitPattern.split(string, 2);
        if (separate.length != 2) {
            throw new TranslatableException("invalidItemFlagMeta", new Object[] { string });
        }
        final String[] split = separate[1].split(",");
        final ItemMeta meta = this.stack.getItemMeta();
        for (final String s : split) {
            for (final ItemFlag flag : ItemFlag.values()) {
                if (s.equalsIgnoreCase(flag.name())) {
                    meta.addItemFlags(new ItemFlag[] { flag });
                }
            }
        }
        if (meta.getItemFlags().isEmpty()) {
            throw new TranslatableException("invalidItemFlagMeta", new Object[] { string });
        }
        this.stack.setItemMeta(meta);
    }
    
    private void addChargeMeta(final CommandSource sender, final boolean allowShortName, final String string, final IEssentials ess) throws Exception {
        final String[] split = MetaItemStack.splitPattern.split(string, 2);
        if (split.length < 2) {
            return;
        }
        if (split[0].equalsIgnoreCase("color") || split[0].equalsIgnoreCase("colour") || (allowShortName && split[0].equalsIgnoreCase("c"))) {
            final List<Color> primaryColors = new ArrayList<Color>();
            final String[] split2;
            final String[] colors = split2 = split[1].split(",");
            for (final String color : split2) {
                if (MetaItemStack.colorMap.containsKey(color.toUpperCase())) {
                    this.validFireworkCharge = true;
                    primaryColors.add(MetaItemStack.colorMap.get(color.toUpperCase()).getFireworkColor());
                }
                else {
                    if (!MetaItemStack.hexPattern.matcher(color).matches()) {
                        throw new TranslatableException("invalidFireworkFormat", new Object[] { split[1], split[0] });
                    }
                    this.validFireworkCharge = true;
                    primaryColors.add(Color.fromRGB((int)Integer.decode(color)));
                }
            }
            this.builder.withColor((Iterable)primaryColors);
        }
        else if (split[0].equalsIgnoreCase("shape") || split[0].equalsIgnoreCase("type") || (allowShortName && (split[0].equalsIgnoreCase("s") || split[0].equalsIgnoreCase("t")))) {
            FireworkEffect.Type finalEffect = null;
            split[1] = (split[1].equalsIgnoreCase("large") ? "BALL_LARGE" : split[1]);
            if (!MetaItemStack.fireworkShape.containsKey(split[1].toUpperCase())) {
                throw new TranslatableException("invalidFireworkFormat", new Object[] { split[1], split[0] });
            }
            finalEffect = MetaItemStack.fireworkShape.get(split[1].toUpperCase());
            if (finalEffect != null) {
                this.builder.with(finalEffect);
            }
        }
        else if (split[0].equalsIgnoreCase("fade") || (allowShortName && split[0].equalsIgnoreCase("f"))) {
            final List<Color> fadeColors = new ArrayList<Color>();
            final String[] split3;
            final String[] colors = split3 = split[1].split(",");
            for (final String color : split3) {
                if (MetaItemStack.colorMap.containsKey(color.toUpperCase())) {
                    fadeColors.add(MetaItemStack.colorMap.get(color.toUpperCase()).getFireworkColor());
                }
                else {
                    if (!MetaItemStack.hexPattern.matcher(color).matches()) {
                        throw new TranslatableException("invalidFireworkFormat", new Object[] { split[1], split[0] });
                    }
                    fadeColors.add(Color.fromRGB((int)Integer.decode(color)));
                }
            }
            if (!fadeColors.isEmpty()) {
                this.builder.withFade((Iterable)fadeColors);
            }
        }
        else if (split[0].equalsIgnoreCase("effect") || (allowShortName && split[0].equalsIgnoreCase("e"))) {
            final String[] split4;
            final String[] effects = split4 = split[1].split(",");
            for (final String effect : split4) {
                if (effect.equalsIgnoreCase("twinkle")) {
                    this.builder.flicker(true);
                }
                else {
                    if (!effect.equalsIgnoreCase("trail")) {
                        throw new TranslatableException("invalidFireworkFormat", new Object[] { split[1], split[0] });
                    }
                    this.builder.trail(true);
                }
            }
        }
    }
    
    public void addFireworkMeta(final CommandSource sender, final boolean allowShortName, final String string, final IEssentials ess) throws Exception {
        if (MaterialUtil.isFirework(this.stack.getType())) {
            final String[] split = MetaItemStack.splitPattern.split(string, 2);
            if (split.length < 2) {
                return;
            }
            if (split[0].equalsIgnoreCase("color") || split[0].equalsIgnoreCase("colour") || (allowShortName && split[0].equalsIgnoreCase("c"))) {
                if (this.validFirework) {
                    if (!this.hasMetaPermission(sender, "firework", true, true, ess)) {
                        throw new TranslatableException("noMetaFirework", new Object[0]);
                    }
                    final FireworkEffect effect = this.builder.build();
                    final FireworkMeta fmeta = (FireworkMeta)this.stack.getItemMeta();
                    fmeta.addEffect(effect);
                    if (fmeta.getEffects().size() > 1 && !this.hasMetaPermission(sender, "firework-multiple", true, true, ess)) {
                        throw new TranslatableException("multipleCharges", new Object[0]);
                    }
                    this.stack.setItemMeta((ItemMeta)fmeta);
                    this.builder = FireworkEffect.builder();
                }
                final List<Color> primaryColors = new ArrayList<Color>();
                final String[] split2;
                final String[] colors = split2 = split[1].split(",");
                for (final String color : split2) {
                    if (MetaItemStack.colorMap.containsKey(color.toUpperCase())) {
                        this.validFirework = true;
                        primaryColors.add(MetaItemStack.colorMap.get(color.toUpperCase()).getFireworkColor());
                    }
                    else {
                        if (!MetaItemStack.hexPattern.matcher(color).matches()) {
                            throw new TranslatableException("invalidFireworkFormat", new Object[] { split[1], split[0] });
                        }
                        this.validFirework = true;
                        primaryColors.add(Color.fromRGB((int)Integer.decode(color)));
                    }
                }
                this.builder.withColor((Iterable)primaryColors);
            }
            else if (split[0].equalsIgnoreCase("shape") || split[0].equalsIgnoreCase("type") || (allowShortName && (split[0].equalsIgnoreCase("s") || split[0].equalsIgnoreCase("t")))) {
                FireworkEffect.Type finalEffect = null;
                split[1] = (split[1].equalsIgnoreCase("large") ? "BALL_LARGE" : split[1]);
                if (!MetaItemStack.fireworkShape.containsKey(split[1].toUpperCase())) {
                    throw new TranslatableException("invalidFireworkFormat", new Object[] { split[1], split[0] });
                }
                finalEffect = MetaItemStack.fireworkShape.get(split[1].toUpperCase());
                if (finalEffect != null) {
                    this.builder.with(finalEffect);
                }
            }
            else if (split[0].equalsIgnoreCase("fade") || (allowShortName && split[0].equalsIgnoreCase("f"))) {
                final List<Color> fadeColors = new ArrayList<Color>();
                final String[] split3;
                final String[] colors = split3 = split[1].split(",");
                for (final String color : split3) {
                    if (MetaItemStack.colorMap.containsKey(color.toUpperCase())) {
                        fadeColors.add(MetaItemStack.colorMap.get(color.toUpperCase()).getFireworkColor());
                    }
                    else {
                        if (!MetaItemStack.hexPattern.matcher(color).matches()) {
                            throw new TranslatableException("invalidFireworkFormat", new Object[] { split[1], split[0] });
                        }
                        fadeColors.add(Color.fromRGB((int)Integer.decode(color)));
                    }
                }
                if (!fadeColors.isEmpty()) {
                    this.builder.withFade((Iterable)fadeColors);
                }
            }
            else if (split[0].equalsIgnoreCase("effect") || (allowShortName && split[0].equalsIgnoreCase("e"))) {
                final String[] split4;
                final String[] effects = split4 = split[1].split(",");
                for (final String effect2 : split4) {
                    if (effect2.equalsIgnoreCase("twinkle")) {
                        this.builder.flicker(true);
                    }
                    else {
                        if (!effect2.equalsIgnoreCase("trail")) {
                            throw new TranslatableException("invalidFireworkFormat", new Object[] { split[1], split[0] });
                        }
                        this.builder.trail(true);
                    }
                }
            }
        }
    }
    
    public void addPotionMeta(final CommandSource sender, final boolean allowShortName, final String string, final IEssentials ess) throws Exception {
        if (MaterialUtil.isPotion(this.stack.getType())) {
            final String[] split = MetaItemStack.splitPattern.split(string, 2);
            if (split.length < 2) {
                return;
            }
            if (split[0].equalsIgnoreCase("effect") || (allowShortName && split[0].equalsIgnoreCase("e"))) {
                this.pEffectType = Potions.getByName(split[1]);
                if (this.pEffectType == null || this.pEffectType.getName() == null) {
                    throw new TranslatableException("invalidPotionMeta", new Object[] { split[1] });
                }
                if (!this.hasMetaPermission(sender, "potions." + this.pEffectType.getName().toLowerCase(Locale.ENGLISH), true, false, ess)) {
                    throw new TranslatableException("noPotionEffectPerm", new Object[] { this.pEffectType.getName().toLowerCase(Locale.ENGLISH) });
                }
                this.validPotionEffect = true;
            }
            else if (split[0].equalsIgnoreCase("power") || (allowShortName && split[0].equalsIgnoreCase("p"))) {
                if (!NumberUtil.isInt(split[1])) {
                    throw new TranslatableException("invalidPotionMeta", new Object[] { split[1] });
                }
                this.validPotionPower = true;
                this.power = Integer.parseInt(split[1]);
                if (this.power > 0 && this.power < 4) {
                    --this.power;
                }
            }
            else if (split[0].equalsIgnoreCase("amplifier") || (allowShortName && split[0].equalsIgnoreCase("a"))) {
                if (!NumberUtil.isInt(split[1])) {
                    throw new TranslatableException("invalidPotionMeta", new Object[] { split[1] });
                }
                this.validPotionPower = true;
                this.power = Integer.parseInt(split[1]);
            }
            else if (split[0].equalsIgnoreCase("duration") || (allowShortName && split[0].equalsIgnoreCase("d"))) {
                if (!NumberUtil.isInt(split[1])) {
                    throw new TranslatableException("invalidPotionMeta", new Object[] { split[1] });
                }
                this.validPotionDuration = true;
                this.duration = Integer.parseInt(split[1]) * 20;
            }
            else if (split[0].equalsIgnoreCase("splash") || (allowShortName && split[0].equalsIgnoreCase("s"))) {
                this.isSplashPotion = Boolean.parseBoolean(split[1]);
            }
            if (this.isValidPotion()) {
                final PotionMeta pmeta = (PotionMeta)this.stack.getItemMeta();
                this.pEffect = this.pEffectType.createEffect(this.duration, this.power);
                if (pmeta.getCustomEffects().size() > 1 && !this.hasMetaPermission(sender, "potions.multiple", true, false, ess)) {
                    throw new TranslatableException("multiplePotionEffects", new Object[0]);
                }
                pmeta.addCustomEffect(this.pEffect, true);
                this.stack.setItemMeta((ItemMeta)pmeta);
                ess.provider(PotionMetaProvider.class).setSplashPotion(this.stack, this.isSplashPotion);
                this.resetPotionMeta();
            }
        }
    }
    
    private boolean parseEnchantmentStrings(final CommandSource sender, final boolean allowUnsafe, final String[] split, final IEssentials ess) throws Exception {
        final Enchantment enchantment = Enchantments.getByName(split[0]);
        if (enchantment == null) {
            return false;
        }
        if (this.hasMetaPermission(sender, "enchantments." + Enchantments.getRealName(enchantment), false, false, ess)) {
            int level = -1;
            if (split.length > 1) {
                try {
                    level = Integer.parseInt(split[1]);
                }
                catch (final NumberFormatException ex) {
                    level = -1;
                }
            }
            if (level < 0 || (!allowUnsafe && level > enchantment.getMaxLevel())) {
                level = enchantment.getMaxLevel();
            }
            this.addEnchantment(sender, allowUnsafe, enchantment, level);
        }
        return true;
    }
    
    public void addEnchantment(final CommandSource sender, final boolean allowUnsafe, final Enchantment enchantment, final int level) throws Exception {
        if (enchantment == null) {
            throw new TranslatableException("enchantmentNotFound", new Object[0]);
        }
        try {
            if (this.stack.getType().equals((Object)Material.ENCHANTED_BOOK)) {
                final EnchantmentStorageMeta meta = (EnchantmentStorageMeta)this.stack.getItemMeta();
                if (level == 0) {
                    meta.removeStoredEnchant(enchantment);
                }
                else {
                    meta.addStoredEnchant(enchantment, level, allowUnsafe);
                }
                this.stack.setItemMeta((ItemMeta)meta);
            }
            else if (level == 0) {
                this.stack.removeEnchantment(enchantment);
            }
            else if (allowUnsafe) {
                this.stack.addUnsafeEnchantment(enchantment, level);
            }
            else {
                this.stack.addEnchantment(enchantment, level);
            }
        }
        catch (final Exception ex) {
            throw new Exception("Enchantment " + Enchantments.getRealName(enchantment) + ": " + ex.getMessage(), ex);
        }
    }
    
    public Enchantment getEnchantment(final User user, final String name) throws Exception {
        final Enchantment enchantment = Enchantments.getByName(name);
        if (enchantment == null) {
            return null;
        }
        final String enchantmentName = Enchantments.getRealName(enchantment);
        if (!this.hasMetaPermission(user, "enchantments." + enchantmentName, true, false)) {
            throw new TranslatableException("enchantmentPerm", new Object[] { enchantmentName });
        }
        return enchantment;
    }
    
    public void addBannerMeta(final CommandSource sender, final boolean allowShortName, final String string, final IEssentials ess) throws Exception {
        if (MaterialUtil.isBanner(this.stack.getType()) && !this.stack.getType().toString().equals("SHIELD") && string != null) {
            final String[] split = MetaItemStack.splitPattern.split(string, 2);
            if (split.length < 2) {
                throw new TranslatableException("invalidBanner", new Object[] { split[1] });
            }
            PatternType patternType = null;
            try {
                patternType = PatternType.getByIdentifier(split[0]);
            }
            catch (final Exception ex) {}
            final BannerMeta meta = (BannerMeta)this.stack.getItemMeta();
            if (split[0].equalsIgnoreCase("basecolor")) {
                final Color color = Color.fromRGB(Integer.parseInt(split[1]));
                ess.provider(BannerDataProvider.class).setBaseColor(this.stack, DyeColor.getByColor(color));
            }
            else if (patternType != null) {
                final PatternType type = PatternType.getByIdentifier(split[0]);
                final DyeColor color2 = DyeColor.getByColor(Color.fromRGB(Integer.parseInt(split[1])));
                final org.bukkit.block.banner.Pattern pattern = new org.bukkit.block.banner.Pattern(color2, type);
                meta.addPattern(pattern);
            }
            this.stack.setItemMeta((ItemMeta)meta);
        }
        else if (this.stack.getType().toString().equals("SHIELD") && string != null) {
            final String[] split = MetaItemStack.splitPattern.split(string, 2);
            if (split.length < 2) {
                throw new TranslatableException("invalidBanner", new Object[] { split[1] });
            }
            PatternType patternType = null;
            try {
                patternType = PatternType.getByIdentifier(split[0]);
            }
            catch (final Exception ex2) {}
            final BlockStateMeta meta2 = (BlockStateMeta)this.stack.getItemMeta();
            final Banner banner = (Banner)meta2.getBlockState();
            if (split[0].equalsIgnoreCase("basecolor")) {
                final Color color3 = Color.fromRGB(Integer.parseInt(split[1]));
                banner.setBaseColor(DyeColor.getByColor(color3));
            }
            else if (patternType != null) {
                final PatternType type2 = PatternType.getByIdentifier(split[0]);
                final DyeColor color4 = DyeColor.getByColor(Color.fromRGB(Integer.parseInt(split[1])));
                final org.bukkit.block.banner.Pattern pattern2 = new org.bukkit.block.banner.Pattern(color4, type2);
                banner.addPattern(pattern2);
            }
            banner.update();
            meta2.setBlockState((BlockState)banner);
            this.stack.setItemMeta((ItemMeta)meta2);
        }
    }
    
    private boolean hasMetaPermission(final CommandSource sender, final String metaPerm, final boolean graceful, final boolean includeBase, final IEssentials ess) throws Exception {
        final User user = (sender != null && sender.isPlayer()) ? ess.getUser(sender.getPlayer()) : null;
        return this.hasMetaPermission(user, metaPerm, graceful, includeBase);
    }
    
    private boolean hasMetaPermission(final User user, final String metaPerm, final boolean graceful, final boolean includeBase) throws Exception {
        final String permBase = includeBase ? "essentials.itemspawn.meta-" : "essentials.";
        if (user == null || user.isAuthorized(permBase + metaPerm)) {
            return true;
        }
        if (graceful) {
            return false;
        }
        throw new TranslatableException("noMetaPerm", new Object[] { metaPerm });
    }
    
    private void setUnbreakable(final IEssentials ess, final ItemStack is, final boolean unbreakable) {
        final ItemMeta meta = is.getItemMeta();
        ess.provider(ItemUnbreakableProvider.class).setUnbreakable(meta, unbreakable);
        is.setItemMeta(meta);
    }
    
    static {
        colorMap = new HashMap<String, DyeColor>();
        fireworkShape = new HashMap<String, FireworkEffect.Type>();
        MetaItemStack.useNewSkullMethod = true;
        for (final DyeColor color : DyeColor.values()) {
            MetaItemStack.colorMap.put(color.name(), color);
        }
        for (final FireworkEffect.Type type : FireworkEffect.Type.values()) {
            MetaItemStack.fireworkShape.put(type.name(), type);
        }
        splitPattern = Pattern.compile("[:+',;.]");
        hexPattern = Pattern.compile("#([0-9a-fA-F]{6})");
    }
}
