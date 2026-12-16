// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.menu;

import ru.elementcraft.commons.java.JavaItemBuilder;
import me.realized.duels.arena.ArenaImpl;
import me.realized.duels.kit.KitImpl;
import me.realized.duels.setting.Settings;
import ru.boomearo.menuinv.api.session.InventorySession;
import ru.boomearo.menuinv.api.Menu;
import org.bukkit.command.CommandSender;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import java.util.Iterator;
import me.realized.duels.setting.MatchOption;
import ru.boomearo.menuinv.api.icon.IconHandler;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import java.time.Duration;
import lombok.Generated;
import ru.boomearo.menuinv.api.InventoryPage;
import me.realized.duels.config.modern.duels.ParameterConfiguration;
import me.realized.duels.arena.ArenaManagerImpl;
import ru.boomearo.menuinv.api.icon.scrolls.ScrollType;
import ru.boomearo.menuinv.api.icon.scrolls.ScrollIconBuilder;
import ru.boomearo.menuinv.api.frames.PagedElementBuilder;
import ru.boomearo.menuinv.api.frames.PagedIconsBuilder;
import ru.boomearo.menuinv.api.TemplatePage;
import me.realized.duels.config.modern.duels.ExtendedMenuTemplate;
import me.realized.duels.request.RequestManagerImpl;
import me.realized.duels.config.Lang;
import me.realized.duels.config.Config;
import ru.boomearo.menuinv.api.icon.ElementBuilder;
import ru.boomearo.menuinv.api.icon.IconBuilder;
import ru.boomearo.menuinv.api.Delayable;
import ru.boomearo.menuinv.api.PluginPage;
import org.bukkit.plugin.Plugin;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import me.realized.duels.config.modern.duels.DuelsConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import me.realized.duels.DuelsPlugin;

public class DuelMenuManager
{
    private final DuelsPlugin duelsPlugin;
    private final ConfigurationProvider<DuelsConfiguration> configurationProvider;
    
    public void load() {
        this.loadMainPage();
        this.loadArenaPage();
        this.loadKitPage();
        this.loadOptionPage();
    }
    
