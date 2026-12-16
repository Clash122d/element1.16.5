// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.menu.impl;

import java.util.Map;
import me.lucko.helper.promise.Promise;
import ru.boomearo.menuinv.api.session.InventorySessionImpl;
import ru.boomearo.menuinv.api.session.InventorySession;
import kotlin.jvm.functions.Function0;
import ru.elementcraft.clans.model.Faction;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import kotlin.Unit;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import kotlin.jvm.functions.Function4;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.InventoryPage;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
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
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.configuration.MenusConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.clans.model.menu.ElementClansMenu;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000b
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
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
                                                   \u0002\b\u0002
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
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001!BY\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020	0\b\u0012\u0006\u0010
                                                   \u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0017\u001a\u00020\u0018H\u0016J \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006"""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/FactionSelectMenu;", "Lru/elementcraft/clans/model/menu/ElementClansMenu;", "menus", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MenusConfiguration;", "plugin", "Lorg/bukkit/plugin/Plugin;", "menuService", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "Lru/elementcraft/clans/view/MenuService;", "viewService", "Lru/elementcraft/clans/view/ViewService;", "configurationProvider", "Lru/elementcraft/clans/configuration/Configuration;", "menusConfiguration", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/plugin/Plugin;Ljakarta/inject/Provider;Lru/elementcraft/clans/view/ViewService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/slf4j/Logger;)V", "root", "Lru/elementcraft/commons/paper/NamelessPluginPage;", "getRoot", "()Lru/elementcraft/commons/paper/NamelessPluginPage;", "reload", "", "createFactionButton", "Lorg/bukkit/inventory/ItemStack;", "page", "Lru/boomearo/menuinv/api/InventoryPage;", "item", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "faction", "Lru/elementcraft/clans/model/Faction;", "Session", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        FactionSelectMenu.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 FactionSelectMenu.kt
                        ru/elementcraft/clans/model/menu/impl/FactionSelectMenu
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 3 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,100:1
                        1557#2:101
                        1628#2,3:102
                        1#3:105
                        *S KotlinDebug
                        *F
                        + 1 FactionSelectMenu.kt
                        ru/elementcraft/clans/model/menu/impl/FactionSelectMenu
                        *L
                        91#1:101
                        91#1:102,3
                        *E
                        """ })
public final class FactionSelectMenu extends ElementClansMenu
{
    @NotNull
    private final ConfigurationProvider<MenusConfiguration> menus;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final NamelessPluginPage root;
    
