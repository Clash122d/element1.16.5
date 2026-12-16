// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.functions;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableItemNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteItemNBT;
import lombok.Generated;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.enchantments.Enchantment;
import java.util.List;
import net.diecode.killermoney.events.KMMoneyItemGenerationEvent;
import net.diecode.killermoney.enums.KMPermission;
import net.diecode.killermoney.events.KMLimitReachedEvent;
import net.diecode.killermoney.enums.DivisionMethod;
import net.diecode.killermoney.Utils;
import net.diecode.killermoney.BukkitMain;
import org.bukkit.entity.LivingEntity;
import java.util.ArrayList;
import net.diecode.killermoney.objects.MoneyProperties;
import org.bukkit.Location;
import org.bukkit.event.entity.ItemMergeEvent;
import org.bukkit.event.EventPriority;
import net.diecode.killermoney.objects.WorldProperties;
import net.diecode.killermoney.objects.EntityProperties;
import java.util.UUID;
import org.bukkit.ChatColor;
import org.bukkit.event.player.PlayerAttemptPickupItemEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.InventoryPickupItemEvent;
import org.bukkit.entity.Item;
import org.bukkit.event.entity.ItemSpawnEvent;
import net.diecode.killermoney.managers.EntityManager;
import net.diecode.killermoney.managers.LanguageManager;
import net.diecode.killermoney.enums.LanguageString;
import net.diecode.killermoney.managers.EconomyManager;
import net.diecode.killermoney.events.KMEarnMoneyPickedUpEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import java.util.Iterator;
import net.diecode.killermoney.events.KMLoseMoneyEvent;
import java.math.RoundingMode;
import net.diecode.killermoney.events.KMEarnMoneyDepositEvent;
import org.bukkit.event.Event;
import net.diecode.killermoney.events.KMMoneyItemDropEvent;
import org.bukkit.entity.Entity;
import net.diecode.killermoney.configs.DefaultConfig;
import org.bukkit.Bukkit;
import net.diecode.killermoney.objects.EntityDamage;
import net.diecode.killermoney.events.KMMoneyProcessorEvent;
import org.bukkit.event.EventHandler;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.entity.EntityType;
import org.bukkit.event.entity.EntityPickupItemEvent;
import java.math.BigDecimal;
import org.bukkit.event.Listener;

public class MoneyHandler implements Listener
{
    private static final String moneyItemDropLore;
    private static BigDecimal earnedMoney;
    private static BigDecimal lostMoney;
    
    @EventHandler
    void onEntityPickup(final EntityPickupItemEvent event) {
        if (event.getEntity().getType() == EntityType.PLAYER) {
            return;
        }
        NBT.get(event.getItem().getItemStack(), readableItemNBT -> {
            if (readableItemNBT.hasTag("is_money_item")) {
                event.setCancelled(true);
            }
        });
    }
    
    @EventHandler
    public void onMoneyProcessorEvent(final KMMoneyProcessorEvent e) {
        if (e.isCancelled()) {
            return;
        }
        for (final EntityDamage ed : e.getDamagers()) {
            final Player p = Bukkit.getPlayer(ed.getPlayerUUID());
            if (p == null) {
                continue;
            }
            BigDecimal money = ed.calculateMoney();
            if (ed.getBaseMoney().compareTo(BigDecimal.ZERO) > 0) {
                if (DefaultConfig.isMoneyItemDropEnabled()) {
                    final ItemStack itemStack = generateItemStack(money, ed.getMultiplier(), (Entity)e.getVictim(), p);
                    final KMMoneyItemDropEvent event = new KMMoneyItemDropEvent(itemStack, e.getVictim().getLocation());
                    Bukkit.getPluginManager().callEvent((Event)event);
                }
                else {
                    final KMEarnMoneyDepositEvent event2 = new KMEarnMoneyDepositEvent(e.getMoneyProperties(), p, ed.getBaseMoney(), ed.getMultiplier(), e.getVictim(), ed.getDamage());
                    Bukkit.getPluginManager().callEvent((Event)event2);
                }
            }
            else {
                money = money.multiply(new BigDecimal(-1));
                money = money.setScale(DefaultConfig.getDecimalPlaces(), RoundingMode.HALF_EVEN);
                final KMLoseMoneyEvent event3 = new KMLoseMoneyEvent(e.getMoneyProperties(), p, money, e.getVictim(), ed.getDamage());
                Bukkit.getPluginManager().callEvent((Event)event3);
            }
        }
    }
    
