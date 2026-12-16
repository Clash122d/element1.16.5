// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.menu.impl;

import kotlin.jvm.functions.Function1;
import java.time.Duration;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import kotlin.jvm.functions.Function0;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import ru.boomearo.menuinv.api.InventoryPage;
import kotlin.Unit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import ru.boomearo.menuinv.api.icon.IconBuilder;
import ru.boomearo.menuinv.api.icon.AsyncIconBuilder;
import ru.boomearo.menuinv.api.icon.IconHandler;
import ru.elementcraft.clans.model.PlayerDataSnapshot;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import ru.boomearo.menuinv.api.InfinityUpdateDelay;
import ru.boomearo.menuinv.api.Delayable;
import ru.boomearo.menuinv.api.frames.PagedIconsBuilder;
import ru.boomearo.menuinv.api.frames.AsyncPagedIconsBuilder;
import ru.boomearo.menuinv.api.frames.PagedElementBuilder;
import ru.boomearo.menuinv.api.icon.scrolls.ScrollType;
import ru.boomearo.menuinv.api.icon.scrolls.ScrollIconBuilder;
import ru.boomearo.menuinv.api.icon.ElementBuilder;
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
import org.bukkit.Server;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.clans.controller.DataService;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.configuration.MenusConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.clans.model.menu.ElementClansMenu;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000~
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
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0010 
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000\u0018\u00002\u00020\u0001Bw\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u001d\u001a\u00020\u001eH\u0016J$\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010"\u001a\b\u0012\u0004\u0012\u00020#0 2\u0006\u0010$\u001a\u00020%H\u0002J\u0018\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J \u0010(\u001a\u00020)2\u0006\u0010'\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010*\u001a\u00020+H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006,""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/ClanMembersMenu;", "Lru/elementcraft/clans/model/menu/ElementClansMenu;", "menus", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MenusConfiguration;", "messages", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "dataService", "Lru/elementcraft/clans/controller/DataService;", "plugin", "Lorg/bukkit/plugin/Plugin;", "menuService", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "Lru/elementcraft/clans/view/MenuService;", "server", "Lorg/bukkit/Server;", "viewService", "Lru/elementcraft/clans/view/ViewService;", "configurationProvider", "Lru/elementcraft/clans/configuration/Configuration;", "menusConfiguration", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/clans/controller/DataService;Lorg/bukkit/plugin/Plugin;Ljakarta/inject/Provider;Lorg/bukkit/Server;Lru/elementcraft/clans/view/ViewService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/slf4j/Logger;)V", "root", "Lru/elementcraft/commons/paper/NamelessPluginPage;", "getRoot", "()Lru/elementcraft/commons/paper/NamelessPluginPage;", "reload", "", "createPlayerList", "", "Lru/boomearo/menuinv/api/icon/IconHandler;", "members", "Lru/elementcraft/clans/model/PlayerDataSnapshot;", "menuTemplate", "Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "createButton", "snapshot", "createItem", "Lorg/bukkit/inventory/ItemStack;", "fetchTexture", "", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        ClanMembersMenu.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ClanMembersMenu.kt
                        ru/elementcraft/clans/model/menu/impl/ClanMembersMenu
                        + 2 _Sequences.kt
                        kotlin/sequences/SequencesKt___SequencesKt
                        + 3 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,199:1
                        618#2:200
                        1557#3:201
                        1628#3,3:202
                        1557#3:205
                        1628#3,3:206
                        *S KotlinDebug
                        *F
                        + 1 ClanMembersMenu.kt
                        ru/elementcraft/clans/model/menu/impl/ClanMembersMenu
                        *L
                        138#1:200
                        186#1:201
                        186#1:202,3
                        120#1:205
                        120#1:206,3
                        *E
                        """ })
public final class ClanMembersMenu extends ElementClansMenu
{
    @NotNull
    private final ConfigurationProvider<MenusConfiguration> menus;
    @NotNull
    private final ConfigurationProvider<MessagesConfiguration> messages;
    @NotNull
    private final DataService dataService;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final Server server;
    @NotNull
    private final NamelessPluginPage root;
    
    @Inject
    public ClanMembersMenu(@NotNull final ConfigurationProvider<MenusConfiguration> menus, @NotNull final ConfigurationProvider<MessagesConfiguration> messages, @NotNull final DataService dataService, @NotNull final Plugin plugin, @NotNull final Provider<MenuService> menuService, @NotNull final Server server, @NotNull final ViewService viewService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ConfigurationProvider<MenusConfiguration> menusConfiguration, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)menus, "menus");
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)dataService, "dataService");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)menuService, "menuService");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)viewService, "viewService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)menusConfiguration, "menusConfiguration");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        super(viewService, configurationProvider, menuService, menusConfiguration, logger);
        this.menus = menus;
        this.messages = messages;
        this.dataService = dataService;
        this.plugin = plugin;
        this.server = server;
        this.root = new NamelessPluginPage(this.plugin);
    }
    
    @NotNull
    public final NamelessPluginPage getRoot() {
        return this.root;
    }
    
    @Override
    public void reload() {
        final MenuTemplate $this$reload_u24lambda_u2413 = ((MenusConfiguration)this.menus.get()).getClanMembers();
        final int n = 0;
        ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, $this$reload_u24lambda_u2413.registerMenu(this.plugin, (PluginPage)this.root, new TagResolver[0]), $this$reload_u24lambda_u2413, 'B', null, ClanMembersMenu::reload$lambda$13$lambda$1, 4, null), $this$reload_u24lambda_u2413, 'x', null, ClanMembersMenu::reload$lambda$13$lambda$2, 4, null).setIngredient('<', (ElementBuilder)new ScrollIconBuilder().setName("players").setScrollType(ScrollType.PREVIOUSLY).setScrollVisibleUpdate(ClanMembersMenu::reload$lambda$13$lambda$3).setScrollHideUpdate(ClanMembersMenu::reload$lambda$13$lambda$4).setUpdateDelay(ClanMembersMenu::reload$lambda$13$lambda$5)).setIngredient('>', (ElementBuilder)new ScrollIconBuilder().setName("players").setScrollType(ScrollType.NEXT).setScrollVisibleUpdate(ClanMembersMenu::reload$lambda$13$lambda$6).setScrollHideUpdate(ClanMembersMenu::reload$lambda$13$lambda$7).setUpdateDelay(ClanMembersMenu::reload$lambda$13$lambda$8)).setPagedIconsIngredients("players", '1', '2', (PagedElementBuilder)new AsyncPagedIconsBuilder().setExecutorService(((MenuService)this.getMenuService().get()).getIconUpdateExecutorService()).setAsyncIconResetHandler(ClanMembersMenu::reload$lambda$13$lambda$9).setLoadingPagedIcons(new PagedIconsBuilder().setUpdateDelay((Delayable)new InfinityUpdateDelay())).setLoadedPagedIcons(new PagedIconsBuilder().setUpdateDelay((Delayable)new InfinityUpdateDelay()).setPagedItemsUpdate(ClanMembersMenu::reload$lambda$13$lambda$12)));
    }
    
    private final List<IconHandler> createPlayerList(final List<PlayerDataSnapshot> members, final MenuTemplate menuTemplate) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Ljava/lang/Iterable;
        //     4: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //     7: astore_3       
        //     8: nop            
        //     9: iconst_0       
        //    10: istore          $i$f$sortedByDescending
        //    12: aload_3         /* $this$sortedByDescending$iv */
        //    13: new             Lru/elementcraft/clans/model/menu/impl/ClanMembersMenu$createPlayerList$$inlined$sortedByDescending$1;
        //    16: dup            
        //    17: invokespecial   ru/elementcraft/clans/model/menu/impl/ClanMembersMenu$createPlayerList$$inlined$sortedByDescending$1.<init>:()V
        //    20: checkcast       Ljava/util/Comparator;
        //    23: invokestatic    kotlin/sequences/SequencesKt.sortedWith:(Lkotlin/sequences/Sequence;Ljava/util/Comparator;)Lkotlin/sequences/Sequence;
        //    26: aload_0         /* this */
        //    27: aload_2         /* menuTemplate */
        //    28: invokedynamic   BootstrapMethod #10, invoke:(Lru/elementcraft/clans/model/menu/impl/ClanMembersMenu;Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;)Lkotlin/jvm/functions/Function1;
        //    33: invokestatic    kotlin/sequences/SequencesKt.map:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    36: invokestatic    kotlin/sequences/SequencesKt.toList:(Lkotlin/sequences/Sequence;)Ljava/util/List;
        //    39: areturn        
        //    Signature:
        //  (Ljava/util/List<Lru/elementcraft/clans/model/PlayerDataSnapshot;>;Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;)Ljava/util/List<Lru/boomearo/menuinv/api/icon/IconHandler;>;
        //    MethodParameters:
        //  Name          Flags  
        //  ------------  -----
        //  members       
        //  menuTemplate  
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
    
    private final IconHandler createButton(final PlayerDataSnapshot snapshot, final MenuTemplate menuTemplate) {
        final IconHandler create = new AsyncIconBuilder().setExecutorService(((MenuService)this.getMenuService().get()).getIconUpdateExecutorService()).setAsyncIconResetHandler(ClanMembersMenu::createButton$lambda$16).setLoadedIcon((ElementBuilder)new IconBuilder().setIconUpdate(ClanMembersMenu::createButton$lambda$17).setIconClick(ClanMembersMenu::createButton$lambda$19).setUpdateDelay((Delayable)new InfinityUpdateDelay())).setLoadingIcon((ElementBuilder)new IconBuilder().setIconUpdate(ClanMembersMenu::createButton$lambda$20).setIconClick(ClanMembersMenu::createButton$lambda$22).setUpdateDelay((Delayable)new InfinityUpdateDelay())).build().create();
        Intrinsics.checkNotNullExpressionValue((Object)create, "create(...)");
        return create;
    }
    
    private final ItemStack createItem(final PlayerDataSnapshot snapshot, final MenuTemplate menuTemplate, final boolean fetchTexture) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate.getItemTemplates:()Ljava/util/Map;
        //     4: bipush          77
        //     6: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //     9: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    14: dup            
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    18: checkcast       Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //    21: astore          template
        //    23: aload_1         /* snapshot */
        //    24: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getRole:()Lru/elementcraft/clans/model/MemberRole;
        //    27: astore          role
        //    29: aload_0         /* this */
        //    30: getfield        ru/elementcraft/clans/model/menu/impl/ClanMembersMenu.messages:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //    33: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //    38: checkcast       Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //    41: astore          messages
        //    43: aload_0         /* this */
        //    44: getfield        ru/elementcraft/clans/model/menu/impl/ClanMembersMenu.server:Lorg/bukkit/Server;
        //    47: aload_1         /* snapshot */
        //    48: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getUuid:()Ljava/util/UUID;
        //    51: invokeinterface org/bukkit/Server.getOfflinePlayer:(Ljava/util/UUID;)Lorg/bukkit/OfflinePlayer;
        //    56: dup            
        //    57: ldc_w           "getOfflinePlayer(...)"
        //    60: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    63: astore          offlinePlayer
        //    65: aconst_null    
        //    66: astore          texture
        //    68: iload_3         /* fetchTexture */
        //    69: ifeq            84
        //    72: getstatic       ru/elementcraft/commons/paper/util/MojangUtil.Companion:Lru/elementcraft/commons/paper/util/MojangUtil$Companion;
        //    75: aload_1         /* snapshot */
        //    76: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getUuid:()Ljava/util/UUID;
        //    79: invokevirtual   ru/elementcraft/commons/paper/util/MojangUtil$Companion.fetchTextureValueFromOfflineUuid:(Ljava/util/UUID;)Ljava/lang/String;
        //    82: astore          texture
        //    84: aload           texture
        //    86: astore          9
        //    88: aload           template
        //    90: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.getDisplayName:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //    93: astore          11
        //    95: aload           11
        //    97: ifnull          183
        //   100: aload           11
        //   102: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   105: ldc_w           "%lp_prefix%"
        //   108: aload_1         /* snapshot */
        //   109: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getLuckPermsPrefix:()Ljava/lang/String;
        //   112: dup            
        //   113: ifnull          125
        //   116: bipush          38
        //   118: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.translateAlternateColorCodes:(Ljava/lang/String;C)Ljava/lang/String;
        //   121: dup            
        //   122: ifnonnull       129
        //   125: pop            
        //   126: ldc_w           ""
        //   129: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   132: astore          12
        //   134: aload           12
        //   136: ifnull          183
        //   139: aload           12
        //   141: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   144: ldc_w           "%player_name%"
        //   147: aload           offlinePlayer
        //   149: invokeinterface org/bukkit/OfflinePlayer.getName:()Ljava/lang/String;
        //   154: dup            
        //   155: ifnonnull       162
        //   158: pop            
        //   159: ldc_w           "?"
        //   162: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   165: astore          13
        //   167: aload           13
        //   169: ifnull          183
        //   172: aload           13
        //   174: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   177: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapperKt.wrap:(Lnet/kyori/adventure/text/ComponentLike;)Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   180: goto            184
        //   183: aconst_null    
        //   184: astore          10
        //   186: aload           template
        //   188: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.getLore:()Ljava/util/List;
        //   191: checkcast       Ljava/lang/Iterable;
        //   194: astore          $this$map$iv
        //   196: iconst_0       
        //   197: istore          $i$f$map
        //   199: aload           $this$map$iv
        //   201: astore          14
        //   203: new             Ljava/util/ArrayList;
        //   206: dup            
        //   207: aload           $this$map$iv
        //   209: bipush          10
        //   211: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   214: invokespecial   java/util/ArrayList.<init>:(I)V
        //   217: checkcast       Ljava/util/Collection;
        //   220: astore          destination$iv$iv
        //   222: iconst_0       
        //   223: istore          $i$f$mapTo
        //   225: aload           $this$mapTo$iv$iv
        //   227: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   232: astore          17
        //   234: aload           17
        //   236: invokeinterface java/util/Iterator.hasNext:()Z
        //   241: ifeq            452
        //   244: aload           17
        //   246: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   251: astore          item$iv$iv
        //   253: aload           destination$iv$iv
        //   255: aload           item$iv$iv
        //   257: checkcast       Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   260: astore          19
        //   262: astore          21
        //   264: iconst_0       
        //   265: istore          $i$a$-map-ClanMembersMenu$createItem$1
        //   267: aload           it
        //   269: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   272: ldc_w           "%role%"
        //   275: aload           messages
        //   277: invokevirtual   ru/elementcraft/clans/configuration/MessagesConfiguration.getRoles:()Ljava/util/Map;
        //   280: aload           role
        //   282: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   287: checkcast       Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   290: dup            
        //   291: ifnull          300
        //   294: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   297: goto            323
        //   300: pop            
        //   301: aload           role
        //   303: dup            
        //   304: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   307: invokevirtual   ru/elementcraft/clans/model/MemberRole.name:()Ljava/lang/String;
        //   310: iconst_0       
        //   311: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   314: aconst_null    
        //   315: iconst_2       
        //   316: aconst_null    
        //   317: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   320: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   323: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/ComponentLike;
        //   326: ldc_w           "%rkdr%"
        //   329: aload_1         /* snapshot */
        //   330: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getTotalRating:()Ljava/lang/Long;
        //   333: invokestatic    java/lang/String.valueOf:(Ljava/lang/Object;)Ljava/lang/String;
        //   336: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   339: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   342: ldc_w           "%exp_gained%"
        //   345: aload_1         /* snapshot */
        //   346: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getExperienceForCurrentClan:()Ljava/lang/Double;
        //   349: dup            
        //   350: ifnull          363
        //   353: invokevirtual   java/lang/Double.doubleValue:()D
        //   356: d2i            
        //   357: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   360: goto            365
        //   363: pop            
        //   364: aconst_null    
        //   365: invokestatic    java/lang/String.valueOf:(Ljava/lang/Object;)Ljava/lang/String;
        //   368: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   371: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   374: ldc_w           "%clan_join_date%"
        //   377: aload_1         /* snapshot */
        //   378: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getClanJoinDate:()Ljava/time/Instant;
        //   381: dup            
        //   382: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   385: getstatic       ru/elementcraft/commons/universal/DateTimeFormatters.Companion:Lru/elementcraft/commons/universal/DateTimeFormatters$Companion;
        //   388: invokevirtual   ru/elementcraft/commons/universal/DateTimeFormatters$Companion.getDayMouthYear:()Ljava/time/format/DateTimeFormatter;
        //   391: invokestatic    ru/elementcraft/commons/universal/ExtensionsKt.format:(Ljava/time/Instant;Ljava/time/format/DateTimeFormatter;)Ljava/lang/String;
        //   394: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   397: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   400: ldc_w           "%is_muted%"
        //   403: aload_0         /* this */
        //   404: invokevirtual   ru/elementcraft/clans/model/menu/impl/ClanMembersMenu.getViewService:()Lru/elementcraft/clans/view/ViewService;
        //   407: aload_1         /* snapshot */
        //   408: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.isMuted:()Z
        //   411: invokevirtual   ru/elementcraft/clans/view/ViewService.asYesNoLabel:(Z)Lnet/kyori/adventure/text/ComponentLike;
        //   414: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/ComponentLike;
        //   417: ldc_w           "%is_online%"
        //   420: aload_0         /* this */
        //   421: invokevirtual   ru/elementcraft/clans/model/menu/impl/ClanMembersMenu.getViewService:()Lru/elementcraft/clans/view/ViewService;
        //   424: aload           offlinePlayer
        //   426: invokeinterface org/bukkit/OfflinePlayer.isOnline:()Z
        //   431: invokevirtual   ru/elementcraft/clans/view/ViewService.asYesNoLabel:(Z)Lnet/kyori/adventure/text/ComponentLike;
        //   434: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/ComponentLike;
        //   437: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapperKt.wrap:(Lnet/kyori/adventure/text/ComponentLike;)Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   440: aload           21
        //   442: swap           
        //   443: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   448: pop            
        //   449: goto            234
        //   452: aload           destination$iv$iv
        //   454: checkcast       Ljava/util/List;
        //   457: nop            
        //   458: astore          11
        //   460: aload           template
        //   462: aconst_null    
        //   463: iconst_0       
        //   464: aload           10
        //   466: aload           11
        //   468: aconst_null    
        //   469: aconst_null    
        //   470: aload           9
        //   472: aconst_null    
        //   473: aconst_null    
        //   474: sipush          435
        //   477: aconst_null    
        //   478: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.copy$default:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lorg/bukkit/Material;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Short;Ljava/util/Map;ILjava/lang/Object;)Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   481: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.toItem:()Lorg/bukkit/inventory/ItemStack;
        //   484: areturn        
        //    MethodParameters:
        //  Name          Flags  
        //  ------------  -----
        //  snapshot      
        //  menuTemplate  
        //  fetchTexture  
        //    StackMapTable: 00 0C FF 00 54 00 09 07 00 02 07 00 47 07 00 8F 01 07 01 E5 07 02 00 07 01 EB 07 02 02 07 02 04 00 00 FF 00 28 00 0C 07 00 02 07 00 47 07 00 8F 01 07 01 E5 07 02 00 07 01 EB 07 02 02 07 02 04 07 02 04 00 07 02 18 00 03 07 02 0A 07 02 04 07 02 04 FF 00 03 00 0C 07 00 02 07 00 47 07 00 8F 01 07 01 E5 07 02 00 07 01 EB 07 02 02 07 02 04 07 02 04 00 07 02 18 00 03 07 02 0A 07 02 04 07 02 04 FF 00 20 00 0D 07 00 02 07 00 47 07 00 8F 01 07 01 E5 07 02 00 07 01 EB 07 02 02 07 02 04 07 02 04 00 07 02 18 07 02 28 00 03 07 02 0A 07 02 04 07 02 04 FA 00 14 40 07 02 18 FF 00 31 00 12 07 00 02 07 00 47 07 00 8F 01 07 01 E5 07 02 00 07 01 EB 07 02 02 07 02 04 07 02 04 07 02 18 07 02 18 07 01 55 01 07 01 55 07 02 3D 01 07 02 43 00 00 FF 00 41 00 16 07 00 02 07 00 47 07 00 8F 01 07 01 E5 07 02 00 07 01 EB 07 02 02 07 02 04 07 02 04 07 02 18 07 02 18 07 01 55 01 07 01 55 07 02 3D 01 07 02 43 07 02 51 07 02 18 01 07 02 3D 00 03 07 02 0A 07 02 04 07 02 18 FF 00 16 00 16 07 00 02 07 00 47 07 00 8F 01 07 01 E5 07 02 00 07 01 EB 07 02 02 07 02 04 07 02 04 07 02 18 07 02 18 07 01 55 01 07 01 55 07 02 3D 01 07 02 43 07 02 51 07 02 18 01 07 02 3D 00 03 07 02 0A 07 02 04 07 02 0A FF 00 27 00 16 07 00 02 07 00 47 07 00 8F 01 07 01 E5 07 02 00 07 01 EB 07 02 02 07 02 04 07 02 04 07 02 18 07 02 18 07 01 55 01 07 01 55 07 02 3D 01 07 02 43 07 02 51 07 02 18 01 07 02 3D 00 03 07 02 0A 07 02 04 07 02 6C FF 00 01 00 16 07 00 02 07 00 47 07 00 8F 01 07 01 E5 07 02 00 07 01 EB 07 02 02 07 02 04 07 02 04 07 02 18 07 02 18 07 01 55 01 07 01 55 07 02 3D 01 07 02 43 07 02 51 07 02 18 01 07 02 3D 00 03 07 02 0A 07 02 04 07 02 72 FF 00 56 00 12 07 00 02 07 00 47 07 00 8F 01 07 01 E5 07 02 00 07 01 EB 07 02 02 07 02 04 07 02 04 07 02 18 07 02 18 07 01 55 01 07 01 55 07 02 3D 01 07 02 43 00 00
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
    
    private static final Unit reload$lambda$13$lambda$1$lambda$0(final ClanMembersMenu this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openMainMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$13$lambda$1(final ClanMembersMenu this$0, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)ClanMembersMenu::reload$lambda$13$lambda$1$lambda$0);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$13$lambda$2(final ClanMembersMenu this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        page.close();
        player.sendMessage(ExtensionsKt.parseMiniMessage$default(((MessagesConfiguration)this$0.messages.get()).getInfoInvite(), new TagResolver[0], (MiniMessage)null, 2, (Object)null));
        return Unit.INSTANCE;
    }
    
    private static final ItemStack reload$lambda$13$lambda$3(final ClanMembersMenu this$0, final InventoryPage <unused var>, final Player <unused var>, final ScrollType <unused var>, final int currentPage, final int maxPage) {
        return ((MenusConfiguration)this$0.menus.get()).createIconPrevious(currentPage, maxPage);
    }
    
    private static final ItemStack reload$lambda$13$lambda$4(final ClanMembersMenu this$0, final InventoryPage <unused var>, final Player <unused var>, final ScrollType <unused var>, final int currentPage, final int maxPage) {
        return ((MenusConfiguration)this$0.menus.get()).createIconPrevious(currentPage, maxPage);
    }
    
    private static final Duration reload$lambda$13$lambda$5(final ClanMembersMenu this$0, final InventoryPage <unused var>, final boolean force) {
        if (force) {
            return Duration.ZERO;
        }
        return ((Configuration)this$0.getConfigurationProvider().get()).getGuiNormalUpdateRate();
    }
    
    private static final ItemStack reload$lambda$13$lambda$6(final ClanMembersMenu this$0, final InventoryPage <unused var>, final Player <unused var>, final ScrollType <unused var>, final int currentPage, final int maxPage) {
        return ((MenusConfiguration)this$0.menus.get()).createIconNext(currentPage, maxPage);
    }
    
    private static final ItemStack reload$lambda$13$lambda$7(final ClanMembersMenu this$0, final InventoryPage <unused var>, final Player <unused var>, final ScrollType <unused var>, final int currentPage, final int maxPage) {
        return ((MenusConfiguration)this$0.menus.get()).createIconNext(currentPage, maxPage);
    }
    
    private static final Duration reload$lambda$13$lambda$8(final ClanMembersMenu this$0, final InventoryPage <unused var>, final boolean force) {
        if (force) {
            return Duration.ZERO;
        }
        return ((Configuration)this$0.getConfigurationProvider().get()).getGuiNormalUpdateRate();
    }
    
    private static final boolean reload$lambda$13$lambda$9(final InventoryPage <unused var>, final boolean <unused var>) {
        return false;
    }
    
    private static final List reload$lambda$13$lambda$12$lambda$11(final Player $player, final DataService.ReadSession $this$read) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$read"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_1         /* $this$read */
        //     8: aload_0         /* $player */
        //     9: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //    14: dup            
        //    15: ldc_w           "getUniqueId(...)"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.player:(Ljava/util/UUID;)Lru/elementcraft/clans/model/entity/PlayerData;
        //    24: invokevirtual   ru/elementcraft/clans/model/entity/PlayerData.getClan:()Lru/elementcraft/clans/model/entity/ClanData;
        //    27: dup            
        //    28: ifnonnull       43
        //    31: pop            
        //    32: new             Ljava/util/ArrayList;
        //    35: dup            
        //    36: invokespecial   java/util/ArrayList.<init>:()V
        //    39: checkcast       Ljava/util/List;
        //    42: areturn        
        //    43: astore_2        /* clan */
        //    44: aload_2         /* clan */
        //    45: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getPlayers:()Ljava/util/Set;
        //    48: checkcast       Ljava/lang/Iterable;
        //    51: astore_3        /* $this$map$iv */
        //    52: iconst_0       
        //    53: istore          $i$f$map
        //    55: aload_3         /* $this$map$iv */
        //    56: astore          5
        //    58: new             Ljava/util/ArrayList;
        //    61: dup            
        //    62: aload_3         /* $this$map$iv */
        //    63: bipush          10
        //    65: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    68: invokespecial   java/util/ArrayList.<init>:(I)V
        //    71: checkcast       Ljava/util/Collection;
        //    74: astore          destination$iv$iv
        //    76: iconst_0       
        //    77: istore          $i$f$mapTo
        //    79: aload           $this$mapTo$iv$iv
        //    81: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    86: astore          8
        //    88: aload           8
        //    90: invokeinterface java/util/Iterator.hasNext:()Z
        //    95: ifeq            162
        //    98: aload           8
        //   100: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   105: astore          item$iv$iv
        //   107: aload           destination$iv$iv
        //   109: aload           item$iv$iv
        //   111: checkcast       Lru/elementcraft/clans/model/entity/PlayerData;
        //   114: astore          10
        //   116: astore          13
        //   118: iconst_0       
        //   119: istore          $i$a$-map-ClanMembersMenu$reload$1$10$members$1$1
        //   121: aload_1         /* $this$read */
        //   122: aload           it
        //   124: iconst_2       
        //   125: anewarray       Lru/elementcraft/clans/model/PlayerDataSnapshot$Parameters;
        //   128: astore          12
        //   130: aload           12
        //   132: iconst_0       
        //   133: getstatic       ru/elementcraft/clans/model/PlayerDataSnapshot$Parameters.FETCH_TOTAL_RATING:Lru/elementcraft/clans/model/PlayerDataSnapshot$Parameters;
        //   136: aastore        
        //   137: aload           12
        //   139: iconst_1       
        //   140: getstatic       ru/elementcraft/clans/model/PlayerDataSnapshot$Parameters.FETCH_LUCK_PERMS_PREFIX:Lru/elementcraft/clans/model/PlayerDataSnapshot$Parameters;
        //   143: aastore        
        //   144: aload           12
        //   146: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.createSnapshot:(Lru/elementcraft/clans/model/entity/PlayerData;[Lru/elementcraft/clans/model/PlayerDataSnapshot$Parameters;)Lru/elementcraft/clans/model/PlayerDataSnapshot;
        //   149: nop            
        //   150: aload           13
        //   152: swap           
        //   153: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   158: pop            
        //   159: goto            88
        //   162: aload           destination$iv$iv
        //   164: checkcast       Ljava/util/List;
        //   167: nop            
        //   168: areturn        
        //    MethodParameters:
        //  Name        Flags      
        //  ----------  ---------
        //  $player     SYNTHETIC
        //  $this$read  
        //    StackMapTable: 00 03 6B 07 03 1F FF 00 2C 00 09 07 02 EB 07 00 40 07 03 1F 07 01 55 01 07 01 55 07 02 3D 01 07 02 43 00 00 FB 00 49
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
    
    private static final List reload$lambda$13$lambda$12(final ClanMembersMenu this$0, final MenuTemplate $this_run, final InventoryPage <unused var>, final Player player) {
        final List members = this$0.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends List>)ClanMembersMenu::reload$lambda$13$lambda$12$lambda$11);
        return this$0.createPlayerList(members, $this_run);
    }
    
    private static final IconHandler createPlayerList$lambda$15(final ClanMembersMenu this$0, final MenuTemplate $menuTemplate, final PlayerDataSnapshot it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return this$0.createButton(it, $menuTemplate);
    }
    
    private static final boolean createButton$lambda$16(final InventoryPage <unused var>, final boolean <unused var>) {
        return false;
    }
    
    private static final ItemStack createButton$lambda$17(final ClanMembersMenu this$0, final PlayerDataSnapshot $snapshot, final MenuTemplate $menuTemplate, final InventoryPage <unused var>, final Player <unused var>) {
        return this$0.createItem($snapshot, $menuTemplate, true);
    }
    
    private static final Unit createButton$lambda$19$lambda$18(final ClanMembersMenu this$0, final Player $player, final PlayerDataSnapshot $snapshot) {
        final MenuService menuService = (MenuService)this$0.getMenuService().get();
        Intrinsics.checkNotNull((Object)$player);
        menuService.openMemberManagement($player, $snapshot.getUuid());
        return Unit.INSTANCE;
    }
    
    private static final void createButton$lambda$19(final ClanMembersMenu this$0, final PlayerDataSnapshot $snapshot, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNull((Object)player);
        this$0.callAndHandleAsync(player, (Function0<Unit>)ClanMembersMenu::createButton$lambda$19$lambda$18);
    }
    
    private static final ItemStack createButton$lambda$20(final ClanMembersMenu this$0, final PlayerDataSnapshot $snapshot, final MenuTemplate $menuTemplate, final InventoryPage <unused var>, final Player <unused var>) {
        return this$0.createItem($snapshot, $menuTemplate, false);
    }
    
    private static final Unit createButton$lambda$22$lambda$21(final ClanMembersMenu this$0, final Player $player, final PlayerDataSnapshot $snapshot) {
        final MenuService menuService = (MenuService)this$0.getMenuService().get();
        Intrinsics.checkNotNull((Object)$player);
        menuService.openMemberManagement($player, $snapshot.getUuid());
        return Unit.INSTANCE;
    }
    
    private static final void createButton$lambda$22(final ClanMembersMenu this$0, final PlayerDataSnapshot $snapshot, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNull((Object)player);
        this$0.callAndHandleAsync(player, (Function0<Unit>)ClanMembersMenu::createButton$lambda$22$lambda$21);
    }
}
