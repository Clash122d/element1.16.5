// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.menu.impl;

import ru.elementcraft.clans.model.result.BuyExperienceBoostResult;
import kotlin.jvm.functions.Function2;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import ru.elementcraft.clans.model.entity.PlayerData;
import net.kyori.adventure.text.Component;
import ru.elementcraft.clans.model.entity.ClanData;
import java.util.UUID;
import java.util.Set;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import org.bukkit.Material;
import kotlin.collections.CollectionsKt;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import kotlin.jvm.functions.Function0;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import ru.boomearo.menuinv.api.InventoryPage;
import kotlin.Unit;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.Formatter;
import kotlin.jvm.functions.Function1;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import java.util.Iterator;
import ru.boomearo.menuinv.api.TemplatePage;
import java.util.Map;
import kotlin.jvm.functions.Function3;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.boomearo.menuinv.api.PluginPage;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import ru.elementcraft.clans.view.MenuService;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Provider;
import ru.elementcraft.clans.configuration.Configuration;
import ru.elementcraft.clans.view.ViewService;
import ru.elementcraft.commons.paper.NamelessPluginPage;
import org.bukkit.Server;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import ru.elementcraft.clans.configuration.MenusConfiguration;
import ru.elementcraft.clans.controller.ClanController;
import ru.elementcraft.clans.controller.DataService;
import ru.elementcraft.clans.configuration.gui.BoostShopGuiConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.clans.model.menu.ElementClansMenu;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000z
                                                   \u0002\u0018\u0002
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
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001B\u008d\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0005\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010!\u001a\u00020"H\u0016J\u0018\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002J\u0018\u0010)\u001a\u00020"2\u0006\u0010'\u001a\u00020(2\u0006\u0010%\u001a\u00020&H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001f\u0010 ¨\u0006*""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/BuyBoostMenu;", "Lru/elementcraft/clans/model/menu/ElementClansMenu;", "plugin", "Lorg/bukkit/plugin/Plugin;", "boostShopGuiConfiguration", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/gui/BoostShopGuiConfiguration;", "dataService", "Lru/elementcraft/clans/controller/DataService;", "clanController", "Lru/elementcraft/clans/controller/ClanController;", "menus", "Lru/elementcraft/clans/configuration/MenusConfiguration;", "messages", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "server", "Lorg/bukkit/Server;", "viewService", "Lru/elementcraft/clans/view/ViewService;", "configurationProvider", "Lru/elementcraft/clans/configuration/Configuration;", "menusConfiguration", "menuService", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "Lru/elementcraft/clans/view/MenuService;", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/clans/controller/DataService;Lru/elementcraft/clans/controller/ClanController;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/Server;Lru/elementcraft/clans/view/ViewService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Ljakarta/inject/Provider;Lorg/slf4j/Logger;)V", "root", "Lru/elementcraft/commons/paper/NamelessPluginPage;", "getRoot", "()Lru/elementcraft/commons/paper/NamelessPluginPage;", "reload", "", "createBoostIcon", "Lorg/bukkit/inventory/ItemStack;", "product", "Lru/elementcraft/clans/configuration/gui/BoostShopGuiConfiguration$Product;", "player", "Lorg/bukkit/entity/Player;", "buyBoost", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        BuyBoostMenu.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 BuyBoostMenu.kt
                        ru/elementcraft/clans/model/menu/impl/BuyBoostMenu
                        + 2 _Maps.kt
                        kotlin/collections/MapsKt___MapsKt
                        + 3 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,119:1
                        216#2,2:120
                        1557#3:122
                        1628#3,3:123
                        1863#3,2:126
                        *S KotlinDebug
                        *F
                        + 1 BuyBoostMenu.kt
                        ru/elementcraft/clans/model/menu/impl/BuyBoostMenu
                        *L
                        54#1:120,2
                        94#1:122
                        94#1:123,3
                        94#1:126,2
                        *E
                        """ })
public final class BuyBoostMenu extends ElementClansMenu
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final ConfigurationProvider<BoostShopGuiConfiguration> boostShopGuiConfiguration;
    @NotNull
    private final DataService dataService;
    @NotNull
    private final ClanController clanController;
    @NotNull
    private final ConfigurationProvider<MenusConfiguration> menus;
    @NotNull
    private final ConfigurationProvider<MessagesConfiguration> messages;
    @NotNull
    private final Server server;
    @NotNull
    private final NamelessPluginPage root;
    
    @Inject
    public BuyBoostMenu(@NotNull final Plugin plugin, @NotNull final ConfigurationProvider<BoostShopGuiConfiguration> boostShopGuiConfiguration, @NotNull final DataService dataService, @NotNull final ClanController clanController, @NotNull final ConfigurationProvider<MenusConfiguration> menus, @NotNull final ConfigurationProvider<MessagesConfiguration> messages, @NotNull final Server server, @NotNull final ViewService viewService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ConfigurationProvider<MenusConfiguration> menusConfiguration, @NotNull final Provider<MenuService> menuService, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)boostShopGuiConfiguration, "boostShopGuiConfiguration");
        Intrinsics.checkNotNullParameter((Object)dataService, "dataService");
        Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
        Intrinsics.checkNotNullParameter((Object)menus, "menus");
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)viewService, "viewService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)menusConfiguration, "menusConfiguration");
        Intrinsics.checkNotNullParameter((Object)menuService, "menuService");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        super(viewService, configurationProvider, menuService, menusConfiguration, logger);
        this.plugin = plugin;
        this.boostShopGuiConfiguration = boostShopGuiConfiguration;
        this.dataService = dataService;
        this.clanController = clanController;
        this.menus = menus;
        this.messages = messages;
        this.server = server;
        this.root = new NamelessPluginPage(this.plugin);
    }
    
    @NotNull
    public final NamelessPluginPage getRoot() {
        return this.root;
    }
    
    @Override
    public void reload() {
        final BoostShopGuiConfiguration $this$reload_u24lambda_u245 = (BoostShopGuiConfiguration)this.boostShopGuiConfiguration.get();
        final int n = 0;
        final TemplatePage page = $this$reload_u24lambda_u245.getTemplate().registerMenu(this.plugin, (PluginPage)this.root, new TagResolver[0]);
        ElementClansMenu.createStaticButton$default(this, page, $this$reload_u24lambda_u245.getTemplate(), '<', null, BuyBoostMenu::reload$lambda$5$lambda$1, 4, null);
        final Map $this$forEach$iv = $this$reload_u24lambda_u245.getProducts();
        final int $i$f$forEach = 0;
        for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry;
            final int n2 = 0;
            final char symbol = (char)entry.getKey();
            final BoostShopGuiConfiguration.Product product = (BoostShopGuiConfiguration.Product)entry.getValue();
            ElementClansMenu.createAsyncButton$default(this, page, product.getIcon(), symbol, BuyBoostMenu::reload$lambda$5$lambda$4$lambda$2, BuyBoostMenu::reload$lambda$5$lambda$4$lambda$3, false, 16, null);
        }
    }
    
    private final ItemStack createBoostIcon(final BoostShopGuiConfiguration.Product product, final Player player) {
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ItemStack>)BuyBoostMenu::createBoostIcon$lambda$6);
    }
    
    private final void buyBoost(final Player player, final BoostShopGuiConfiguration.Product product) {
        ((MenuService)this.getMenuService().get()).openConfirmationMenu(player, ExtensionsKt.parseMiniMessage$default(((BoostShopGuiConfiguration)this.boostShopGuiConfiguration.get()).getConfirmationBuyBoost(), new TagResolver[] { Formatter.number("number", (Number)product.getAmount()), Formatter.number("price", (Number)(product.getAmount() * ((Configuration)this.getConfigurationProvider().get()).getExpBoostPrice())) }, (MiniMessage)null, 2, (Object)null)).thenAcceptSync(BuyBoostMenu::buyBoost$lambda$14);
    }
    
    private static final Unit reload$lambda$5$lambda$1$lambda$0(final BuyBoostMenu this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openMainMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$5$lambda$1(final BuyBoostMenu this$0, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)BuyBoostMenu::reload$lambda$5$lambda$1$lambda$0);
        return Unit.INSTANCE;
    }
    
    private static final ItemStack reload$lambda$5$lambda$4$lambda$2(final BuyBoostMenu this$0, final BoostShopGuiConfiguration.Product $product, final ItemConfiguration <unused var>, final InventoryPage <unused var>, final Player player) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        return this$0.createBoostIcon($product, player);
    }
    
    private static final Unit reload$lambda$5$lambda$4$lambda$3(final BuyBoostMenu this$0, final BoostShopGuiConfiguration.Product $product, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.buyBoost(player, $product);
        return Unit.INSTANCE;
    }
    
    private static final ItemStack createBoostIcon$lambda$6(final Player $player, final BuyBoostMenu this$0, final BoostShopGuiConfiguration.Product $product, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan2 = $this$read.player(uniqueId).getClan();
        if (clan2 == null) {
            return this$0.getAccessRestrictedButton();
        }
        final ClanData clan = clan2;
        final double currentBoost = this$0.clanController.getPassiveExpGainPerMinute(clan.getExperienceBoostCount());
        final double futureBoost = this$0.clanController.getPassiveExpGainPerMinute(clan.getExperienceBoostCount() + $product.getAmount());
        final double boostToGive = futureBoost - currentBoost;
        return ItemConfiguration.copy$default($product.getIcon(), (Material)null, 0, (ComponentWrapper)null, ExtensionsKt.wrap(ExtensionsKt.replace(ExtensionsKt.replace(ExtensionsKt.replace(CollectionsKt.asSequence((Iterable)$product.getIcon().getLore()), "%boost_to_give%", (Number)boostToGive), "%current_boost%", (Number)currentBoost), "%future_boost%", (Number)futureBoost)), (Set)null, (Map)null, (String)null, (Short)null, (Map)null, 503, (Object)null).toItem();
    }
    
    private static final Unit buyBoost$lambda$13$lambda$12$lambda$9(final BoostShopGuiConfiguration.Product $product, final Player $player, final BuyBoostMenu this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   ru/elementcraft/clans/configuration/gui/BoostShopGuiConfiguration$Product.getCommands:()Ljava/util/List;
        //     4: checkcast       Ljava/lang/Iterable;
        //     7: astore_3        /* $this$map$iv */
        //     8: iconst_0       
        //     9: istore          $i$f$map
        //    11: aload_3         /* $this$map$iv */
        //    12: astore          5
        //    14: new             Ljava/util/ArrayList;
        //    17: dup            
        //    18: aload_3         /* $this$map$iv */
        //    19: bipush          10
        //    21: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    24: invokespecial   java/util/ArrayList.<init>:(I)V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore          destination$iv$iv
        //    32: iconst_0       
        //    33: istore          $i$f$mapTo
        //    35: aload           $this$mapTo$iv$iv
        //    37: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    42: astore          8
        //    44: aload           8
        //    46: invokeinterface java/util/Iterator.hasNext:()Z
        //    51: ifeq            113
        //    54: aload           8
        //    56: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    61: astore          item$iv$iv
        //    63: aload           destination$iv$iv
        //    65: aload           item$iv$iv
        //    67: checkcast       Ljava/lang/String;
        //    70: astore          10
        //    72: astore          12
        //    74: iconst_0       
        //    75: istore          $i$a$-map-BuyBoostMenu$buyBoost$1$1$1$1
        //    77: aload           it
        //    79: ldc_w           "%player%"
        //    82: aload_1         /* $player */
        //    83: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //    88: dup            
        //    89: ldc_w           "getName(...)"
        //    92: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    95: iconst_0       
        //    96: iconst_4       
        //    97: aconst_null    
        //    98: invokestatic    kotlin/text/StringsKt.replace$default:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
        //   101: aload           12
        //   103: swap           
        //   104: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   109: pop            
        //   110: goto            44
        //   113: aload           destination$iv$iv
        //   115: checkcast       Ljava/util/List;
        //   118: nop            
        //   119: checkcast       Ljava/lang/Iterable;
        //   122: astore_3       
        //   123: nop            
        //   124: iconst_0       
        //   125: istore          $i$f$forEach
        //   127: aload_3         /* $this$forEach$iv */
        //   128: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   133: astore          5
        //   135: aload           5
        //   137: invokeinterface java/util/Iterator.hasNext:()Z
        //   142: ifeq            193
        //   145: aload           5
        //   147: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   152: astore          element$iv
        //   154: aload           element$iv
        //   156: checkcast       Ljava/lang/String;
        //   159: astore          it
        //   161: iconst_0       
        //   162: istore          $i$a$-forEach-BuyBoostMenu$buyBoost$1$1$1$2
        //   164: aload_2         /* this$0 */
        //   165: getfield        ru/elementcraft/clans/model/menu/impl/BuyBoostMenu.server:Lorg/bukkit/Server;
        //   168: invokeinterface org/bukkit/Server.getConsoleSender:()Lorg/bukkit/command/ConsoleCommandSender;
        //   173: dup            
        //   174: ldc_w           "getConsoleSender(...)"
        //   177: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   180: checkcast       Lorg/bukkit/command/CommandSender;
        //   183: aload           it
        //   185: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.dispatchCommand:(Lorg/bukkit/command/CommandSender;Ljava/lang/String;)V
        //   188: nop            
        //   189: nop            
        //   190: goto            135
        //   193: nop            
        //   194: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   197: areturn        
        //    MethodParameters:
        //  Name      Flags      
        //  --------  ---------
        //  $product  SYNTHETIC
        //  $player   SYNTHETIC
        //  this$0    SYNTHETIC
        //    StackMapTable: 00 04 FF 00 2C 00 09 07 00 4A 07 01 88 07 00 02 07 01 B1 01 07 01 B1 07 01 E8 01 07 00 C1 00 00 FB 00 44 FF 00 15 00 07 07 00 4A 07 01 88 07 00 02 07 01 B1 01 07 00 C1 07 02 00 00 00 39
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
    
    private static final Unit buyBoost$lambda$13$lambda$12$lambda$11$lambda$10(final Component $message, final PlayerData <unused var>, final Player player) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        player.sendMessage($message);
        return Unit.INSTANCE;
    }
    
    private static final Unit buyBoost$lambda$13$lambda$12(final Boolean $isConfirmed, final BuyBoostMenu this$0, final Player $player, final BoostShopGuiConfiguration.Product $product) {
        if ($isConfirmed) {
            final ClanController clanController = this$0.clanController;
            final UUID uniqueId = $player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
            final BuyExperienceBoostResult result = clanController.buyExpBoost(uniqueId, $product.getAmount());
            ExtensionsKt.runSync(BuyBoostMenu::buyBoost$lambda$13$lambda$12$lambda$9);
            final Component message = ExtensionsKt.parseMiniMessage$default(((MessagesConfiguration)this$0.messages.get()).getClanMemberBoughtExperienceBoost(), new TagResolver[] { Formatter.number("number", (Number)$product.getAmount()), (TagResolver)Placeholder.unparsed("player", $player.getName()), Formatter.number("old_exp", (Number)this$0.clanController.getPassiveExpGainPerMinute(result.getNewBoostCount() - $product.getAmount())), Formatter.number("new_exp", (Number)this$0.clanController.getPassiveExpGainPerMinute(result.getNewBoostCount())) }, (MiniMessage)null, 2, (Object)null);
            final int n = 0;
            this$0.clanController.forEachOnlineMember(result.getClanId(), (Function2<? super PlayerData, ? super Player, Unit>)BuyBoostMenu::buyBoost$lambda$13$lambda$12$lambda$11$lambda$10);
        }
        ((MenuService)this$0.getMenuService().get()).openBuyBoostsMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit buyBoost$lambda$13(final BuyBoostMenu this$0, final Player $player, final BoostShopGuiConfiguration.Product $product, final Boolean isConfirmed) {
        this$0.callAndHandleAsync($player, (Function0<Unit>)BuyBoostMenu::buyBoost$lambda$13$lambda$12);
        return Unit.INSTANCE;
    }
    
    private static final void buyBoost$lambda$14(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
}
