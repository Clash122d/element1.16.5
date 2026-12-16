// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementgift.managers;

import java.time.Duration;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import ru.elementcraft.commons.java.JavaItemBuilder;
import ru.boomearo.menuinv.api.InventoryPage;
import lombok.Generated;
import org.bukkit.entity.EntityType;
import ru.elementcraft.shopgiver.services.CustomItemService;
import ru.elementcraft.elementdummy.ElementDummy;
import ru.elementcraft.shopgiver.UniqueItemType;
import ru.elementcraft.shopgiver.ScrollItemType;
import java.util.Locale;
import ru.elementcraft.shopgiver.Main;
import org.bukkit.Material;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.inventory.Inventory;
import java.util.List;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.block.BlockState;
import java.util.Random;
import java.util.Collection;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import org.bukkit.inventory.ItemStack;
import java.util.ArrayList;
import org.bukkit.block.ShulkerBox;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import ru.elementcraft.elementgift.menu.GiftInventorySession;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.TemplatePage;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import java.util.Iterator;
import ru.boomearo.menuinv.api.icon.ElementBuilder;
import ru.boomearo.menuinv.api.icon.IconBuilder;
import ru.boomearo.menuinv.api.PluginPage;
import org.bukkit.plugin.Plugin;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.elementcraft.elementgift.menu.NamedMenuPage;
import ru.elementcraft.elementgift.config.GiftConfiguration;
import java.util.Map;
import ru.elementcraft.elementgift.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.elementgift.ElementGift;

public class MenuManager
{
    private final ElementGift elementGift;
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    public void load() {
        this.loadMainPage();
    }
    