    private void loadMainPage() {
        final Config config = this.duelsPlugin.getConfiguration();
        final Lang lang = this.duelsPlugin.getLang();
        final RequestManagerImpl requestManager = this.duelsPlugin.getRequestManager();
        final ExtendedMenuTemplate extendedMenuTemplate = ((DuelsConfiguration)this.configurationProvider.get()).getMenu().getMain();
        final TemplatePage templatePage = extendedMenuTemplate.getTemplate().registerMenu((Plugin)this.duelsPlugin, (PluginPage)DuelsMenuPage.DUEL_MAIN, new TagResolver[0]);
        templatePage.setGlobalUpdateDelay((Delayable)createGlobalUpdater());
        templatePage.setIngredient('a', (ElementBuilder)new IconBuilder().setIconUpdate((page, player) -> ((ItemConfiguration)extendedMenuTemplate.getExtendedItems().get('a').get("main")).toItem()).setIconClick((page, icon, player, click) -> {
            final DuelInventorySession duelInventorySession = (DuelInventorySession)page.getSession();
            final Settings settings = duelInventorySession.getSettings();
            final Player target = Bukkit.getPlayer(settings.getTarget());
            if (target == null) {
                settings.reset();
                page.close();
                lang.sendMessage((CommandSender)player, "ERROR.player.no-longer-online", new Object[0]);
                return;
            }
            if (!settings.isOwnInventory() && settings.getKit() == null) {
                page.close();
                lang.sendMessage((CommandSender)player, "ERROR.duel.mode-unselected", new Object[0]);
                return;
            }
            page.close();
            requestManager.send(player, target, settings);
        }));
        templatePage.setIngredient('d', (ElementBuilder)new IconBuilder().setIconUpdate((page, player) -> ((ItemConfiguration)extendedMenuTemplate.getExtendedItems().get('d').get("main")).toItem()).setIconClick((page, icon, player, click) -> page.close()));
        templatePage.setIngredient('i', (ElementBuilder)new IconBuilder().setIconUpdate((page, player) -> {
            final DuelInventorySession duelInventorySession = (DuelInventorySession)page.getSession();
            final Settings settings = duelInventorySession.getSettings();
            return new JavaItemBuilder((ItemConfiguration)extendedMenuTemplate.getExtendedItems().get('i').get("main")).replace("{OPPONENT}", settings.getTargetName()).replace("{KIT}", (settings.getKit() != null) ? settings.getKit().getName() : lang.getMessage("GENERAL.not-selected")).replace("{PARAMETER}", settings.getMatchOption().getDisplayName(this.configurationProvider)).replace("{OWN_INVENTORY}", settings.isOwnInventory() ? lang.getMessage("GENERAL.enabled") : lang.getMessage("GENERAL.disabled")).replace("{ARENA}", (settings.getArena() != null) ? settings.getArena().getName() : lang.getMessage("GENERAL.random")).replace("{ITEM_BETTING}", settings.isItemBetting() ? lang.getMessage("GENERAL.enabled") : lang.getMessage("GENERAL.disabled")).replace("{BET}", "" + settings.getBet()).build();
        }));
        if (config.isOwnInventoryEnabled()) {
            templatePage.setIngredient('c', (ElementBuilder)new IconBuilder().setIconUpdate((page, player) -> {
                final DuelInventorySession duelInventorySession = (DuelInventorySession)page.getSession();
                final Settings settings = duelInventorySession.getSettings();
                if (config.isOwnInventoryUsePermission() && !player.hasPermission("duels.use.own-inventory") && !player.hasPermission("duels.use.*")) {
                    return ((ItemConfiguration)extendedMenuTemplate.getExtendedItems().get('c').get("no_permission")).toItem();
                }
                return new JavaItemBuilder((ItemConfiguration)extendedMenuTemplate.getExtendedItems().get('c').get("main")).replace("{OWN_INVENTORY}", settings.isOwnInventory() ? lang.getMessage("GENERAL.enabled") : lang.getMessage("GENERAL.disabled")).build();
            }).setIconClick((page, icon, player, click) -> {
                final DuelInventorySession duelInventorySession = (DuelInventorySession)page.getSession();
                final Settings settings = duelInventorySession.getSettings();
                if (config.isOwnInventoryUsePermission() && !player.hasPermission("duels.use.own-inventory") && !player.hasPermission("duels.use.*")) {
                    lang.sendMessage((CommandSender)player, "ERROR.no-permission", "permission", "duels.use.own-inventory");
                    return;
                }
                if (!config.isKitSelectingEnabled()) {
                    lang.sendMessage((CommandSender)player, "ERROR.duel.mode-fixed", new Object[0]);
                    return;
                }
                settings.setOwnInventory(!settings.isOwnInventory());
                page.update(true);
            }));
        }
        if (config.isItemBettingEnabled()) {
            templatePage.setIngredient('b', (ElementBuilder)new IconBuilder().setIconUpdate((page, player) -> {
                final DuelInventorySession duelInventorySession = (DuelInventorySession)page.getSession();
                final Settings settings = duelInventorySession.getSettings();
                if (config.isItemBettingUsePermission() && !player.hasPermission("duels.use.item-betting") && !player.hasPermission("duels.use.*")) {
                    return ((ItemConfiguration)extendedMenuTemplate.getExtendedItems().get('b').get("no_permission")).toItem();
                }
                return new JavaItemBuilder((ItemConfiguration)extendedMenuTemplate.getExtendedItems().get('b').get("main")).replace("{ITEM_BETTING}", settings.isItemBetting() ? lang.getMessage("GENERAL.enabled") : lang.getMessage("GENERAL.disabled")).build();
            }).setIconClick((page, icon, player, click) -> {
                final DuelInventorySession duelInventorySession = (DuelInventorySession)page.getSession();
                final Settings settings = duelInventorySession.getSettings();
                if (config.isItemBettingUsePermission() && !player.hasPermission("duels.use.item-betting") && !player.hasPermission("duels.use.*")) {
                    lang.sendMessage((CommandSender)player, "ERROR.no-permission", "permission", "duels.use.item-betting");
                    return;
                }
                settings.setItemBetting(!settings.isItemBetting());
                page.update(true);
            }));
        }
        if (config.isArenaSelectingEnabled()) {
            templatePage.setIngredient('r', (ElementBuilder)new IconBuilder().setIconUpdate((page, player) -> {
                final DuelInventorySession duelInventorySession = (DuelInventorySession)page.getSession();
                final Settings settings = duelInventorySession.getSettings();
                if (config.isArenaSelectingUsePermission() && !player.hasPermission("duels.use.arena-select") && !player.hasPermission("duels.use.*")) {
                    return ((ItemConfiguration)extendedMenuTemplate.getExtendedItems().get('r').get("no_permission")).toItem();
                }
                return new JavaItemBuilder((ItemConfiguration)extendedMenuTemplate.getExtendedItems().get('r').get("main")).replace("{ARENA}", (settings.getArena() != null) ? settings.getArena().getName() : lang.getMessage("GENERAL.random")).build();
            }).setIconClick((page, icon, player, click) -> {
                if (config.isArenaSelectingUsePermission() && !player.hasPermission("duels.use.arena-select") && !player.hasPermission("duels.use.*")) {
                    lang.sendMessage((CommandSender)player, "ERROR.no-permission", "permission", "duels.use.arena-select");
                    return;
                }
                Menu.open((PluginPage)DuelsMenuPage.DUEL_ARENA, player, page.getSession());
            }));
        }
        if (config.isKitSelectingEnabled()) {
            templatePage.setIngredient('k', (ElementBuilder)new IconBuilder().setIconUpdate((page, player) -> {
                final DuelInventorySession duelInventorySession = (DuelInventorySession)page.getSession();
                final Settings settings = duelInventorySession.getSettings();
                if (config.isKitSelectingUsePermission() && !player.hasPermission("duels.use.kit-select") && !player.hasPermission("duels.use.*")) {
                    return ((ItemConfiguration)extendedMenuTemplate.getExtendedItems().get('k').get("no_permission")).toItem();
                }
                return new JavaItemBuilder((ItemConfiguration)extendedMenuTemplate.getExtendedItems().get('k').get("main")).replace("{KIT}", (settings.getKit() != null) ? settings.getKit().getName() : lang.getMessage("GENERAL.not-selected")).replace("{PARAMETER}", settings.getMatchOption().getDisplayName(this.configurationProvider)).build();
            }).setIconClick((page, icon, player, click) -> {
                if (config.isKitSelectingUsePermission() && !player.hasPermission("duels.use.kit-select") && !player.hasPermission("duels.use.*")) {
                    lang.sendMessage((CommandSender)player, "ERROR.no-permission", "permission", "duels.use.kit-select");
                    return;
                }
                Menu.open((PluginPage)DuelsMenuPage.DUEL_KIT, player, page.getSession());
            }));
        }
        templatePage.setIngredient('p', (ElementBuilder)new IconBuilder().setIconUpdate((page, player) -> {
            final DuelInventorySession duelInventorySession = (DuelInventorySession)page.getSession();
            final Settings settings = duelInventorySession.getSettings();
            return new JavaItemBuilder((ItemConfiguration)extendedMenuTemplate.getExtendedItems().get('p').get("main")).replace("{KIT}", (settings.getKit() != null) ? settings.getKit().getName() : lang.getMessage("GENERAL.not-selected")).replace("{PARAMETER}", settings.getMatchOption().getDisplayName(this.configurationProvider)).build();
        }).setIconClick((page, icon, player, click) -> Menu.open((PluginPage)DuelsMenuPage.DUEL_OPTION, player, page.getSession())));
    }
    