    @Inject
    public FactionSelectMenu(@NotNull final ConfigurationProvider<MenusConfiguration> menus, @NotNull final Plugin plugin, @NotNull final Provider<MenuService> menuService, @NotNull final ViewService viewService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ConfigurationProvider<MenusConfiguration> menusConfiguration, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)menus, "menus");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)menuService, "menuService");
        Intrinsics.checkNotNullParameter((Object)viewService, "viewService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)menusConfiguration, "menusConfiguration");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        super(viewService, configurationProvider, menuService, menusConfiguration, logger);
        this.menus = menus;
        this.plugin = plugin;
        this.root = new NamelessPluginPage(this.plugin);
    }
    
    @NotNull
    public final NamelessPluginPage getRoot() {
        return this.root;
    }
    
    @Override
    public void reload() {
        final MenuTemplate $this$reload_u24lambda_u2414 = ((MenusConfiguration)this.menus.get()).getSelectFaction();
        final int n = 0;
        this.createStaticButton(this.createStaticButton(this.createStaticButton(this.createStaticButton(ElementClansMenu.createStaticButton$default(this, $this$reload_u24lambda_u2414.registerMenu(this.plugin, (PluginPage)this.root, new TagResolver[0]), $this$reload_u24lambda_u2414, '<', null, FactionSelectMenu::reload$lambda$14$lambda$1, 4, null), $this$reload_u24lambda_u2414, 'A', (Function3<? super ItemConfiguration, ? super InventoryPage, ? super Player, ? extends ItemStack>)FactionSelectMenu::reload$lambda$14$lambda$2, (Function4<? super InventoryPage, ? super ItemIcon, ? super Player, ? super ClickType, Unit>)FactionSelectMenu::reload$lambda$14$lambda$4), $this$reload_u24lambda_u2414, 'W', (Function3<? super ItemConfiguration, ? super InventoryPage, ? super Player, ? extends ItemStack>)FactionSelectMenu::reload$lambda$14$lambda$5, (Function4<? super InventoryPage, ? super ItemIcon, ? super Player, ? super ClickType, Unit>)FactionSelectMenu::reload$lambda$14$lambda$7), $this$reload_u24lambda_u2414, 'E', (Function3<? super ItemConfiguration, ? super InventoryPage, ? super Player, ? extends ItemStack>)FactionSelectMenu::reload$lambda$14$lambda$8, (Function4<? super InventoryPage, ? super ItemIcon, ? super Player, ? super ClickType, Unit>)FactionSelectMenu::reload$lambda$14$lambda$10), $this$reload_u24lambda_u2414, 'F', (Function3<? super ItemConfiguration, ? super InventoryPage, ? super Player, ? extends ItemStack>)FactionSelectMenu::reload$lambda$14$lambda$11, (Function4<? super InventoryPage, ? super ItemIcon, ? super Player, ? super ClickType, Unit>)FactionSelectMenu::reload$lambda$14$lambda$13);
    }
    
    private final ItemStack createFactionButton(final InventoryPage page, final ItemConfiguration item, final Faction faction) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface ru/boomearo/menuinv/api/InventoryPage.getSession:()Lru/boomearo/menuinv/api/session/InventorySession;
        //     6: dup            
        //     7: ldc             "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.FactionSelectMenu.Session"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: checkcast       Lru/elementcraft/clans/model/menu/impl/FactionSelectMenu$Session;
        //    15: invokevirtual   ru/elementcraft/clans/model/menu/impl/FactionSelectMenu$Session.getFactionLeaderNames:()Ljava/util/Map;
        //    18: astore          leaders
        //    20: aload_2         /* item */
        //    21: aconst_null    
        //    22: iconst_0       
        //    23: aconst_null    
        //    24: aload_2         /* item */
        //    25: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.getLore:()Ljava/util/List;
        //    28: checkcast       Ljava/util/Collection;
        //    31: iconst_1       
        //    32: anewarray       Lkotlin/Pair;
        //    35: astore          5
        //    37: aload           5
        //    39: iconst_0       
        //    40: ldc             "%faction_leader_name%"
        //    42: aload           leaders
        //    44: aload_3         /* faction */
        //    45: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    50: checkcast       Ljava/lang/String;
        //    53: dup            
        //    54: ifnonnull       60
        //    57: pop            
        //    58: ldc             "?"
        //    60: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //    63: aastore        
        //    64: aload           5
        //    66: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.replacePlain:(Ljava/util/Collection;[Lkotlin/Pair;)Ljava/util/List;
        //    69: checkcast       Ljava/lang/Iterable;
        //    72: astore          5
        //    74: astore          17
        //    76: istore          16
        //    78: astore          15
        //    80: astore          14
        //    82: iconst_0       
        //    83: istore          $i$f$map
        //    85: aload           $this$map$iv
        //    87: astore          7
        //    89: new             Ljava/util/ArrayList;
        //    92: dup            
        //    93: aload           $this$map$iv
        //    95: bipush          10
        //    97: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   100: invokespecial   java/util/ArrayList.<init>:(I)V
        //   103: checkcast       Ljava/util/Collection;
        //   106: astore          destination$iv$iv
        //   108: iconst_0       
        //   109: istore          $i$f$mapTo
        //   111: aload           $this$mapTo$iv$iv
        //   113: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   118: astore          10
        //   120: aload           10
        //   122: invokeinterface java/util/Iterator.hasNext:()Z
        //   127: ifeq            170
        //   130: aload           10
        //   132: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   137: astore          item$iv$iv
        //   139: aload           destination$iv$iv
        //   141: aload           item$iv$iv
        //   143: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   146: astore          12
        //   148: astore          18
        //   150: iconst_0       
        //   151: istore          $i$a$-map-FactionSelectMenu$createFactionButton$1
        //   153: aload           it
        //   155: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapperKt.wrap:(Lnet/kyori/adventure/text/ComponentLike;)Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   158: aload           18
        //   160: swap           
        //   161: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   166: pop            
        //   167: goto            120
        //   170: aload           destination$iv$iv
        //   172: checkcast       Ljava/util/List;
        //   175: nop            
        //   176: astore          18
        //   178: aload           14
        //   180: aload           15
        //   182: iload           16
        //   184: aload           17
        //   186: aload           18
        //   188: aconst_null    
        //   189: aconst_null    
        //   190: aconst_null    
        //   191: aconst_null    
        //   192: aconst_null    
        //   193: sipush          503
        //   196: aconst_null    
        //   197: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.copy$default:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lorg/bukkit/Material;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Short;Ljava/util/Map;ILjava/lang/Object;)Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   200: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.toItem:()Lorg/bukkit/inventory/ItemStack;
        //   203: areturn        
        //    MethodParameters:
        //  Name     Flags  
        //  -------  -----
        //  page     
        //  item     
        //  faction  
        //    StackMapTable: 00 03 FF 00 3C 00 06 07 00 02 07 00 C4 07 00 D3 07 00 E8 07 00 DF 07 00 EA 00 09 07 00 D3 05 01 05 07 00 D9 07 00 EA 01 07 00 E4 07 00 E4 FF 00 3B 00 12 07 00 02 07 00 C4 07 00 D3 07 00 E8 07 00 DF 07 00 F8 01 07 00 F8 07 00 D9 01 07 01 09 00 00 00 07 00 D3 05 01 05 00 00 31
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
    
    private static final Unit reload$lambda$14$lambda$1$lambda$0(final FactionSelectMenu this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openMainMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$14$lambda$1(final FactionSelectMenu this$0, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)FactionSelectMenu::reload$lambda$14$lambda$1$lambda$0);
        return Unit.INSTANCE;
    }
    
    private static final ItemStack reload$lambda$14$lambda$2(final FactionSelectMenu this$0, final ItemConfiguration item, final InventoryPage page, final Player <unused var>) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        return this$0.createFactionButton(page, item, Faction.AIR);
    }
    
    private static final Unit reload$lambda$14$lambda$4(final InventoryPage page, final ItemIcon <unused var>, final Player <unused var>, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        page.close(true);
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.FactionSelectMenu.Session");
        final Session it = (Session)session;
        final int n = 0;
        it.getPromise().supply((Object)Faction.AIR);
        return Unit.INSTANCE;
    }
    
    private static final ItemStack reload$lambda$14$lambda$5(final FactionSelectMenu this$0, final ItemConfiguration item, final InventoryPage page, final Player <unused var>) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        return this$0.createFactionButton(page, item, Faction.WATER);
    }
    
    private static final Unit reload$lambda$14$lambda$7(final InventoryPage page, final ItemIcon <unused var>, final Player <unused var>, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        page.close(true);
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.FactionSelectMenu.Session");
        final Session it = (Session)session;
        final int n = 0;
        it.getPromise().supply((Object)Faction.WATER);
        return Unit.INSTANCE;
    }
    
    private static final ItemStack reload$lambda$14$lambda$8(final FactionSelectMenu this$0, final ItemConfiguration item, final InventoryPage page, final Player <unused var>) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        return this$0.createFactionButton(page, item, Faction.EARTH);
    }
    
    private static final Unit reload$lambda$14$lambda$10(final InventoryPage page, final ItemIcon <unused var>, final Player <unused var>, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        page.close(true);
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.FactionSelectMenu.Session");
        final Session it = (Session)session;
        final int n = 0;
        it.getPromise().supply((Object)Faction.EARTH);
        return Unit.INSTANCE;
    }
    
    private static final ItemStack reload$lambda$14$lambda$11(final FactionSelectMenu this$0, final ItemConfiguration item, final InventoryPage page, final Player <unused var>) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        return this$0.createFactionButton(page, item, Faction.FIRE);
    }
    
    private static final Unit reload$lambda$14$lambda$13(final InventoryPage page, final ItemIcon <unused var>, final Player <unused var>, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        page.close(true);
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.FactionSelectMenu.Session");
        final Session it = (Session)session;
        final int n = 0;
        it.getPromise().supply((Object)Faction.FIRE);
        return Unit.INSTANCE;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000 
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010$
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u0007\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\b\u0010	R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b
                                                       \u0010\u000bR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\b
                                                       \u0000\u001a\u0004\b\f\u0010¨\u0006\u000e""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/FactionSelectMenu$Session;", "Lru/boomearo/menuinv/api/session/InventorySessionImpl;", "promise", "Lme/lucko/helper/promise/Promise;", "Lru/elementcraft/clans/model/Faction;", "factionLeaderNames", "", "", "<init>", "(Lme/lucko/helper/promise/Promise;Ljava/util/Map;)V", "getPromise", "()Lme/lucko/helper/promise/Promise;", "getFactionLeaderNames", "()Ljava/util/Map;", "element-clans" })
    public static final class Session extends InventorySessionImpl
    {
        @NotNull
        private final Promise<Faction> promise;
        @NotNull
        private final Map<Faction, String> factionLeaderNames;
        
        public Session(@NotNull final Promise<Faction> promise, @NotNull final Map<Faction, String> factionLeaderNames) {
            Intrinsics.checkNotNullParameter((Object)promise, "promise");
            Intrinsics.checkNotNullParameter((Object)factionLeaderNames, "factionLeaderNames");
            this.promise = promise;
            this.factionLeaderNames = factionLeaderNames;
        }
        
        @NotNull
        public final Promise<Faction> getPromise() {
            return this.promise;
        }
        
        @NotNull
        public final Map<Faction, String> getFactionLeaderNames() {
            return this.factionLeaderNames;
        }
    }
}
