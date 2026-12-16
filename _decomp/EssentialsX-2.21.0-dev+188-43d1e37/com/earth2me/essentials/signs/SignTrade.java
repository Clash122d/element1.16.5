// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

import org.bukkit.Material;
import com.earth2me.essentials.utils.NumberUtil;
import com.earth2me.essentials.utils.MaterialUtil;
import com.earth2me.essentials.craftbukkit.Inventories;
import net.ess3.api.MaxMoneyException;
import java.util.Map;
import java.math.BigDecimal;
import org.bukkit.inventory.ItemStack;
import com.earth2me.essentials.ChargeException;
import net.ess3.api.IUser;
import com.earth2me.essentials.Trade;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.User;

public class SignTrade extends EssentialsSign
{
    private static final int MAX_STOCK_LINE_LENGTH = 15;
    
    public SignTrade() {
        super("Trade");
    }
    
    @Override
    protected boolean onSignCreate(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException, ChargeException {
        this.validateTrade(sign, 1, false, ess);
        this.validateTrade(sign, 2, true, ess);
        final Trade trade = this.getTrade(sign, 2, AmountType.ROUNDED, true, true, ess);
        final Trade charge = this.getTrade(sign, 1, AmountType.ROUNDED, false, true, ess);
        if (trade.getType() == charge.getType() && (trade.getType() != Trade.TradeType.ITEM || trade.getItemStack().isSimilar(charge.getItemStack()))) {
            throw new SignException("tradeSignSameType", new Object[0]);
        }
        trade.isAffordableFor(player);
        this.setOwner(ess, player, sign, 3, "§8");
        trade.charge(player);
        Trade.log("Sign", "Trade", "Create", username, trade, username, null, sign.getBlock().getLocation(), player.getMoney(), ess);
        return true;
    }
    
    @Override
    protected boolean onSignInteract(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException, ChargeException, MaxMoneyException {
        if (this.isOwner(ess, player, sign, 3, "§8")) {
            final Trade store = this.rechargeSign(sign, ess, player);
            try {
                final Trade stored = this.getTrade(sign, 1, AmountType.TOTAL, true, true, ess);
                this.subtractAmount(sign, 1, stored, ess);
                final Map<Integer, ItemStack> withdraw = stored.pay(player, Trade.OverflowType.RETURN);
                if (withdraw == null) {
                    Trade.log("Sign", "Trade", "Withdraw", username, store, username, null, sign.getBlock().getLocation(), player.getMoney(), ess);
                }
                else {
                    this.setAmount(sign, 1, BigDecimal.valueOf(withdraw.get(0).getAmount()), ess);
                    Trade.log("Sign", "Trade", "Withdraw", username, stored, username, new Trade(withdraw.get(0), ess), sign.getBlock().getLocation(), player.getMoney(), ess);
                }
            }
            catch (final SignException e) {
                if (store == null) {
                    throw new SignException(e, "tradeSignEmptyOwner", new Object[0]);
                }
            }
            Trade.log("Sign", "Trade", "Deposit", username, store, username, null, sign.getBlock().getLocation(), player.getMoney(), ess);
        }
        else {
            final Trade charge = this.getTrade(sign, 1, AmountType.COST, false, true, ess);
            final Trade trade = this.getTrade(sign, 2, AmountType.COST, true, true, ess);
            charge.isAffordableFor(player);
            this.addAmount(sign, 1, charge, ess);
            this.subtractAmount(sign, 2, trade, ess);
            if (!trade.pay(player)) {
                this.subtractAmount(sign, 1, charge, ess);
                this.addAmount(sign, 2, trade, ess);
                throw new ChargeException("inventoryFull", new Object[0]);
            }
            charge.charge(player);
            Trade.log("Sign", "Trade", "Interact", sign.getLine(3).substring(2), charge, username, trade, sign.getBlock().getLocation(), player.getMoney(), ess);
        }
        sign.updateSign();
        return true;
    }
    
    private Trade rechargeSign(final ISign sign, final IEssentials ess, final User player) throws SignException, ChargeException {
        final Trade trade = this.getTrade(sign, 2, AmountType.COST, false, true, ess);
        ItemStack stack = Inventories.getItemInHand(player.getBase());
        if (trade.getItemStack() != null && stack != null && !MaterialUtil.isAir(stack.getType()) && trade.getItemStack().getType() == stack.getType() && MaterialUtil.getDamage(trade.getItemStack()) == MaterialUtil.getDamage(stack) && trade.getItemStack().getEnchantments().equals(stack.getEnchantments())) {
            if (MaterialUtil.isPotion(trade.getItemStack().getType()) && !trade.getItemStack().isSimilar(stack)) {
                return null;
            }
            final int amount = trade.getItemStack().getAmount();
            if (Inventories.containsAtLeast(player.getBase(), trade.getItemStack(), amount)) {
                stack = stack.clone();
                stack.setAmount(amount);
                final Trade store = new Trade(stack, ess);
                this.addAmount(sign, 2, store, ess);
                store.charge(player);
                return store;
            }
        }
        return null;
    }
    
    @Override
    protected boolean onSignBreak(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException, MaxMoneyException {
        final String signOwner = sign.getLine(3);
        final boolean isOwner = this.isOwner(ess, player, sign, 3, "§8");
        final boolean canBreak = isOwner || player.isAuthorized("essentials.signs.trade.override");
        final boolean canCollect = isOwner || player.isAuthorized("essentials.signs.trade.override.collect");
        if (canBreak) {
            try {
                final Trade stored1 = this.getTrade(sign, 1, AmountType.TOTAL, false, true, ess);
                final Trade stored2 = this.getTrade(sign, 2, AmountType.TOTAL, false, true, ess);
                if (!canCollect) {
                    Trade.log("Sign", "Trade", "Destroy", signOwner.substring(2), stored2, username, stored1, sign.getBlock().getLocation(), player.getMoney(), ess);
                    return true;
                }
                final Map<Integer, ItemStack> withdraw1 = stored1.pay(player, Trade.OverflowType.DROP);
                final Map<Integer, ItemStack> withdraw2 = stored2.pay(player, Trade.OverflowType.DROP);
                if (withdraw1 == null && withdraw2 == null) {
                    Trade.log("Sign", "Trade", "Break", signOwner.substring(2), stored2, username, stored1, sign.getBlock().getLocation(), player.getMoney(), ess);
                    return true;
                }
                this.setAmount(sign, 1, BigDecimal.valueOf((withdraw1 == null) ? 0L : withdraw1.get(0).getAmount()), ess);
                Trade.log("Sign", "Trade", "Withdraw", signOwner.substring(2), stored1, username, (withdraw1 == null) ? null : new Trade(withdraw1.get(0), ess), sign.getBlock().getLocation(), player.getMoney(), ess);
                this.setAmount(sign, 2, BigDecimal.valueOf((withdraw2 == null) ? 0L : withdraw2.get(0).getAmount()), ess);
                Trade.log("Sign", "Trade", "Withdraw", signOwner.substring(2), stored2, username, (withdraw2 == null) ? null : new Trade(withdraw2.get(0), ess), sign.getBlock().getLocation(), player.getMoney(), ess);
                sign.updateSign();
            }
            catch (final SignException e) {
                if (player.isAuthorized("essentials.signs.trade.override")) {
                    return true;
                }
                throw e;
            }
            return false;
        }
        return false;
    }
    
    private void validateSignLength(final String newLine) throws SignException {
        if (newLine.length() > 15) {
            throw new SignException("tradeSignFull", new Object[0]);
        }
    }
    
    protected final void validateTrade(final ISign sign, final int index, final boolean amountNeeded, final IEssentials ess) throws SignException {
        final String line = sign.getLine(index).trim();
        if (line.isEmpty()) {
            throw new SignException("emptySignLine", new Object[] { index + 1 });
        }
        final String[] split = line.split("[ :]+");
        if (split.length == 1 && !amountNeeded) {
            final BigDecimal money = this.getMoney(split[0], ess);
            if (money != null) {
                final String newLine = NumberUtil.shortCurrency(money, ess) + ":0";
                this.validateSignLength(newLine);
                sign.setLine(index, newLine);
                return;
            }
        }
        if (split.length == 2 && amountNeeded) {
            final BigDecimal money = this.getMoney(split[0], ess);
            BigDecimal amount = this.getBigDecimalPositive(split[1], ess);
            if (money != null && amount != null) {
                amount = amount.subtract(amount.remainder(money));
                if (amount.compareTo(SignTrade.MINTRANSACTION) < 0 || money.compareTo(SignTrade.MINTRANSACTION) < 0) {
                    throw new SignException("moreThanZero", new Object[0]);
                }
                final String newLine2 = NumberUtil.shortCurrency(money, ess) + ":" + NumberUtil.formatAsCurrency(amount);
                this.validateSignLength(newLine2);
                sign.setLine(index, newLine2);
                return;
            }
        }
        if (split.length == 2 && !amountNeeded) {
            final int amount2 = this.getIntegerPositive(split[0]);
            if (amount2 < 1) {
                throw new SignException("moreThanZero", new Object[0]);
            }
            if (!split[1].equalsIgnoreCase("exp") && !split[1].equalsIgnoreCase("xp") && this.getItemStack(split[1], amount2, ess).getType() == Material.AIR) {
                throw new SignException("moreThanZero", new Object[0]);
            }
            final String newline = amount2 + " " + split[1] + ":0";
            this.validateSignLength(newline);
            sign.setLine(index, newline);
        }
        else {
            if (split.length != 3 || !amountNeeded) {
                throw new SignException("invalidSignLine", new Object[] { index + 1 });
            }
            final int stackamount = this.getIntegerPositive(split[0]);
            int amount3 = this.getIntegerPositive(split[2]);
            amount3 -= amount3 % stackamount;
            if (amount3 < 1 || stackamount < 1) {
                throw new SignException("moreThanZero", new Object[0]);
            }
            if (!split[1].equalsIgnoreCase("exp") && !split[1].equalsIgnoreCase("xp") && this.getItemStack(split[1], stackamount, ess).getType() == Material.AIR) {
                throw new SignException("moreThanZero", new Object[0]);
            }
            final String newline2 = stackamount + " " + split[1] + ":" + amount3;
            this.validateSignLength(newline2);
            sign.setLine(index, newline2);
        }
    }
    
    protected final Trade getTrade(final ISign sign, final int index, final AmountType amountType, final boolean notEmpty, final IEssentials ess) throws SignException {
        return this.getTrade(sign, index, amountType, notEmpty, false, ess);
    }
    
    protected final Trade getTrade(final ISign sign, final int index, final AmountType amountType, final boolean notEmpty, final boolean allowId, final IEssentials ess) throws SignException {
        final String line = sign.getLine(index).trim();
        if (line.isEmpty()) {
            throw new SignException("emptySignLine", new Object[] { index + 1 });
        }
        final String[] split = line.split("[ :]+");
        if (split.length == 2) {
            try {
                final BigDecimal money = this.getMoney(split[0], ess);
                final BigDecimal amount = notEmpty ? this.getBigDecimalPositive(split[1], ess) : this.getBigDecimal(split[1], ess);
                if (money != null && amount != null) {
                    return new Trade((amountType == AmountType.COST) ? money : amount, ess);
                }
            }
            catch (final SignException e) {
                throw new SignException(e, "tradeSignEmpty", new Object[0]);
            }
        }
        if (split.length != 3) {
            throw new SignException("invalidSignLine", new Object[] { index + 1 });
        }
        final int stackAmount = this.getIntegerPositive(split[0]);
        if (split[1].equalsIgnoreCase("exp") || split[1].equalsIgnoreCase("xp")) {
            int amount2 = this.getInteger(split[2]);
            if (amountType == AmountType.ROUNDED) {
                amount2 -= amount2 % stackAmount;
            }
            if (notEmpty && (amount2 < 1 || stackAmount < 1)) {
                throw new SignException("tradeSignEmpty", new Object[0]);
            }
            return new Trade((amountType == AmountType.COST) ? stackAmount : amount2, ess);
        }
        else {
            final ItemStack item = this.getItemStack(split[1], stackAmount, allowId, ess);
            int amount3 = this.getInteger(split[2]);
            if (amountType == AmountType.ROUNDED) {
                amount3 -= amount3 % stackAmount;
            }
            if (notEmpty && (amount3 < 1 || stackAmount < 1 || item.getType() == Material.AIR || amount3 < stackAmount)) {
                throw new SignException("tradeSignEmpty", new Object[0]);
            }
            item.setAmount((amountType == AmountType.COST) ? stackAmount : amount3);
            return new Trade(item, ess);
        }
    }
    
    protected final void subtractAmount(final ISign sign, final int index, final Trade trade, final IEssentials ess) throws SignException {
        final BigDecimal money = trade.getMoney();
        if (money != null) {
            this.changeAmount(sign, index, money.negate(), ess);
        }
        final ItemStack item = trade.getItemStack();
        if (item != null) {
            this.changeAmount(sign, index, BigDecimal.valueOf(-item.getAmount()), ess);
        }
        final Integer exp = trade.getExperience();
        if (exp != null) {
            this.changeAmount(sign, index, BigDecimal.valueOf(-exp), ess);
        }
    }
    
    protected final void addAmount(final ISign sign, final int index, final Trade trade, final IEssentials ess) throws SignException {
        final BigDecimal money = trade.getMoney();
        if (money != null) {
            this.changeAmount(sign, index, money, ess);
        }
        final ItemStack item = trade.getItemStack();
        if (item != null) {
            this.changeAmount(sign, index, BigDecimal.valueOf(item.getAmount()), ess);
        }
        final Integer exp = trade.getExperience();
        if (exp != null) {
            this.changeAmount(sign, index, BigDecimal.valueOf(exp), ess);
        }
    }
    
    private void changeAmount(final ISign sign, final int index, final BigDecimal value, final IEssentials ess) throws SignException {
        final String line = sign.getLine(index).trim();
        if (line.isEmpty()) {
            throw new SignException("emptySignLine", new Object[] { index + 1 });
        }
        final String[] split = line.split("[ :]+");
        if (split.length == 2) {
            final BigDecimal amount = this.getBigDecimal(split[1], ess).add(value);
            this.setAmount(sign, index, amount, ess);
            return;
        }
        if (split.length == 3) {
            final BigDecimal amount = this.getBigDecimal(split[2], ess).add(value);
            this.setAmount(sign, index, amount, ess);
            return;
        }
        throw new SignException("invalidSignLine", new Object[] { index + 1 });
    }
    
    private void setAmount(final ISign sign, final int index, final BigDecimal value, final IEssentials ess) throws SignException {
        final String line = sign.getLine(index).trim();
        if (line.isEmpty()) {
            throw new SignException("emptySignLine", new Object[] { index + 1 });
        }
        final String[] split = line.split("[ :]+");
        if (split.length == 2) {
            final BigDecimal money = this.getMoney(split[0], ess);
            final BigDecimal amount = this.getBigDecimal(split[1], ess);
            if (money != null && amount != null) {
                final String newline = NumberUtil.shortCurrency(money, ess) + ":" + NumberUtil.formatAsCurrency(value);
                this.validateSignLength(newline);
                sign.setLine(index, newline);
                return;
            }
        }
        if (split.length == 3) {
            final int stackAmount = this.getIntegerPositive(split[0]);
            if (split[1].equalsIgnoreCase("exp") || split[1].equalsIgnoreCase("xp")) {
                final String newline2 = stackAmount + " " + split[1] + ":" + value.intValueExact();
                this.validateSignLength(newline2);
                sign.setLine(index, newline2);
            }
            else {
                this.getItemStack(split[1], stackAmount, ess);
                final String newline2 = stackAmount + " " + split[1] + ":" + value.intValueExact();
                this.validateSignLength(newline2);
                sign.setLine(index, newline2);
            }
            return;
        }
        throw new SignException("invalidSignLine", new Object[] { index + 1 });
    }
    
    public enum AmountType
    {
        TOTAL, 
        ROUNDED, 
        COST;
    }
}