    private void loadArenaPage() {
        final Lang lang = this.duelsPlugin.getLang();
        final ArenaManagerImpl arenaManager = this.duelsPlugin.getArenaManager();
        final ExtendedMenuTemplate extendedMenuTemplate = ((DuelsConfiguration)this.configurationProvider.get()).getMenu().getArenas();
        final TemplatePage templatePage = extendedMenuTemplate.getTemplate().registerMenu((Plugin)this.duelsPlugin, (PluginPage)DuelsMenuPage.DUEL_ARENA, new TagResolver[0]);
        templatePage.setGlobalUpdateDelay((Delayable)createGlobalUpdater());
        templatePage.setImmutablePagedIconsIngredients("arenas", '1', '2', (PagedElementBuilder)new PagedIconsBuilder().setPagedItemsUpdate((page, player) -> {
            final List<IconHandler> tmp = new ArrayList<IconHandler>();
            for (final ArenaImpl arena : this.duelsPlugin.getArenaManager().getArenasImpl()) {
                tmp.add(new IconBuilder().setIconUpdate((consume, player2) -> arena.getDisplayed()).setIconClick((page2, icon, player2, click) -> {
                    final DuelInventorySession duelInventorySession = (DuelInventorySession)page2.getSession();
                    final Settings settings = duelInventorySession.getSettings();
                    if (!arena.isAvailable()) {
                        return;
                    }
                    final String kitName = (settings.getKit() != null) ? settings.getKit().getName() : lang.getMessage("GENERAL.none");
                    if (!arenaManager.isSelectable(settings.getKit(), arena)) {
                        lang.sendMessage((CommandSender)player, "ERROR.setting.arena-not-applicable", "kit", kitName, "arena", arena.getName());
                        return;
                    }
                    settings.setArena(arena);
                    Menu.open((PluginPage)DuelsMenuPage.DUEL_MAIN, player2, (InventorySession)duelInventorySession);
                }).build().create());
            }
            return tmp;
        }));
        templatePage.setIngredient('<', (ElementBuilder)new ScrollIconBuilder().setName("arenas").setScrollType(ScrollType.PREVIOUSLY).setScrollVisibleUpdate((inventoryPage, player, scrollType, currentPage, maxPage) -> ((ItemConfiguration)extendedMenuTemplate.getExtendedItems().get('<').get("main")).toItem()));
        templatePage.setIngredient('>', (ElementBuilder)new ScrollIconBuilder().setName("arenas").setScrollType(ScrollType.NEXT).setScrollVisibleUpdate((inventoryPage, player, scrollType, currentPage, maxPage) -> ((ItemConfiguration)extendedMenuTemplate.getExtendedItems().get('>').get("main")).toItem()));
    }
    
