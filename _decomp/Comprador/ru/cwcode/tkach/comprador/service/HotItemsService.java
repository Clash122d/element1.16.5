// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.service;

import ru.cwcode.tkach.comprador.data.dto.HotItemsListDto;
import ru.cwcode.tkach.comprador.menu.view.HotItemsView;
import java.util.stream.Collector;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import ru.cwcode.cwutils.collections.CollectionUtils;
import java.util.Collection;
import java.util.ArrayList;
import ru.cwcode.cwutils.scheduler.annotationRepeatable.Repeat;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.Set;
import ru.cwcode.tkach.comprador.data.player.PlayerData;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.tkach.locale.Placeholder;
import net.kyori.adventure.text.Component;
import org.bukkit.OfflinePlayer;
import ru.cwcode.cwutils.player.PlayerUtils;
import java.util.Map;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.comprador.data.HotItemData;
import org.bukkit.Material;
import java.util.LinkedHashMap;
import ru.cwcode.tkach.comprador.config.Messages;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.plugin.java.JavaPlugin;
import ru.cwcode.tkach.comprador.config.HotItemsRepository;
import ru.cwcode.tkach.comprador.db.HotItemsDatabase;
import lombok.Generated;
import java.util.logging.Logger;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class HotItemsService
{
    @Generated
    private static final Logger log;
    HotItemsDatabase hotItemsDatabase;
    PlayerDataService playerDataService;
    HotItemsRepository hotItemsRepository;
    JavaPlugin plugin;
    Economy economy;
    Messages messages;
    long refreshAt;
    LinkedHashMap<Material, HotItemData> hotItems;
    
    public HotItemData getHotItem(final Material material) {
        return this.hotItems.get(material);
    }
    
    public int getLimit(final Material material) {
        return this.getHotItem(material).limit();
    }
    
    public double getPrice(final Player player, final Material material) {
        final Map<Material, Integer> hotItemSoldAmountMap = this.playerDataService.getPlayerData(player).getHotItemSoldAmountMap();
        final Integer sold = hotItemSoldAmountMap.getOrDefault(material, 0);
        final HotItemData hotItem = this.getHotItem(material);
        return (sold >= hotItem.limit()) ? 0.0 : hotItem.price();
    }
    
    public void sell(final Player player, final Material material) {
        final Map<Material, Integer> hotItemSoldAmountMap = this.playerDataService.getPlayerData(player).getHotItemSoldAmountMap();
        final Integer sold = hotItemSoldAmountMap.getOrDefault(material, 0);
        final HotItemData hotItem = this.getHotItem(material);
        if (hotItem.limit() - sold <= 0) {
            return;
        }
        final PlayerData playerData = this.playerDataService.getPlayerData(player);
        int toSell = playerData.getClickSellAmount();
        final int inInventory = PlayerUtils.getItemAmount(player, material);
        final int limit = hotItem.limit() - sold;
        toSell = ((toSell == -1) ? inInventory : Math.min(toSell, inInventory));
        toSell = Math.min(limit, toSell);
        if (toSell <= 0) {
            return;
        }
        PlayerUtils.removeItems(player, material, toSell);
        playerData.addHotSells(material, toSell);
        final double priceForAllItems = hotItem.price() * toSell;
        this.economy.depositPlayer((OfflinePlayer)player, priceForAllItems);
        this.messages.hotSellMessage.send((Audience)player, Placeholder.add("item", (Component)Component.translatable(material.getTranslationKey())).add("amount", toSell).add("price", priceForAllItems));
    }
    
    public long getNextItemsTime() {
        return this.refreshAt;
    }
    
    public Set<Material> getCurrentItems() {
        return this.hotItems.keySet();
    }
    
    public void forceUpdate() {
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.plugin, () -> this.updateHotItems(true));
    }
    
    public void refresh() {
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.plugin, () -> this.updateHotItems(false));
    }
    
    @Repeat(async = true, delay = 20L)
    private void tick() {
        if (this.refreshAt < System.currentTimeMillis()) {
            this.updateHotItems(false);
        }
    }
    
    private void updateHotItems(final boolean force) {
        final List<String> items = new ArrayList<String>(this.hotItemsRepository.list().stream().map(x -> x.material().toString()).toList());
        final List<String> randomItems = new ArrayList<String>();
        while (randomItems.size() < this.hotItemsRepository.getHotItemsAmount() && !items.isEmpty()) {
            final String randomEntry = (String)CollectionUtils.getRandomListEntry((List)items);
            randomItems.add(randomEntry);
            items.remove(randomEntry);
        }
        final HotItemsListDto receivedItems = this.hotItemsDatabase.refreshHotItems(randomItems, this.hotItemsRepository.getRefreshDuration(), force);
        if (receivedItems == null) {
            if (force) {
                HotItemsService.log.warning("Cannot update hot products. Maybe another instance is updating products now");
            }
            return;
        }
        if (this.refreshAt == receivedItems.expiresIn()) {
            return;
        }
        this.refreshAt = receivedItems.expiresIn();
        this.hotItems = receivedItems.items().stream().map((Function<? super Object, ?>)Material::getMaterial).filter(x -> this.hotItemsRepository.get((Object)x).isPresent()).collect((Collector<? super Object, ?, LinkedHashMap<Material, HotItemData>>)Collectors.toMap((Function<? super Object, ?>)Function.identity(), x -> this.hotItemsRepository.get((Object)x).orElseThrow(), (a, b) -> b, (Supplier<R>)LinkedHashMap::new));
        Bukkit.getScheduler().runTask((Plugin)this.plugin, () -> Bukkit.getOnlinePlayers().forEach(x -> {
            if (x.getOpenInventory().getTopInventory() instanceof HotItemsView) {
                x.closeInventory();
            }
        }));
        this.messages.hotSellUpdateBroadcast.toSingleMessage().broadcast();
    }
    
    static {
        log = Logger.getLogger(HotItemsService.class.getName());
    }
}
