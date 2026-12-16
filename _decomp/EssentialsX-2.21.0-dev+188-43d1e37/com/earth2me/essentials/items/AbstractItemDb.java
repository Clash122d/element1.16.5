// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.items;

import org.bukkit.Color;
import org.bukkit.DyeColor;
import java.util.Set;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import net.ess3.provider.BannerDataProvider;
import org.bukkit.inventory.meta.BannerMeta;
import org.bukkit.block.banner.Pattern;
import org.bukkit.block.Banner;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.potion.PotionEffect;
import net.ess3.provider.PotionMetaProvider;
import org.bukkit.inventory.meta.FireworkEffectMeta;
import org.bukkit.FireworkEffect;
import org.bukkit.inventory.meta.FireworkMeta;
import com.earth2me.essentials.utils.MaterialUtil;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import java.util.Arrays;
import org.bukkit.inventory.meta.BookMeta;
import org.bukkit.inventory.ItemFlag;
import com.earth2me.essentials.Enchantments;
import org.bukkit.enchantments.Enchantment;
import com.earth2me.essentials.utils.FormatUtil;
import com.earth2me.essentials.utils.VersionUtil;
import org.bukkit.Material;
import com.earth2me.essentials.craftbukkit.Inventories;
import com.earth2me.essentials.User;
import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Function;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import java.util.HashMap;
import net.ess3.api.PluginKey;
import java.util.Map;
import net.ess3.api.IEssentials;
import net.ess3.api.IItemDb;
import com.earth2me.essentials.IConf;

public abstract class AbstractItemDb implements IConf, IItemDb
{
    protected final IEssentials ess;
    private final Map<PluginKey, ItemResolver> resolverMap;
    protected boolean ready;
    
    AbstractItemDb(final IEssentials ess) {
        this.resolverMap = new HashMap<PluginKey, ItemResolver>();
        this.ready = false;
        this.ess = ess;
    }
    
    @Override
    public void registerResolver(final Plugin plugin, final String name, final ItemResolver resolver) throws Exception {
        final PluginKey key = PluginKey.fromKey(plugin, name);
        if (this.resolverMap.containsKey(key)) {
            throw new Exception("Tried to add a duplicate resolver with name " + key.toString());
        }
        this.resolverMap.put(key, resolver);
    }
    
    @Override
    public void unregisterResolver(final Plugin plugin, final String name) throws Exception {
        final PluginKey key = PluginKey.fromKey(plugin, name);
        if (!this.resolverMap.containsKey(key)) {
            throw new Exception("Tried to remove nonexistent resolver with name " + key.toString());
        }
        this.resolverMap.remove(key);
    }
    
    @Override
    public boolean isResolverPresent(final Plugin plugin, final String name) {
        return this.resolverMap.containsKey(PluginKey.fromKey(plugin, name));
    }
    
    @Override
    public Map<PluginKey, ItemResolver> getResolvers() {
        return new HashMap<PluginKey, ItemResolver>(this.resolverMap);
    }
    
    @Override
    public Map<PluginKey, ItemResolver> getResolvers(final Plugin plugin) {
        final Map<PluginKey, ItemResolver> matchingResolvers = new HashMap<PluginKey, ItemResolver>();
        for (final PluginKey key : this.resolverMap.keySet()) {
            if (key.getPlugin().equals((Object)plugin)) {
                matchingResolvers.put(key, this.resolverMap.get(key));
            }
        }
        return matchingResolvers;
    }
    
    @Override
    public ItemResolver getResolver(final Plugin plugin, final String name) {
        return this.resolverMap.get(PluginKey.fromKey(plugin, name));
    }
    
    @Override
    public ItemStack get(final String id) throws Exception {
        return this.get(id, true);
    }
    