    private void loadKitPage() {
        final Lang lang = this.duelsPlugin.getLang();
        final ArenaManagerImpl arenaManager = this.duelsPlugin.getArenaManager();
        final ExtendedMenuTemplate extendedMenuTemplate = ((DuelsConfiguration)this.configurationProvider.get()).getMenu().getKits();
        final TemplatePage templatePage = extendedMenuTemplate.getTemplate().registerMenu((Plugin)this.duelsPlugin, (PluginPage)DuelsMenuPage.DUEL_KIT, new TagResolver[0]);
        templatePage.setGlobalUpdateDelay((Delayable)createGlobalUpdater());
        templatePage.setImmutablePagedIconsIngredients("kits", '1', '2', (PagedElementBuilder)new PagedIconsBuilder().setPagedItemsUpdate((page, player) -> {
            final List<IconHandler> tmp = new ArrayList<IconHandler>();
            for (final KitImpl kit : this.duelsPlugin.getKitManager().getKitsImpl()) {
                tmp.add(new IconBuilder().setIconUpdate((consume, player2) -> kit.getDisplayed()).setIconClick((page2, icon, player2, click) -> {
                    final DuelInventorySession duelInventorySession = (DuelInventorySession)page2.getSession();
                    final Settings settings = duelInventorySession.getSettings();
                    final String permission = String.format("duels.kits.%s", kit.getName().replace(" ", "-").toLowerCase());
                    if (kit.isUsePermission() && !player2.hasPermission("duels.kits.*") && !player2.hasPermission(permission)) {
                        lang.sendMessage((CommandSender)player2, "ERROR.no-permission", "permission", permission);
                        return;
                    }
                    if (settings.getArena() != null && !arenaManager.isSelectable(kit, settings.getArena())) {
                        settings.setArena(null);
                    }
                    settings.setKit(kit);
                    final DuelsMenuPage newPage = duelInventorySession.isFirstlyKit() ? DuelsMenuPage.DUEL_OPTION : DuelsMenuPage.DUEL_MAIN;
                    duelInventorySession.setFirstlyKit(false);
                    Menu.open((PluginPage)newPage, player2, (InventorySession)duelInventorySession);
                }).build().create());
            }
            return tmp;
        }));
        templatePage.setIngredient('<', (ElementBuilder)new ScrollIconBuilder().setName("kits").setScrollType(ScrollType.PREVIOUSLY).setScrollVisibleUpdate((inventoryPage, player, scrollType, currentPage, maxPage) -> ((ItemConfiguration)extendedMenuTemplate.getExtendedItems().get('<').get("main")).toItem()));
        templatePage.setIngredient('>', (ElementBuilder)new ScrollIconBuilder().setName("kits").setScrollType(ScrollType.NEXT).setScrollVisibleUpdate((inventoryPage, player, scrollType, currentPage, maxPage) -> ((ItemConfiguration)extendedMenuTemplate.getExtendedItems().get('>').get("main")).toItem()));
    }
    
