// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import java.util.Locale;
import java.util.Iterator;
import java.util.Collections;
import java.util.Map;
import net.ess3.api.MaxMoneyException;
import com.earth2me.essentials.craftbukkit.SetExpFix;
import com.earth2me.essentials.craftbukkit.Inventories;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.utils.NumberUtil;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.CompletableFuture;
import net.ess3.api.IUser;
import com.earth2me.essentials.utils.VersionUtil;
import java.util.Date;
import java.text.DateFormat;
import java.io.IOException;
import java.util.logging.Level;
import java.io.File;
import org.bukkit.Location;
import net.ess3.api.IEssentials;
import org.bukkit.inventory.ItemStack;
import java.math.BigDecimal;
import java.io.FileWriter;

public class Trade
{
    private static FileWriter fw;
    private final transient String command;
    private final transient Trade fallbackTrade;
    private final transient BigDecimal money;
    private final transient ItemStack itemStack;
    private final transient Integer exp;
    private final transient IEssentials ess;
    
    public Trade(final String command, final IEssentials ess) {
        this(command, null, null, null, null, ess);
    }
    
    public Trade(final String command, final Trade fallback, final IEssentials ess) {
        this(command, fallback, null, null, null, ess);
    }
    
    @Deprecated
    public Trade(final double money, final com.earth2me.essentials.IEssentials ess) {
        this(null, null, BigDecimal.valueOf(money), null, null, (IEssentials)ess);
    }
    
    public Trade(final BigDecimal money, final IEssentials ess) {
        this(null, null, money, null, null, ess);
    }
    
    public Trade(final ItemStack items, final IEssentials ess) {
        this(null, null, null, items, null, ess);
    }
    
    public Trade(final int exp, final IEssentials ess) {
        this(null, null, null, null, exp, ess);
    }
    
    private Trade(final String command, final Trade fallback, final BigDecimal money, final ItemStack item, final Integer exp, final IEssentials ess) {
        this.command = command;
        this.fallbackTrade = fallback;
        this.money = money;
        this.itemStack = item;
        this.exp = exp;
        this.ess = ess;
    }
    
    public static void log(final String type, final String subtype, final String event, final String sender, final Trade charge, final String receiver, final Trade pay, final Location loc, final BigDecimal endBalance, final IEssentials ess) {
        if ((loc == null && !ess.getSettings().isEcoLogUpdateEnabled()) || (loc != null && !ess.getSettings().isEcoLogEnabled())) {
            return;
        }
        if (Trade.fw == null) {
            try {
                Trade.fw = new FileWriter(new File(ess.getDataFolder(), "trade.log"), true);
            }
            catch (final IOException ex) {
                Essentials.getWrappedLogger().log(Level.SEVERE, null, ex);
            }
        }
        final StringBuilder sb = new StringBuilder();
        sb.append(type).append(",").append(subtype).append(",").append(event).append(",\"");
        sb.append(DateFormat.getDateTimeInstance(0, 0).format(new Date()));
        sb.append("\",\"");
        if (sender != null) {
            sb.append(sender);
        }
        sb.append("\",");
        if (charge == null) {
            sb.append("\"\",\"\",\"\"");
        }
        else {
            if (charge.getItemStack() != null) {
                sb.append(charge.getItemStack().getAmount()).append(",");
                sb.append(charge.getItemStack().getType()).append(",");
                if (VersionUtil.PRE_FLATTENING) {
                    sb.append(charge.getItemStack().getDurability());
                }
            }
            if (charge.getMoney() != null) {
                sb.append(charge.getMoney()).append(",");
                sb.append("money").append(",");
                sb.append(ess.getSettings().getCurrencySymbol());
            }
            if (charge.getExperience() != null) {
                sb.append(charge.getExperience()).append(",");
                sb.append("exp").append(",");
                sb.append("\"\"");
            }
        }
        sb.append(",\"");
        if (receiver != null) {
            sb.append(receiver);
        }
        sb.append("\",");
        if (pay == null) {
            sb.append("\"\",\"\",\"\"");
        }
        else {
            if (pay.getItemStack() != null) {
                sb.append(pay.getItemStack().getAmount()).append(",");
                sb.append(pay.getItemStack().getType()).append(",");
                if (VersionUtil.PRE_FLATTENING) {
                    sb.append(pay.getItemStack().getDurability());
                }
            }
            if (pay.getMoney() != null) {
                sb.append(pay.getMoney()).append(",");
                sb.append("money").append(",");
                sb.append(ess.getSettings().getCurrencySymbol());
            }
            if (pay.getExperience() != null) {
                sb.append(pay.getExperience()).append(",");
                sb.append("exp").append(",");
                sb.append("\"\"");
            }
        }
        if (loc == null) {
            sb.append(",\"\",\"\",\"\",\"\"");
        }
        else {
            sb.append(",\"");
            sb.append(loc.getWorld().getName()).append("\",");
            sb.append(loc.getBlockX()).append(",");
            sb.append(loc.getBlockY()).append(",");
            sb.append(loc.getBlockZ()).append(",");
        }
        if (endBalance == null) {
            sb.append(",");
        }
        else {
            sb.append(endBalance);
            sb.append(",");
        }
        sb.append("\n");
        try {
            Trade.fw.write(sb.toString());
            Trade.fw.flush();
        }
        catch (final IOException ex2) {
            Essentials.getWrappedLogger().log(Level.SEVERE, null, ex2);
        }
    }
    