    ItemStack tryResolverDeserialize(final String id) {
        for (final PluginKey key : this.resolverMap.keySet()) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().info(String.format("Trying to deserialize item '%s' with resolver '%s'...", id, key));
            }
            final Function<String, ItemStack> resolver = this.resolverMap.get(key);
            final ItemStack stack = resolver.apply(id);
            if (stack != null) {
                return stack;
            }
        }
        return null;
    }
    
    String tryResolverSerialize(final ItemStack stack) {
        for (final PluginKey key : this.resolverMap.keySet()) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().info(String.format("Trying to serialize '%s' with resolver '%s'...", stack.toString(), key));
            }
            final ItemResolver resolver = this.resolverMap.get(key);
            final String serialized = resolver.serialize(stack);
            if (serialized != null) {
                return serialized;
            }
        }
        return null;
    }
    
    Collection<String> getResolverNames() {
        final List<String> result = new ArrayList<String>();
        for (final ItemResolver resolver : this.resolverMap.values()) {
            final Collection<String> resolverNames = resolver.getNames();
            if (resolverNames != null) {
                result.addAll(resolverNames);
            }
        }
        return result;
    }
    
    @Override
    public List<ItemStack> getMatching(final User user, final String[] args) throws Exception {
        final List<ItemStack> is = new ArrayList<ItemStack>();
        if (args.length < 1) {
            is.add(user.getItemInHand().clone());
        }
        else if (args[0].equalsIgnoreCase("hand")) {
            is.add(user.getItemInHand().clone());
        }
        else if (args[0].equalsIgnoreCase("inventory") || args[0].equalsIgnoreCase("invent") || args[0].equalsIgnoreCase("all")) {
            for (final ItemStack stack : Inventories.getInventory(user.getBase(), true)) {
                if (stack != null) {
                    if (stack.getType() != Material.AIR) {
                        is.add(stack.clone());
                    }
                }
            }
        }
        else if (args[0].equalsIgnoreCase("blocks")) {
            for (final ItemStack stack : Inventories.getInventory(user.getBase(), true)) {
                if (stack != null && stack.getType() != Material.AIR) {
                    if (stack.getType().isBlock()) {
                        is.add(stack.clone());
                    }
                }
            }
        }
        else {
            is.add(this.get(args[0]));
        }
        if (is.isEmpty() || is.get(0).getType() == Material.AIR) {
            throw new Exception(user.playerTl("itemSellAir", new Object[0]));
        }
        return is;
    }
    
    @Override
    public String serialize(final ItemStack is) {
        return this.serialize(is, true);
    }
    
    @Override
    public String serialize(final ItemStack is, final boolean useResolvers) {
        if (useResolvers) {
            final String serialized = this.tryResolverSerialize(is);
            if (serialized != null) {
                return serialized;
            }
        }
        String mat = this.name(is);
        if (VersionUtil.getServerBukkitVersion().isLowerThanOrEqualTo(VersionUtil.v1_12_2_R01) && is.getData().getData() != 0) {
            mat = mat + ":" + is.getData().getData();
        }
        final int quantity = is.getAmount();
        final StringBuilder sb = new StringBuilder();
        sb.append(mat).append(" ").append(quantity).append(" ");
        if (is.hasItemMeta()) {
            final ItemMeta meta = is.getItemMeta();
            if (meta.hasDisplayName()) {
                sb.append("name:").append(FormatUtil.unformatString(meta.getDisplayName()).replace(" ", "_")).append(" ");
            }
            if (meta.hasLore()) {
                sb.append("lore:").append(this.serializeLines(meta.getLore())).append(" ");
            }
            if (VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_14_R01) && meta.hasCustomModelData()) {
                sb.append("custom-model-data:").append(meta.getCustomModelData()).append(" ");
            }
            if (meta.hasEnchants()) {
                for (final Enchantment e : meta.getEnchants().keySet()) {
                    sb.append(Enchantments.getRealName(e)).append(":").append(meta.getEnchantLevel(e)).append(" ");
                }
            }
            final Set<ItemFlag> flags = meta.getItemFlags();
            if (flags != null && !flags.isEmpty()) {
                sb.append("itemflags:");
                boolean first = true;
                for (final ItemFlag flag : flags) {
                    if (!first) {
                        sb.append(",");
                    }
                    sb.append(flag.name());
                    first = false;
                }
            }
        }
        final Material material = is.getType();
        switch (material) {
            case WRITTEN_BOOK:
            case WRITABLE_BOOK: {
                final BookMeta bookMeta = (BookMeta)is.getItemMeta();
                if (bookMeta.hasTitle()) {
                    sb.append("title:").append(FormatUtil.unformatString(bookMeta.getTitle()).replace(' ', '_')).append(" ");
                }
                if (bookMeta.hasAuthor()) {
                    sb.append("author:").append(FormatUtil.unformatString(bookMeta.getAuthor()).replace(' ', '_')).append(" ");
                }
                if (bookMeta.hasPages()) {
                    final List<String> pages = bookMeta.getPages();
                    for (int i = 0; i < pages.size(); ++i) {
                        sb.append("page").append(i + 1).append(":");
                        sb.append(this.serializeLines(Arrays.asList(pages.get(i).split("\n"))));
                        sb.append(" ");
                    }
                    break;
                }
                break;
            }
            case ENCHANTED_BOOK: {
                final EnchantmentStorageMeta enchantmentStorageMeta = (EnchantmentStorageMeta)is.getItemMeta();
                for (final Enchantment e2 : enchantmentStorageMeta.getStoredEnchants().keySet()) {
                    sb.append(Enchantments.getRealName(e2)).append(":").append(enchantmentStorageMeta.getStoredEnchantLevel(e2)).append(" ");
                }
                break;
            }
        }
        if (MaterialUtil.isFirework(material)) {
            final FireworkMeta fireworkMeta = (FireworkMeta)is.getItemMeta();
            if (fireworkMeta.hasEffects()) {
                for (final FireworkEffect effect : fireworkMeta.getEffects()) {
                    this.serializeEffectMeta(sb, effect);
                }
                sb.append("power:").append(fireworkMeta.getPower()).append(" ");
            }
        }
        else if (MaterialUtil.isFireworkCharge(material)) {
            final FireworkEffectMeta fireworkEffectMeta = (FireworkEffectMeta)is.getItemMeta();
            if (fireworkEffectMeta.hasEffect()) {
                this.serializeEffectMeta(sb, fireworkEffectMeta.getEffect());
            }
        }
        else if (MaterialUtil.isPotion(material)) {
            final PotionMetaProvider provider = this.ess.provider(PotionMetaProvider.class);
            final boolean splash = provider.isSplashPotion(is);
            final Collection<PotionEffect> effects = provider.getCustomEffects(is);
            for (final PotionEffect e3 : effects) {
                sb.append("splash:").append(splash).append(" ").append("effect:").append(e3.getType().getName().toLowerCase()).append(" ").append("power:").append(e3.getAmplifier()).append(" ").append("duration:").append(e3.getDuration() / 20).append(" ");
            }
        }
        else if (MaterialUtil.isPlayerHead(is)) {
            final SkullMeta skullMeta = (SkullMeta)is.getItemMeta();
            if (skullMeta != null && skullMeta.hasOwner()) {
                sb.append("player:").append(skullMeta.getOwner()).append(" ");
            }
        }
        else if (MaterialUtil.isBanner(material)) {
            if (material.toString().contains("SHIELD")) {
                final BlockStateMeta shieldMeta = (BlockStateMeta)is.getItemMeta();
                final Banner shieldBannerMeta = (Banner)shieldMeta.getBlockState();
                final DyeColor baseDyeColor = shieldBannerMeta.getBaseColor();
                if (baseDyeColor != null) {
                    final int basecolor = baseDyeColor.getColor().asRGB();
                    sb.append("basecolor:").append(basecolor).append(" ");
                }
                for (final Pattern p : shieldBannerMeta.getPatterns()) {
                    final String type = p.getPattern().getIdentifier();
                    final int color = p.getColor().getColor().asRGB();
                    sb.append(type).append(",").append(color).append(" ");
                }
            }
            else {
                final BannerMeta bannerMeta = (BannerMeta)is.getItemMeta();
                if (bannerMeta != null) {
                    DyeColor baseDyeColor2 = this.ess.provider(BannerDataProvider.class).getBaseColor(is);
                    if (baseDyeColor2 == null) {
                        baseDyeColor2 = MaterialUtil.getColorOf(material);
                    }
                    if (baseDyeColor2 != null) {
                        final int basecolor2 = baseDyeColor2.getColor().asRGB();
                        sb.append("basecolor:").append(basecolor2).append(" ");
                    }
                    for (final Pattern p2 : bannerMeta.getPatterns()) {
                        final String type2 = p2.getPattern().getIdentifier();
                        final int color2 = p2.getColor().getColor().asRGB();
                        sb.append(type2).append(",").append(color2).append(" ");
                    }
                }
            }
        }
        else if (MaterialUtil.isLeatherArmor(material)) {
            final LeatherArmorMeta leatherArmorMeta = (LeatherArmorMeta)is.getItemMeta();
            final int rgb = leatherArmorMeta.getColor().asRGB();
            sb.append("color:").append(rgb).append(" ");
        }
        return sb.toString().trim().replaceAll("§", "&");
    }
    
    private void serializeEffectMeta(final StringBuilder sb, final FireworkEffect effect) {
        if (effect.getColors() != null && !effect.getColors().isEmpty()) {
            sb.append("color:");
            boolean first = true;
            for (final Color c : effect.getColors()) {
                if (!first) {
                    sb.append(",");
                }
                sb.append("#").append(Integer.toHexString(c.asRGB()));
                first = false;
            }
            sb.append(" ");
        }
        sb.append("shape:").append(effect.getType().name()).append(" ");
        if (effect.getFadeColors() != null && !effect.getFadeColors().isEmpty()) {
            sb.append("fade:");
            boolean first = true;
            for (final Color c : effect.getFadeColors()) {
                if (!first) {
                    sb.append(",");
                }
                sb.append("#").append(Integer.toHexString(c.asRGB()));
                first = false;
            }
            sb.append(" ");
        }
    }
    
    private String serializeLines(final Iterable<String> lines) {
        final StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (final String line : lines) {
            if (!first) {
                sb.append("|");
            }
            first = false;
            sb.append(FormatUtil.unformatString(line).replace(" ", "_").replace("|", "\\|"));
        }
        return sb.toString();
    }
    
    @Override
    public boolean isReady() {
        return this.ready;
    }
}
