// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles.inventory;

import lombok.Generated;
import java.text.NumberFormat;
import java.util.Locale;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import java.util.Collection;
import org.bukkit.ChatColor;
import java.util.stream.Collector;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import ru.elementcraft.elementtitles.api.Title;
import java.util.ArrayList;
import org.bukkit.configuration.file.FileConfiguration;
import ru.elementcraft.elementtitles.util.ListUtils;
import ru.elementcraft.commons.java.JavaItemBuilder;
import org.bukkit.Material;
import ru.elementcraft.elementtitles.api.TitleCategory;
import java.util.logging.Level;
import java.util.List;
import ru.elementcraft.elementtitles.api.TPlayer;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementtitles.util.ColorUtils;
import org.bukkit.entity.Player;
import ru.elementcraft.elementtitles.Economy;
import org.bukkit.configuration.file.YamlConfiguration;
import ru.elementcraft.elementtitles.database.StorageExecutions;
import ru.elementcraft.elementtitles.api.TitleSelector;
import java.util.logging.Logger;
import ru.elementcraft.elementtitles.ElementTitles;

public class InventoryManager
{
    private final ElementTitles elementTitles;
    private final Logger logger;
    private final TitleSelector titleSelector;
    private final StorageExecutions storageExecutions;
    private final YamlConfiguration menuConfig;
    private final Economy economy;
    
    public void openShopCategories(final Player player, int page) {
        final FileConfiguration config = (FileConfiguration)this.menuConfig;
        final InventoryBuilder builder = new InventoryBuilder(ColorUtils.color(config.getString("inventory-shop-categories-title").replace("{page}", String.valueOf(page))), 54, (Plugin)this.elementTitles);
        TPlayer tPlayer = this.storageExecutions.getTPlayer(player.getName());
        if (tPlayer == null) {
            tPlayer = new TPlayer(player.getName(), Lists.newArrayList());
        }
        this.logger.log(Level.INFO, "Player " + player.getName() + " titles: " + String.join(", ", tPlayer.getTitles()));
        final List<Integer> ints = Lists.newArrayList();
        for (int j = 10; j < 17; ++j) {
            ints.add(j);
        }
        for (int j = 19; j < 26; ++j) {
            ints.add(j);
        }
        for (int j = 28; j < 35; ++j) {
            ints.add(j);
        }
        for (int j = 37; j < 44; ++j) {
            ints.add(j);
        }
        final List<TitleCategory> categories = this.titleSelector.getCategories();
        builder.setItem(this.readItem("item-categories-shop-inventory", "{count}", String.valueOf(categories.size()), "{balance}", this.number(tPlayer.getBalance())), 4);
        final int[] array;
        final int[] panel = array = new int[] { 0, 1, 2, 3, 5, 6, 7, 8, 48, 50, 9, 18, 17, 26, 35, 44, 46, 52, 53, 27, 36, 45 };
        for (final int i : array) {
            builder.setItem(this.readItem("glass-item", new String[0]), i);
        }
        builder.setItem(this.readItem("inventory-shop-categories-close", new String[0]), 49, () -> this.openCommon(player));
        final int pages = (int)Math.ceil(categories.size() / 28.0);
        if (page > 1) {
            final int finalPage = page;
            builder.setItem(this.readItem("inventory-back-item", "{page}", String.valueOf(page - 1)), 47, () -> this.openShopCategories(player, finalPage - 1));
        }
        else {
            builder.setItem(this.readItem("glass-item", new String[0]), 47);
        }
        if (page < pages) {
            final int finalPage = page;
            builder.setItem(this.readItem("inventory-next-item", "{page}", String.valueOf(page + 1)), 51, () -> this.openShopCategories(player, finalPage + 1));
        }
        else {
            builder.setItem(this.readItem("glass-item", new String[0]), 51);
        }
        int p1;
        page = (p1 = (page - 1) * 28);
        for (int k = 0; p1 < categories.size() && k != 28; ++p1, ++k) {
            final TitleCategory category = categories.get(p1);
            builder.setItem(new JavaItemBuilder(Material.PLAYER_HEAD).setHeadTexture(category.getSkullTexture()).setDisplayName(ColorUtils.color(config.getString("inventory-item-category.name").replace("{name}", category.getName()))).setLoreString((List)ListUtils.replaceAll(config.getStringList("inventory-item-category.lore"), "{category}", category.getName())).build(), ints.get(k), () -> this.openShop(player, category, 1));
        }
        builder.openInventory(player);
    }
    
