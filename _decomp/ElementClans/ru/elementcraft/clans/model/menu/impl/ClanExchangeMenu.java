// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.menu.impl;

import ru.boomearo.menuinv.api.session.InventorySessionImpl;
import ru.elementcraft.clans.model.entity.ClanData;
import ru.elementcraft.clans.model.entity.PlayerData;
import java.util.UUID;
import ru.elementcraft.clans.model.exception.CallerNotInClanException;
import java.util.HashMap;
import ru.elementcraft.clans.model.Faction;
import ru.boomearo.menuinv.api.session.InventorySession;
import kotlin.jvm.functions.Function0;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import ru.boomearo.menuinv.api.InventoryPage;
import kotlin.Unit;
import org.bukkit.inventory.ItemStack;
import net.kyori.adventure.text.minimessage.tag.resolver.Formatter;
import ru.elementcraft.clans.model.logging.LogEntry;
import java.time.Instant;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.paper.ExtensionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Map;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.icon.IconBuilder;
import ru.boomearo.menuinv.api.icon.ElementBuilder;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import kotlin.jvm.functions.Function3;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.boomearo.menuinv.api.PluginPage;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import ru.elementcraft.clans.configuration.Configuration;
import ru.elementcraft.clans.view.ViewService;
import ru.elementcraft.clans.view.MenuService;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Provider;
import ru.elementcraft.commons.paper.NamelessPluginPage;
import ru.elementcraft.clans.controller.LoggingService;
import ru.elementcraft.clans.controller.DataService;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.configuration.MenusConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.clans.model.menu.ElementClansMenu;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000z
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001.Bw\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010	\u001a\b\u0012\u0004\u0012\u00020\u000b0
                                                   \u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u001f\u001a\u00020 H\u0016J\u0018\u0010!\u001a\u00020 2\u0006\u0010"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020$H\u0002J\u0010\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020*H\u0002J\u0018\u0010+\u001a\u00020 2\u0006\u0010)\u001a\u00020*2\u0006\u0010,\u001a\u00020-H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001a¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001e\u0010\u001c¨\u0006/""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/ClanExchangeMenu;", "Lru/elementcraft/clans/model/menu/ElementClansMenu;", "menus", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MenusConfiguration;", "messages", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "plugin", "Lorg/bukkit/plugin/Plugin;", "menuService", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "Lru/elementcraft/clans/view/MenuService;", "dataService", "Lru/elementcraft/clans/controller/DataService;", "loggingService", "Lru/elementcraft/clans/controller/LoggingService;", "viewService", "Lru/elementcraft/clans/view/ViewService;", "configurationProvider", "Lru/elementcraft/clans/configuration/Configuration;", "menusConfiguration", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/plugin/Plugin;Ljakarta/inject/Provider;Lru/elementcraft/clans/controller/DataService;Lru/elementcraft/clans/controller/LoggingService;Lru/elementcraft/clans/view/ViewService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/slf4j/Logger;)V", "level1", "Lru/elementcraft/commons/paper/NamelessPluginPage;", "getLevel1", "()Lru/elementcraft/commons/paper/NamelessPluginPage;", "level2", "getLevel2", "reload", "", "reloadMenu", "pluginPage", "config", "Lru/elementcraft/clans/configuration/MenusConfiguration$ExchangeMenuConfiguration;", "createFactionSellButton", "Lru/boomearo/menuinv/api/icon/ElementBuilder;", "menuTemplate", "sellEnderDragonHead", "player", "Lorg/bukkit/entity/Player;", "sellItem", "item", "Lru/elementcraft/clans/configuration/MenusConfiguration$ExchangeMenuConfiguration$FactionExchangeItemToSellConfiguration;", "Session", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        ClanExchangeMenu.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ClanExchangeMenu.kt
                        ru/elementcraft/clans/model/menu/impl/ClanExchangeMenu
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 3 _Maps.kt
                        kotlin/collections/MapsKt___MapsKt
                        + 4 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,154:1
                        295#2:155
                        1863#2,2:160
                        296#2:162
                        126#3:156
                        153#3,3:157
                        1#4:163
                        *S KotlinDebug
                        *F
                        + 1 ClanExchangeMenu.kt
                        ru/elementcraft/clans/model/menu/impl/ClanExchangeMenu
                        *L
                        108#1:155
                        111#1:160,2
                        108#1:162
                        111#1:156
                        111#1:157,3
                        *E
                        """ })
public final class ClanExchangeMenu extends ElementClansMenu
{
    @NotNull
    private final ConfigurationProvider<MenusConfiguration> menus;
    @NotNull
    private final ConfigurationProvider<MessagesConfiguration> messages;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final DataService dataService;
    @NotNull
    private final LoggingService loggingService;
    @NotNull
    private final NamelessPluginPage level1;
    @NotNull
    private final NamelessPluginPage level2;
    
    @Inject
    public ClanExchangeMenu(@NotNull final ConfigurationProvider<MenusConfiguration> menus, @NotNull final ConfigurationProvider<MessagesConfiguration> messages, @NotNull final Plugin plugin, @NotNull final Provider<MenuService> menuService, @NotNull final DataService dataService, @NotNull final LoggingService loggingService, @NotNull final ViewService viewService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ConfigurationProvider<MenusConfiguration> menusConfiguration, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)menus, "menus");
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)menuService, "menuService");
        Intrinsics.checkNotNullParameter((Object)dataService, "dataService");
        Intrinsics.checkNotNullParameter((Object)loggingService, "loggingService");
        Intrinsics.checkNotNullParameter((Object)viewService, "viewService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)menusConfiguration, "menusConfiguration");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        super(viewService, configurationProvider, menuService, menusConfiguration, logger);
        this.menus = menus;
        this.messages = messages;
        this.plugin = plugin;
        this.dataService = dataService;
        this.loggingService = loggingService;
        this.level1 = new NamelessPluginPage(this.plugin);
        this.level2 = new NamelessPluginPage(this.plugin);
    }
    
    @NotNull
    public final NamelessPluginPage getLevel1() {
        return this.level1;
    }
    
    @NotNull
    public final NamelessPluginPage getLevel2() {
        return this.level2;
    }
    
    @Override
    public void reload() {
        this.reloadMenu(this.level1, ((MenusConfiguration)this.menus.get()).getExchange1());
        this.reloadMenu(this.level2, ((MenusConfiguration)this.menus.get()).getExchange2());
    }
    
    private final void reloadMenu(final NamelessPluginPage pluginPage, final MenusConfiguration.ExchangeMenuConfiguration config) {
        final MenuTemplate $this$reloadMenu_u24lambda_u244 = config.getTemplate();
        final int n = 0;
        ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, $this$reloadMenu_u24lambda_u244.registerMenu(this.plugin, (PluginPage)pluginPage, new TagResolver[0]), $this$reloadMenu_u24lambda_u244, '<', null, ClanExchangeMenu::reloadMenu$lambda$4$lambda$1, 4, null), $this$reloadMenu_u24lambda_u244, 'D', null, ClanExchangeMenu::reloadMenu$lambda$4$lambda$3, 4, null).setImmutableIngredient('x', this.createFactionSellButton(config));
    }
    
    private final ElementBuilder createFactionSellButton(final MenusConfiguration.ExchangeMenuConfiguration menuTemplate) {
        final IconBuilder setIconClick = new IconBuilder().setIconUpdate(ClanExchangeMenu::createFactionSellButton$lambda$5).setIconClick(ClanExchangeMenu::createFactionSellButton$lambda$6);
        Intrinsics.checkNotNullExpressionValue((Object)setIconClick, "setIconClick(...)");
        return (ElementBuilder)setIconClick;
    }
    
    private final void sellEnderDragonHead(final Player player) {
        this.sellItem(player, new MenusConfiguration.ExchangeMenuConfiguration.FactionExchangeItemToSellConfiguration(300L, new ItemConfiguration(Material.DRAGON_HEAD, 0, (ComponentWrapper)null, (List)null, (Set)null, (Map)null, (String)null, (Short)null, (Map)null, 510, (DefaultConstructorMarker)null), new ItemConfiguration((Material)null, 0, (ComponentWrapper)null, (List)null, (Set)null, (Map)null, (String)null, (Short)null, (Map)null, 511, (DefaultConstructorMarker)null)));
    }
    
    private final void sellItem(final Player player, final MenusConfiguration.ExchangeMenuConfiguration.FactionExchangeItemToSellConfiguration item) {
        final ItemStack targetItem = item.getItem().toItem();
        final Boolean wasItemRemoved = (Boolean)ExtensionsKt.runSync(ClanExchangeMenu::sellItem$lambda$11).join();
        if (!wasItemRemoved) {
            AdventureExtensionsKt.sendChatMiniMessage((CommandSender)player, ((MessagesConfiguration)this.messages.get()).getErrors().getCallerNotHasItem());
            return;
        }
        this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ?>)ClanExchangeMenu::sellItem$lambda$14);
        final LoggingService loggingService = this.loggingService;
        final Instant now = Instant.now();
        Intrinsics.checkNotNullExpressionValue((Object)now, "now(...)");
        final String name = player.getName();
        Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
        final Material type = targetItem.getType();
        Intrinsics.checkNotNullExpressionValue((Object)type, "getType(...)");
        loggingService.log(new LoggingService.ExchangeSellOperation(now, name, type, (double)item.getPrice()));
        AdventureExtensionsKt.sendMessage((CommandSender)player, ((MessagesConfiguration)this.messages.get()).getExchangeItemSold(), new TagResolver[] { Formatter.number("exp", (Number)item.getPrice()) });
    }
    
    private static final Unit reloadMenu$lambda$4$lambda$1$lambda$0(final ClanExchangeMenu this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openMainMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit reloadMenu$lambda$4$lambda$1(final ClanExchangeMenu this$0, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)ClanExchangeMenu::reloadMenu$lambda$4$lambda$1$lambda$0);
        return Unit.INSTANCE;
    }
    
    private static final Unit reloadMenu$lambda$4$lambda$3$lambda$2(final ClanExchangeMenu this$0, final Player $player) {
        this$0.sellEnderDragonHead($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit reloadMenu$lambda$4$lambda$3(final ClanExchangeMenu this$0, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)ClanExchangeMenu::reloadMenu$lambda$4$lambda$3$lambda$2);
        return Unit.INSTANCE;
    }
    
    private static final ItemStack createFactionSellButton$lambda$5(final MenusConfiguration.ExchangeMenuConfiguration $menuTemplate, final InventoryPage page, final Player <unused var>) {
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.ClanExchangeMenu.Session");
        final Faction faction = ((Session)session).getFaction();
        final MenusConfiguration.ExchangeMenuConfiguration.FactionExchangeItemToSellConfiguration factionExchangeItemToSellConfiguration = $menuTemplate.getFactions().get(faction);
        if (factionExchangeItemToSellConfiguration != null) {
            final ItemConfiguration icon = factionExchangeItemToSellConfiguration.getIcon();
            if (icon != null) {
                final ItemStack item = icon.toItem();
                if (item != null) {
                    return item;
                }
            }
        }
        return new ItemStack(Material.AIR);
    }
    
    private static final void createFactionSellButton$lambda$6(final MenusConfiguration.ExchangeMenuConfiguration $menuTemplate, final ClanExchangeMenu this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.ClanExchangeMenu.Session");
        final Faction faction = ((Session)session).getFaction();
        final MenusConfiguration.ExchangeMenuConfiguration.FactionExchangeItemToSellConfiguration factionExchangeItemToSellConfiguration = $menuTemplate.getFactions().get(faction);
        if (factionExchangeItemToSellConfiguration == null) {
            return;
        }
        final MenusConfiguration.ExchangeMenuConfiguration.FactionExchangeItemToSellConfiguration sellConfig = factionExchangeItemToSellConfiguration;
        Intrinsics.checkNotNull((Object)player);
        this$0.sellItem(player, sellConfig);
    }
    
    private static final boolean sellItem$lambda$11(final Player $player, final ItemStack $targetItem) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //     6: dup            
        //     7: ldc_w           "getInventory(...)"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: checkcast       Ljava/lang/Iterable;
        //    16: astore_3       
        //    17: nop            
        //    18: iconst_0       
        //    19: istore          $i$f$firstOrNull
        //    21: aload_3         /* $this$firstOrNull$iv */
        //    22: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    27: astore          5
        //    29: aload           5
        //    31: invokeinterface java/util/Iterator.hasNext:()Z
        //    36: ifeq            298
        //    39: aload           5
        //    41: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    46: astore          element$iv
        //    48: aload           element$iv
        //    50: checkcast       Lorg/bukkit/inventory/ItemStack;
        //    53: astore          candidateItem
        //    55: iconst_0       
        //    56: istore          $i$a$-firstOrNull-ClanExchangeMenu$sellItem$wasItemRemoved$1$1
        //    58: aload           candidateItem
        //    60: dup            
        //    61: ifnull          70
        //    64: invokevirtual   org/bukkit/inventory/ItemStack.clone:()Lorg/bukkit/inventory/ItemStack;
        //    67: goto            72
        //    70: pop            
        //    71: aconst_null    
        //    72: astore          clonedCandidate
        //    74: aload           candidateItem
        //    76: dup            
        //    77: ifnull          264
        //    80: invokevirtual   org/bukkit/inventory/ItemStack.getEnchants:()Ljava/util/Map;
        //    83: dup            
        //    84: ifnull          264
        //    87: astore          $this$map$iv
        //    89: iconst_0       
        //    90: istore          $i$f$map
        //    92: aload           $this$map$iv
        //    94: astore          12
        //    96: new             Ljava/util/ArrayList;
        //    99: dup            
        //   100: aload           $this$map$iv
        //   102: invokeinterface java/util/Map.size:()I
        //   107: invokespecial   java/util/ArrayList.<init>:(I)V
        //   110: checkcast       Ljava/util/Collection;
        //   113: astore          destination$iv$iv
        //   115: iconst_0       
        //   116: istore          $i$f$mapTo
        //   118: aload           $this$mapTo$iv$iv
        //   120: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   125: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   130: astore          15
        //   132: aload           15
        //   134: invokeinterface java/util/Iterator.hasNext:()Z
        //   139: ifeq            187
        //   142: aload           15
        //   144: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   149: checkcast       Ljava/util/Map$Entry;
        //   152: astore          item$iv$iv
        //   154: aload           destination$iv$iv
        //   156: aload           item$iv$iv
        //   158: astore          17
        //   160: astore          18
        //   162: iconst_0       
        //   163: istore          $i$a$-map-ClanExchangeMenu$sellItem$wasItemRemoved$1$1$1
        //   165: aload           it
        //   167: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   172: checkcast       Lorg/bukkit/enchantments/Enchantment;
        //   175: aload           18
        //   177: swap           
        //   178: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   183: pop            
        //   184: goto            132
        //   187: aload           destination$iv$iv
        //   189: checkcast       Ljava/util/List;
        //   192: nop            
        //   193: checkcast       Ljava/lang/Iterable;
        //   196: astore          $this$forEach$iv
        //   198: iconst_0       
        //   199: istore          $i$f$forEach
        //   201: aload           $this$forEach$iv
        //   203: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   208: astore          12
        //   210: aload           12
        //   212: invokeinterface java/util/Iterator.hasNext:()Z
        //   217: ifeq            260
        //   220: aload           12
        //   222: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   227: astore          element$iv
        //   229: aload           element$iv
        //   231: checkcast       Lorg/bukkit/enchantments/Enchantment;
        //   234: astore          it
        //   236: iconst_0       
        //   237: istore          $i$a$-forEach-ClanExchangeMenu$sellItem$wasItemRemoved$1$1$2
        //   239: aload           clonedCandidate
        //   241: dup            
        //   242: ifnull          254
        //   245: aload           it
        //   247: invokevirtual   org/bukkit/inventory/ItemStack.removeEnchant:(Lorg/bukkit/enchantments/Enchantment;)Z
        //   250: pop            
        //   251: goto            255
        //   254: pop            
        //   255: nop            
        //   256: nop            
        //   257: goto            210
        //   260: nop            
        //   261: goto            266
        //   264: pop            
        //   265: nop            
        //   266: aload           clonedCandidate
        //   268: dup            
        //   269: ifnull          288
        //   272: aload_1         /* $targetItem */
        //   273: invokevirtual   org/bukkit/inventory/ItemStack.isSimilar:(Lorg/bukkit/inventory/ItemStack;)Z
        //   276: iconst_1       
        //   277: if_icmpne       284
        //   280: iconst_1       
        //   281: goto            290
        //   284: iconst_0       
        //   285: goto            290
        //   288: pop            
        //   289: iconst_0       
        //   290: ifeq            29
        //   293: aload           element$iv
        //   295: goto            299
        //   298: aconst_null    
        //   299: checkcast       Lorg/bukkit/inventory/ItemStack;
        //   302: astore_2       
        //   303: aload_2        
        //   304: ifnull          335
        //   307: aload_2        
        //   308: astore_3       
        //   309: aload_3        
        //   310: astore          it
        //   312: iconst_0       
        //   313: istore          $i$a$-also-ClanExchangeMenu$sellItem$wasItemRemoved$1$2
        //   315: aload           it
        //   317: invokevirtual   org/bukkit/inventory/ItemStack.getAmount:()I
        //   320: istore          6
        //   322: aload           it
        //   324: iload           6
        //   326: iconst_m1      
        //   327: iadd           
        //   328: invokevirtual   org/bukkit/inventory/ItemStack.setAmount:(I)V
        //   331: aload_3        
        //   332: goto            336
        //   335: aconst_null    
        //   336: ifnull          343
        //   339: iconst_1       
        //   340: goto            344
        //   343: iconst_0       
        //   344: ireturn        
        //    MethodParameters:
        //  Name         Flags      
        //  -----------  ---------
        //  $player      SYNTHETIC
        //  $targetItem  SYNTHETIC
        //    StackMapTable: 00 14 FF 00 1D 00 06 07 01 64 07 01 4A 00 07 01 FB 01 07 02 01 00 00 FF 00 28 00 09 07 01 64 07 01 4A 00 07 01 FB 01 07 02 01 07 01 E1 07 01 4A 01 00 01 07 01 4A 41 07 01 4A FF 00 3B 00 10 07 01 64 07 01 4A 00 07 01 FB 01 07 02 01 07 01 E1 07 01 4A 01 07 01 4A 07 00 47 01 07 00 47 07 02 18 01 07 02 01 00 00 36 FF 00 16 00 0E 07 01 64 07 01 4A 00 07 01 FB 01 07 02 01 07 01 E1 07 01 4A 01 07 01 4A 07 01 FB 01 07 02 01 07 01 E1 00 00 FF 00 2B 00 10 07 01 64 07 01 4A 00 07 01 FB 01 07 02 01 07 01 E1 07 01 4A 01 07 01 4A 07 01 FB 01 07 02 01 07 01 E1 07 02 24 01 00 01 07 01 4A 00 F9 00 04 FF 00 03 00 0A 07 01 64 07 01 4A 00 07 01 FB 01 07 02 01 07 01 E1 07 01 4A 01 07 01 4A 00 01 07 01 E1 01 11 43 07 01 4A 41 01 FF 00 07 00 06 07 01 64 07 01 4A 00 07 01 FB 01 07 02 01 00 00 40 07 01 E1 FF 00 23 00 06 07 01 64 07 01 4A 07 01 4A 07 01 FB 01 07 02 01 00 00 FF 00 00 00 04 07 01 64 07 01 4A 07 01 4A 07 01 E1 00 01 07 01 4A 06 40 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final HashMap sellItem$lambda$14$lambda$13$lambda$12(final Player $player, final ItemStack $targetItem) {
        return $player.getInventory().addItem(new ItemStack[] { $targetItem });
    }
    
    private static final Unit sellItem$lambda$14(final Player $player, final MenusConfiguration.ExchangeMenuConfiguration.FactionExchangeItemToSellConfiguration $item, final ItemStack $targetItem, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData playerData = $this$modify.player(uniqueId);
        final ClanData clan2 = playerData.getClan();
        if (clan2 == null) {
            final DataService.ModifySession $this$sellItem_u24lambda_u2414_u24lambda_u2413 = $this$modify;
            final int n = 0;
            ExtensionsKt.runSync(ClanExchangeMenu::sellItem$lambda$14$lambda$13$lambda$12);
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        $this$modify.earnExperienceForClan(playerData, clan, (double)$item.getPrice());
        return Unit.INSTANCE;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0012
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/ClanExchangeMenu$Session;", "Lru/boomearo/menuinv/api/session/InventorySessionImpl;", "faction", "Lru/elementcraft/clans/model/Faction;", "<init>", "(Lru/elementcraft/clans/model/Faction;)V", "getFaction", "()Lru/elementcraft/clans/model/Faction;", "element-clans" })
    public static final class Session extends InventorySessionImpl
    {
        @NotNull
        private final Faction faction;
        
        public Session(@NotNull final Faction faction) {
            Intrinsics.checkNotNullParameter((Object)faction, "faction");
            this.faction = faction;
        }
        
        @NotNull
        public final Faction getFaction() {
            return this.faction;
        }
    }
}
