// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.service;

import org.bukkit.inventory.ItemStack;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.tkach.locale.Placeholder;
import net.kyori.adventure.text.Component;
import org.bukkit.OfflinePlayer;
import ru.cwcode.tkach.comprador.event.SellItemEvent;
import ru.cwcode.cwutils.player.PlayerUtils;
import ru.cwcode.tkach.comprador.data.CategoryLevel;
import ru.cwcode.tkach.comprador.data.player.PlayerData;
import ru.cwcode.tkach.comprador.data.Product;
import org.bukkit.Material;
import ru.cwcode.tkach.comprador.data.Category;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.comprador.config.Messages;
import net.milkbowl.vault.economy.Economy;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class SellService
{
    private Economy economy;
    private Messages messages;
    private PlayerDataService playerDataService;
    private CategoryService categoryService;
    
    public double getPrice(final Player player, final Category category, final Material item) {
        final PlayerData playerData = this.playerDataService.getPlayerData(player);
        final CategoryLevel categoryLevel = playerData.getCategoryLevel(category);
        return category.getItems().get(item).price() * categoryLevel.getMultiplier();
    }
    
    public boolean sell(final Player player, final Category category, final Material item) {
        if (!category.getItems().containsKey(item)) {
            return false;
        }
        final Product product = category.getItems().get(item);
        final double pricePerOneItem = this.getPrice(player, category, item);
        if (pricePerOneItem <= 0.0) {
            return false;
        }
        final PlayerData playerData = this.playerDataService.getPlayerData(player);
        int toSell = playerData.getClickSellAmount();
        final int inInventory = PlayerUtils.getItemAmount(player, item);
        toSell = ((toSell == -1) ? inInventory : Math.min(toSell, inInventory));
        if (toSell <= 0) {
            return false;
        }
        PlayerUtils.removeItems(player, item, toSell);
        playerData.addSells(item, toSell * product.countsAs());
        final double priceForAllItems = pricePerOneItem * toSell;
        final SellItemEvent event = new SellItemEvent(player, item, category, toSell, priceForAllItems);
        event.callEvent();
        this.economy.depositPlayer((OfflinePlayer)player, event.getFinalPrice());
        this.messages.sellMessage.send((Audience)player, Placeholder.add("item", (Component)Component.translatable(item.getTranslationKey())).add("amount", toSell).add("price", event.getFinalPrice()));
        return true;
    }
    
    public boolean autoSell(final Player player, final ItemStack itemStack) {
        final Material material = itemStack.getType();
        return this.categoryService.findCategory(material).map(category -> {
            final double pricePerOneItem = this.getPrice(player, category, material);
            if (pricePerOneItem <= 0.0) {
                return false;
            }
            else {
                final Product product = category.getItems().get(material);
                final int amount = itemStack.getAmount();
                itemStack.setAmount(0);
                final double priceForAllItems = pricePerOneItem * amount;
                final SellItemEvent event = new SellItemEvent(player, material, category, amount, priceForAllItems);
                event.callEvent();
                this.economy.depositPlayer((OfflinePlayer)player, event.getFinalPrice());
                final PlayerData playerData = this.playerDataService.getPlayerData(player);
                playerData.addSells(material, amount * product.countsAs());
                this.messages.autoSellMessage.send((Audience)player, Placeholder.add("item", (Component)Component.translatable(material.getTranslationKey())).add("amount", amount).add("price", event.getFinalPrice()));
                return true;
            }
        }).orElse(false);
    }
}