    public void openShop(final Player player, final TitleCategory category, int page) {
        final FileConfiguration config = (FileConfiguration)this.menuConfig;
        final InventoryBuilder builder = new InventoryBuilder(ColorUtils.color(config.getString("inventory-shop-title").replace("{page}", String.valueOf(page))), 54, (Plugin)this.elementTitles);
        TPlayer tPlayer = this.storageExecutions.getTPlayer(player.getName());
        if (tPlayer == null) {
            tPlayer = new TPlayer(player.getName(), Lists.newArrayList());
        }
        final List<Integer> ints = Lists.newArrayList();
        for (int j = 10; j < 17; ++j) {
            ints.add(j);
        }
        for (int j = 19; j < 26; ++j) {
            ints.add(j);
        }
        for (int j = 28; j < 35; ++j) {
            ints.add(j);
        }
        for (int j = 37; j < 44; ++j) {
            ints.add(j);
        }
        final Collection<Title> values = this.titleSelector.getTitles(category);
        final TPlayer finalTPlayer = tPlayer;
        Title title = null;
        final ArrayList<Title> list = values.stream().filter(title -> !finalTPlayer.getTitles().contains(title.getNumber())).filter(Title::isShop).collect((Collector<? super Title, ?, ArrayList<Title>>)Collectors.toCollection((Supplier<R>)ArrayList::new));
        builder.setItem(this.readItem("item-info-shop-inventory", "{count}", String.valueOf(values.size()), "{count-buy}", String.valueOf(list.size()), "{balance}", this.number(tPlayer.getBalance())), 4);
        final int[] array;
        final int[] panel = array = new int[] { 0, 1, 2, 3, 5, 6, 7, 8, 48, 50, 9, 18, 17, 26, 35, 44, 46, 52, 53, 27, 36, 45 };
        for (final int i : array) {
            builder.setItem(this.readItem("glass-item", new String[0]), i);
        }
        builder.setItem(this.readItem("inventory-shop-item-close", new String[0]), 49, () -> this.openShopCategories(player, 1));
        final int pages = (int)Math.ceil(list.size() / 28.0);
        if (page > 1) {
            final int finalPage = page;
            builder.setItem(this.readItem("inventory-back-item", "{page}", String.valueOf(page - 1)), 47, () -> this.openShop(player, category, finalPage - 1));
        }
        else {
            builder.setItem(this.readItem("glass-item", new String[0]), 47);
        }
        if (page < pages) {
            final int finalPage = page;
            builder.setItem(this.readItem("inventory-next-item", "{page}", String.valueOf(page + 1)), 51, () -> this.openShop(player, category, finalPage + 1));
        }
        else {
            builder.setItem(this.readItem("glass-item", new String[0]), 51);
        }
        int p1;
        page = (p1 = (page - 1) * 28);
        for (int k = 0; p1 < list.size() && k != 28; ++p1, ++k) {
            title = list.get(p1);
            if (!tPlayer.getTitles().contains(title.getNumber())) {
                if (this.elementTitles.getConfig().getBoolean("shopping-permissions") & !player.hasPermission(title.getPermission())) {
                    builder.setItem(new JavaItemBuilder(Material.PLAYER_HEAD).setHeadTexture(title.getSkull()).setDisplayName(ColorUtils.color(config.getString("inventory-item-buy-not-permission.name").replace("{name}", title.getName()))).setLoreString((List)ListUtils.replaceAll(config.getStringList("inventory-item-buy-not-permission.lore"), "{playerName}", player.getName(), "{title}", title.getTitle(), "{price}", this.number(title.getPrice()), "{rarity}", this.getRarity(title.getRarity()), "{category}", title.getCategory().getName(), "{category}", title.getCategory().getName(), "{money}", this.number(title.getPrice() - tPlayer.getBalance()))).build(), ints.get(p1));
                }
                else if (this.elementTitles.getConfig().getBoolean("shopping-enable") & tPlayer.getBalance() < title.getPrice()) {
                    builder.setItem(new JavaItemBuilder(Material.PLAYER_HEAD).setHeadTexture(title.getSkull()).setDisplayName(ColorUtils.color(config.getString("inventory-item-buy-not-money.name").replace("{name}", title.getName()))).setLoreString((List)ListUtils.replaceAll(config.getStringList("inventory-item-buy-not-money.lore"), "{playerName}", player.getName(), "{title}", title.getTitle(), "{price}", this.number(title.getPrice()), "{rarity}", this.getRarity(title.getRarity()), "{category}", title.getCategory().getName(), "{money}", this.number(title.getPrice() - tPlayer.getBalance()))).build(), ints.get(k));
                }
                else {
                    builder.setItem(new JavaItemBuilder(Material.PLAYER_HEAD).setHeadTexture(title.getSkull()).setDisplayName(ColorUtils.color(config.getString("inventory-item-buy.name").replace("{name}", title.getName()))).setLoreString((List)ListUtils.replaceAll(config.getStringList("inventory-item-buy.lore"), "{playerName}", player.getName(), "{title}", title.getTitle(), "{price}", this.number(title.getPrice()), "{rarity}", this.getRarity(title.getRarity()), "{category}", title.getCategory().getName())).build(), ints.get(k), () -> this.openConfirmation(player, () -> {
                        if (finalTPlayer.getBalance() < title.getPrice()) {
                            player.sendMessage(String.valueOf(ChatColor.RED) + "\u041f\u043e\u0432\u0442\u043e\u0440\u0438\u0442\u0435 \u043f\u043e\u043f\u044b\u0442\u043a\u0443");
                        }
                        else {
                            this.storageExecutions.set(player.getName(), title.getNumber());
                            this.economy.withdrawBalance(player, (int)title.getPrice());
                            player.sendMessage(ColorUtils.color(this.elementTitles.getConfig().getString("message-buy").replace("%title%", title.getTitle())));
                        }
                        this.openShop(player, category, 1);
                    }, () -> this.openShop(player, category, 1)));
                }
            }
        }
        builder.openInventory(player);
    }
    
