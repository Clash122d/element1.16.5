// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.functions;

import net.diecode.killermoney.enums.KMPermission;
import org.bukkit.entity.LivingEntity;
import net.diecode.killermoney.events.KMLimitReachedEvent;
import net.diecode.killermoney.enums.DivisionMethod;
import net.diecode.killermoney.BukkitMain;
import java.util.ArrayList;
import net.diecode.killermoney.objects.CashTransferProperties;
import org.bukkit.OfflinePlayer;
import net.diecode.killermoney.managers.LanguageManager;
import net.diecode.killermoney.enums.LanguageString;
import net.diecode.killermoney.managers.EconomyManager;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import java.util.Iterator;
import net.diecode.killermoney.events.KMLoseMoneyCashTransferEvent;
import java.math.RoundingMode;
import net.diecode.killermoney.events.KMEarnMoneyCashTransferDepositEvent;
import org.bukkit.event.Event;
import net.diecode.killermoney.events.KMMoneyItemDropEvent;
import org.bukkit.entity.Entity;
import net.diecode.killermoney.configs.DefaultConfig;
import org.bukkit.Bukkit;
import net.diecode.killermoney.objects.EntityDamage;
import java.math.BigDecimal;
import net.diecode.killermoney.events.KMCashTransferProcessorEvent;
import org.bukkit.event.Listener;

public class CashTransferHandler implements Listener
{
    @EventHandler
    public void onCashTransfer(final KMCashTransferProcessorEvent e) {
        if (e.isCancelled()) {
            return;
        }
        BigDecimal moneySum = BigDecimal.ZERO;
        for (final EntityDamage ed : e.getDamagers()) {
            final Player killer = Bukkit.getPlayer(ed.getPlayerUUID());
            if (killer == null) {
                continue;
            }
            moneySum = moneySum.add(ed.calculateMoney());
            if (DefaultConfig.isMoneyItemDropEnabled()) {
                final ItemStack itemStack = MoneyHandler.generateItemStack(ed.calculateMoney(), BigDecimal.valueOf(1L), (Entity)e.getVictim(), killer);
                final KMMoneyItemDropEvent event = new KMMoneyItemDropEvent(itemStack, e.getVictim().getLocation());
                Bukkit.getPluginManager().callEvent((Event)event);
            }
            else {
                final KMEarnMoneyCashTransferDepositEvent event2 = new KMEarnMoneyCashTransferDepositEvent(e.getCashTransferProperties(), killer, ed.calculateMoney(), e.getVictim(), ed.getDamage());
                Bukkit.getPluginManager().callEvent((Event)event2);
            }
        }
        moneySum = moneySum.setScale(DefaultConfig.getDecimalPlaces(), RoundingMode.HALF_EVEN);
        final KMLoseMoneyCashTransferEvent event3 = new KMLoseMoneyCashTransferEvent(e.getCashTransferProperties(), e.getDamagers(), e.getVictim(), moneySum);
        Bukkit.getPluginManager().callEvent((Event)event3);
    }
    
    @EventHandler
    public void onEarnMoneyInstantDeposit(final KMEarnMoneyCashTransferDepositEvent e) {
        if (e.isCancelled()) {
            return;
        }
        if (!hasMoneyLimitBypass(e.getKiller())) {
            e.getMoneyProperties().increaseLimitCounter(e.getKiller().getUniqueId(), e.getAmount());
        }
        EconomyManager.deposit(e.getKiller(), e.getAmount().doubleValue());
        if (e.getKiller() != null && e.getKiller().isOnline()) {
            final String message = LanguageManager.cGet(LanguageString.GENERAL_YOU_KILLED_A_PLAYER, e.getVictim().getName(), e.getAmount().toPlainString(), e.getDamage().toPlainString());
            MessageHandler.process(e.getKiller(), message);
        }
    }
    
    @EventHandler
    public void onLoseMoneyCashTransfer(final KMLoseMoneyCashTransferEvent e) {
        if (e.isCancelled()) {
            return;
        }
        final StringBuilder killers = new StringBuilder();
        EconomyManager.withdraw(e.getVictim(), e.getAmount());
        for (int i = 0; i < e.getDamagers().size(); ++i) {
            final EntityDamage ed = e.getDamagers().get(i);
            final OfflinePlayer p = Bukkit.getOfflinePlayer(ed.getPlayerUUID());
            killers.append(p.getName());
            if (i < e.getDamagers().size() - 1) {
                killers.append(", ");
            }
        }
        if (e.getVictim() != null && e.getVictim().isOnline()) {
            final String message = LanguageManager.cGet(LanguageString.GENERAL_YOU_KILLED_BY_PLAYER, killers.toString(), e.getAmount().toPlainString());
            MessageHandler.process(e.getVictim(), message);
        }
    }
    
