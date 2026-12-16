// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdailyrewards.managers;

import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import java.util.Iterator;
import ru.elementcraft.commons.java.JavaComponentReplacer;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import ru.elementcraft.elementdailyrewards.events.DailyRewardEvent;
import java.util.List;
import java.util.Map;
import net.kyori.adventure.text.ComponentLike;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import java.time.Duration;
import org.bukkit.event.inventory.ClickType;
import ru.elementcraft.commons.java.JavaItemBuilder;
import ru.elementcraft.elementdailyrewards.config.RewardConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.PlayerInventory;
import java.util.UUID;
import ru.elementcraft.elementdailyrewards.repository.WrappedCache;
import ru.elementcraft.elementdailyrewards.repository.entity.DailyRewardsEntity;
import ru.elementcraft.elementdailyrewards.menu.RewardsInventorySession;
import ru.boomearo.menuinv.api.InventoryPage;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import ru.boomearo.menuinv.api.TemplatePage;
import ru.boomearo.menuinv.api.icon.ElementBuilder;
import ru.boomearo.menuinv.api.icon.IconBuilder;
import ru.boomearo.menuinv.api.MenuType;
import ru.boomearo.menuinv.api.PluginPage;
import ru.elementcraft.elementdailyrewards.menu.RewardsMenuPage;
import org.bukkit.plugin.Plugin;
import ru.boomearo.menuinv.api.Menu;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.elementdailyrewards.config.Configuration;
import ru.elementcraft.elementdailyrewards.repository.DailyRewardsRepository;
import ru.elementcraft.elementdailyrewards.ElementDailyRewards;

public class MenuManager
{
    private static final int MAX_DAY = 7;
    private final ElementDailyRewards elementDailyRewards;
    private final DailyRewardsRepository dailyRewardsRepository;
    private final DailyRewardsManager dailyRewardsManager;
    private final Configuration configuration;
    
    public MenuManager(final ElementDailyRewards elementDailyRewards, final DailyRewardsRepository dailyRewardsRepository, final DailyRewardsManager dailyRewardsManager, final ConfigurationProvider<Configuration> configurationProvider) {
        this.elementDailyRewards = elementDailyRewards;
        this.dailyRewardsRepository = dailyRewardsRepository;
        this.dailyRewardsManager = dailyRewardsManager;
        this.configuration = (Configuration)configurationProvider.get();
    }
    
    public void load() {
        this.initMainPage();
    }
    