    private void loadMainPage() {
        for (final Map.Entry<String, GiftConfiguration> gifts : ((Configuration)this.configurationProvider.get()).getGifts().getGifts().entrySet()) {
            final GiftConfiguration giftConfiguration = gifts.getValue();
            final MenuTemplate menuTemplate = giftConfiguration.getMenuTemplate();
            final TemplatePage templatePage = menuTemplate.registerMenu((Plugin)this.elementGift, (PluginPage)new NamedMenuPage(gifts.getKey()), new TagResolver[0]);
            templatePage.setInventoryCloseHandler((inventoryPage, player) -> {
                final GiftInventorySession giftInventorySession = (GiftInventorySession)inventoryPage.getSession();
                if (giftInventorySession.isGiven()) {
                    return;
                }
                this.giveReward(player, giftConfiguration, giftInventorySession);
            });
            templatePage.setGlobalUpdateDelay((data, force) -> {
                if (force) {
                    return Duration.ZERO;
                }
                return Duration.ofSeconds(1L);
            });
            templatePage.setIngredient('i', (ElementBuilder)new IconBuilder().setIconClick((inventoryPage, icon, player, click) -> {
                final GiftInventorySession giftInventorySession = (GiftInventorySession)inventoryPage.getSession();
                if (!this.canGiveShulkers(player, giftInventorySession)) {
                    player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getNotEnoughSpace());
                    return;
                }
                giftInventorySession.setGiven(true);
                this.giveReward(player, giftConfiguration, giftInventorySession);
                inventoryPage.close();
            }).setIconUpdate((inventoryPage, player) -> {
                final GiftInventorySession giftInventorySession = (GiftInventorySession)inventoryPage.getSession();
                if (!this.canGiveShulkers(player, giftInventorySession)) {
                    return giftConfiguration.getNoInventorySpaceIcon().toItem();
                }
                final JavaItemBuilder javaItemBuilder = new JavaItemBuilder((ItemConfiguration)menuTemplate.getItemTemplates().get('i'));
                javaItemBuilder.replace("{ELEMENTS}", "" + giftInventorySession.getElements());
                javaItemBuilder.replace("{ITEMS}", "" + giftInventorySession.getItems());
                return javaItemBuilder.build();
            }));
        }
    }
    
    private void giveReward(final Player player, final GiftConfiguration giftConfiguration, final GiftInventorySession giftInventorySession) {
        boolean drop = false;
        final int elements = giftInventorySession.getElements();
        if (elements > 0) {
            for (String command : giftConfiguration.getRewardCommands()) {
                Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command.replace("{PLAYER}", player.getName()).replace((CharSequence)"{ELEMENTS}", "" + elements));
            }
        }
        final int items = giftInventorySession.getItems();
        if (items > 0) {
            final ItemStack shulker = giftConfiguration.getShulkerItem().toItem();
            final ItemMeta itemMeta = shulker.getItemMeta();
            if (itemMeta instanceof final BlockStateMeta blockStateMeta) {
                final BlockState blockState = blockStateMeta.getBlockState();
                if (blockState instanceof final ShulkerBox shulkerBox) {
                    final List<ItemStack> possibleItems = new ArrayList<ItemStack>();
                    for (final ItemConfiguration itemConfiguration : ((Configuration)this.configurationProvider.get()).getShulkers().getItems()) {
                        possibleItems.add(itemConfiguration.toItem());
                    }
                    possibleItems.addAll(this.parseEsgItems());
                    possibleItems.addAll(this.parseMogEggs());
                    int count = giftInventorySession.getItems();
                    if (count > 27) {
                        count = 27;
                    }
                    final Inventory shulkerInventory = shulkerBox.getInventory();
                    final Random random = new Random();
                    for (int i = 0; i < count; ++i) {
                        shulkerInventory.addItem(new ItemStack[] { possibleItems.get(random.nextInt(possibleItems.size())) });
                    }
                    blockStateMeta.setBlockState((BlockState)shulkerBox);
                    shulker.setItemMeta((ItemMeta)blockStateMeta);
                }
            }
            if (this.canGiveShulkers(player, giftInventorySession)) {
                player.getInventory().addItem(new ItemStack[] { shulker });
            }
            else {
                player.getWorld().dropItem(player.getLocation(), shulker);
                drop = true;
            }
        }
        if (drop) {
            final ComponentLike componentLike = (ComponentLike)giftConfiguration.getGiftGivenDrop();
            if (componentLike != null) {
                player.sendMessage(componentLike);
            }
            return;
        }
        final ComponentLike componentLike = (ComponentLike)giftConfiguration.getGiftGiven();
        if (componentLike != null) {
            player.sendMessage(componentLike);
        }
    }
    
    private boolean canGiveShulkers(final Player player, final GiftInventorySession giftInventorySession) {
        final int items = giftInventorySession.getItems();
        if (items > 0) {
            for (final ItemStack itemStack : player.getInventory().getStorageContents()) {
                if (itemStack == null || itemStack.getType() == Material.AIR) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    private List<ItemStack> parseEsgItems() {
        final List<ItemStack> items = new ArrayList<ItemStack>();
        final CustomItemService customItemService = Main.api.getCustomItemService();
        for (final String itemName : ((Configuration)this.configurationProvider.get()).getShulkers().getElementShopGiverItems()) {
            if (itemName.equalsIgnoreCase("spawner_pickaxe")) {
                items.add(customItemService.createSpawnerPickaxeItem());
            }
            else {
                if (!itemName.equalsIgnoreCase("element_dummy")) {
                    final String[] split = itemName.split(":");
                    if (split.length == 2) {
                        if (split[0].equalsIgnoreCase("potion_stacker")) {
                            try {
                                final int level = Integer.parseInt(split[1]);
                                final ItemStack item = customItemService.createPotionStackerItem(level);
                                if (item != null) {
                                    items.add(item);
                                }
                            }
                            catch (final Exception ex) {}
                        }
                        else if (split[0].equalsIgnoreCase("exp_bottle")) {
                            try {
                                final int level = Integer.parseInt(split[1]);
                                final ItemStack item = customItemService.createExpBottleItem(level);
                                if (item != null) {
                                    items.add(item);
                                }
                            }
                            catch (final Exception ex2) {}
                        }
                    }
                    try {
                        final ScrollItemType scrollItemType = ScrollItemType.valueOf(itemName.toUpperCase(Locale.ROOT));
                        items.add(customItemService.createScrollItem(scrollItemType, 1));
                        continue;
                    }
                    catch (final Exception ex3) {
                        try {
                            final UniqueItemType uniqueItemType = UniqueItemType.valueOf(itemName.toUpperCase(Locale.ROOT));
                            items.add(customItemService.createUniqueItem(uniqueItemType, 1));
                        }
                        catch (final Exception ex4) {
                            final ItemStack possibleItem = customItemService.createTotemItem(itemName, 1);
                            if (possibleItem != null) {
                                items.add(possibleItem);
                            }
                        }
                    }
                    break;
                }
                items.add(ElementDummy.getInstance().getDummyManager().createDummyItem());
            }
        }
        return items;
    }
    
    private List<ItemStack> parseMogEggs() {
        final List<ItemStack> items = new ArrayList<ItemStack>();
        for (EntityType entityType : ((Configuration)this.configurationProvider.get()).getShulkers().getMobEggs()) {
            final Material parsedMaterial = Material.matchMaterial(entityType.name().toUpperCase() + "_SPAWN_EGG");
            if (parsedMaterial == null) {
                continue;
            }
            final ItemStack itemStack = new ItemStack(parsedMaterial, 1);
            items.add(itemStack);
        }
        return items;
    }
    
    @Generated
    public MenuManager(final ElementGift elementGift, final ConfigurationProvider<Configuration> configurationProvider) {
        this.elementGift = elementGift;
        this.configurationProvider = configurationProvider;
    }
}