    @EventHandler
    public void onEarnMoneyPickedUp(final KMEarnMoneyPickedUpEvent e) {
        if (e.isCancelled()) {
            return;
        }
        final BigDecimal money = e.calculateMoney();
        if (!hasMoneyLimitBypass(e.getPlayer())) {
            e.getMoneyProperties().increaseLimitCounter(e.getPlayer().getUniqueId(), money);
        }
        EconomyManager.deposit(e.getPlayer(), money);
        final String message = switch (e.getEntityType()) {
            case PLAYER -> LanguageManager.cGet(LanguageString.GENERAL_YOU_PICKED_UP_MONEY_FROM_PLAYER, "" + money.intValue(), e.getEntityName());
            default -> LanguageManager.cGet(LanguageString.GENERAL_YOU_PICKED_UP_MONEY, e.getMultiplier(), "" + e.getBaseMoney().intValue(), "" + e.getBonusMoney().intValue(), "" + e.calculateMoney().intValue());
        };
        MessageHandler.process(e.getPlayer(), message);
        MoneyHandler.earnedMoney = MoneyHandler.earnedMoney.add(money);
    }
    
    @EventHandler
    public void onEarnMoneyInstantDeposit(final KMEarnMoneyDepositEvent e) {
        if (e.isCancelled()) {
            return;
        }
        final BigDecimal money = e.calculateMoney();
        if (!hasMoneyLimitBypass(e.getPlayer())) {
            e.getMoneyProperties().increaseLimitCounter(e.getPlayer().getUniqueId(), money);
        }
        EconomyManager.deposit(e.getPlayer(), money);
        if (e.getPlayer() != null && e.getPlayer().isOnline()) {
            String message;
            if (e.getVictim() instanceof Player) {
                message = LanguageManager.cGet(LanguageString.GENERAL_YOU_KILLED_A_PLAYER, e.getVictim().getName(), "" + money.intValue(), e.getDamage().toPlainString());
            }
            else {
                final EntityType entityType = e.getVictim().getType();
                message = LanguageManager.cGet(LanguageString.GENERAL_YOU_KILLED_AN_ENTITY_AND_EARN_MONEY, entityType, EntityManager.getEntityName(entityType), e.getMultiplier().toPlainString(), "" + e.getBaseMoney().intValue(), "" + e.getBonusMoney().intValue(), "" + money.intValue(), e.getDamage().toPlainString());
            }
            MessageHandler.process(e.getPlayer(), message);
        }
        MoneyHandler.earnedMoney = MoneyHandler.earnedMoney.add(money);
    }
    
    @EventHandler
    public void onLoseMoney(final KMLoseMoneyEvent e) {
        if (e.isCancelled()) {
            return;
        }
        EconomyManager.withdraw(e.getPlayer(), e.getAmount());
        if (e.getPlayer() != null && e.getPlayer().isOnline()) {
            final EntityType entityType = e.getVictim().getType();
            final String message = LanguageManager.cGet(LanguageString.GENERAL_YOU_KILLED_AN_ENTITY_AND_LOSE_MONEY, entityType, EntityManager.getEntityName(entityType), e.getAmount().toPlainString(), e.getDamage().toPlainString());
            MessageHandler.process(e.getPlayer(), message);
        }
        MoneyHandler.lostMoney = MoneyHandler.lostMoney.add(e.getAmount());
    }
    
    @EventHandler
    public void onMoneyDropItem(final KMMoneyItemDropEvent e) {
        e.getLocation().getWorld().dropItemNaturally(e.getLocation(), e.getItemStack());
    }
    
    @EventHandler
    public void onItemSpawn(final ItemSpawnEvent e) {
        if (e.isCancelled()) {
            return;
        }
        final Item item = e.getEntity();
        final ItemStack is = item.getItemStack();
        if (isMoneyItem(is)) {
            item.setCustomName(is.getItemMeta().getDisplayName());
            item.setCustomNameVisible(true);
        }
    }
    