    private void initMainPage() {
        final TemplatePage page = Menu.registerPages((Plugin)this.elementDailyRewards).createTemplatePage((PluginPage)RewardsMenuPage.MAIN).setInventoryTitle(inventoryPage -> AdventureExtensionsKt.legacy((ComponentLike)this.configuration.getMenu().getMainPageTitle().asComponent())).setInventoryCloseHandler((inventoryPage, player) -> this.saveData(inventoryPage)).setMenuType(MenuType.CHEST_9X5).setStructure(new String[] { "% # . . ? . . # %", "# . . . . . . . #", ". 1 2 3 4 5 6 7 .", "# . . . . . . . #", "% # . # # # . # %" }).setGlobalUpdateDelay((inventoryPage, force) -> {
            if (force) {
                return Duration.ZERO;
            }
            return Duration.ofSeconds(1L);
        }).setImmutableIngredient('%', (ElementBuilder)new IconBuilder().setIconUpdate((inventoryPage, player) -> this.createEmptyItemStack(Material.WHITE_STAINED_GLASS_PANE, (byte)0))).setImmutableIngredient('#', (ElementBuilder)new IconBuilder().setIconUpdate((inventoryPage, player) -> this.createEmptyItemStack(Material.WHITE_STAINED_GLASS_PANE, (byte)3)));
        page.setIngredient('?', (ElementBuilder)new IconBuilder().setIconUpdate((inventoryPage, player) -> {
            final RewardsInventorySession inventorySession = (RewardsInventorySession)inventoryPage.getSession();
            final DailyRewardsEntity dailyRewardsEntity = inventorySession.getWrappedCache().getData();
            if (dailyRewardsEntity == null) {
                return null;
            }
            return new JavaItemBuilder(this.configuration.getMenu().getInfoIcon()).replace("%time%", this.dailyRewardsManager.createRemainingTimeText(dailyRewardsEntity)).build();
        }));
        for (int i = 1; i <= 7; ++i) {
            final char c = String.valueOf(i).charAt(0);
            final int finalI = i;
            page.setIngredient(c, (ElementBuilder)new IconBuilder().setIconClick((inventoryPage, itemIcon, player, clickType) -> {
                final RewardsInventorySession inventorySession = (RewardsInventorySession)inventoryPage.getSession();
                final DailyRewardsEntity dailyRewardsEntity = inventorySession.getWrappedCache().getData();
                if (dailyRewardsEntity == null) {
                    return;
                }
                final int day = dailyRewardsEntity.getDay();
                if (finalI != day) {
                    return;
                }
                if (!this.dailyRewardsManager.canUseDay(finalI, dailyRewardsEntity)) {
                    return;
                }
                if (!isInventoryEmpty(player.getInventory())) {
                    player.sendMessage((ComponentLike)this.configuration.getMessages().getInventoryFull());
                    return;
                }
                int newDay = day + 1;
                if (newDay > 7) {
                    newDay = 1;
                }
                dailyRewardsEntity.setDay(newDay);
                dailyRewardsEntity.setLastTime(System.currentTimeMillis());
                dailyRewardsEntity.setNewbie(false);
                inventorySession.setChanged(true);
                final RewardConfiguration rewardConfiguration = this.configuration.getMenu().getRewards().get(finalI);
                for (Map.Entry<Integer, List<String>> entry : rewardConfiguration.getCommands().entrySet()) {
                    if (player.hasPermission("elementdailyrewards.reward." + String.valueOf(entry.getKey()))) {
                        final DailyRewardEvent dailyRewardEvent = new DailyRewardEvent(player, 1, false);
                        Bukkit.getPluginManager().callEvent((Event)dailyRewardEvent);
                        if (dailyRewardEvent.isCancelled()) {
                            continue;
                        }
                        for (int k = 0; k < dailyRewardEvent.getCount(); ++k) {
                            for (final String command : entry.getValue()) {
                                Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command.replace("%player%", player.getName()));
                            }
                        }
                    }
                }
                player.sendMessage(new JavaComponentReplacer(this.configuration.getMessages().getRewardReceived()).replace("%day%", "" + finalI).get());
                inventoryPage.update(true);
            }).setIconClickDelay((inventoryPage, player, clickType) -> Duration.ofMillis(1L)).setIconUpdate((inventoryPage, player) -> {
                final RewardsInventorySession inventorySession = (RewardsInventorySession)inventoryPage.getSession();
                final DailyRewardsEntity dailyRewardsEntity = inventorySession.getWrappedCache().getData();
                if (dailyRewardsEntity == null) {
                    return null;
                }
                final int day = dailyRewardsEntity.getDay();
                final RewardConfiguration rewardConfiguration = this.configuration.getMenu().getRewards().get(finalI);
                if (finalI < day) {
                    return new JavaItemBuilder(rewardConfiguration.getRewarded()).replace("%time%", this.dailyRewardsManager.createRemainingTimeText(dailyRewardsEntity)).build();
                }
                if (this.dailyRewardsManager.canUseDay(finalI, dailyRewardsEntity)) {
                    return new JavaItemBuilder(rewardConfiguration.getOpened()).replace("%time%", this.dailyRewardsManager.createRemainingTimeText(dailyRewardsEntity)).build();
                }
                return new JavaItemBuilder(rewardConfiguration.getLocked()).replace("%time%", this.dailyRewardsManager.createRemainingTimeText(dailyRewardsEntity)).build();
            }));
        }
    }
    
    private ItemStack createEmptyItemStack(final Material type, final byte subId) {
        final ItemStack itemStack = new ItemStack(type, 1, (short)subId);
        final ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.setDisplayName(" ");
        itemMeta.addItemFlags(ItemFlag.values());
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }
    
    private void saveData(final InventoryPage inventoryPage) {
        final RewardsInventorySession inventorySession = (RewardsInventorySession)inventoryPage.getSession();
        final WrappedCache<UUID, DailyRewardsEntity> wrapper = inventorySession.getWrappedCache();
        final DailyRewardsEntity dailyRewardsEntity = wrapper.getData();
        if (dailyRewardsEntity != null && inventorySession.isChanged()) {
            inventorySession.setChanged(false);
            this.dailyRewardsManager.executeTask(() -> this.dailyRewardsRepository.save(dailyRewardsEntity));
        }
    }
    
    private static boolean isInventoryEmpty(final PlayerInventory playerInventory) {
        for (final ItemStack itemStack : playerInventory.getStorageContents()) {
            if (itemStack == null) {
                return true;
            }
        }
        return false;
    }
}