    private void loadOptionPage() {
        final Lang lang = this.duelsPlugin.getLang();
        final ParameterConfiguration parameterConfiguration = ((DuelsConfiguration)this.configurationProvider.get()).getMenu().getParameters();
        final ExtendedMenuTemplate extendedMenuTemplate = parameterConfiguration.getMenu();
        final TemplatePage templatePage = extendedMenuTemplate.getTemplate().registerMenu((Plugin)this.duelsPlugin, (PluginPage)DuelsMenuPage.DUEL_OPTION, new TagResolver[0]);
        templatePage.setGlobalUpdateDelay((Delayable)createGlobalUpdater());
        templatePage.setImmutablePagedIconsIngredients("options", '1', '2', (PagedElementBuilder)new PagedIconsBuilder().setPagedItemsUpdate((page, player) -> {
            final List<IconHandler> tmp = new ArrayList<IconHandler>();
            for (final MatchOption matchOption : ((DuelsConfiguration)this.configurationProvider.get()).getMenu().getParameters().getOrdering()) {
                tmp.add(new IconBuilder().setIconUpdate((page2, player2) -> {
                    if (!player2.hasPermission("duels.options." + matchOption.name())) {
                        return ((ItemConfiguration)parameterConfiguration.getData().get(matchOption).get("no_permission")).toItem();
                    }
                    return ((ItemConfiguration)parameterConfiguration.getData().get(matchOption).get("main")).toItem();
                }).setIconClick((page2, icon, player2, click) -> {
                    final DuelInventorySession duelInventorySession = (DuelInventorySession)page2.getSession();
                    final Settings settings = duelInventorySession.getSettings();
                    final String permission = "duels.options." + matchOption.name();
                    if (!player2.hasPermission(permission)) {
                        lang.sendMessage((CommandSender)player2, "ERROR.no-permission", "permission", permission);
                        return;
                    }
                    settings.setMatchOption(matchOption);
                    Menu.open((PluginPage)DuelsMenuPage.DUEL_MAIN, player2, (InventorySession)duelInventorySession);
                }).build().create());
            }
            return tmp;
        }));
        templatePage.setIngredient('<', (ElementBuilder)new ScrollIconBuilder().setName("options").setScrollType(ScrollType.PREVIOUSLY).setScrollVisibleUpdate((inventoryPage, player, scrollType, currentPage, maxPage) -> ((ItemConfiguration)extendedMenuTemplate.getExtendedItems().get('<').get("main")).toItem()));
        templatePage.setIngredient('>', (ElementBuilder)new ScrollIconBuilder().setName("options").setScrollType(ScrollType.NEXT).setScrollVisibleUpdate((inventoryPage, player, scrollType, currentPage, maxPage) -> ((ItemConfiguration)extendedMenuTemplate.getExtendedItems().get('>').get("main")).toItem()));
    }
    
    private static Delayable<InventoryPage> createGlobalUpdater() {
        return (Delayable<InventoryPage>)((page, force) -> {
            final DuelInventorySession duelInventorySession = (DuelInventorySession)page.getSession();
            if (Bukkit.getPlayer(duelInventorySession.getSettings().getTarget()) == null) {
                page.close();
            }
            if (force) {
                return Duration.ZERO;
            }
            return Duration.ofSeconds(1L);
        });
    }
    
    @Generated
    public DuelMenuManager(final DuelsPlugin duelsPlugin, final ConfigurationProvider<DuelsConfiguration> configurationProvider) {
        this.duelsPlugin = duelsPlugin;
        this.configurationProvider = configurationProvider;
    }
}
