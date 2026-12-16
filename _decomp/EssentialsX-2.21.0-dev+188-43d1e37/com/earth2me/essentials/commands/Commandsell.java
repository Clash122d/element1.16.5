// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import com.google.common.collect.Lists;
import com.earth2me.essentials.I18n;
import java.util.logging.Level;
import com.earth2me.essentials.CommandSource;
import net.ess3.api.events.UserBalanceUpdateEvent;
import com.earth2me.essentials.Trade;
import com.earth2me.essentials.craftbukkit.Inventories;
import java.util.Locale;
import com.earth2me.essentials.IEssentials;
import java.util.Iterator;
import java.util.List;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.utils.NumberUtil;
import org.bukkit.ChatColor;
import org.bukkit.inventory.ItemStack;
import java.util.ArrayList;
import net.ess3.api.TranslatableException;
import java.math.BigDecimal;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandsell extends EssentialsCommand
{
    public Commandsell() {
        super("sell");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        BigDecimal totalWorth = BigDecimal.ZERO;
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        if (args[0].equalsIgnoreCase("hand") && !user.isAuthorized("essentials.sell.hand")) {
            throw new TranslatableException("sellHandPermission", new Object[0]);
        }
        if ((args[0].equalsIgnoreCase("inventory") || args[0].equalsIgnoreCase("invent") || args[0].equalsIgnoreCase("all")) && !user.isAuthorized("essentials.sell.bulk")) {
            throw new TranslatableException("sellBulkPermission", new Object[0]);
        }
        final List<ItemStack> is = this.ess.getItemDb().getMatching(user, args);
        int count = 0;
        final boolean isBulk = is.size() > 1;
        final List<ItemStack> notSold = new ArrayList<ItemStack>();
        for (ItemStack stack : is) {
            if (!this.ess.getSettings().isAllowSellNamedItems() && stack.getItemMeta() != null && stack.getItemMeta().hasDisplayName()) {
                if (!isBulk) {
                    throw new TranslatableException("cannotSellNamedItem", new Object[0]);
                }
                notSold.add(stack);
            }
            else {
                try {
                    if (stack.getAmount() <= 0) {
                        continue;
                    }
                    totalWorth = totalWorth.add(this.sellItem(user, stack, args, isBulk));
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
        }
        if (!notSold.isEmpty()) {
            final List<String> names = new ArrayList<String>();
            for (final ItemStack stack2 : notSold) {
                if (stack2.getItemMeta() != null) {
                    names.add(stack2.getItemMeta().getDisplayName());
                }
            }
            this.ess.showError(user.getSource(), new TranslatableException("cannotSellTheseNamedItems", new Object[] { String.join(ChatColor.RESET + ", ", names) }), commandLabel);
        }
        if (count != 1) {
            final AdventureUtil.ParsedPlaceholder totalWorthStr = AdventureUtil.parsed(NumberUtil.displayCurrency(totalWorth, this.ess));
            if (args[0].equalsIgnoreCase("blocks")) {
                user.sendTl("totalWorthBlocks", totalWorthStr, totalWorthStr);
            }
            else {
                user.sendTl("totalWorthAll", totalWorthStr, totalWorthStr);
            }
        }
    }
    
    private BigDecimal sellItem(final User user, final ItemStack is, final String[] args, final boolean isBulkSell) throws Exception {
        final int amount = this.ess.getWorth().getAmount(this.ess, user, is, args, isBulkSell);
        final BigDecimal originalWorth = this.ess.getWorth().getPrice(this.ess, is);
        final BigDecimal worth = (originalWorth == null) ? null : originalWorth.multiply(this.ess.getSettings().getMultiplier(user));
        if (worth == null) {
            throw new TranslatableException("itemCannotBeSold", new Object[0]);
        }
        if (amount <= 0) {
            if (!isBulkSell) {
                user.sendTl("itemSold", AdventureUtil.parsed(NumberUtil.displayCurrency(BigDecimal.ZERO, this.ess)), BigDecimal.ZERO, is.getType().toString().toLowerCase(Locale.ENGLISH), NumberUtil.displayCurrency(worth, this.ess));
            }
            return BigDecimal.ZERO;
        }
        final BigDecimal result = worth.multiply(BigDecimal.valueOf(amount));
        final ItemStack ris = is.clone();
        ris.setAmount(amount);
        if (!Inventories.containsAtLeast(user.getBase(), ris, amount)) {
            throw new IllegalStateException("Trying to remove more items than are available.");
        }
        Inventories.removeItemAmount(user.getBase(), ris, ris.getAmount());
        user.getBase().updateInventory();
        Trade.log("Command", "Sell", "Item", user.getName(), new Trade(ris, this.ess), user.getName(), new Trade(result, this.ess), user.getLocation(), user.getMoney(), this.ess);
        user.giveMoney(result, null, UserBalanceUpdateEvent.Cause.COMMAND_SELL);
        final String typeName = is.getType().toString().toLowerCase(Locale.ENGLISH);
        final AdventureUtil.ParsedPlaceholder worthDisplay = AdventureUtil.parsed(NumberUtil.displayCurrency(worth, this.ess));
        user.sendTl("itemSold", AdventureUtil.parsed(NumberUtil.displayCurrency(result, this.ess)), amount, typeName, worthDisplay);
        this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("itemSoldConsole", user.getName(), typeName, AdventureUtil.miniToLegacy(NumberUtil.displayCurrency(result, this.ess)), amount, AdventureUtil.miniToLegacy(worthDisplay.toString()), user.getDisplayName())));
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
}