    public static void closeLog() {
        if (Trade.fw != null) {
            try {
                Trade.fw.close();
            }
            catch (final IOException ex) {
                Essentials.getWrappedLogger().log(Level.SEVERE, null, ex);
            }
            Trade.fw = null;
        }
    }
    
    public void isAffordableFor(final IUser user) throws ChargeException {
        final CompletableFuture<Boolean> future = new CompletableFuture<Boolean>();
        this.isAffordableFor(user, future);
        if (future.isCompletedExceptionally()) {
            try {
                future.get();
            }
            catch (final InterruptedException e) {
                e.printStackTrace();
            }
            catch (final ExecutionException e2) {
                throw (ChargeException)e2.getCause();
            }
        }
    }
    
    public void isAffordableFor(final IUser user, final CompletableFuture<Boolean> future) {
        if (this.ess.getSettings().isDebug()) {
            this.ess.getLogger().log(Level.INFO, "checking if " + user.getName() + " can afford charge.");
        }
        if (this.getMoney() != null && this.getMoney().signum() > 0 && !user.canAfford(this.getMoney())) {
            future.completeExceptionally(new ChargeException("notEnoughMoney", new Object[] { AdventureUtil.parsed(NumberUtil.displayCurrency(this.getMoney(), this.ess)) }));
            return;
        }
        if (this.getItemStack() != null && !Inventories.containsAtLeast(user.getBase(), this.itemStack, this.itemStack.getAmount())) {
            future.completeExceptionally(new ChargeException("missingItems", new Object[] { this.getItemStack().getAmount(), this.ess.getItemDb().name(this.getItemStack()) }));
            return;
        }
        final BigDecimal money;
        if (this.command != null && !this.command.isEmpty() && (money = this.getCommandCost(user)).signum() > 0 && !user.canAfford(money)) {
            future.completeExceptionally(new ChargeException("notEnoughMoney", new Object[] { AdventureUtil.parsed(NumberUtil.displayCurrency(money, this.ess)) }));
            return;
        }
        if (this.exp != null && this.exp > 0 && SetExpFix.getTotalExperience(user.getBase()) < this.exp) {
            future.completeExceptionally(new ChargeException("notEnoughExperience", new Object[0]));
        }
    }
    
    public boolean pay(final IUser user) throws MaxMoneyException {
        return this.pay(user, OverflowType.ABORT) == null;
    }
    