    @EventHandler
    public void onHopperPickUp(final InventoryPickupItemEvent e) {
        if (!DefaultConfig.isMoneyItemDropEnabled()) {
            return;
        }
        if (e.getInventory().getType() != InventoryType.HOPPER) {
            return;
        }
        if (isMoneyItem(e.getItem().getItemStack())) {
            e.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.LOW)
    public void onItemPickUp(final PlayerAttemptPickupItemEvent e) {
        final Item item = e.getItem();
        final ItemStack is = item.getItemStack();
        if (isMoneyItem(is)) {
            e.setCancelled(true);
            final String moneyString = ChatColor.stripColor((String)is.getItemMeta().getLore().get(0)).replaceAll("[^0-9.]", "");
            final BigDecimal money = new BigDecimal(moneyString).setScale(DefaultConfig.getDecimalPlaces(), RoundingMode.HALF_EVEN);
            final UUID uuid = UUID.fromString(is.getItemMeta().getLore().get(1));
            final EntityType entityType = EntityType.valueOf((String)is.getItemMeta().getLore().get(2));
            final String entityName = is.getItemMeta().getLore().get(3);
            final BigDecimal multiplier = new BigDecimal(is.getItemMeta().getLore().get(4));
            final BigDecimal baseMoney = money.divide(multiplier, DefaultConfig.getDecimalPlaces(), RoundingMode.HALF_EVEN);
            final EntityProperties ep = EntityManager.getEntityProperties(entityType);
            if (ep == null) {
                return;
            }
            if (!DefaultConfig.isMoneyItemAnyonePickUp() && !uuid.equals(e.getPlayer().getUniqueId())) {
                return;
            }
            final WorldProperties wp = EntityManager.getWorldProperties(ep, e.getItem().getLocation().getWorld().getName());
            if (wp != null) {
                item.remove();
                final KMEarnMoneyPickedUpEvent event = new KMEarnMoneyPickedUpEvent(wp.getMoneyProperties(), e.getPlayer(), entityType, entityName, baseMoney, multiplier);
                Bukkit.getPluginManager().callEvent((Event)event);
            }
        }
    }
    
    @EventHandler
    public void onItemMerge(final ItemMergeEvent e) {
        final ItemStack i1 = e.getEntity().getItemStack();
        final ItemStack i2 = e.getTarget().getItemStack();
        if (isMoneyItem(i1)) {
            final ItemStack mergedItem = mergeItem(i1, i2);
            if (mergedItem != null) {
                final Location loc = e.getTarget().getLocation();
                e.getEntity().remove();
                e.getTarget().remove();
                loc.getWorld().dropItem(loc, mergedItem);
            }
        }
    }
    
    public static void process(final MoneyProperties mp, final ArrayList<EntityDamage> damagers, final LivingEntity victim, final Player killer) {
        if (BukkitMain.getEconomy() == null) {
            return;
        }
        if (!mp.chanceGen()) {
            return;
        }
        BigDecimal money;
        if (EntityManager.spawnerEntities.remove(victim.getUniqueId())) {
            money = BigDecimal.valueOf(Utils.randomNumber(mp.getMinSpawnerMoney(), mp.getMaxSpawnerMoney())).setScale(DefaultConfig.getDecimalPlaces(), RoundingMode.HALF_EVEN);
        }
        else {
            money = BigDecimal.valueOf(Utils.randomNumber(mp.getMinMoney(), mp.getMaxMoney())).setScale(DefaultConfig.getDecimalPlaces(), RoundingMode.HALF_EVEN);
        }
        final ArrayList<EntityDamage> filteredDamagers = new ArrayList<EntityDamage>();
        if (money.compareTo(BigDecimal.ZERO) > 0) {
            if (mp.getDivisionMethod() == DivisionMethod.SHARED) {
                for (final EntityDamage ed : damagers) {
                    final Player p = Bukkit.getPlayer(ed.getPlayerUUID());
                    if (mp.getPermission() != null && !mp.getPermission().isEmpty() && !p.hasPermission(mp.getPermission())) {
                        continue;
                    }
                    if (!hasMoneyLimitBypass(p) && mp.isReachedLimit(ed.getPlayerUUID())) {
                        if (!DefaultConfig.isReachedLimitMessage()) {
                            continue;
                        }
                        Bukkit.getPluginManager().callEvent((Event)new KMLimitReachedEvent(p, victim));
                    }
                    else {
                        final BigDecimal playerLimit = mp.getLimit(killer);
                        final BigDecimal x = ed.getDamage().divide(BigDecimal.valueOf(victim.getMaxHealth()), RoundingMode.HALF_EVEN);
                        final BigDecimal remainingLimit = playerLimit.subtract(mp.getCurrentLimitValue(ed.getPlayerUUID())).setScale(DefaultConfig.getDecimalPlaces(), RoundingMode.HALF_EVEN);
                        BigDecimal dividedMoney = money.multiply(x);
                        dividedMoney = dividedMoney.multiply(BigDecimal.valueOf(MultiplierHandler.getPermBasedMoneyMultiplier(p)));
                        dividedMoney = dividedMoney.multiply(BigDecimal.valueOf(MultiplierHandler.getGlobalMultiplier()));
                        if (!hasMoneyLimitBypass(p) && mp.getLimit() > 0 && dividedMoney.compareTo(remainingLimit) > 0) {
                            dividedMoney = remainingLimit;
                        }
                        dividedMoney = dividedMoney.setScale(DefaultConfig.getDecimalPlaces(), RoundingMode.HALF_EVEN);
                        ed.setBaseMoney(dividedMoney);
                        filteredDamagers.add(ed);
                    }
                }
            }
            else {
                if (mp.getPermission() != null && !mp.getPermission().isEmpty() && !killer.hasPermission(mp.getPermission())) {
                    return;
                }
                if (!hasMoneyLimitBypass(killer) && mp.isReachedLimit(killer.getUniqueId())) {
                    if (DefaultConfig.isReachedLimitMessage()) {
                        Bukkit.getPluginManager().callEvent((Event)new KMLimitReachedEvent(killer, victim));
                    }
                    return;
                }
                final BigDecimal playerLimit = mp.getLimit(killer);
                final BigDecimal remainingLimit = playerLimit.subtract(mp.getCurrentLimitValue(killer.getUniqueId()));
                BigDecimal dividedMoney = money;
                if (!hasMoneyLimitBypass(killer) && mp.getLimit() > 0 && money.compareTo(remainingLimit) > 0) {
                    dividedMoney = remainingLimit;
                }
                final BigDecimal permMultiplier = BigDecimal.valueOf(MultiplierHandler.getPermBasedMoneyMultiplier(killer));
                final BigDecimal globalMultiplier = BigDecimal.valueOf(MultiplierHandler.getGlobalMultiplier());
                final BigDecimal multiplier = permMultiplier.multiply(globalMultiplier);
                dividedMoney = dividedMoney.setScale(DefaultConfig.getDecimalPlaces(), RoundingMode.HALF_EVEN);
                final EntityDamage event = new EntityDamage(killer.getUniqueId(), BigDecimal.valueOf(victim.getMaxHealth()), dividedMoney, multiplier);
                filteredDamagers.add(event);
            }
        }
        if (money.compareTo(BigDecimal.ZERO) < 0) {
            if (mp.getDivisionMethod() == DivisionMethod.SHARED) {
                for (final EntityDamage ed : damagers) {
                    final BigDecimal x2 = ed.getDamage().divide(BigDecimal.valueOf(victim.getMaxHealth()), RoundingMode.HALF_EVEN);
                    BigDecimal dividedMoney = money.multiply(x2);
                    dividedMoney = dividedMoney.setScale(DefaultConfig.getDecimalPlaces(), RoundingMode.HALF_EVEN);
                    ed.setBaseMoney(dividedMoney);
                    filteredDamagers.add(ed);
                }
            }
            else {
                BigDecimal dividedMoney = money;
                dividedMoney = dividedMoney.setScale(DefaultConfig.getDecimalPlaces(), RoundingMode.HALF_EVEN);
                final EntityDamage entityDamage = new EntityDamage(killer.getUniqueId(), BigDecimal.valueOf(victim.getMaxHealth()), dividedMoney, BigDecimal.valueOf(1L));
                filteredDamagers.add(entityDamage);
            }
        }
        if (!filteredDamagers.isEmpty()) {
            Bukkit.getPluginManager().callEvent((Event)new KMMoneyProcessorEvent(mp, filteredDamagers, victim));
        }
    }
    
    public static boolean hasMoneyLimitBypass(final Player player) {
        return player != null && player.hasPermission(KMPermission.BYPASS_MONEY_LIMIT.get());
    }
    
    public static ItemStack generateItemStack(final BigDecimal reward, final BigDecimal multiplier, final Entity victimEntity, final Player player) {
        final KMMoneyItemGenerationEvent event = new KMMoneyItemGenerationEvent(player, victimEntity, reward, multiplier);
        event.callEvent();
        final ItemStack moneyItem = new ItemStack(DefaultConfig.getMoneyItemMaterial());
        final ItemMeta im = moneyItem.getItemMeta();
        final String displayName = DefaultConfig.getMoneyItemName().replace((CharSequence)"{amount}", "" + event.getReward().intValue());
        im.setDisplayName(displayName);
        final ArrayList<String> lore = new ArrayList<String>() {
            {
                this.add(MoneyHandler.moneyItemDropLore + event.getReward().toPlainString());
                this.add(player.getUniqueId().toString());
                this.add(victimEntity.getType().name());
                this.add(victimEntity.getName());
                this.add(event.getMultiplier().toPlainString());
            }
        };
        im.setLore((List)lore);
        moneyItem.setItemMeta(im);
        moneyItem.addUnsafeEnchantment(Enchantment.DURABILITY, 1);
        NBT.modify(moneyItem, readWriteItemNBT -> readWriteItemNBT.setBoolean("is_money_item", Boolean.valueOf(true)));
        return moneyItem;
    }
    
    public static ItemStack mergeItem(final ItemStack i1, final ItemStack i2) {
        final ItemStack is = i1.clone();
        if (isMoneyItem(i1) && isMoneyItem(i2)) {
            final BigDecimal i1Money = new BigDecimal(ChatColor.stripColor((String)i1.getItemMeta().getLore().get(0)).replaceAll("[^0-9.]", ""));
            final BigDecimal i2Money = new BigDecimal(ChatColor.stripColor((String)i2.getItemMeta().getLore().get(0)).replaceAll("[^0-9.]", ""));
            final BigDecimal sum = i1Money.add(i2Money).setScale(DefaultConfig.getDecimalPlaces(), RoundingMode.HALF_EVEN);
            final ItemMeta im = is.getItemMeta();
            final List<String> lore = im.getLore();
            im.setDisplayName(DefaultConfig.getMoneyItemName().replace("{amount}", String.valueOf(sum)));
            lore.set(0, MoneyHandler.moneyItemDropLore + sum.toPlainString());
            im.setLore((List)lore);
            is.setItemMeta(im);
            return is;
        }
        return null;
    }
    
    public static boolean isMoneyItem(final ItemStack itemStack) {
        if (itemStack == null) {
            return false;
        }
        if (itemStack.getType() != DefaultConfig.getMoneyItemMaterial()) {
            return false;
        }
        if (!itemStack.containsEnchantment(Enchantment.DURABILITY)) {
            return false;
        }
        if (!itemStack.hasItemMeta()) {
            return false;
        }
        final ItemMeta im = itemStack.getItemMeta();
        return im.hasDisplayName() && im.hasLore() && im.getLore().get(0).contains(MoneyHandler.moneyItemDropLore);
    }
    
    public static void resetMoneyCounter() {
        MoneyHandler.earnedMoney = BigDecimal.ZERO;
        MoneyHandler.lostMoney = BigDecimal.ZERO;
    }
    
    @Generated
    public static BigDecimal getEarnedMoney() {
        return MoneyHandler.earnedMoney;
    }
    
    @Generated
    public static BigDecimal getLostMoney() {
        return MoneyHandler.lostMoney;
    }
    
    static {
        moneyItemDropLore = String.valueOf(ChatColor.GRAY) + "KillerMoney reward: ";
        MoneyHandler.earnedMoney = BigDecimal.ZERO;
        MoneyHandler.lostMoney = BigDecimal.ZERO;
    }
}
