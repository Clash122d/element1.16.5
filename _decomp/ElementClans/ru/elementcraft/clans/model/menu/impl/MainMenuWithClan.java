// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.menu.impl;

import ru.elementcraft.clans.model.result.RenameClanResult;
import kotlin.text.StringsKt;
import java.util.concurrent.CancellationException;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import ru.elementcraft.clans.model.exception.CallerNotInClanException;
import java.time.Instant;
import ru.elementcraft.clans.model.MemberRole;
import org.bukkit.OfflinePlayer;
import ru.elementcraft.clans.model.Faction;
import kotlin.sequences.Sequence;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import org.bukkit.Material;
import ru.elementcraft.clans.model.entity.ClanData;
import java.util.Set;
import ru.elementcraft.commons.universal.DateTimeFormatters;
import net.kyori.adventure.text.ComponentLike;
import kotlin.collections.CollectionsKt;
import ru.elementcraft.clans.model.result.ClanLeaveResult;
import ru.elementcraft.clans.model.result.BuyLevelResult;
import java.util.UUID;
import kotlin.jvm.functions.Function2;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Formatter;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import ru.elementcraft.clans.model.entity.PlayerData;
import net.kyori.adventure.text.Component;
import ru.elementcraft.commons.paper.ExtensionsKt;
import org.bukkit.command.CommandSender;
import kotlin.jvm.functions.Function0;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import kotlin.Unit;
import java.util.function.BiFunction;
import kotlin.jvm.functions.Function1;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.InventoryPage;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import java.util.Map;
import kotlin.collections.MapsKt;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import ru.boomearo.menuinv.api.PluginPage;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import ru.elementcraft.clans.view.MenuService;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Provider;
import ru.elementcraft.clans.view.ViewService;
import ru.elementcraft.clans.configuration.Configuration;
import ru.elementcraft.commons.paper.NamelessPluginPage;
import ru.elementcraft.clans.controller.DataService;
import ru.elementcraft.clans.controller.ClanController;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import ru.elementcraft.clans.configuration.gui.MainGuiWithClanConfiguration;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.configuration.MenusConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.clans.model.menu.ElementClansMenu;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0086\u0001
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
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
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
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\f\u0018\u00002\u00020\u0001Bw\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010"\u001a\u00020#H\u0016J\u0018\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002J \u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0002J \u00101\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0002J \u00102\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0002J \u00103\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0002J \u00104\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0002J \u00105\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0002J \u00106\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0002J \u00107\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0002J \u00108\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0002J \u00109\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0002J \u0010:\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0002J\u0010\u0010;\u001a\u00020#2\u0006\u0010/\u001a\u000200H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001b¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010 \u001a\u00020\u001b¢\u0006\b
                                                   \u0000\u001a\u0004\b!\u0010\u001d¨\u0006<""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/MainMenuWithClan;", "Lru/elementcraft/clans/model/menu/ElementClansMenu;", "menus", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MenusConfiguration;", "mainGuiWithClanConfig", "Lru/elementcraft/clans/configuration/gui/MainGuiWithClanConfiguration;", "messages", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "plugin", "Lorg/bukkit/plugin/Plugin;", "clanController", "Lru/elementcraft/clans/controller/ClanController;", "dataService", "Lru/elementcraft/clans/controller/DataService;", "configurationProvider", "Lru/elementcraft/clans/configuration/Configuration;", "viewService", "Lru/elementcraft/clans/view/ViewService;", "menuService", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "Lru/elementcraft/clans/view/MenuService;", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/plugin/Plugin;Lru/elementcraft/clans/controller/ClanController;Lru/elementcraft/clans/controller/DataService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/clans/view/ViewService;Ljakarta/inject/Provider;Lorg/slf4j/Logger;)V", "default", "Lru/elementcraft/commons/paper/NamelessPluginPage;", "getDefault", "()Lru/elementcraft/commons/paper/NamelessPluginPage;", "deputy", "getDeputy", "leader", "getLeader", "reload", "", "createGui", "pluginPage", "Lru/boomearo/menuinv/api/PluginPage;", "template", "Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "createClanInfoButton", "Lorg/bukkit/inventory/ItemStack;", "item", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "page", "Lru/boomearo/menuinv/api/InventoryPage;", "player", "Lorg/bukkit/entity/Player;", "createPlayerInfoButton", "createBroadcastButton", "createLevelButton", "createExpTopButton", "createRatingTopButton", "createFactionLeaderButton", "createBuyBoostButton", "createBuyLevelButton", "createToggleBuffsButton", "createTogglePvpButton", "rename", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        MainMenuWithClan.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 MainMenuWithClan.kt
                        ru/elementcraft/clans/model/menu/impl/MainMenuWithClan
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 3 fake.kt
                        kotlin/jvm/internal/FakeKt
                        + 4 ArraysJVM.kt
                        kotlin/collections/ArraysKt__ArraysJVMKt
                        *L
                        1#1,575:1
                        1567#2:576
                        1598#2,4:577
                        1863#2:581
                        1864#2:583
                        1567#2:584
                        1598#2,4:585
                        1863#2,2:589
                        1567#2:591
                        1598#2,4:592
                        1#3:582
                        37#4:596
                        36#4,3:597
                        *S KotlinDebug
                        *F
                        + 1 MainMenuWithClan.kt
                        ru/elementcraft/clans/model/menu/impl/MainMenuWithClan
                        *L
                        405#1:576
                        405#1:577,4
                        410#1:581
                        410#1:583
                        438#1:584
                        438#1:585,4
                        443#1:589,2
                        517#1:591
                        517#1:592,4
                        517#1:596
                        517#1:597,3
                        *E
                        """ })
public final class MainMenuWithClan extends ElementClansMenu
{
    @NotNull
    private final ConfigurationProvider<MenusConfiguration> menus;
    @NotNull
    private final ConfigurationProvider<MainGuiWithClanConfiguration> mainGuiWithClanConfig;
    @NotNull
    private final ConfigurationProvider<MessagesConfiguration> messages;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final ClanController clanController;
    @NotNull
    private final DataService dataService;
    @NotNull
    private final NamelessPluginPage default;
    @NotNull
    private final NamelessPluginPage deputy;
    @NotNull
    private final NamelessPluginPage leader;
    
    @Inject
    public MainMenuWithClan(@NotNull final ConfigurationProvider<MenusConfiguration> menus, @NotNull final ConfigurationProvider<MainGuiWithClanConfiguration> mainGuiWithClanConfig, @NotNull final ConfigurationProvider<MessagesConfiguration> messages, @NotNull final Plugin plugin, @NotNull final ClanController clanController, @NotNull final DataService dataService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ViewService viewService, @NotNull final Provider<MenuService> menuService, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)menus, "menus");
        Intrinsics.checkNotNullParameter((Object)mainGuiWithClanConfig, "mainGuiWithClanConfig");
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
        Intrinsics.checkNotNullParameter((Object)dataService, "dataService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)viewService, "viewService");
        Intrinsics.checkNotNullParameter((Object)menuService, "menuService");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        super(viewService, configurationProvider, menuService, menus, logger);
        this.menus = menus;
        this.mainGuiWithClanConfig = mainGuiWithClanConfig;
        this.messages = messages;
        this.plugin = plugin;
        this.clanController = clanController;
        this.dataService = dataService;
        this.default = new NamelessPluginPage(this.plugin);
        this.deputy = new NamelessPluginPage(this.plugin);
        this.leader = new NamelessPluginPage(this.plugin);
    }
    
    @NotNull
    public final NamelessPluginPage getDefault() {
        return this.default;
    }
    
    @NotNull
    public final NamelessPluginPage getDeputy() {
        return this.deputy;
    }
    
    @NotNull
    public final NamelessPluginPage getLeader() {
        return this.leader;
    }
    
    @Override
    public void reload() {
        this.createGui((PluginPage)this.default, ((MainGuiWithClanConfiguration)this.mainGuiWithClanConfig.get()).getDefaultTemplate());
        this.createGui((PluginPage)this.deputy, ((MainGuiWithClanConfiguration)this.mainGuiWithClanConfig.get()).getDeputyTemplate());
        this.createGui((PluginPage)this.leader, ((MainGuiWithClanConfiguration)this.mainGuiWithClanConfig.get()).getLeaderTemplate());
    }
    
    private final void createGui(final PluginPage pluginPage, final MenuTemplate template) {
        final MenuTemplate $this$createGui_u24lambda_u2458 = new MenuTemplate(template.getTitle(), template.getStructure(), MapsKt.plus((Map)((MainGuiWithClanConfiguration)this.mainGuiWithClanConfig.get()).getCustomItems(), template.getCustomItems()), MapsKt.plus((Map)((MainGuiWithClanConfiguration)this.mainGuiWithClanConfig.get()).getItemTemplates(), template.getItemTemplates()));
        final int n = 0;
        ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createAsyncButton$default(this, ElementClansMenu.createAsyncButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createAsyncButton$default(this, ElementClansMenu.createAsyncButton$default(this, ElementClansMenu.createAsyncButton$default(this, ElementClansMenu.createAsyncButton$default(this, ElementClansMenu.createAsyncButton$default(this, ElementClansMenu.createAsyncButton$default(this, ElementClansMenu.createAsyncButton$default(this, ElementClansMenu.createAsyncButton$default(this, ElementClansMenu.createAsyncButton$default(this, ElementClansMenu.createAsyncButton$default(this, $this$createGui_u24lambda_u2458.registerMenu(this.plugin, pluginPage, new TagResolver[0]), $this$createGui_u24lambda_u2458, 'C', MainMenuWithClan::createGui$lambda$58$lambda$0, null, false, 24, null), $this$createGui_u24lambda_u2458, 'P', MainMenuWithClan::createGui$lambda$58$lambda$1, null, false, 24, null), $this$createGui_u24lambda_u2458, 'B', MainMenuWithClan::createGui$lambda$58$lambda$2, null, false, 24, null), $this$createGui_u24lambda_u2458, 'L', MainMenuWithClan::createGui$lambda$58$lambda$3, null, false, 24, null), $this$createGui_u24lambda_u2458, 'H', null, MainMenuWithClan::createGui$lambda$58$lambda$5, false, 20, null), $this$createGui_u24lambda_u2458, 'E', MainMenuWithClan::createGui$lambda$58$lambda$6, MainMenuWithClan::createGui$lambda$58$lambda$7, false, 16, null), $this$createGui_u24lambda_u2458, 'R', MainMenuWithClan::createGui$lambda$58$lambda$8, MainMenuWithClan::createGui$lambda$58$lambda$9, false, 16, null), $this$createGui_u24lambda_u2458, 'F', MainMenuWithClan::createGui$lambda$58$lambda$10, null, false, 24, null), $this$createGui_u24lambda_u2458, 'b', MainMenuWithClan::createGui$lambda$58$lambda$11, MainMenuWithClan::createGui$lambda$58$lambda$13, false, 16, null), $this$createGui_u24lambda_u2458, 'l', MainMenuWithClan::createGui$lambda$58$lambda$14, MainMenuWithClan::createGui$lambda$58$lambda$21, false, 16, null), $this$createGui_u24lambda_u2458, 'h', null, MainMenuWithClan::createGui$lambda$58$lambda$22, 4, null), $this$createGui_u24lambda_u2458, '[', null, MainMenuWithClan::createGui$lambda$58$lambda$24, 4, null), $this$createGui_u24lambda_u2458, '?', null, MainMenuWithClan::createGui$lambda$58$lambda$26, 4, null), $this$createGui_u24lambda_u2458, 'w', null, MainMenuWithClan::createGui$lambda$58$lambda$28, 4, null), $this$createGui_u24lambda_u2458, 'e', null, MainMenuWithClan::createGui$lambda$58$lambda$30, 4, null), $this$createGui_u24lambda_u2458, 's', null, MainMenuWithClan::createGui$lambda$58$lambda$32, 4, null), $this$createGui_u24lambda_u2458, 'M', null, MainMenuWithClan::createGui$lambda$58$lambda$34, 4, null), $this$createGui_u24lambda_u2458, '*', null, MainMenuWithClan::createGui$lambda$58$lambda$36, 4, null), $this$createGui_u24lambda_u2458, 'c', null, MainMenuWithClan::createGui$lambda$58$lambda$37, 4, null), $this$createGui_u24lambda_u2458, 'h', null, MainMenuWithClan::createGui$lambda$58$lambda$38, 4, null), $this$createGui_u24lambda_u2458, ';', MainMenuWithClan::createGui$lambda$58$lambda$39, MainMenuWithClan::createGui$lambda$58$lambda$41, false, 16, null), $this$createGui_u24lambda_u2458, 'p', MainMenuWithClan::createGui$lambda$58$lambda$42, MainMenuWithClan::createGui$lambda$58$lambda$44, false, 16, null), $this$createGui_u24lambda_u2458, 'q', null, MainMenuWithClan::createGui$lambda$58$lambda$52, 4, null), $this$createGui_u24lambda_u2458, 'r', null, MainMenuWithClan::createGui$lambda$58$lambda$54, 4, null), $this$createGui_u24lambda_u2458, '(', null, MainMenuWithClan::createGui$lambda$58$lambda$55, 4, null), $this$createGui_u24lambda_u2458, '?', null, MainMenuWithClan::createGui$lambda$58$lambda$57, 4, null);
    }
    
    private final ItemStack createClanInfoButton(final ItemConfiguration item, final InventoryPage page, final Player player) {
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ItemStack>)MainMenuWithClan::createClanInfoButton$lambda$59);
    }
    
    private final ItemStack createPlayerInfoButton(final ItemConfiguration item, final InventoryPage page, final Player player) {
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ItemStack>)MainMenuWithClan::createPlayerInfoButton$lambda$60);
    }
    
    private final ItemStack createBroadcastButton(final ItemConfiguration item, final InventoryPage page, final Player player) {
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ItemStack>)MainMenuWithClan::createBroadcastButton$lambda$61);
    }
    
    private final ItemStack createLevelButton(final ItemConfiguration item, final InventoryPage page, final Player player) {
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ItemStack>)MainMenuWithClan::createLevelButton$lambda$62);
    }
    
    private final ItemStack createExpTopButton(final ItemConfiguration item, final InventoryPage page, final Player player) {
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ItemStack>)MainMenuWithClan::createExpTopButton$lambda$66);
    }
    
    private final ItemStack createRatingTopButton(final ItemConfiguration item, final InventoryPage page, final Player player) {
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ItemStack>)MainMenuWithClan::createRatingTopButton$lambda$70);
    }
    
    private final ItemStack createFactionLeaderButton(final ItemConfiguration item, final InventoryPage page, final Player player) {
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ItemStack>)MainMenuWithClan::createFactionLeaderButton$lambda$71);
    }
    
    private final ItemStack createBuyBoostButton(final ItemConfiguration item, final InventoryPage page, final Player player) {
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ItemStack>)MainMenuWithClan::createBuyBoostButton$lambda$72);
    }
    
    private final ItemStack createBuyLevelButton(final ItemConfiguration item, final InventoryPage page, final Player player) {
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ItemStack>)MainMenuWithClan::createBuyLevelButton$lambda$74);
    }
    
    private final ItemStack createToggleBuffsButton(final ItemConfiguration item, final InventoryPage page, final Player player) {
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ItemStack>)MainMenuWithClan::createToggleBuffsButton$lambda$76);
    }
    
    private final ItemStack createTogglePvpButton(final ItemConfiguration item, final InventoryPage page, final Player player) {
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ItemStack>)MainMenuWithClan::createTogglePvpButton$lambda$77);
    }
    
    private final void rename(final Player player) {
        final String currentClanName = this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends String>)MainMenuWithClan::rename$lambda$78);
        this.clanController.inputUniqueClanName(player, currentClanName).handleAsync((BiFunction<? super String, Throwable, ?>)MainMenuWithClan::rename$lambda$81);
    }
    
    private static final ItemStack createGui$lambda$58$lambda$0(final MainMenuWithClan this$0, final ItemConfiguration item, final InventoryPage page, final Player player) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        return this$0.createClanInfoButton(item, page, player);
    }
    
    private static final ItemStack createGui$lambda$58$lambda$1(final MainMenuWithClan this$0, final ItemConfiguration item, final InventoryPage page, final Player player) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        return this$0.createPlayerInfoButton(item, page, player);
    }
    
    private static final ItemStack createGui$lambda$58$lambda$2(final MainMenuWithClan this$0, final ItemConfiguration item, final InventoryPage page, final Player player) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        return this$0.createBroadcastButton(item, page, player);
    }
    
    private static final ItemStack createGui$lambda$58$lambda$3(final MainMenuWithClan this$0, final ItemConfiguration item, final InventoryPage page, final Player player) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        return this$0.createLevelButton(item, page, player);
    }
    
    private static final Unit createGui$lambda$58$lambda$5$lambda$4(final MainMenuWithClan this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openClanLevelsMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$5(final MainMenuWithClan this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)MainMenuWithClan::createGui$lambda$58$lambda$5$lambda$4);
        return Unit.INSTANCE;
    }
    
    private static final ItemStack createGui$lambda$58$lambda$6(final MainMenuWithClan this$0, final ItemConfiguration item, final InventoryPage page, final Player player) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        return this$0.createExpTopButton(item, page, player);
    }
    
    private static final Unit createGui$lambda$58$lambda$7(final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        page.close();
        ExtensionsKt.dispatchCommand((CommandSender)player, "c top exp");
        return Unit.INSTANCE;
    }
    
    private static final ItemStack createGui$lambda$58$lambda$8(final MainMenuWithClan this$0, final ItemConfiguration item, final InventoryPage page, final Player player) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        return this$0.createRatingTopButton(item, page, player);
    }
    
    private static final Unit createGui$lambda$58$lambda$9(final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        page.close();
        ExtensionsKt.dispatchCommand((CommandSender)player, "c top rating");
        return Unit.INSTANCE;
    }
    
    private static final ItemStack createGui$lambda$58$lambda$10(final MainMenuWithClan this$0, final ItemConfiguration item, final InventoryPage page, final Player player) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        return this$0.createFactionLeaderButton(item, page, player);
    }
    
    private static final ItemStack createGui$lambda$58$lambda$11(final MainMenuWithClan this$0, final ItemConfiguration item, final InventoryPage page, final Player player) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        return this$0.createBuyBoostButton(item, page, player);
    }
    
    private static final Unit createGui$lambda$58$lambda$13$lambda$12(final MainMenuWithClan this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openBuyBoostsMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$13(final MainMenuWithClan this$0, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)MainMenuWithClan::createGui$lambda$58$lambda$13$lambda$12);
        return Unit.INSTANCE;
    }
    
    private static final ItemStack createGui$lambda$58$lambda$14(final MainMenuWithClan this$0, final ItemConfiguration item, final InventoryPage page, final Player player) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        return this$0.createBuyLevelButton(item, page, player);
    }
    
    private static final Unit createGui$lambda$58$lambda$21$lambda$20$lambda$18$lambda$17$lambda$16$lambda$15(final Component $message, final PlayerData <unused var>, final Player player) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        player.sendMessage($message);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$21$lambda$20$lambda$18$lambda$17(final Boolean $isConfirmed, final MainMenuWithClan this$0, final Player $player) {
        if ($isConfirmed) {
            final ClanController clanController = this$0.clanController;
            final UUID uniqueId = $player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
            final BuyLevelResult result = clanController.buyLevel(uniqueId);
            final Component message = ExtensionsKt.parseMiniMessage$default(((MessagesConfiguration)this$0.messages.get()).getClanMemberBoughtLevel(), new TagResolver[] { (TagResolver)Placeholder.unparsed("player", $player.getName()), Formatter.number("level", (Number)result.getNewLevel()), Formatter.number("new_experience", (Number)result.getNewExperience()) }, (MiniMessage)null, 2, (Object)null);
            final int n = 0;
            this$0.clanController.forEachOnlineMember(result.getClanId(), (Function2<? super PlayerData, ? super Player, Unit>)MainMenuWithClan::createGui$lambda$58$lambda$21$lambda$20$lambda$18$lambda$17$lambda$16$lambda$15);
        }
        ((MenuService)this$0.getMenuService().get()).openMainMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$21$lambda$20$lambda$18(final MainMenuWithClan this$0, final Player $player, final Boolean isConfirmed) {
        this$0.callAndHandleAsync($player, (Function0<Unit>)MainMenuWithClan::createGui$lambda$58$lambda$21$lambda$20$lambda$18$lambda$17);
        return Unit.INSTANCE;
    }
    
    private static final void createGui$lambda$58$lambda$21$lambda$20$lambda$19(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit createGui$lambda$58$lambda$21$lambda$20(final MainMenuWithClan this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openConfirmationMenu($player, ExtensionsKt.parseMiniMessage$default(((MenusConfiguration)this$0.menus.get()).getConfirmationBuyLevel(), new TagResolver[0], (MiniMessage)null, 2, (Object)null)).thenAcceptSync(MainMenuWithClan::createGui$lambda$58$lambda$21$lambda$20$lambda$19);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$21(final MainMenuWithClan this$0, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)MainMenuWithClan::createGui$lambda$58$lambda$21$lambda$20);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$22(final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        page.close();
        ExtensionsKt.dispatchCommand((CommandSender)player, "c home");
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$24$lambda$23(final MainMenuWithClan this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openClanBank($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$24(final MainMenuWithClan this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)MainMenuWithClan::createGui$lambda$58$lambda$24$lambda$23);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$26$lambda$25(final MainMenuWithClan this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openHelpUpgradeMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$26(final MainMenuWithClan this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)MainMenuWithClan::createGui$lambda$58$lambda$26$lambda$25);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$28$lambda$27(final MainMenuWithClan this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openClanWarMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$28(final MainMenuWithClan this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)MainMenuWithClan::createGui$lambda$58$lambda$28$lambda$27);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$30$lambda$29(final MainMenuWithClan this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openClanExchangeMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$30(final MainMenuWithClan this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)MainMenuWithClan::createGui$lambda$58$lambda$30$lambda$29);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$32$lambda$31(final MainMenuWithClan this$0, final Player $player) {
        this$0.clanController.openClanChest($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$32(final MainMenuWithClan this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)MainMenuWithClan::createGui$lambda$58$lambda$32$lambda$31);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$34$lambda$33(final MainMenuWithClan this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openClanMembersMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$34(final MainMenuWithClan this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)MainMenuWithClan::createGui$lambda$58$lambda$34$lambda$33);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$36$lambda$35(final MainMenuWithClan this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openClanLeaderPanel($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$36(final MainMenuWithClan this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)MainMenuWithClan::createGui$lambda$58$lambda$36$lambda$35);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$37(final MainMenuWithClan this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        page.close();
        player.sendMessage(ExtensionsKt.parseMiniMessage$default(((MessagesConfiguration)this$0.messages.get()).getInfoClanChat(), new TagResolver[0], (MiniMessage)null, 2, (Object)null));
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$38(final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        page.close();
        ExtensionsKt.dispatchCommand((CommandSender)player, "c home");
        return Unit.INSTANCE;
    }
    
    private static final ItemStack createGui$lambda$58$lambda$39(final MainMenuWithClan this$0, final ItemConfiguration item, final InventoryPage page, final Player player) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        return this$0.createToggleBuffsButton(item, page, player);
    }
    
    private static final Unit createGui$lambda$58$lambda$41$lambda$40(final MainMenuWithClan this$0, final Player $player, final InventoryPage $page) {
        this$0.clanController.toggleClanEffects($player);
        $page.setNeedUpdate();
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$41(final MainMenuWithClan this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)MainMenuWithClan::createGui$lambda$58$lambda$41$lambda$40);
        return Unit.INSTANCE;
    }
    
    private static final ItemStack createGui$lambda$58$lambda$42(final MainMenuWithClan this$0, final ItemConfiguration item, final InventoryPage page, final Player player) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        return this$0.createTogglePvpButton(item, page, player);
    }
    
    private static final Unit createGui$lambda$58$lambda$44$lambda$43(final MainMenuWithClan this$0, final Player $player, final InventoryPage $page) {
        this$0.clanController.toggleFriendlyFire($player);
        $page.setNeedUpdate();
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$44(final MainMenuWithClan this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        page.update(true);
        this$0.callAndHandleAsync(player, (Function0<Unit>)MainMenuWithClan::createGui$lambda$58$lambda$44$lambda$43);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$52$lambda$51$lambda$49$lambda$48$lambda$45(final Player $player) {
        $player.closeInventory();
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$52$lambda$51$lambda$49$lambda$48$lambda$47$lambda$46(final Component $message, final PlayerData <unused var>, final Player player) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        player.sendMessage($message);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$52$lambda$51$lambda$49$lambda$48(final Boolean $isConfirmed, final MainMenuWithClan this$0, final Player $player) {
        if (!$isConfirmed) {
            ((MenuService)this$0.getMenuService().get()).openMainMenu($player);
            return Unit.INSTANCE;
        }
        ExtensionsKt.runSync(MainMenuWithClan::createGui$lambda$58$lambda$52$lambda$51$lambda$49$lambda$48$lambda$45);
        final ClanController clanController = this$0.clanController;
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanLeaveResult result = clanController.leaveClan(uniqueId);
        $player.sendMessage(ExtensionsKt.parseMiniMessage$default(((MessagesConfiguration)this$0.messages.get()).getLeaveSender(), new TagResolver[0], (MiniMessage)null, 2, (Object)null));
        final Component message = ExtensionsKt.parseMiniMessage$default(((MessagesConfiguration)this$0.messages.get()).getLeaveEveryone(), new TagResolver[] { (TagResolver)Placeholder.unparsed("player", $player.getName()) }, (MiniMessage)null, 2, (Object)null);
        final int n = 0;
        this$0.clanController.forEachOnlineMember(result.getClanId(), (Function2<? super PlayerData, ? super Player, Unit>)MainMenuWithClan::createGui$lambda$58$lambda$52$lambda$51$lambda$49$lambda$48$lambda$47$lambda$46);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$52$lambda$51$lambda$49(final MainMenuWithClan this$0, final Player $player, final Boolean isConfirmed) {
        this$0.callAndHandleAsync($player, (Function0<Unit>)MainMenuWithClan::createGui$lambda$58$lambda$52$lambda$51$lambda$49$lambda$48);
        return Unit.INSTANCE;
    }
    
    private static final void createGui$lambda$58$lambda$52$lambda$51$lambda$50(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit createGui$lambda$58$lambda$52$lambda$51(final MainMenuWithClan this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openConfirmationMenu($player, ExtensionsKt.parseMiniMessage$default(((MenusConfiguration)this$0.menus.get()).getConfirmationLeaveClan(), new TagResolver[0], (MiniMessage)null, 2, (Object)null)).thenAcceptSync(MainMenuWithClan::createGui$lambda$58$lambda$52$lambda$51$lambda$50);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$52(final MainMenuWithClan this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)MainMenuWithClan::createGui$lambda$58$lambda$52$lambda$51);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$54$lambda$53(final MainMenuWithClan this$0, final Player $player) {
        this$0.rename($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$54(final MainMenuWithClan this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        page.close();
        this$0.callAndHandleAsync(player, (Function0<Unit>)MainMenuWithClan::createGui$lambda$58$lambda$54$lambda$53);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$55(final MainMenuWithClan this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        page.close();
        player.sendMessage(ExtensionsKt.parseMiniMessage$default(((MessagesConfiguration)this$0.messages.get()).getInfoBroadcast(), new TagResolver[0], (MiniMessage)null, 2, (Object)null));
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$57$lambda$56(final MainMenuWithClan this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openHelpUpgradeMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit createGui$lambda$58$lambda$57(final MainMenuWithClan this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)MainMenuWithClan::createGui$lambda$58$lambda$57$lambda$56);
        return Unit.INSTANCE;
    }
    
    private static final ItemStack createClanInfoButton$lambda$59(final Player $player, final MainMenuWithClan this$0, final ItemConfiguration $item, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan2 = $this$read.player(uniqueId).getClan();
        if (clan2 == null) {
            return this$0.getAccessRestrictedButton();
        }
        final ClanData clan = clan2;
        final Material material = null;
        final int n = 0;
        final ComponentWrapper componentWrapper = null;
        final Sequence sequence = CollectionsKt.asSequence((Iterable)$item.getLore());
        final String s = "%name%";
        final Component displayName = clan.getDisplayName();
        Intrinsics.checkNotNull((Object)displayName);
        final Sequence replace = ExtensionsKt.replace(sequence, s, (ComponentLike)displayName);
        final String s2 = "%faction%";
        final Faction faction = clan.getFaction();
        Intrinsics.checkNotNull((Object)faction);
        final Sequence replace2 = ExtensionsKt.replace(replace, s2, faction.translate((MessagesConfiguration)this$0.messages.get()));
        final String s3 = "%leader%";
        final OfflinePlayer leaderPlayer = $this$read.findLeaderPlayer(clan);
        String name;
        if (leaderPlayer == null || (name = leaderPlayer.getName()) == null) {
            name = "Unknown";
        }
        final Sequence replace3 = ExtensionsKt.replace(ExtensionsKt.replace(ExtensionsKt.replace(ExtensionsKt.replace(ExtensionsKt.replace(ExtensionsKt.replace(ExtensionsKt.replace(replace2, s3, name), "%member_count%", (Number)clan.getPlayers().size()), "%level%", (Number)this$0.clanController.getClanLevel(clan.getExperience())), "%experience%", (Number)clan.getExperience()), "%top_exp%", (Number)$this$read.getExperienceTopPosition(clan)), "%boost_count%", (Number)clan.getExperienceBoostCount()), "%boost_value%", (Number)this$0.clanController.getPassiveExpGainPerMinute(clan.getExperienceBoostCount()));
        final String s4 = "%rating%";
        final ClanController clanController = this$0.clanController;
        final Integer id = clan.getId();
        Intrinsics.checkNotNull((Object)id);
        final Long clanTotalRating = clanController.getClanTotalRating(id);
        Intrinsics.checkNotNull((Object)clanTotalRating);
        final Sequence replace4 = ExtensionsKt.replace(replace3, s4, (Number)clanTotalRating);
        final String s5 = "%top_rating%";
        final ClanController clanController2 = this$0.clanController;
        final Integer id2 = clan.getId();
        Intrinsics.checkNotNull((Object)id2);
        final Integer clanRatingTopPosition = clanController2.getClanRatingTopPosition(id2);
        String string;
        if (clanRatingTopPosition == null || (string = clanRatingTopPosition.toString()) == null) {
            string = "?";
        }
        return ItemConfiguration.copy$default($item, material, n, componentWrapper, ExtensionsKt.wrap(ExtensionsKt.replace(ExtensionsKt.replace(ExtensionsKt.replace(ExtensionsKt.replace(replace4, s5, string), "%balance%", (Number)clan.getBalance()), "%ff%", this$0.getViewService().asStateLabel(clan.getFriendlyFireEnabled())), "%creation_date%", ru.elementcraft.commons.universal.ExtensionsKt.format(clan.getCreationDate(), DateTimeFormatters.Companion.getDayMouthYear()))), (Set)null, (Map)null, (String)null, (Short)null, (Map)null, 503, (Object)null).toItem();
    }
    
    private static final ItemStack createPlayerInfoButton$lambda$60(final Player $player, final MainMenuWithClan this$0, final ItemConfiguration $item, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData playerData = $this$read.player(uniqueId);
        if (playerData.getRole() == null) {
            return this$0.getAccessRestrictedButton();
        }
        final Material material = null;
        final int n = 0;
        final ComponentWrapper componentWrapper = null;
        final Sequence sequence = CollectionsKt.asSequence((Iterable)$item.getLore());
        final String s = "%name%";
        final String name = $player.getName();
        Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
        final Sequence replace = ExtensionsKt.replace(sequence, s, name);
        final String s2 = "%role%";
        final MemberRole role = playerData.getRole();
        Intrinsics.checkNotNull((Object)role);
        final Sequence replace2 = ExtensionsKt.replace(ExtensionsKt.replace(replace, s2, role.translate((MessagesConfiguration)this$0.messages.get())), "%exp_gained%", (Number)playerData.getExperienceGainedForCurrentClan());
        final String s3 = "%bought_boosts%";
        final Integer boostsBought = playerData.getBoostsBought();
        final Sequence replace3 = ExtensionsKt.replace(replace2, s3, (Number)((boostsBought != null) ? boostsBought : 0));
        final String s4 = "%bought_levels%";
        final Integer levelsBought = playerData.getLevelsBought();
        final Sequence replace4 = ExtensionsKt.replace(replace3, s4, (Number)((levelsBought != null) ? levelsBought : 0));
        final String s5 = "%rating%";
        final ClanController clanController = this$0.clanController;
        final UUID uniqueId2 = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
        final Sequence replace5 = ExtensionsKt.replace(ExtensionsKt.replace(replace4, s5, (Number)clanController.getPlayerTotalRating(uniqueId2)), "%muted%", this$0.getViewService().asYesNoLabel(playerData.getMuted()));
        final String s6 = "%clan_join_date%";
        final Instant clanJoinDate = playerData.getClanJoinDate();
        Intrinsics.checkNotNull((Object)clanJoinDate);
        return ItemConfiguration.copy$default($item, material, n, componentWrapper, ExtensionsKt.wrap(ExtensionsKt.replace(replace5, s6, ru.elementcraft.commons.universal.ExtensionsKt.format(clanJoinDate, DateTimeFormatters.Companion.getDayMouthYear()))), (Set)null, (Map)null, (String)null, (Short)null, (Map)null, 503, (Object)null).toItem();
    }
    
    private static final ItemStack createBroadcastButton$lambda$61(final Player $player, final MainMenuWithClan this$0, final ItemConfiguration $item, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan2 = $this$read.player(uniqueId).getClan();
        if (clan2 == null) {
            return this$0.getAccessRestrictedButton();
        }
        final ClanData clan = clan2;
        final Material material = null;
        final int n = 0;
        final ComponentWrapper componentWrapper = null;
        final Sequence sequence = CollectionsKt.asSequence((Iterable)$item.getLore());
        final String s = "%content%";
        String broadcastMessage;
        if ((broadcastMessage = clan.getBroadcastMessage()) == null) {
            broadcastMessage = "";
        }
        return ItemConfiguration.copy$default($item, material, n, componentWrapper, ExtensionsKt.wrap(ExtensionsKt.replace(sequence, s, broadcastMessage)), (Set)null, (Map)null, (String)null, (Short)null, (Map)null, 503, (Object)null).toItem();
    }
    
    private static final ItemStack createLevelButton$lambda$62(final Player $player, final MainMenuWithClan this$0, final ItemConfiguration $item, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan2 = $this$read.player(uniqueId).getClan();
        if (clan2 == null) {
            return this$0.getAccessRestrictedButton();
        }
        final ClanData clan = clan2;
        final int currentLevel = this$0.clanController.getClanLevel(clan.getExperience());
        final Double experienceToNextLevel = this$0.clanController.getExperienceUntilNextLevel(clan.getExperience());
        final Integer nextLevel = (experienceToNextLevel != null) ? Integer.valueOf(currentLevel + 1) : null;
        final Material material = null;
        final int n = 0;
        final ComponentWrapper componentWrapper = null;
        final Sequence replace = ExtensionsKt.replace(ExtensionsKt.replace(CollectionsKt.asSequence((Iterable)$item.getLore()), "%current_level%", (Number)currentLevel), "%exp%", (Number)clan.getExperience());
        final String s = "%next_level%";
        final Integer n2 = nextLevel;
        String format;
        if (n2 == null || (format = ru.elementcraft.commons.universal.ExtensionsKt.format((Number)n2)) == null) {
            format = "-";
        }
        final Sequence replace2 = ExtensionsKt.replace(replace, s, format);
        final String s2 = "%exp_left%";
        final Double n3 = experienceToNextLevel;
        String format2;
        if (n3 == null || (format2 = ru.elementcraft.commons.universal.ExtensionsKt.format((Number)n3)) == null) {
            format2 = "-";
        }
        return ItemConfiguration.copy$default($item, material, n, componentWrapper, ExtensionsKt.wrap(ExtensionsKt.replace(replace2, s2, format2)), (Set)null, (Map)null, (String)null, (Short)null, (Map)null, 503, (Object)null).toItem();
    }
    
    private static final ItemStack createExpTopButton$lambda$66(final Player $player, final MainMenuWithClan this$0, final ItemConfiguration $item, final DataService.ReadSession $this$read) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$read"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_3         /* $this$read */
        //     8: aload_0         /* $player */
        //     9: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //    14: dup            
        //    15: ldc_w           "getUniqueId(...)"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.player:(Ljava/util/UUID;)Lru/elementcraft/clans/model/entity/PlayerData;
        //    24: invokevirtual   ru/elementcraft/clans/model/entity/PlayerData.getClan:()Lru/elementcraft/clans/model/entity/ClanData;
        //    27: dup            
        //    28: ifnonnull       37
        //    31: pop            
        //    32: aload_1         /* this$0 */
        //    33: invokevirtual   ru/elementcraft/clans/model/menu/impl/MainMenuWithClan.getAccessRestrictedButton:()Lorg/bukkit/inventory/ItemStack;
        //    36: areturn        
        //    37: astore          clan
        //    39: aload_1         /* this$0 */
        //    40: invokevirtual   ru/elementcraft/clans/model/menu/impl/MainMenuWithClan.getViewService:()Lru/elementcraft/clans/view/ViewService;
        //    43: aload_3         /* $this$read */
        //    44: aload           clan
        //    46: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.getExperienceTopPosition:(Lru/elementcraft/clans/model/entity/ClanData;)J
        //    49: aload_3         /* $this$read */
        //    50: aload           clan
        //    52: iconst_1       
        //    53: anewarray       Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //    56: astore          6
        //    58: aload           6
        //    60: iconst_0       
        //    61: getstatic       ru/elementcraft/clans/model/ClanDataSnapshot$Parameters.FETCH_MEMBERS_COUNT:Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //    64: aastore        
        //    65: aload           6
        //    67: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.createSnapshot:(Lru/elementcraft/clans/model/entity/ClanData;[Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;)Lru/elementcraft/clans/model/ClanDataSnapshot;
        //    70: invokevirtual   ru/elementcraft/clans/view/ViewService.formatExpTopLine:(JLru/elementcraft/clans/model/ClanDataSnapshot;)Lnet/kyori/adventure/text/Component;
        //    73: astore          playerClanTopPosition
        //    75: aload_1         /* this$0 */
        //    76: getfield        ru/elementcraft/clans/model/menu/impl/MainMenuWithClan.clanController:Lru/elementcraft/clans/controller/ClanController;
        //    79: iconst_0       
        //    80: iconst_5       
        //    81: iconst_1       
        //    82: anewarray       Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //    85: astore          7
        //    87: aload           7
        //    89: iconst_0       
        //    90: getstatic       ru/elementcraft/clans/model/ClanDataSnapshot$Parameters.FETCH_MEMBERS_COUNT:Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //    93: aastore        
        //    94: aload           7
        //    96: invokeinterface ru/elementcraft/clans/controller/ClanController.getClanTopByExperience:(II[Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;)Ljava/util/List;
        //   101: checkcast       Ljava/lang/Iterable;
        //   104: astore          7
        //   106: nop            
        //   107: iconst_0       
        //   108: istore          $i$f$mapIndexed
        //   110: aload           $this$mapIndexed$iv
        //   112: astore          9
        //   114: new             Ljava/util/ArrayList;
        //   117: dup            
        //   118: aload           $this$mapIndexed$iv
        //   120: bipush          10
        //   122: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   125: invokespecial   java/util/ArrayList.<init>:(I)V
        //   128: checkcast       Ljava/util/Collection;
        //   131: astore          destination$iv$iv
        //   133: iconst_0       
        //   134: istore          $i$f$mapIndexedTo
        //   136: iconst_0       
        //   137: istore          index$iv$iv
        //   139: aload           $this$mapIndexedTo$iv$iv
        //   141: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   146: astore          13
        //   148: aload           13
        //   150: invokeinterface java/util/Iterator.hasNext:()Z
        //   155: ifeq            226
        //   158: aload           13
        //   160: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   165: astore          item$iv$iv
        //   167: aload           destination$iv$iv
        //   169: iload           index$iv$iv
        //   171: iinc            index$iv$iv, 1
        //   174: istore          15
        //   176: iload           15
        //   178: ifge            184
        //   181: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   184: iload           15
        //   186: aload           item$iv$iv
        //   188: checkcast       Lru/elementcraft/clans/model/ClanDataSnapshot;
        //   191: astore          16
        //   193: istore          17
        //   195: astore          24
        //   197: iconst_0       
        //   198: istore          $i$a$-mapIndexed-MainMenuWithClan$createExpTopButton$1$top$1
        //   200: aload_1         /* this$0 */
        //   201: invokevirtual   ru/elementcraft/clans/model/menu/impl/MainMenuWithClan.getViewService:()Lru/elementcraft/clans/view/ViewService;
        //   204: iload           index
        //   206: iconst_1       
        //   207: iadd           
        //   208: i2l            
        //   209: aload           anotherClan
        //   211: invokevirtual   ru/elementcraft/clans/view/ViewService.formatExpTopLine:(JLru/elementcraft/clans/model/ClanDataSnapshot;)Lnet/kyori/adventure/text/Component;
        //   214: aload           24
        //   216: swap           
        //   217: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   222: pop            
        //   223: goto            148
        //   226: aload           destination$iv$iv
        //   228: checkcast       Ljava/util/List;
        //   231: nop            
        //   232: astore          top
        //   234: aconst_null    
        //   235: astore          lore
        //   237: aload_2         /* $item */
        //   238: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.getLore:()Ljava/util/List;
        //   241: astore          lore
        //   243: new             Lkotlin/ranges/IntRange;
        //   246: dup            
        //   247: iconst_1       
        //   248: iconst_5       
        //   249: invokespecial   kotlin/ranges/IntRange.<init>:(II)V
        //   252: checkcast       Ljava/lang/Iterable;
        //   255: astore          $this$forEach$iv
        //   257: iconst_0       
        //   258: istore          $i$f$forEach
        //   260: aload           $this$forEach$iv
        //   262: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   267: astore          10
        //   269: aload           10
        //   271: invokeinterface java/util/Iterator.hasNext:()Z
        //   276: ifeq            452
        //   279: aload           10
        //   281: checkcast       Lkotlin/collections/IntIterator;
        //   284: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //   287: istore          element$iv
        //   289: iload           element$iv
        //   291: istore          topPosition
        //   293: iconst_0       
        //   294: istore          $i$a$-forEach-MainMenuWithClan$createExpTopButton$1$1
        //   296: aload           lore
        //   298: checkcast       Ljava/util/Collection;
        //   301: iconst_1       
        //   302: anewarray       Lkotlin/Pair;
        //   305: astore          14
        //   307: aload           14
        //   309: iconst_0       
        //   310: iload           topPosition
        //   312: invokedynamic   BootstrapMethod #70, makeConcatWithConstants:(I)Ljava/lang/String;
        //   317: aload           top
        //   319: astore          15
        //   321: iload           topPosition
        //   323: iconst_1       
        //   324: isub           
        //   325: istore          16
        //   327: iconst_0       
        //   328: iload           16
        //   330: if_icmpgt       353
        //   333: iload           16
        //   335: aload           15
        //   337: invokeinterface java/util/List.size:()I
        //   342: if_icmpge       349
        //   345: iconst_1       
        //   346: goto            354
        //   349: iconst_0       
        //   350: goto            354
        //   353: iconst_0       
        //   354: ifeq            369
        //   357: aload           15
        //   359: iload           16
        //   361: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   366: goto            410
        //   369: iload           16
        //   371: istore          17
        //   373: astore          18
        //   375: istore          19
        //   377: astore          20
        //   379: astore          21
        //   381: iconst_0       
        //   382: istore          $i$a$-getOrElse-MainMenuWithClan$createExpTopButton$1$1$1
        //   384: invokestatic    net/kyori/adventure/text/Component.empty:()Lnet/kyori/adventure/text/TextComponent;
        //   387: dup            
        //   388: ldc_w           "empty(...)"
        //   391: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   394: checkcast       Lnet/kyori/adventure/text/Component;
        //   397: astore          23
        //   399: aload           21
        //   401: aload           20
        //   403: iload           19
        //   405: aload           18
        //   407: aload           23
        //   409: nop            
        //   410: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   413: aastore        
        //   414: aload           14
        //   416: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.replaceComponent:(Ljava/util/Collection;[Lkotlin/Pair;)Ljava/util/List;
        //   419: checkcast       Ljava/util/Collection;
        //   422: iconst_1       
        //   423: anewarray       Lkotlin/Pair;
        //   426: astore          14
        //   428: aload           14
        //   430: iconst_0       
        //   431: ldc_w           "%clan_place%"
        //   434: aload           playerClanTopPosition
        //   436: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   439: aastore        
        //   440: aload           14
        //   442: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.replaceComponent:(Ljava/util/Collection;[Lkotlin/Pair;)Ljava/util/List;
        //   445: astore          lore
        //   447: nop            
        //   448: nop            
        //   449: goto            269
        //   452: nop            
        //   453: aload_2         /* $item */
        //   454: aconst_null    
        //   455: iconst_0       
        //   456: aconst_null    
        //   457: aload           lore
        //   459: checkcast       Ljava/lang/Iterable;
        //   462: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //   465: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.wrap:(Lkotlin/sequences/Sequence;)Ljava/util/List;
        //   468: aconst_null    
        //   469: aconst_null    
        //   470: aconst_null    
        //   471: aconst_null    
        //   472: aconst_null    
        //   473: sipush          503
        //   476: aconst_null    
        //   477: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.copy$default:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lorg/bukkit/Material;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Short;Ljava/util/Map;ILjava/lang/Object;)Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   480: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.toItem:()Lorg/bukkit/inventory/ItemStack;
        //   483: areturn        
        //    MethodParameters:
        //  Name        Flags      
        //  ----------  ---------
        //  $player     SYNTHETIC
        //  this$0      SYNTHETIC
        //  $item       SYNTHETIC
        //  $this$read  
        //    StackMapTable: 00 0B 65 07 03 BD FF 00 6E 00 0E 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 BD 07 04 DC 07 04 DE 07 03 C4 01 07 03 C4 07 04 D6 01 01 07 04 E0 00 00 FF 00 23 00 10 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 BD 07 04 DC 07 04 DE 07 03 C4 01 07 03 C4 07 04 D6 01 01 07 04 E0 07 03 F2 01 00 01 07 04 D6 F9 00 29 FF 00 2A 00 0D 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 BD 07 04 DC 07 04 EF 07 04 EF 07 03 C4 01 07 04 E0 01 01 00 00 FF 00 4F 00 11 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 BD 07 04 DC 07 04 EF 07 04 EF 07 03 C4 01 07 04 E0 01 01 01 07 05 0A 07 04 EF 01 00 04 07 04 D6 07 05 0A 01 07 01 EA FF 00 03 00 11 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 BD 07 04 DC 07 04 EF 07 04 EF 07 03 C4 01 07 04 E0 01 01 01 07 05 0A 07 04 EF 01 00 04 07 04 D6 07 05 0A 01 07 01 EA FF 00 00 00 11 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 BD 07 04 DC 07 04 EF 07 04 EF 07 03 C4 01 07 04 E0 01 01 01 07 05 0A 07 04 EF 01 00 05 07 04 D6 07 05 0A 01 07 01 EA 01 FF 00 0E 00 11 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 BD 07 04 DC 07 04 EF 07 04 EF 07 03 C4 01 07 04 E0 01 01 01 07 05 0A 07 04 EF 01 00 04 07 04 D6 07 05 0A 01 07 01 EA FF 00 28 00 11 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 BD 07 04 DC 07 04 EF 07 04 EF 07 03 C4 01 07 04 E0 01 01 01 07 05 0A 07 04 EF 01 00 05 07 04 D6 07 05 0A 01 07 01 EA 07 03 F2 FF 00 29 00 0D 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 BD 07 04 DC 07 04 EF 07 04 EF 07 03 C4 01 07 04 E0 01 01 00 00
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
    
    private static final ItemStack createRatingTopButton$lambda$70(final Player $player, final MainMenuWithClan this$0, final ItemConfiguration $item, final DataService.ReadSession $this$read) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$read"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_3         /* $this$read */
        //     8: aload_0         /* $player */
        //     9: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //    14: dup            
        //    15: ldc_w           "getUniqueId(...)"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.player:(Ljava/util/UUID;)Lru/elementcraft/clans/model/entity/PlayerData;
        //    24: invokevirtual   ru/elementcraft/clans/model/entity/PlayerData.getClan:()Lru/elementcraft/clans/model/entity/ClanData;
        //    27: dup            
        //    28: ifnonnull       37
        //    31: pop            
        //    32: aload_1         /* this$0 */
        //    33: invokevirtual   ru/elementcraft/clans/model/menu/impl/MainMenuWithClan.getAccessRestrictedButton:()Lorg/bukkit/inventory/ItemStack;
        //    36: areturn        
        //    37: astore          clan
        //    39: aload_1         /* this$0 */
        //    40: invokevirtual   ru/elementcraft/clans/model/menu/impl/MainMenuWithClan.getViewService:()Lru/elementcraft/clans/view/ViewService;
        //    43: aload_1         /* this$0 */
        //    44: getfield        ru/elementcraft/clans/model/menu/impl/MainMenuWithClan.clanController:Lru/elementcraft/clans/controller/ClanController;
        //    47: aload           clan
        //    49: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getId:()Ljava/lang/Integer;
        //    52: dup            
        //    53: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    56: invokevirtual   java/lang/Integer.intValue:()I
        //    59: invokeinterface ru/elementcraft/clans/controller/ClanController.getClanRatingTopPosition:(I)Ljava/lang/Integer;
        //    64: aload_3         /* $this$read */
        //    65: aload           clan
        //    67: iconst_2       
        //    68: anewarray       Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //    71: astore          6
        //    73: aload           6
        //    75: iconst_0       
        //    76: getstatic       ru/elementcraft/clans/model/ClanDataSnapshot$Parameters.FETCH_MEMBERS_COUNT:Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //    79: aastore        
        //    80: aload           6
        //    82: iconst_1       
        //    83: getstatic       ru/elementcraft/clans/model/ClanDataSnapshot$Parameters.FETCH_TOTAL_RATING:Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //    86: aastore        
        //    87: aload           6
        //    89: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.createSnapshot:(Lru/elementcraft/clans/model/entity/ClanData;[Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;)Lru/elementcraft/clans/model/ClanDataSnapshot;
        //    92: invokevirtual   ru/elementcraft/clans/view/ViewService.formatRatingTopLine:(Ljava/lang/Integer;Lru/elementcraft/clans/model/ClanDataSnapshot;)Lnet/kyori/adventure/text/Component;
        //    95: astore          playerClanTopPosition
        //    97: aload_1         /* this$0 */
        //    98: getfield        ru/elementcraft/clans/model/menu/impl/MainMenuWithClan.clanController:Lru/elementcraft/clans/controller/ClanController;
        //   101: iconst_0       
        //   102: iconst_5       
        //   103: iconst_2       
        //   104: anewarray       Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //   107: astore          7
        //   109: aload           7
        //   111: iconst_0       
        //   112: getstatic       ru/elementcraft/clans/model/ClanDataSnapshot$Parameters.FETCH_MEMBERS_COUNT:Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //   115: aastore        
        //   116: aload           7
        //   118: iconst_1       
        //   119: getstatic       ru/elementcraft/clans/model/ClanDataSnapshot$Parameters.FETCH_TOTAL_RATING:Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //   122: aastore        
        //   123: aload           7
        //   125: invokeinterface ru/elementcraft/clans/controller/ClanController.getRatingTop:(II[Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;)Ljava/util/List;
        //   130: checkcast       Ljava/lang/Iterable;
        //   133: astore          7
        //   135: nop            
        //   136: iconst_0       
        //   137: istore          $i$f$mapIndexed
        //   139: aload           $this$mapIndexed$iv
        //   141: astore          9
        //   143: new             Ljava/util/ArrayList;
        //   146: dup            
        //   147: aload           $this$mapIndexed$iv
        //   149: bipush          10
        //   151: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   154: invokespecial   java/util/ArrayList.<init>:(I)V
        //   157: checkcast       Ljava/util/Collection;
        //   160: astore          destination$iv$iv
        //   162: iconst_0       
        //   163: istore          $i$f$mapIndexedTo
        //   165: iconst_0       
        //   166: istore          index$iv$iv
        //   168: aload           $this$mapIndexedTo$iv$iv
        //   170: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   175: astore          13
        //   177: aload           13
        //   179: invokeinterface java/util/Iterator.hasNext:()Z
        //   184: ifeq            257
        //   187: aload           13
        //   189: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   194: astore          item$iv$iv
        //   196: aload           destination$iv$iv
        //   198: iload           index$iv$iv
        //   200: iinc            index$iv$iv, 1
        //   203: istore          15
        //   205: iload           15
        //   207: ifge            213
        //   210: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   213: iload           15
        //   215: aload           item$iv$iv
        //   217: checkcast       Lru/elementcraft/clans/model/ClanDataSnapshot;
        //   220: astore          16
        //   222: istore          17
        //   224: astore          24
        //   226: iconst_0       
        //   227: istore          $i$a$-mapIndexed-MainMenuWithClan$createRatingTopButton$1$top$1
        //   229: aload_1         /* this$0 */
        //   230: invokevirtual   ru/elementcraft/clans/model/menu/impl/MainMenuWithClan.getViewService:()Lru/elementcraft/clans/view/ViewService;
        //   233: iload           index
        //   235: iconst_1       
        //   236: iadd           
        //   237: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   240: aload           anotherClan
        //   242: invokevirtual   ru/elementcraft/clans/view/ViewService.formatRatingTopLine:(Ljava/lang/Integer;Lru/elementcraft/clans/model/ClanDataSnapshot;)Lnet/kyori/adventure/text/Component;
        //   245: aload           24
        //   247: swap           
        //   248: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   253: pop            
        //   254: goto            177
        //   257: aload           destination$iv$iv
        //   259: checkcast       Ljava/util/List;
        //   262: nop            
        //   263: astore          top
        //   265: aconst_null    
        //   266: astore          lore
        //   268: aload_2         /* $item */
        //   269: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.getLore:()Ljava/util/List;
        //   272: astore          lore
        //   274: new             Lkotlin/ranges/IntRange;
        //   277: dup            
        //   278: iconst_1       
        //   279: iconst_5       
        //   280: invokespecial   kotlin/ranges/IntRange.<init>:(II)V
        //   283: checkcast       Ljava/lang/Iterable;
        //   286: astore          $this$forEach$iv
        //   288: iconst_0       
        //   289: istore          $i$f$forEach
        //   291: aload           $this$forEach$iv
        //   293: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   298: astore          10
        //   300: aload           10
        //   302: invokeinterface java/util/Iterator.hasNext:()Z
        //   307: ifeq            483
        //   310: aload           10
        //   312: checkcast       Lkotlin/collections/IntIterator;
        //   315: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //   318: istore          element$iv
        //   320: iload           element$iv
        //   322: istore          topPosition
        //   324: iconst_0       
        //   325: istore          $i$a$-forEach-MainMenuWithClan$createRatingTopButton$1$1
        //   327: aload           lore
        //   329: checkcast       Ljava/util/Collection;
        //   332: iconst_1       
        //   333: anewarray       Lkotlin/Pair;
        //   336: astore          14
        //   338: aload           14
        //   340: iconst_0       
        //   341: iload           topPosition
        //   343: invokedynamic   BootstrapMethod #70, makeConcatWithConstants:(I)Ljava/lang/String;
        //   348: aload           top
        //   350: astore          15
        //   352: iload           topPosition
        //   354: iconst_1       
        //   355: isub           
        //   356: istore          16
        //   358: iconst_0       
        //   359: iload           16
        //   361: if_icmpgt       384
        //   364: iload           16
        //   366: aload           15
        //   368: invokeinterface java/util/List.size:()I
        //   373: if_icmpge       380
        //   376: iconst_1       
        //   377: goto            385
        //   380: iconst_0       
        //   381: goto            385
        //   384: iconst_0       
        //   385: ifeq            400
        //   388: aload           15
        //   390: iload           16
        //   392: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   397: goto            441
        //   400: iload           16
        //   402: istore          17
        //   404: astore          18
        //   406: istore          19
        //   408: astore          20
        //   410: astore          21
        //   412: iconst_0       
        //   413: istore          $i$a$-getOrElse-MainMenuWithClan$createRatingTopButton$1$1$1
        //   415: invokestatic    net/kyori/adventure/text/Component.empty:()Lnet/kyori/adventure/text/TextComponent;
        //   418: dup            
        //   419: ldc_w           "empty(...)"
        //   422: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   425: checkcast       Lnet/kyori/adventure/text/Component;
        //   428: astore          23
        //   430: aload           21
        //   432: aload           20
        //   434: iload           19
        //   436: aload           18
        //   438: aload           23
        //   440: nop            
        //   441: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   444: aastore        
        //   445: aload           14
        //   447: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.replaceComponent:(Ljava/util/Collection;[Lkotlin/Pair;)Ljava/util/List;
        //   450: checkcast       Ljava/util/Collection;
        //   453: iconst_1       
        //   454: anewarray       Lkotlin/Pair;
        //   457: astore          14
        //   459: aload           14
        //   461: iconst_0       
        //   462: ldc_w           "%clan_place%"
        //   465: aload           playerClanTopPosition
        //   467: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   470: aastore        
        //   471: aload           14
        //   473: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.replaceComponent:(Ljava/util/Collection;[Lkotlin/Pair;)Ljava/util/List;
        //   476: astore          lore
        //   478: nop            
        //   479: nop            
        //   480: goto            300
        //   483: nop            
        //   484: aload_2         /* $item */
        //   485: aconst_null    
        //   486: iconst_0       
        //   487: aconst_null    
        //   488: aload           lore
        //   490: checkcast       Ljava/lang/Iterable;
        //   493: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //   496: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.wrap:(Lkotlin/sequences/Sequence;)Ljava/util/List;
        //   499: aconst_null    
        //   500: aconst_null    
        //   501: aconst_null    
        //   502: aconst_null    
        //   503: aconst_null    
        //   504: sipush          503
        //   507: aconst_null    
        //   508: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.copy$default:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lorg/bukkit/Material;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Short;Ljava/util/Map;ILjava/lang/Object;)Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   511: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.toItem:()Lorg/bukkit/inventory/ItemStack;
        //   514: areturn        
        //    MethodParameters:
        //  Name        Flags      
        //  ----------  ---------
        //  $player     SYNTHETIC
        //  this$0      SYNTHETIC
        //  $item       SYNTHETIC
        //  $this$read  
        //    StackMapTable: 00 0B 65 07 03 BD FF 00 8B 00 0E 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 BD 07 04 DC 07 04 DE 07 03 C4 01 07 03 C4 07 04 D6 01 01 07 04 E0 00 00 FF 00 23 00 10 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 BD 07 04 DC 07 04 DE 07 03 C4 01 07 03 C4 07 04 D6 01 01 07 04 E0 07 03 F2 01 00 01 07 04 D6 F9 00 2B FF 00 2A 00 0D 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 BD 07 04 DC 07 04 EF 07 04 EF 07 03 C4 01 07 04 E0 01 01 00 00 FF 00 4F 00 11 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 BD 07 04 DC 07 04 EF 07 04 EF 07 03 C4 01 07 04 E0 01 01 01 07 05 0A 07 04 EF 01 00 04 07 04 D6 07 05 0A 01 07 01 EA FF 00 03 00 11 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 BD 07 04 DC 07 04 EF 07 04 EF 07 03 C4 01 07 04 E0 01 01 01 07 05 0A 07 04 EF 01 00 04 07 04 D6 07 05 0A 01 07 01 EA FF 00 00 00 11 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 BD 07 04 DC 07 04 EF 07 04 EF 07 03 C4 01 07 04 E0 01 01 01 07 05 0A 07 04 EF 01 00 05 07 04 D6 07 05 0A 01 07 01 EA 01 FF 00 0E 00 11 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 BD 07 04 DC 07 04 EF 07 04 EF 07 03 C4 01 07 04 E0 01 01 01 07 05 0A 07 04 EF 01 00 04 07 04 D6 07 05 0A 01 07 01 EA FF 00 28 00 11 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 BD 07 04 DC 07 04 EF 07 04 EF 07 03 C4 01 07 04 E0 01 01 01 07 05 0A 07 04 EF 01 00 05 07 04 D6 07 05 0A 01 07 01 EA 07 03 F2 FF 00 29 00 0D 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 BD 07 04 DC 07 04 EF 07 04 EF 07 03 C4 01 07 04 E0 01 01 00 00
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
    
    private static final ItemStack createFactionLeaderButton$lambda$71(final Player $player, final MainMenuWithClan this$0, final ItemConfiguration $item, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan2 = $this$read.player(uniqueId).getClan();
        if (clan2 == null) {
            return this$0.getAccessRestrictedButton();
        }
        final ClanData clan = clan2;
        final Faction faction = clan.getFaction();
        Intrinsics.checkNotNull((Object)faction);
        final ClanData factionLeaderClan = $this$read.getFactionLeaderClan(faction);
        Intrinsics.checkNotNull((Object)factionLeaderClan);
        final ClanData leaderClan = factionLeaderClan;
        final Double requiredExp = Intrinsics.areEqual((Object)clan, (Object)leaderClan) ? null : Double.valueOf(leaderClan.getExperience() - clan.getExperience());
        final Material material = null;
        final int n = 0;
        final ComponentWrapper componentWrapper = null;
        final Sequence sequence = CollectionsKt.asSequence((Iterable)$item.getLore());
        final String s = "%faction%";
        final Faction faction2 = clan.getFaction();
        Intrinsics.checkNotNull((Object)faction2);
        final Sequence replace = ExtensionsKt.replace(sequence, s, faction2.translate((MessagesConfiguration)this$0.messages.get()));
        final String s2 = "%leader_clan_name%";
        final Component displayName = leaderClan.getDisplayName();
        Intrinsics.checkNotNull((Object)displayName);
        final Sequence replace2 = ExtensionsKt.replace(ExtensionsKt.replace(ExtensionsKt.replace(replace, s2, (ComponentLike)displayName), "%leader_clan_exp%", ru.elementcraft.commons.universal.ExtensionsKt.format((Number)leaderClan.getExperience())), "%exp%", (Number)clan.getExperience());
        final String s3 = "%required_exp%";
        final Double n2 = requiredExp;
        String format;
        if (n2 == null || (format = ru.elementcraft.commons.universal.ExtensionsKt.format((Number)n2)) == null) {
            format = "-";
        }
        return ItemConfiguration.copy$default($item, material, n, componentWrapper, ExtensionsKt.wrap(ExtensionsKt.replace(replace2, s3, format)), (Set)null, (Map)null, (String)null, (Short)null, (Map)null, 503, (Object)null).toItem();
    }
    
    private static final ItemStack createBuyBoostButton$lambda$72(final Player $player, final MainMenuWithClan this$0, final ItemConfiguration $item, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan2 = $this$read.player(uniqueId).getClan();
        if (clan2 == null) {
            return this$0.getAccessRestrictedButton();
        }
        final ClanData clan = clan2;
        return ItemConfiguration.copy$default($item, (Material)null, 0, (ComponentWrapper)null, ExtensionsKt.wrap(ExtensionsKt.replace(ExtensionsKt.replace(CollectionsKt.asSequence((Iterable)$item.getLore()), "%boost_count%", (Number)clan.getExperienceBoostCount()), "%boost_value%", (Number)this$0.clanController.getPassiveExpGainPerMinute(clan.getExperienceBoostCount()))), (Set)null, (Map)null, (String)null, (Short)null, (Map)null, 503, (Object)null).toItem();
    }
    
    private static final ItemStack createBuyLevelButton$lambda$74(final Player $player, final MainMenuWithClan this$0, final ItemConfiguration $item, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan2 = $this$read.player(uniqueId).getClan();
        if (clan2 == null) {
            return this$0.getAccessRestrictedButton();
        }
        final ClanData clan = clan2;
        final int currentLevel = this$0.clanController.getClanLevel(clan.getExperience());
        final Double experienceForLevel;
        final Double nextLevelExperience = experienceForLevel = this$0.clanController.getExperienceForLevel(currentLevel + 1);
        Integer value;
        if (experienceForLevel != null) {
            final double it = experienceForLevel.doubleValue();
            final int n = 0;
            value = currentLevel + 1;
        }
        else {
            value = null;
        }
        final Integer nextLevel = value;
        final Material material = null;
        final int n2 = 0;
        final ComponentWrapper componentWrapper = null;
        final Sequence replace = ExtensionsKt.replace(ExtensionsKt.replace(CollectionsKt.asSequence((Iterable)$item.getLore()), "%lvl%", (Number)currentLevel), "%exp%", (Number)clan.getExperience());
        final String s = "%next_lvl%";
        final Integer n3 = nextLevel;
        String format;
        if (n3 == null || (format = ru.elementcraft.commons.universal.ExtensionsKt.format((Number)n3)) == null) {
            format = "-";
        }
        final Sequence replace2 = ExtensionsKt.replace(replace, s, format);
        final String s2 = "%next_exp%";
        final Double n4 = nextLevelExperience;
        String format2;
        if (n4 == null || (format2 = ru.elementcraft.commons.universal.ExtensionsKt.format((Number)n4)) == null) {
            format2 = "-";
        }
        return ItemConfiguration.copy$default($item, material, n2, componentWrapper, ExtensionsKt.wrap(ExtensionsKt.replace(replace2, s2, format2)), (Set)null, (Map)null, (String)null, (Short)null, (Map)null, 503, (Object)null).toItem();
    }
    
    private static final ItemStack createToggleBuffsButton$lambda$76(final Player $player, final MainMenuWithClan this$0, final ItemConfiguration $item, final DataService.ReadSession $this$read) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$read"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_3         /* $this$read */
        //     8: aload_0         /* $player */
        //     9: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //    14: dup            
        //    15: ldc_w           "getUniqueId(...)"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.player:(Ljava/util/UUID;)Lru/elementcraft/clans/model/entity/PlayerData;
        //    24: astore          playerData
        //    26: aload           playerData
        //    28: invokevirtual   ru/elementcraft/clans/model/entity/PlayerData.getClan:()Lru/elementcraft/clans/model/entity/ClanData;
        //    31: dup            
        //    32: ifnonnull       41
        //    35: pop            
        //    36: aload_1         /* this$0 */
        //    37: invokevirtual   ru/elementcraft/clans/model/menu/impl/MainMenuWithClan.getAccessRestrictedButton:()Lorg/bukkit/inventory/ItemStack;
        //    40: areturn        
        //    41: astore          clan
        //    43: aload           clan
        //    45: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getFaction:()Lru/elementcraft/clans/model/Faction;
        //    48: dup            
        //    49: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    52: getstatic       ru/elementcraft/clans/model/menu/impl/MainMenuWithClan$WhenMappings.$EnumSwitchMapping$0:[I
        //    55: swap           
        //    56: invokevirtual   ru/elementcraft/clans/model/Faction.ordinal:()I
        //    59: iaload         
        //    60: tableswitch {
        //                2: 92
        //                3: 110
        //                4: 128
        //                5: 146
        //          default: 164
        //        }
        //    92: aload_1         /* this$0 */
        //    93: getfield        ru/elementcraft/clans/model/menu/impl/MainMenuWithClan.menus:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //    96: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   101: checkcast       Lru/elementcraft/clans/configuration/MenusConfiguration;
        //   104: invokevirtual   ru/elementcraft/clans/configuration/MenusConfiguration.getClanPossibilitiesBuffsAir:()Ljava/util/List;
        //   107: goto            172
        //   110: aload_1         /* this$0 */
        //   111: getfield        ru/elementcraft/clans/model/menu/impl/MainMenuWithClan.menus:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   114: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   119: checkcast       Lru/elementcraft/clans/configuration/MenusConfiguration;
        //   122: invokevirtual   ru/elementcraft/clans/configuration/MenusConfiguration.getClanPossibilitiesBuffsWater:()Ljava/util/List;
        //   125: goto            172
        //   128: aload_1         /* this$0 */
        //   129: getfield        ru/elementcraft/clans/model/menu/impl/MainMenuWithClan.menus:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   132: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   137: checkcast       Lru/elementcraft/clans/configuration/MenusConfiguration;
        //   140: invokevirtual   ru/elementcraft/clans/configuration/MenusConfiguration.getClanPossibilitiesBuffsEarth:()Ljava/util/List;
        //   143: goto            172
        //   146: aload_1         /* this$0 */
        //   147: getfield        ru/elementcraft/clans/model/menu/impl/MainMenuWithClan.menus:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   150: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   155: checkcast       Lru/elementcraft/clans/configuration/MenusConfiguration;
        //   158: invokevirtual   ru/elementcraft/clans/configuration/MenusConfiguration.getClanPossibilitiesBuffsFire:()Ljava/util/List;
        //   161: goto            172
        //   164: new             Lkotlin/NoWhenBranchMatchedException;
        //   167: dup            
        //   168: invokespecial   kotlin/NoWhenBranchMatchedException.<init>:()V
        //   171: athrow         
        //   172: checkcast       Ljava/lang/Iterable;
        //   175: astore          7
        //   177: nop            
        //   178: iconst_0       
        //   179: istore          $i$f$mapIndexed
        //   181: aload           $this$mapIndexed$iv
        //   183: astore          9
        //   185: new             Ljava/util/ArrayList;
        //   188: dup            
        //   189: aload           $this$mapIndexed$iv
        //   191: bipush          10
        //   193: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   196: invokespecial   java/util/ArrayList.<init>:(I)V
        //   199: checkcast       Ljava/util/Collection;
        //   202: astore          destination$iv$iv
        //   204: iconst_0       
        //   205: istore          $i$f$mapIndexedTo
        //   207: iconst_0       
        //   208: istore          index$iv$iv
        //   210: aload           $this$mapIndexedTo$iv$iv
        //   212: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   217: astore          13
        //   219: aload           13
        //   221: invokeinterface java/util/Iterator.hasNext:()Z
        //   226: ifeq            297
        //   229: aload           13
        //   231: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   236: astore          item$iv$iv
        //   238: aload           destination$iv$iv
        //   240: iload           index$iv$iv
        //   242: iinc            index$iv$iv, 1
        //   245: istore          15
        //   247: iload           15
        //   249: ifge            255
        //   252: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   255: iload           15
        //   257: aload           item$iv$iv
        //   259: checkcast       Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   262: astore          16
        //   264: istore          17
        //   266: astore          19
        //   268: iconst_0       
        //   269: istore          $i$a$-mapIndexed-MainMenuWithClan$createToggleBuffsButton$1$lines$1
        //   271: iload           index
        //   273: iconst_1       
        //   274: iadd           
        //   275: invokedynamic   BootstrapMethod #71, makeConcatWithConstants:(I)Ljava/lang/String;
        //   280: aload           text
        //   282: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   285: aload           19
        //   287: swap           
        //   288: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   293: pop            
        //   294: goto            219
        //   297: aload           destination$iv$iv
        //   299: checkcast       Ljava/util/List;
        //   302: nop            
        //   303: checkcast       Ljava/util/Collection;
        //   306: astore          7
        //   308: nop            
        //   309: iconst_0       
        //   310: istore          $i$f$toTypedArray
        //   312: aload           $this$toTypedArray$iv
        //   314: astore          thisCollection$iv
        //   316: aload           thisCollection$iv
        //   318: iconst_0       
        //   319: anewarray       Lkotlin/Pair;
        //   322: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   327: checkcast       [Lkotlin/Pair;
        //   330: astore          lines
        //   332: aload_2         /* $item */
        //   333: aconst_null    
        //   334: iconst_0       
        //   335: aconst_null    
        //   336: aload_2         /* $item */
        //   337: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.getLore:()Ljava/util/List;
        //   340: checkcast       Ljava/lang/Iterable;
        //   343: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //   346: ldc_w           "%status%"
        //   349: aload_1         /* this$0 */
        //   350: invokevirtual   ru/elementcraft/clans/model/menu/impl/MainMenuWithClan.getViewService:()Lru/elementcraft/clans/view/ViewService;
        //   353: aload           playerData
        //   355: invokevirtual   ru/elementcraft/clans/model/entity/PlayerData.getClanEffectsEnabled:()Z
        //   358: invokevirtual   ru/elementcraft/clans/view/ViewService.asStateLabel:(Z)Lnet/kyori/adventure/text/ComponentLike;
        //   361: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.replace:(Lkotlin/sequences/Sequence;Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lkotlin/sequences/Sequence;
        //   364: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.wrap:(Lkotlin/sequences/Sequence;)Ljava/util/List;
        //   367: checkcast       Ljava/util/Collection;
        //   370: aload           lines
        //   372: aload           lines
        //   374: arraylength    
        //   375: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //   378: checkcast       [Lkotlin/Pair;
        //   381: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.replaceComponent:(Ljava/util/Collection;[Lkotlin/Pair;)Ljava/util/List;
        //   384: checkcast       Ljava/util/Collection;
        //   387: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.wrap:(Ljava/util/Collection;)Ljava/util/List;
        //   390: aconst_null    
        //   391: aconst_null    
        //   392: aconst_null    
        //   393: aconst_null    
        //   394: aconst_null    
        //   395: sipush          503
        //   398: aconst_null    
        //   399: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.copy$default:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lorg/bukkit/Material;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Short;Ljava/util/Map;ILjava/lang/Object;)Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   402: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.toItem:()Lorg/bukkit/inventory/ItemStack;
        //   405: areturn        
        //    MethodParameters:
        //  Name        Flags      
        //  ----------  ---------
        //  $player     SYNTHETIC
        //  this$0      SYNTHETIC
        //  $item       SYNTHETIC
        //  $this$read  
        //    StackMapTable: 00 0A FF 00 29 00 05 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 B3 00 01 07 03 BD FC 00 32 07 03 BD 11 11 11 11 47 07 04 EF FF 00 2E 00 0E 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 B3 07 03 BD 00 07 03 C4 01 07 03 C4 07 04 D6 01 01 07 04 E0 00 00 FF 00 23 00 10 07 02 67 07 00 02 07 03 BF 07 00 5C 07 03 B3 07 03 BD 00 07 03 C4 01 07 03 C4 07 04 D6 01 01 07 04 E0 07 03 F2 01 00 01 07 04 D6 F9 00 29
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
    
    private static final ItemStack createTogglePvpButton$lambda$77(final Player $player, final MainMenuWithClan this$0, final ItemConfiguration $item, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan2 = $this$read.player(uniqueId).getClan();
        if (clan2 == null) {
            return this$0.getAccessRestrictedButton();
        }
        final ClanData clan = clan2;
        return ItemConfiguration.copy$default($item, (Material)null, 0, (ComponentWrapper)null, ExtensionsKt.wrap(ExtensionsKt.replace(CollectionsKt.asSequence((Iterable)$item.getLore()), "%status%", this$0.getViewService().asStateLabel(clan.getFriendlyFireEnabled()))), (Set)null, (Map)null, (String)null, (Short)null, (Map)null, 503, (Object)null).toItem();
    }
    
    private static final String rename$lambda$78(final Player $player, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan = $this$read.player(uniqueId).getClan();
        if (clan != null) {
            final String name = clan.getName();
            if (name != null) {
                return name;
            }
        }
        throw new CallerNotInClanException();
    }
    
    private static final Unit rename$lambda$80$lambda$79(final Throwable $exception, final MainMenuWithClan this$0, final Player $player, final String $rawClanName) {
        if ($exception == null) {
            final ClanController clanController = this$0.clanController;
            Intrinsics.checkNotNull((Object)$rawClanName);
            final RenameClanResult result = clanController.renameClan($player, $rawClanName);
            AdventureExtensionsKt.sendMessage((CommandSender)$player, ((MessagesConfiguration)this$0.messages.get()).getClanRenamed(), new TagResolver[] { (TagResolver)Placeholder.component("name", (ComponentLike)result.getNewDisplayName()) });
            ((MenuService)this$0.getMenuService().get()).openMainMenu($player);
            return Unit.INSTANCE;
        }
        if ($exception instanceof CancellationException) {
            ((MenuService)this$0.getMenuService().get()).openMainMenu($player);
            return Unit.INSTANCE;
        }
        if (StringsKt.equals$default($exception.getMessage(), "Do not reopen menu", false, 2, (Object)null)) {
            return Unit.INSTANCE;
        }
        this$0.getLogger().error("", $exception);
        return Unit.INSTANCE;
    }
    
    private static final Boolean rename$lambda$80(final MainMenuWithClan this$0, final Player $player, final String rawClanName, final Throwable exception) {
        return this$0.getViewService().handleException((CommandSender)$player, (Function0<Unit>)MainMenuWithClan::rename$lambda$80$lambda$79);
    }
    
    private static final Boolean rename$lambda$81(final Function2 $tmp0, final Object p0, final Throwable p1) {
        return (Boolean)$tmp0.invoke(p0, (Object)p1);
    }
}