    public Map<Integer, ItemStack> pay(final IUser user, final OverflowType type) throws MaxMoneyException {
        if (this.getMoney() != null && this.getMoney().signum() > 0) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().log(Level.INFO, "paying user " + user.getName() + " via trade " + this.getMoney().toPlainString());
            }
            user.giveMoney(this.getMoney());
        }
        if (this.getItemStack() != null) {
            if (type == OverflowType.ABORT && !Inventories.hasSpace(user.getBase(), 0, false, this.getItemStack())) {
                if (this.ess.getSettings().isDebug()) {
                    this.ess.getLogger().log(Level.INFO, "abort paying " + user.getName() + " itemstack " + this.getItemStack().toString() + " due to lack of inventory space ");
                }
                return Collections.singletonMap(0, this.getItemStack());
            }
            final Map<Integer, ItemStack> leftover = Inventories.addItem(user.getBase(), this.getItemStack());
            user.getBase().updateInventory();
            if (!leftover.isEmpty()) {
                if (type == OverflowType.RETURN) {
                    if (this.ess.getSettings().isDebug()) {
                        this.ess.getLogger().log(Level.INFO, "paying " + user.getName() + " partial itemstack " + this.getItemStack().toString() + " with overflow " + leftover.get(0).toString());
                    }
                    return leftover;
                }
                for (final ItemStack itemStack : leftover.values()) {
                    for (int spillAmount = itemStack.getAmount(); spillAmount > 0; spillAmount -= itemStack.getAmount()) {
                        itemStack.setAmount(Math.min(spillAmount, itemStack.getMaxStackSize()));
                        user.getBase().getWorld().dropItemNaturally(user.getBase().getLocation(), itemStack);
                    }
                }
                if (this.ess.getSettings().isDebug()) {
                    this.ess.getLogger().log(Level.INFO, "paying " + user.getName() + " partial itemstack " + this.getItemStack().toString() + " and dropping overflow " + leftover.get(0).toString());
                }
            }
            else if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().log(Level.INFO, "paying " + user.getName() + " itemstack " + this.getItemStack().toString());
            }
            user.getBase().updateInventory();
        }
        if (this.getExperience() != null) {
            SetExpFix.setTotalExperience(user.getBase(), SetExpFix.getTotalExperience(user.getBase()) + this.getExperience());
        }
        return null;
    }
    
    public void charge(final IUser user) throws ChargeException {
        final CompletableFuture<Boolean> future = new CompletableFuture<Boolean>();
        this.charge(user, future);
        if (future.isCompletedExceptionally()) {
            try {
                future.get();
            }
            catch (final InterruptedException e) {
                e.printStackTrace();
            }
            catch (final ExecutionException e2) {
                throw (ChargeException)e2.getCause();
            }
        }
    }
    
    public void charge(final IUser user, final CompletableFuture<Boolean> future) {
        if (this.ess.getSettings().isDebug()) {
            this.ess.getLogger().log(Level.INFO, "attempting to charge user " + user.getName());
        }
        if (this.getMoney() != null) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().log(Level.INFO, "charging user " + user.getName() + " money " + this.getMoney().toPlainString());
            }
            if (!user.canAfford(this.getMoney()) && this.getMoney().signum() > 0) {
                future.completeExceptionally(new ChargeException("notEnoughMoney", new Object[] { AdventureUtil.parsed(NumberUtil.displayCurrency(this.getMoney(), this.ess)) }));
                return;
            }
            user.takeMoney(this.getMoney());
        }
        if (this.getItemStack() != null) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().log(Level.INFO, "charging user " + user.getName() + " itemstack " + this.getItemStack().toString());
            }
            if (!Inventories.containsAtLeast(user.getBase(), this.getItemStack(), this.getItemStack().getAmount())) {
                future.completeExceptionally(new ChargeException("missingItems", new Object[] { this.getItemStack().getAmount(), this.getItemStack().getType().toString().toLowerCase(Locale.ENGLISH).replace("_", " ") }));
                return;
            }
            Inventories.removeItemAmount(user.getBase(), this.getItemStack(), this.getItemStack().getAmount());
            user.getBase().updateInventory();
        }
        if (this.command != null) {
            final BigDecimal cost = this.getCommandCost(user);
            if (!user.canAfford(cost) && cost.signum() > 0) {
                future.completeExceptionally(new ChargeException("notEnoughMoney", new Object[] { AdventureUtil.parsed(NumberUtil.displayCurrency(cost, this.ess)) }));
                return;
            }
            user.takeMoney(cost);
        }
        if (this.getExperience() != null) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().log(Level.INFO, "charging user " + user.getName() + " exp " + this.getExperience());
            }
            final int experience = SetExpFix.getTotalExperience(user.getBase());
            if (experience < this.getExperience() && this.getExperience() > 0) {
                future.completeExceptionally(new ChargeException("notEnoughExperience", new Object[0]));
                return;
            }
            SetExpFix.setTotalExperience(user.getBase(), experience - this.getExperience());
        }
        if (this.ess.getSettings().isDebug()) {
            this.ess.getLogger().log(Level.INFO, "charge user " + user.getName() + " completed");
        }
    }
    
    public BigDecimal getMoney() {
        return this.money;
    }
    
    public ItemStack getItemStack() {
        return this.itemStack;
    }
    
    public Integer getExperience() {
        return this.exp;
    }
    
    public TradeType getType() {
        if (this.getExperience() != null) {
            return TradeType.EXP;
        }
        if (this.getItemStack() != null) {
            return TradeType.ITEM;
        }
        return TradeType.MONEY;
    }
    
    public BigDecimal getCommandCost(final IUser user) {
        BigDecimal cost = BigDecimal.ZERO;
        if (this.command != null && !this.command.isEmpty()) {
            cost = this.ess.getSettings().getCommandCost((this.command.charAt(0) == '/') ? this.command.substring(1) : this.command);
            if (cost.signum() == 0 && this.fallbackTrade != null) {
                cost = this.fallbackTrade.getCommandCost(user);
            }
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().log(Level.INFO, "calculated command (" + this.command + ") cost for " + user.getName() + " as " + cost);
            }
        }
        if (cost.signum() != 0 && (user.isAuthorized("essentials.nocommandcost.all") || user.isAuthorized("essentials.nocommandcost." + this.command))) {
            return BigDecimal.ZERO;
        }
        return cost;
    }
    
    static {
        Trade.fw = null;
    }
    
    public enum TradeType
    {
        MONEY, 
        EXP, 
        ITEM;
    }
    
    public enum OverflowType
    {
        ABORT, 
        DROP, 
        RETURN;
    }
}
