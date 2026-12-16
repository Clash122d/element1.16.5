// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import com.earth2me.essentials.craftbukkit.Inventories;
import com.earth2me.essentials.commands.NotEnoughArgumentsException;
import net.ess3.api.TranslatableException;
import org.bukkit.Material;
import com.earth2me.essentials.libs.configurate.CommentedConfigurationNode;
import com.earth2me.essentials.config.ConfigurateUtil;
import com.earth2me.essentials.utils.VersionUtil;
import java.util.Locale;
import java.math.BigDecimal;
import org.bukkit.inventory.ItemStack;
import java.io.File;
import com.earth2me.essentials.config.EssentialsConfiguration;

public class Worth implements IConf
{
    private final EssentialsConfiguration config;
    
    public Worth(final File dataFolder) {
        (this.config = new EssentialsConfiguration(new File(dataFolder, "worth.yml"), "/worth.yml")).load();
    }
    
    public BigDecimal getPrice(final IEssentials ess, final ItemStack itemStack) {
        BigDecimal result = BigDecimal.ONE.negate();
        final String itemname = itemStack.getType().toString().toLowerCase(Locale.ENGLISH).replace("_", "");
        if (VersionUtil.PRE_FLATTENING) {
            result = this.config.getBigDecimal("worth." + itemname + "." + itemStack.getDurability(), BigDecimal.ONE.negate());
        }
        if (result.signum() < 0) {
            final CommentedConfigurationNode itemNameMatch = this.config.getSection("worth." + itemname);
            if (itemNameMatch != null && ConfigurateUtil.getKeys(itemNameMatch).size() == 1) {
                result = this.config.getBigDecimal("worth." + itemname + ".0", BigDecimal.ONE.negate());
            }
        }
        if (result.signum() < 0) {
            result = this.config.getBigDecimal("worth." + itemname + ".*", BigDecimal.ONE.negate());
        }
        if (result.signum() < 0) {
            result = this.config.getBigDecimal("worth." + itemname, BigDecimal.ONE.negate());
        }
        if (result.signum() < 0) {
            return null;
        }
        return result;
    }
    
    public int getAmount(final IEssentials ess, final User user, final ItemStack is, final String[] args, final boolean isBulkSell) throws Exception {
        if (is == null || is.getType() == Material.AIR) {
            throw new TranslatableException("itemSellAir", new Object[0]);
        }
        int amount = 0;
        if (args.length > 1) {
            try {
                amount = Integer.parseInt(args[1].replaceAll("[^0-9]", ""));
            }
            catch (final NumberFormatException ex) {
                throw new NotEnoughArgumentsException(ex);
            }
            if (args[1].startsWith("-")) {
                amount = -amount;
            }
        }
        final boolean stack = args.length > 1 && args[1].endsWith("s");
        final boolean requireStack = ess.getSettings().isTradeInStacks(is.getType());
        if (requireStack && !stack) {
            throw new TranslatableException("itemMustBeStacked", new Object[0]);
        }
        int max = 0;
        for (final ItemStack s : Inventories.getInventory(user.getBase(), false)) {
            if (s != null) {
                if (s.isSimilar(is)) {
                    max += s.getAmount();
                }
            }
        }
        if (stack) {
            amount *= is.getType().getMaxStackSize();
        }
        if (amount < 1) {
            amount += max;
        }
        if (requireStack) {
            amount -= amount % is.getType().getMaxStackSize();
        }
        if (amount <= max && amount >= 1) {
            return amount;
        }
        if (!isBulkSell) {
            user.sendTl("itemNotEnough2", new Object[0]);
            user.sendTl("itemNotEnough3", new Object[0]);
            throw new TranslatableException("itemNotEnough1", new Object[0]);
        }
        return amount;
    }
    
    public void setPrice(final IEssentials ess, final ItemStack itemStack, final double price) {
        String path = "worth." + itemStack.getType().toString().toLowerCase(Locale.ENGLISH).replace("_", "");
        if (VersionUtil.PRE_FLATTENING && itemStack.getType().getData() == null) {
            path = path + "." + itemStack.getDurability();
        }
        this.config.setProperty(path, price);
        this.config.save();
    }
    
    public File getFile() {
        return this.config.getFile();
    }
    
    @Override
    public void reloadConfig() {
        this.config.load();
    }
}
