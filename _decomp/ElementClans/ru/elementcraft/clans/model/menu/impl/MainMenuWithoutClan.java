// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.menu.impl;

import ru.elementcraft.commons.paper.ExtensionsKt;
import org.bukkit.command.CommandSender;
import kotlin.jvm.functions.Function0;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import kotlin.Unit;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.InventoryPage;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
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
import ru.elementcraft.clans.controller.ClanController;
import org.bukkit.Server;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.configuration.MenusConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.clans.model.menu.ElementClansMenu;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000r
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
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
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
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001Bi\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u001c\u001a\u00020\u001dH\u0016J \u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J \u0010&\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006'""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/MainMenuWithoutClan;", "Lru/elementcraft/clans/model/menu/ElementClansMenu;", "menus", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MenusConfiguration;", "messages", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "plugin", "Lorg/bukkit/plugin/Plugin;", "server", "Lorg/bukkit/Server;", "menuService", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "Lru/elementcraft/clans/view/MenuService;", "clanController", "Lru/elementcraft/clans/controller/ClanController;", "viewService", "Lru/elementcraft/clans/view/ViewService;", "configurationProvider", "Lru/elementcraft/clans/configuration/Configuration;", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/plugin/Plugin;Lorg/bukkit/Server;Ljakarta/inject/Provider;Lru/elementcraft/clans/controller/ClanController;Lru/elementcraft/clans/view/ViewService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/slf4j/Logger;)V", "root", "Lru/elementcraft/commons/paper/NamelessPluginPage;", "getRoot", "()Lru/elementcraft/commons/paper/NamelessPluginPage;", "reload", "", "createExpTopButton", "Lorg/bukkit/inventory/ItemStack;", "item", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "page", "Lru/boomearo/menuinv/api/InventoryPage;", "player", "Lorg/bukkit/entity/Player;", "createRatingTopButton", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        MainMenuWithoutClan.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 MainMenuWithoutClan.kt
                        ru/elementcraft/clans/model/menu/impl/MainMenuWithoutClan
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 3 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,127:1
                        1567#2:128
                        1598#2,4:129
                        1863#2:133
                        1864#2:135
                        1567#2:136
                        1598#2,4:137
                        1863#2,2:141
                        1#3:134
                        *S KotlinDebug
                        *F
                        + 1 MainMenuWithoutClan.kt
                        ru/elementcraft/clans/model/menu/impl/MainMenuWithoutClan
                        *L
                        90#1:128
                        90#1:129,4
                        95#1:133
                        95#1:135
                        111#1:136
                        111#1:137,4
                        116#1:141,2
                        *E
                        """ })
public final class MainMenuWithoutClan extends ElementClansMenu
{
    @NotNull
    private final ConfigurationProvider<MenusConfiguration> menus;
    @NotNull
    private final ConfigurationProvider<MessagesConfiguration> messages;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final Server server;
    @NotNull
    private final ClanController clanController;
    @NotNull
    private final NamelessPluginPage root;
    
    @Inject
    public MainMenuWithoutClan(@NotNull final ConfigurationProvider<MenusConfiguration> menus, @NotNull final ConfigurationProvider<MessagesConfiguration> messages, @NotNull final Plugin plugin, @NotNull final Server server, @NotNull final Provider<MenuService> menuService, @NotNull final ClanController clanController, @NotNull final ViewService viewService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)menus, "menus");
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)menuService, "menuService");
        Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
        Intrinsics.checkNotNullParameter((Object)viewService, "viewService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        super(viewService, configurationProvider, menuService, menus, logger);
        this.menus = menus;
        this.messages = messages;
        this.plugin = plugin;
        this.server = server;
        this.clanController = clanController;
        this.root = new NamelessPluginPage(this.plugin);
    }
    
    @NotNull
    public final NamelessPluginPage getRoot() {
        return this.root;
    }
    
    @Override
    public void reload() {
        final MenuTemplate $this$reload_u24lambda_u2410 = ((MenusConfiguration)this.menus.get()).getWithoutClan();
        final int n = 0;
        ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createAsyncButton$default(this, ElementClansMenu.createAsyncButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, $this$reload_u24lambda_u2410.registerMenu(this.plugin, (PluginPage)this.root, new TagResolver[0]), $this$reload_u24lambda_u2410, 'C', null, MainMenuWithoutClan::reload$lambda$10$lambda$1, 4, null), $this$reload_u24lambda_u2410, 'L', null, MainMenuWithoutClan::reload$lambda$10$lambda$3, 4, null), $this$reload_u24lambda_u2410, 'E', MainMenuWithoutClan::reload$lambda$10$lambda$4, MainMenuWithoutClan::reload$lambda$10$lambda$5, false, 16, null), $this$reload_u24lambda_u2410, 'R', MainMenuWithoutClan::reload$lambda$10$lambda$6, MainMenuWithoutClan::reload$lambda$10$lambda$7, false, 16, null), $this$reload_u24lambda_u2410, '?', null, MainMenuWithoutClan::reload$lambda$10$lambda$9, 4, null);
    }
    
    private final ItemStack createExpTopButton(final ItemConfiguration item, final InventoryPage page, final Player player) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/clans/model/menu/impl/MainMenuWithoutClan.clanController:Lru/elementcraft/clans/controller/ClanController;
        //     4: iconst_0       
        //     5: iconst_5       
        //     6: iconst_1       
        //     7: anewarray       Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //    10: astore          5
        //    12: aload           5
        //    14: iconst_0       
        //    15: getstatic       ru/elementcraft/clans/model/ClanDataSnapshot$Parameters.FETCH_MEMBERS_COUNT:Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //    18: aastore        
        //    19: aload           5
        //    21: invokeinterface ru/elementcraft/clans/controller/ClanController.getClanTopByExperience:(II[Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;)Ljava/util/List;
        //    26: checkcast       Ljava/lang/Iterable;
        //    29: astore          5
        //    31: nop            
        //    32: iconst_0       
        //    33: istore          $i$f$mapIndexed
        //    35: aload           $this$mapIndexed$iv
        //    37: astore          7
        //    39: new             Ljava/util/ArrayList;
        //    42: dup            
        //    43: aload           $this$mapIndexed$iv
        //    45: bipush          10
        //    47: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    50: invokespecial   java/util/ArrayList.<init>:(I)V
        //    53: checkcast       Ljava/util/Collection;
        //    56: astore          destination$iv$iv
        //    58: iconst_0       
        //    59: istore          $i$f$mapIndexedTo
        //    61: iconst_0       
        //    62: istore          index$iv$iv
        //    64: aload           $this$mapIndexedTo$iv$iv
        //    66: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    71: astore          11
        //    73: aload           11
        //    75: invokeinterface java/util/Iterator.hasNext:()Z
        //    80: ifeq            151
        //    83: aload           11
        //    85: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    90: astore          item$iv$iv
        //    92: aload           destination$iv$iv
        //    94: iload           index$iv$iv
        //    96: iinc            index$iv$iv, 1
        //    99: istore          13
        //   101: iload           13
        //   103: ifge            109
        //   106: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   109: iload           13
        //   111: aload           item$iv$iv
        //   113: checkcast       Lru/elementcraft/clans/model/ClanDataSnapshot;
        //   116: astore          14
        //   118: istore          15
        //   120: astore          22
        //   122: iconst_0       
        //   123: istore          $i$a$-mapIndexed-MainMenuWithoutClan$createExpTopButton$top$1
        //   125: aload_0         /* this */
        //   126: invokevirtual   ru/elementcraft/clans/model/menu/impl/MainMenuWithoutClan.getViewService:()Lru/elementcraft/clans/view/ViewService;
        //   129: iload           index
        //   131: iconst_1       
        //   132: iadd           
        //   133: i2l            
        //   134: aload           clan
        //   136: invokevirtual   ru/elementcraft/clans/view/ViewService.formatExpTopLine:(JLru/elementcraft/clans/model/ClanDataSnapshot;)Lnet/kyori/adventure/text/Component;
        //   139: aload           22
        //   141: swap           
        //   142: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   147: pop            
        //   148: goto            73
        //   151: aload           destination$iv$iv
        //   153: checkcast       Ljava/util/List;
        //   156: nop            
        //   157: astore          top
        //   159: aconst_null    
        //   160: astore          lore
        //   162: aload_1         /* item */
        //   163: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.getLore:()Ljava/util/List;
        //   166: astore          lore
        //   168: new             Lkotlin/ranges/IntRange;
        //   171: dup            
        //   172: iconst_1       
        //   173: iconst_5       
        //   174: invokespecial   kotlin/ranges/IntRange.<init>:(II)V
        //   177: checkcast       Ljava/lang/Iterable;
        //   180: astore          $this$forEach$iv
        //   182: iconst_0       
        //   183: istore          $i$f$forEach
        //   185: aload           $this$forEach$iv
        //   187: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   192: astore          8
        //   194: aload           8
        //   196: invokeinterface java/util/Iterator.hasNext:()Z
        //   201: ifeq            351
        //   204: aload           8
        //   206: checkcast       Lkotlin/collections/IntIterator;
        //   209: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //   212: istore          element$iv
        //   214: iload           element$iv
        //   216: istore          topPosition
        //   218: iconst_0       
        //   219: istore          $i$a$-forEach-MainMenuWithoutClan$createExpTopButton$1
        //   221: aload           lore
        //   223: checkcast       Ljava/util/Collection;
        //   226: iconst_1       
        //   227: anewarray       Lkotlin/Pair;
        //   230: astore          12
        //   232: aload           12
        //   234: iconst_0       
        //   235: iload           topPosition
        //   237: invokedynamic   BootstrapMethod #7, makeConcatWithConstants:(I)Ljava/lang/String;
        //   242: aload           top
        //   244: astore          13
        //   246: iload           topPosition
        //   248: iconst_1       
        //   249: isub           
        //   250: istore          14
        //   252: iconst_0       
        //   253: iload           14
        //   255: if_icmpgt       278
        //   258: iload           14
        //   260: aload           13
        //   262: invokeinterface java/util/List.size:()I
        //   267: if_icmpge       274
        //   270: iconst_1       
        //   271: goto            279
        //   274: iconst_0       
        //   275: goto            279
        //   278: iconst_0       
        //   279: ifeq            294
        //   282: aload           13
        //   284: iload           14
        //   286: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   291: goto            335
        //   294: iload           14
        //   296: istore          15
        //   298: astore          16
        //   300: istore          17
        //   302: astore          18
        //   304: astore          19
        //   306: iconst_0       
        //   307: istore          $i$a$-getOrElse-MainMenuWithoutClan$createExpTopButton$1$1
        //   309: invokestatic    net/kyori/adventure/text/Component.empty:()Lnet/kyori/adventure/text/TextComponent;
        //   312: dup            
        //   313: ldc_w           "empty(...)"
        //   316: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   319: checkcast       Lnet/kyori/adventure/text/Component;
        //   322: astore          21
        //   324: aload           19
        //   326: aload           18
        //   328: iload           17
        //   330: aload           16
        //   332: aload           21
        //   334: nop            
        //   335: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   338: aastore        
        //   339: aload           12
        //   341: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.replaceComponent:(Ljava/util/Collection;[Lkotlin/Pair;)Ljava/util/List;
        //   344: astore          lore
        //   346: nop            
        //   347: nop            
        //   348: goto            194
        //   351: nop            
        //   352: aload_1         /* item */
        //   353: aconst_null    
        //   354: iconst_0       
        //   355: aconst_null    
        //   356: aload           lore
        //   358: checkcast       Ljava/lang/Iterable;
        //   361: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //   364: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.wrap:(Lkotlin/sequences/Sequence;)Ljava/util/List;
        //   367: aconst_null    
        //   368: aconst_null    
        //   369: aconst_null    
        //   370: aconst_null    
        //   371: aconst_null    
        //   372: sipush          503
        //   375: aconst_null    
        //   376: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.copy$default:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lorg/bukkit/Material;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Short;Ljava/util/Map;ILjava/lang/Object;)Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   379: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.toItem:()Lorg/bukkit/inventory/ItemStack;
        //   382: areturn        
        //    MethodParameters:
        //  Name    Flags  
        //  ------  -----
        //  item    
        //  page    
        //  player  
        //    StackMapTable: 00 0A FF 00 49 00 0C 07 00 02 07 00 EC 07 00 EE 07 00 F0 00 07 00 D9 01 07 00 D9 07 00 E6 01 01 07 00 F2 00 00 FF 00 23 00 0E 07 00 02 07 00 EC 07 00 EE 07 00 F0 00 07 00 D9 01 07 00 D9 07 00 E6 01 01 07 00 F2 07 00 FE 01 00 01 07 00 E6 F9 00 29 FF 00 2A 00 0B 07 00 02 07 00 EC 07 00 EE 07 00 F0 07 01 0E 07 01 0E 07 00 D9 01 07 00 F2 01 01 00 00 FF 00 4F 00 0F 07 00 02 07 00 EC 07 00 EE 07 00 F0 07 01 0E 07 01 0E 07 00 D9 01 07 00 F2 01 01 01 07 01 30 07 01 0E 01 00 04 07 00 E6 07 01 30 01 07 01 32 FF 00 03 00 0F 07 00 02 07 00 EC 07 00 EE 07 00 F0 07 01 0E 07 01 0E 07 00 D9 01 07 00 F2 01 01 01 07 01 30 07 01 0E 01 00 04 07 00 E6 07 01 30 01 07 01 32 FF 00 00 00 0F 07 00 02 07 00 EC 07 00 EE 07 00 F0 07 01 0E 07 01 0E 07 00 D9 01 07 00 F2 01 01 01 07 01 30 07 01 0E 01 00 05 07 00 E6 07 01 30 01 07 01 32 01 FF 00 0E 00 0F 07 00 02 07 00 EC 07 00 EE 07 00 F0 07 01 0E 07 01 0E 07 00 D9 01 07 00 F2 01 01 01 07 01 30 07 01 0E 01 00 04 07 00 E6 07 01 30 01 07 01 32 FF 00 28 00 0F 07 00 02 07 00 EC 07 00 EE 07 00 F0 07 01 0E 07 01 0E 07 00 D9 01 07 00 F2 01 01 01 07 01 30 07 01 0E 01 00 05 07 00 E6 07 01 30 01 07 01 32 07 00 FE FF 00 0F 00 0B 07 00 02 07 00 EC 07 00 EE 07 00 F0 07 01 0E 07 01 0E 07 00 D9 01 07 00 F2 01 01 00 00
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
    
    private final ItemStack createRatingTopButton(final ItemConfiguration item, final InventoryPage page, final Player player) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/clans/model/menu/impl/MainMenuWithoutClan.clanController:Lru/elementcraft/clans/controller/ClanController;
        //     4: iconst_0       
        //     5: iconst_5       
        //     6: iconst_2       
        //     7: anewarray       Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //    10: astore          5
        //    12: aload           5
        //    14: iconst_0       
        //    15: getstatic       ru/elementcraft/clans/model/ClanDataSnapshot$Parameters.FETCH_MEMBERS_COUNT:Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //    18: aastore        
        //    19: aload           5
        //    21: iconst_1       
        //    22: getstatic       ru/elementcraft/clans/model/ClanDataSnapshot$Parameters.FETCH_TOTAL_RATING:Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //    25: aastore        
        //    26: aload           5
        //    28: invokeinterface ru/elementcraft/clans/controller/ClanController.getRatingTop:(II[Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;)Ljava/util/List;
        //    33: checkcast       Ljava/lang/Iterable;
        //    36: astore          5
        //    38: nop            
        //    39: iconst_0       
        //    40: istore          $i$f$mapIndexed
        //    42: aload           $this$mapIndexed$iv
        //    44: astore          7
        //    46: new             Ljava/util/ArrayList;
        //    49: dup            
        //    50: aload           $this$mapIndexed$iv
        //    52: bipush          10
        //    54: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    57: invokespecial   java/util/ArrayList.<init>:(I)V
        //    60: checkcast       Ljava/util/Collection;
        //    63: astore          destination$iv$iv
        //    65: iconst_0       
        //    66: istore          $i$f$mapIndexedTo
        //    68: iconst_0       
        //    69: istore          index$iv$iv
        //    71: aload           $this$mapIndexedTo$iv$iv
        //    73: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    78: astore          11
        //    80: aload           11
        //    82: invokeinterface java/util/Iterator.hasNext:()Z
        //    87: ifeq            160
        //    90: aload           11
        //    92: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    97: astore          item$iv$iv
        //    99: aload           destination$iv$iv
        //   101: iload           index$iv$iv
        //   103: iinc            index$iv$iv, 1
        //   106: istore          13
        //   108: iload           13
        //   110: ifge            116
        //   113: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   116: iload           13
        //   118: aload           item$iv$iv
        //   120: checkcast       Lru/elementcraft/clans/model/ClanDataSnapshot;
        //   123: astore          14
        //   125: istore          15
        //   127: astore          22
        //   129: iconst_0       
        //   130: istore          $i$a$-mapIndexed-MainMenuWithoutClan$createRatingTopButton$top$1
        //   132: aload_0         /* this */
        //   133: invokevirtual   ru/elementcraft/clans/model/menu/impl/MainMenuWithoutClan.getViewService:()Lru/elementcraft/clans/view/ViewService;
        //   136: iload           index
        //   138: iconst_1       
        //   139: iadd           
        //   140: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   143: aload           clan
        //   145: invokevirtual   ru/elementcraft/clans/view/ViewService.formatRatingTopLine:(Ljava/lang/Integer;Lru/elementcraft/clans/model/ClanDataSnapshot;)Lnet/kyori/adventure/text/Component;
        //   148: aload           22
        //   150: swap           
        //   151: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   156: pop            
        //   157: goto            80
        //   160: aload           destination$iv$iv
        //   162: checkcast       Ljava/util/List;
        //   165: nop            
        //   166: astore          top
        //   168: aconst_null    
        //   169: astore          lore
        //   171: aload_1         /* item */
        //   172: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.getLore:()Ljava/util/List;
        //   175: astore          lore
        //   177: new             Lkotlin/ranges/IntRange;
        //   180: dup            
        //   181: iconst_1       
        //   182: iconst_5       
        //   183: invokespecial   kotlin/ranges/IntRange.<init>:(II)V
        //   186: checkcast       Ljava/lang/Iterable;
        //   189: astore          $this$forEach$iv
        //   191: iconst_0       
        //   192: istore          $i$f$forEach
        //   194: aload           $this$forEach$iv
        //   196: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   201: astore          8
        //   203: aload           8
        //   205: invokeinterface java/util/Iterator.hasNext:()Z
        //   210: ifeq            360
        //   213: aload           8
        //   215: checkcast       Lkotlin/collections/IntIterator;
        //   218: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //   221: istore          element$iv
        //   223: iload           element$iv
        //   225: istore          topPosition
        //   227: iconst_0       
        //   228: istore          $i$a$-forEach-MainMenuWithoutClan$createRatingTopButton$1
        //   230: aload           lore
        //   232: checkcast       Ljava/util/Collection;
        //   235: iconst_1       
        //   236: anewarray       Lkotlin/Pair;
        //   239: astore          12
        //   241: aload           12
        //   243: iconst_0       
        //   244: iload           topPosition
        //   246: invokedynamic   BootstrapMethod #7, makeConcatWithConstants:(I)Ljava/lang/String;
        //   251: aload           top
        //   253: astore          13
        //   255: iload           topPosition
        //   257: iconst_1       
        //   258: isub           
        //   259: istore          14
        //   261: iconst_0       
        //   262: iload           14
        //   264: if_icmpgt       287
        //   267: iload           14
        //   269: aload           13
        //   271: invokeinterface java/util/List.size:()I
        //   276: if_icmpge       283
        //   279: iconst_1       
        //   280: goto            288
        //   283: iconst_0       
        //   284: goto            288
        //   287: iconst_0       
        //   288: ifeq            303
        //   291: aload           13
        //   293: iload           14
        //   295: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   300: goto            344
        //   303: iload           14
        //   305: istore          15
        //   307: astore          16
        //   309: istore          17
        //   311: astore          18
        //   313: astore          19
        //   315: iconst_0       
        //   316: istore          $i$a$-getOrElse-MainMenuWithoutClan$createRatingTopButton$1$1
        //   318: invokestatic    net/kyori/adventure/text/Component.empty:()Lnet/kyori/adventure/text/TextComponent;
        //   321: dup            
        //   322: ldc_w           "empty(...)"
        //   325: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   328: checkcast       Lnet/kyori/adventure/text/Component;
        //   331: astore          21
        //   333: aload           19
        //   335: aload           18
        //   337: iload           17
        //   339: aload           16
        //   341: aload           21
        //   343: nop            
        //   344: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   347: aastore        
        //   348: aload           12
        //   350: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.replaceComponent:(Ljava/util/Collection;[Lkotlin/Pair;)Ljava/util/List;
        //   353: astore          lore
        //   355: nop            
        //   356: nop            
        //   357: goto            203
        //   360: nop            
        //   361: aload_1         /* item */
        //   362: aconst_null    
        //   363: iconst_0       
        //   364: aconst_null    
        //   365: aload           lore
        //   367: checkcast       Ljava/lang/Iterable;
        //   370: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //   373: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.wrap:(Lkotlin/sequences/Sequence;)Ljava/util/List;
        //   376: aconst_null    
        //   377: aconst_null    
        //   378: aconst_null    
        //   379: aconst_null    
        //   380: aconst_null    
        //   381: sipush          503
        //   384: aconst_null    
        //   385: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.copy$default:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lorg/bukkit/Material;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Short;Ljava/util/Map;ILjava/lang/Object;)Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   388: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.toItem:()Lorg/bukkit/inventory/ItemStack;
        //   391: areturn        
        //    MethodParameters:
        //  Name    Flags  
        //  ------  -----
        //  item    
        //  page    
        //  player  
        //    StackMapTable: 00 0A FF 00 50 00 0C 07 00 02 07 00 EC 07 00 EE 07 00 F0 00 07 00 D9 01 07 00 D9 07 00 E6 01 01 07 00 F2 00 00 FF 00 23 00 0E 07 00 02 07 00 EC 07 00 EE 07 00 F0 00 07 00 D9 01 07 00 D9 07 00 E6 01 01 07 00 F2 07 00 FE 01 00 01 07 00 E6 F9 00 2B FF 00 2A 00 0B 07 00 02 07 00 EC 07 00 EE 07 00 F0 07 01 0E 07 01 0E 07 00 D9 01 07 00 F2 01 01 00 00 FF 00 4F 00 0F 07 00 02 07 00 EC 07 00 EE 07 00 F0 07 01 0E 07 01 0E 07 00 D9 01 07 00 F2 01 01 01 07 01 30 07 01 0E 01 00 04 07 00 E6 07 01 30 01 07 01 32 FF 00 03 00 0F 07 00 02 07 00 EC 07 00 EE 07 00 F0 07 01 0E 07 01 0E 07 00 D9 01 07 00 F2 01 01 01 07 01 30 07 01 0E 01 00 04 07 00 E6 07 01 30 01 07 01 32 FF 00 00 00 0F 07 00 02 07 00 EC 07 00 EE 07 00 F0 07 01 0E 07 01 0E 07 00 D9 01 07 00 F2 01 01 01 07 01 30 07 01 0E 01 00 05 07 00 E6 07 01 30 01 07 01 32 01 FF 00 0E 00 0F 07 00 02 07 00 EC 07 00 EE 07 00 F0 07 01 0E 07 01 0E 07 00 D9 01 07 00 F2 01 01 01 07 01 30 07 01 0E 01 00 04 07 00 E6 07 01 30 01 07 01 32 FF 00 28 00 0F 07 00 02 07 00 EC 07 00 EE 07 00 F0 07 01 0E 07 01 0E 07 00 D9 01 07 00 F2 01 01 01 07 01 30 07 01 0E 01 00 05 07 00 E6 07 01 30 01 07 01 32 07 00 FE FF 00 0F 00 0B 07 00 02 07 00 EC 07 00 EE 07 00 F0 07 01 0E 07 01 0E 07 00 D9 01 07 00 F2 01 01 00 00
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
    
    private static final Unit reload$lambda$10$lambda$1$lambda$0(final MainMenuWithoutClan this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openClanCreationMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$10$lambda$1(final MainMenuWithoutClan this$0, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)MainMenuWithoutClan::reload$lambda$10$lambda$1$lambda$0);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$10$lambda$3$lambda$2(final MainMenuWithoutClan this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openHelpLevelsMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$10$lambda$3(final MainMenuWithoutClan this$0, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)MainMenuWithoutClan::reload$lambda$10$lambda$3$lambda$2);
        return Unit.INSTANCE;
    }
    
    private static final ItemStack reload$lambda$10$lambda$4(final MainMenuWithoutClan this$0, final ItemConfiguration item, final InventoryPage page, final Player player) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        return this$0.createExpTopButton(item, page, player);
    }
    
    private static final Unit reload$lambda$10$lambda$5(final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        page.close();
        ExtensionsKt.dispatchCommand((CommandSender)player, "c top exp");
        return Unit.INSTANCE;
    }
    
    private static final ItemStack reload$lambda$10$lambda$6(final MainMenuWithoutClan this$0, final ItemConfiguration item, final InventoryPage page, final Player player) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        return this$0.createRatingTopButton(item, page, player);
    }
    
    private static final Unit reload$lambda$10$lambda$7(final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        page.close();
        ExtensionsKt.dispatchCommand((CommandSender)player, "c top rating");
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$10$lambda$9$lambda$8(final MainMenuWithoutClan this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openHelpUpgradeMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$10$lambda$9(final MainMenuWithoutClan this$0, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)MainMenuWithoutClan::reload$lambda$10$lambda$9$lambda$8);
        return Unit.INSTANCE;
    }
}