    public static void process(final CashTransferProperties ctp, final ArrayList<EntityDamage> damagers, final Player killer, final Player victim) {
        if (BukkitMain.getEconomy() == null) {
            return;
        }
        if (!ctp.chanceGen()) {
            return;
        }
        final BigDecimal victimsMoney = BigDecimal.valueOf(BukkitMain.getEconomy().getBalance((OfflinePlayer)victim));
        BigDecimal money = victimsMoney.divide(new BigDecimal(100), RoundingMode.HALF_EVEN).multiply(BigDecimal.valueOf(ctp.getPercent())).setScale(DefaultConfig.getDecimalPlaces(), RoundingMode.HALF_EVEN);
        if (ctp.getMaxAmount() != 0 && ctp.getMaxAmount() < money.intValue()) {
            money = new BigDecimal(ctp.getMaxAmount()).setScale(DefaultConfig.getDecimalPlaces(), RoundingMode.HALF_EVEN);
        }
        BigDecimal dividedMoney = BigDecimal.ZERO;
        final ArrayList<EntityDamage> filteredDamagers = new ArrayList<EntityDamage>();
        boolean hasLimitBypass = false;
        if (ctp.getDivisionMethod() == DivisionMethod.SHARED) {
            for (final EntityDamage ed : damagers) {
                final Player p = Bukkit.getPlayer(ed.getPlayerUUID());
                if (p != null) {
                    if (ctp.getPermission() != null && !ctp.getPermission().isEmpty() && !p.hasPermission(ctp.getPermission())) {
                        continue;
                    }
                    hasLimitBypass = hasMoneyLimitBypass(p);
                }
                if (!hasLimitBypass && ctp.isReachedLimit(ed.getPlayerUUID())) {
                    if (!DefaultConfig.isReachedLimitMessage()) {
                        continue;
                    }
                    Bukkit.getPluginManager().callEvent((Event)new KMLimitReachedEvent(p, (LivingEntity)victim));
                }
                else {
                    final BigDecimal x = ed.getDamage().divide(BigDecimal.valueOf(victim.getMaxHealth()), RoundingMode.HALF_EVEN);
                    final BigDecimal remainingLimit = BigDecimal.valueOf(ctp.getLimit() - ctp.getCurrentLimitValue(ed.getPlayerUUID()).doubleValue()).setScale(DefaultConfig.getDecimalPlaces(), RoundingMode.HALF_EVEN);
                    dividedMoney = money.multiply(x);
                    if (!hasLimitBypass && ctp.getLimit() > 0 && dividedMoney.compareTo(remainingLimit) == 1) {
                        dividedMoney = remainingLimit;
                    }
                    dividedMoney = dividedMoney.setScale(DefaultConfig.getDecimalPlaces(), RoundingMode.HALF_EVEN);
                    ed.setBaseMoney(dividedMoney);
                    filteredDamagers.add(ed);
                }
            }
        }
        else {
            if (ctp.getPermission() != null && !ctp.getPermission().isEmpty() && !killer.hasPermission(ctp.getPermission())) {
                return;
            }
            if (!hasMoneyLimitBypass(killer) && ctp.isReachedLimit(killer.getUniqueId())) {
                if (DefaultConfig.isReachedLimitMessage()) {
                    Bukkit.getPluginManager().callEvent((Event)new KMLimitReachedEvent(killer, (LivingEntity)victim));
                }
                return;
            }
            final BigDecimal remainingLimit = BigDecimal.valueOf(ctp.getLimit() - ctp.getCurrentLimitValue(killer.getUniqueId()).doubleValue()).setScale(DefaultConfig.getDecimalPlaces(), RoundingMode.HALF_EVEN);
            dividedMoney = money;
            if (!hasMoneyLimitBypass(killer) && ctp.getLimit() > 0 && money.compareTo(remainingLimit) == 1) {
                dividedMoney = remainingLimit;
            }
            dividedMoney = dividedMoney.setScale(DefaultConfig.getDecimalPlaces(), RoundingMode.HALF_EVEN);
            final EntityDamage event = new EntityDamage(killer.getUniqueId(), BigDecimal.valueOf(victim.getMaxHealth()), dividedMoney, BigDecimal.valueOf(1L));
            filteredDamagers.add(event);
        }
        if (!filteredDamagers.isEmpty()) {
            Bukkit.getPluginManager().callEvent((Event)new KMCashTransferProcessorEvent(ctp, filteredDamagers, killer, victim));
        }
    }
    
    public static boolean hasMoneyLimitBypass(final Player player) {
        return player.hasPermission(KMPermission.BYPASS_MONEY_LIMIT_CASH_TRANSFER.get());
    }
}