    public void openCommon(final Player player) {
        final FileConfiguration config = (FileConfiguration)this.menuConfig;
        TPlayer tPlayer = this.storageExecutions.getTPlayer(player.getName());
        if (tPlayer == null) {
            tPlayer = new TPlayer(player.getName(), Lists.newArrayList(), null);
        }
        final InventoryBuilder builder = new InventoryBuilder(ColorUtils.color(config.getString("inventory-common-title")), 45, (Plugin)this.elementTitles);
        final Collection<Title> values = this.titleSelector.getTitles();
        final TPlayer finalTPlayer = tPlayer;
        final int[] array;
        final int[] panel = array = new int[] { 0, 1, 7, 27, 8, 9, 17, 35, 37, 44, 43, 40, 18, 38, 39, 4, 41, 42, 26, 2, 3, 5, 6 };
        for (final int i : array) {
            builder.setItem(new JavaItemBuilder(Material.getMaterial(config.getString("glass-item.type")), Short.valueOf((short)config.getInt("glass-item.data"))).setDisplayName(ColorUtils.color(config.getString("glass-item.name"))).build(), i);
        }
        Title title = null;
        if (!values.stream().filter(title -> !finalTPlayer.getTitles().contains(title.getNumber())).toList().isEmpty()) {
            builder.setItem(this.readItem("inventory-common-shop-item", new String[0]), 20, () -> this.openShopCategories(player, 1));
        }
        else {
            builder.setItem(this.readItem("inventory-common-shop-item-full", new String[0]), 20);
        }
        if (tPlayer.getSelectedTitle() != null) {
            builder.setItem(this.readItem("inventory-common-item-clear", new String[0]), 24, () -> {
                final Title title2 = this.titleSelector.getTitleByNumber(finalTPlayer.getSelectedTitle());
                player.sendMessage(ColorUtils.color(this.elementTitles.getConfig().getString("message-clear-title").replace("%title%", title2.getTitle())));
                this.storageExecutions.setNull(player.getName());
                this.openCommon(player);
                return;
            });
        }
        else {
            builder.setItem(this.readItem("inventory-common-item-clear-null", new String[0]), 24);
        }
        if (tPlayer.getSelectedTitle() == null && tPlayer.getTitles().isEmpty()) {
            builder.setItem(this.readItemSkull("inventory-common-item-my-info-null", player, "{playerName}", player.getName()), 23);
            builder.setItem(this.readItem("inventory-my-titles-null", new String[0]), 22);
        }
        else if (tPlayer.getSelectedTitle() == null) {
            builder.setItem(this.readItemSkull("inventory-common-item-my-info-not-select", player, "{playerName}", player.getName(), "{titles}", String.valueOf(tPlayer.getTitles().size())), 23);
            builder.setItem(this.readItem("inventory-my-titles", new String[0]), 22, () -> this.openMyTitles(player, 1));
        }
        else {
            title = this.titleSelector.getTitleByNumber(tPlayer.getSelectedTitle());
            builder.setItem(this.readItem("inventory-my-titles", new String[0]), 22, () -> this.openMyTitles(player, 1));
            builder.setItem(this.readItemSkull("inventory-common-item-my-info", player, "{title}", title.getTitle(), "{amount}", this.number(title.getPrice()), "{rarity}", this.getRarity(title.getRarity()), "{category}", title.getCategory().getName(), "{category}", title.getCategory().getName(), "{playerName}", player.getName(), "{titles}", String.valueOf(tPlayer.getTitles().size())), 23);
        }
        builder.setItem(this.readItem("inventory-common-close-item", new String[0]), 36, () -> Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), config.getString("inventory-common-close-command").replace("%player%", player.getName())));
        final ItemStack inventoryCommonCommandItem = this.readItem("inventory-common-command-item", new String[0]);
        if (inventoryCommonCommandItem != null) {
            builder.setItem(inventoryCommonCommandItem, 25, () -> {
                final String command = config.getString("inventory-common-command-item.command");
                Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command.replace("%name%", player.getName()));
                return;
            });
        }
        builder.openInventory(player);
    }
    
    public void openMyTitles(final Player player, int page) {
        final FileConfiguration config = (FileConfiguration)this.menuConfig;
        final InventoryBuilder builder = new InventoryBuilder(ColorUtils.color(config.getString("inventory-my-titles-title").replace("{page}", String.valueOf(page))), 54, (Plugin)this.elementTitles);
        TPlayer tPlayer = this.storageExecutions.getTPlayer(player.getName());
        if (tPlayer == null) {
            tPlayer = new TPlayer(player.getName(), Lists.newArrayList(), null);
        }
        final List<Integer> ints = Lists.newArrayList();
        for (int j = 10; j < 17; ++j) {
            ints.add(j);
        }
        for (int j = 19; j < 26; ++j) {
            ints.add(j);
        }
        for (int j = 28; j < 35; ++j) {
            ints.add(j);
        }
        for (int j = 37; j < 44; ++j) {
            ints.add(j);
        }
        final List<String> list = tPlayer.getTitles();
        builder.setItem(this.readItem("inventory-my-titles-item-info", "{count}", String.valueOf(list.size())), 4);
        final int[] array;
        final int[] panel = array = new int[] { 0, 1, 2, 3, 5, 6, 7, 8, 48, 50, 9, 18, 17, 26, 35, 44, 46, 52, 53, 27, 36, 45 };
        for (final int i : array) {
            builder.setItem(new JavaItemBuilder(Material.getMaterial(config.getString("glass-item.type")), Short.valueOf((short)config.getInt("glass-item.data"))).setDisplayName(ColorUtils.color(config.getString("glass-item.name"))).build(), i);
        }
        builder.setItem(this.readItem("inventory-my-titles-item-close", new String[0]), 49, () -> this.openCommon(player));
        final int pages = (int)Math.ceil(list.size() / 28.0);
        if (page > 1) {
            final int finalPage = page;
            builder.setItem(this.readItem("inventory-back-item", "{page}", String.valueOf(page - 1)), 47, () -> this.openMyTitles(player, finalPage - 1));
        }
        else {
            builder.setItem(this.readItem("glass-item", new String[0]), 47);
        }
        if (page < pages) {
            final int finalPage = page;
            builder.setItem(this.readItem("inventory-next-item", "{page}", String.valueOf(page + 1)), 51, () -> this.openMyTitles(player, finalPage + 1));
        }
        else {
            builder.setItem(this.readItem("glass-item", new String[0]), 51);
        }
        final TPlayer tPlayerFinal = tPlayer;
        int p1;
        page = (p1 = (page - 1) * 28);
        for (int i = 0; p1 < list.size() && i != 28; ++p1, ++i) {
            final Title title = this.titleSelector.getTitleByNumber(list.get(p1));
            final Runnable click = () -> {
                final String selectedTitle2 = tPlayerFinal.getSelectedTitle();
                if (selectedTitle2 != null && selectedTitle2.equals(title.getNumber())) {
                    return;
                }
                else {
                    this.storageExecutions.select(player.getName(), title.getNumber());
                    player.sendMessage(ColorUtils.color(this.elementTitles.getConfig().getString("message-select-title").replace("%title%", title.getTitle())));
                    this.openCommon(player);
                    return;
                }
            };
            final String selectedTitle = tPlayerFinal.getSelectedTitle();
            String displayName;
            List<String> lore;
            if (selectedTitle != null && selectedTitle.equals(title.getNumber())) {
                displayName = config.getString("inventory-my-titles-item-selected.name");
                lore = config.getStringList("inventory-my-titles-item-selected.lore");
            }
            else {
                displayName = config.getString("inventory-my-titles-item-select.name");
                lore = config.getStringList("inventory-my-titles-item-select.lore");
            }
            builder.setItem(new JavaItemBuilder(Material.PLAYER_HEAD).setHeadTexture(title.getSkull()).setDisplayName(ColorUtils.color(displayName.replace("{name}", title.getName()))).setLoreString((List)ListUtils.replaceAll(lore, "{playerName}", player.getName(), "{title}", title.getTitle(), "{price}", this.number(title.getPrice()), "{rarity}", this.getRarity(title.getRarity()), "{category}", title.getCategory().getName())).build(), ints.get(i), click);
        }
        builder.openInventory(player);
    }
    
    private ItemStack readItem(final String path, final String... values) {
        final ConfigurationSection section = this.menuConfig.getConfigurationSection(path);
        if (!section.getBoolean("enabled", true)) {
            return null;
        }
        JavaItemBuilder itemBuilder;
        if (section.isString("skull")) {
            itemBuilder = new JavaItemBuilder(Material.PLAYER_HEAD).setHeadTexture(section.getString("skull"));
        }
        else {
            itemBuilder = new JavaItemBuilder(Material.getMaterial(section.getString("type")), Short.valueOf((short)section.getInt("data", 1)), section.getInt("amount", 1));
        }
        itemBuilder.setDisplayName(ColorUtils.color(section.getString("name"))).setLoreString((List)ListUtils.colorList(ListUtils.replaceAll(section.getStringList("lore"), values)));
        return itemBuilder.build();
    }
    
    private ItemStack readItemSkull(final String path, final Player player, final String... values) {
        final ConfigurationSection section = this.menuConfig.getConfigurationSection(path);
        return new JavaItemBuilder(Material.PLAYER_HEAD).setDisplayName(ColorUtils.color(section.getString("name"))).setLoreString((List)ListUtils.colorList(ListUtils.replaceAll(section.getStringList("lore"), values))).build();
    }
    
    protected void openConfirmation(final Player player, final Runnable run, final Runnable run2) {
        final InventoryBuilder inv = new InventoryBuilder(ColorUtils.color(this.menuConfig.getString("confirmation-inventory.title")), 45, (Plugin)this.elementTitles);
        final int[] array;
        final int[] panel = array = new int[] { 0, 1, 7, 27, 8, 9, 17, 35, 37, 44, 43, 36 };
        for (final int i : array) {
            inv.setItem(this.readItem("glass-item", new String[0]), i);
        }
        for (final int i : new int[] { 18, 38, 39, 4, 40, 41, 42, 26, 2, 3, 5, 6 }) {
            inv.setItem(this.readItem("glass-item-confirm", new String[0]), i);
        }
        inv.setItem(this.readItem("confirmation-inventory.item_yes", new String[0]), 20, run);
        inv.setItem(this.readItem("confirmation-inventory.item_no", new String[0]), 24, run2);
        inv.openInventory(player);
    }
    
    public String number(final long l) {
        return NumberFormat.getInstance(Locale.US).format(l);
    }
    
    public String getRarity(final int rarity) {
        return this.elementTitles.getConfig().getString("rarites." + rarity);
    }
    
    @Generated
    public InventoryManager(final ElementTitles elementTitles, final Logger logger, final TitleSelector titleSelector, final StorageExecutions storageExecutions, final YamlConfiguration menuConfig, final Economy economy) {
        this.elementTitles = elementTitles;
        this.logger = logger;
        this.titleSelector = titleSelector;
        this.storageExecutions = storageExecutions;
        this.menuConfig = menuConfig;
        this.economy = economy;
    }
}
