// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import com.google.common.collect.Lists;
import com.earth2me.essentials.utils.MaterialUtil;
import java.util.Locale;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.IEssentials;
import com.earth2me.essentials.CommandSource;
import java.util.Iterator;
import java.util.List;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.utils.NumberUtil;
import org.bukkit.inventory.ItemStack;
import java.math.BigDecimal;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandworth extends EssentialsCommand
{
    public Commandworth() {
        super("worth");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final List<ItemStack> is = this.ess.getItemDb().getMatching(user, args);
        int count = 0;
        final boolean isBulk = is.size() > 1;
        BigDecimal totalWorth = BigDecimal.ZERO;
        for (ItemStack stack : is) {
            try {
                if (stack.getAmount() <= 0) {
                    continue;
                }
                totalWorth = totalWorth.add(this.itemWorth(user.getSource(), user, stack, args));
                stack = stack.clone();
                ++count;
                for (final ItemStack zeroStack : is) {
                    if (zeroStack.isSimilar(stack)) {
                        zeroStack.setAmount(0);
                    }
                }
            }
            catch (final Exception e) {
                if (!isBulk) {
                    throw e;
                }
                continue;
            }
        }
        if (count > 1) {
            final AdventureUtil.ParsedPlaceholder totalWorthStr = AdventureUtil.parsed(NumberUtil.displayCurrency(totalWorth, this.ess));
            if (args.length > 0 && args[0].equalsIgnoreCase("blocks")) {
                user.sendTl("totalSellableBlocks", totalWorthStr, totalWorthStr);
                return;
            }
            user.sendTl("totalSellableAll", totalWorthStr, totalWorthStr);
        }
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0) {
            throw new NotEnoughArgumentsException();
        }
        this.itemWorth(sender, null, this.ess.getItemDb().get(args[0]), args);
    }
    
    private BigDecimal itemWorth(final CommandSource sender, final User user, final ItemStack is, final String[] args) throws Exception {
        int amount = 1;
        Label_0068: {
            if (user == null) {
                if (args.length <= 1) {
                    break Label_0068;
                }
                try {
                    amount = Integer.parseInt(args[1].replaceAll("[^0-9]", ""));
                    break Label_0068;
                }
                catch (final NumberFormatException ex) {
                    throw new NotEnoughArgumentsException(ex);
                }
            }
            amount = this.ess.getWorth().getAmount(this.ess, user, is, args, true);
        }
        final BigDecimal worth = this.ess.getWorth().getPrice(this.ess, is);
        if (worth == null) {
            throw new TranslatableException("itemCannotBeSold", new Object[0]);
        }
        if (amount < 0) {
            amount = 0;
        }
        final BigDecimal result = worth.multiply(BigDecimal.valueOf(amount));
        final String typeName = is.getType().toString().toLowerCase(Locale.ENGLISH).replace("_", "");
        final AdventureUtil.ParsedPlaceholder resultDisplay = AdventureUtil.parsed(NumberUtil.displayCurrency(result, this.ess));
        final AdventureUtil.ParsedPlaceholder worthDisplay = AdventureUtil.parsed(NumberUtil.displayCurrency(worth, this.ess));
        if (MaterialUtil.getDamage(is) != 0) {
            sender.sendTl("worthMeta", typeName, MaterialUtil.getDamage(is), resultDisplay, amount, worthDisplay);
        }
        else {
            sender.sendTl("worth", typeName, resultDisplay, amount, worthDisplay);
        }
        return result;
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getMatchingItems(args[0]);
        }
        if (args.length == 2) {
            return Lists.newArrayList((Object[])new String[] { "1", "64" });
        }
        return Collections.emptyList();
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getItems();
        }
        if (args.length == 2) {
            return Lists.newArrayList((Object[])new String[] { "1", "64" });
        }
        return Collections.emptyList();
    }
}
