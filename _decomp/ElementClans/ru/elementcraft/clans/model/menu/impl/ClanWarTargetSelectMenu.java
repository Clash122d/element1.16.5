// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.menu.impl;

import org.bukkit.command.CommandSender;
import kotlin.jvm.functions.Function0;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import java.util.Iterator;
import ru.elementcraft.clans.model.entity.PlayerData;
import kotlin.Pair;
import ru.elementcraft.clans.model.entity.ClanData;
import java.io.Serializable;
import java.time.Duration;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.InventoryPage;
import kotlin.sequences.Sequence;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import java.util.UUID;
import org.bukkit.OfflinePlayer;
import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.universal.DateTimeFormatters;
import ru.elementcraft.commons.paper.ExtensionsKt;
import kotlin.collections.CollectionsKt;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.Material;
import ru.elementcraft.commons.paper.util.MojangUtil;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import org.bukkit.inventory.ItemStack;
import ru.boomearo.menuinv.api.icon.IconBuilder;
import ru.boomearo.menuinv.api.icon.AsyncIconBuilder;
import ru.boomearo.menuinv.api.icon.IconHandler;
import java.util.List;
import ru.elementcraft.clans.model.ClanDataSnapshot;
import java.util.Collection;
import ru.boomearo.menuinv.api.TemplatePage;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import kotlin.jvm.functions.Function3;
import ru.boomearo.menuinv.api.InfinityUpdateDelay;
import ru.boomearo.menuinv.api.Delayable;
import ru.boomearo.menuinv.api.frames.PagedIconsBuilder;
import ru.boomearo.menuinv.api.frames.AsyncPagedIconsBuilder;
import ru.boomearo.menuinv.api.frames.PagedElementBuilder;
import ru.boomearo.menuinv.api.icon.scrolls.ScrollType;
import ru.boomearo.menuinv.api.icon.scrolls.ScrollIconBuilder;
import ru.boomearo.menuinv.api.icon.ElementBuilder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.boomearo.menuinv.api.PluginPage;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import ru.elementcraft.clans.view.ViewService;
import ru.elementcraft.clans.view.MenuService;
import ru.elementcraft.commons.paper.NamelessPluginPage;
import ru.elementcraft.clans.controller.ClanController;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Provider;
import ru.elementcraft.clans.controller.DataService;
import ru.elementcraft.clans.configuration.gui.WarTargetSelectMenuConfiguration;
import ru.elementcraft.clans.configuration.Configuration;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.configuration.MenusConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.clans.model.menu.ElementClansMenu;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0088\u0001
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
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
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
                                                   \u0002\u0010\u001e
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000\u0018\u00002\u00020\u0001B\u0099\u0001\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010	\u001a\b\u0012\u0004\u0012\u00020
                                                   0\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020
                                                   0\u0003\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010 \u001a\u00020!H\u0016J$\u0010"\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(H\u0002J\u0018\u0010*\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010+\u001a\u00020)H\u0002J \u0010,\u001a\u00020-2\u0006\u0010%\u001a\u00020&2\u0006\u0010+\u001a\u00020)2\u0006\u0010.\u001a\u00020/H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010	\u001a\b\u0012\u0004\u0012\u00020
                                                   0\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00060""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/ClanWarTargetSelectMenu;", "Lru/elementcraft/clans/model/menu/ElementClansMenu;", "menus", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MenusConfiguration;", "messages", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "plugin", "Lorg/bukkit/plugin/Plugin;", "globalConfig", "Lru/elementcraft/clans/configuration/Configuration;", "warTargetSelectMenuConfiguration", "Lru/elementcraft/clans/configuration/gui/WarTargetSelectMenuConfiguration;", "dataService", "Lru/elementcraft/clans/controller/DataService;", "clanController", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "Lru/elementcraft/clans/controller/ClanController;", "menuService", "Lru/elementcraft/clans/view/MenuService;", "viewService", "Lru/elementcraft/clans/view/ViewService;", "configurationProvider", "menusConfiguration", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/plugin/Plugin;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/clans/controller/DataService;Ljakarta/inject/Provider;Ljakarta/inject/Provider;Lru/elementcraft/clans/view/ViewService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/slf4j/Logger;)V", "root", "Lru/elementcraft/commons/paper/NamelessPluginPage;", "getRoot", "()Lru/elementcraft/commons/paper/NamelessPluginPage;", "reload", "", "createButtons", "", "Lru/boomearo/menuinv/api/icon/IconHandler;", "menuTemplate", "Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "clans", "", "Lru/elementcraft/clans/model/ClanDataSnapshot;", "createButton", "clan", "createItem", "Lorg/bukkit/inventory/ItemStack;", "fetchTexture", "", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        ClanWarTargetSelectMenu.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ClanWarTargetSelectMenu.kt
                        ru/elementcraft/clans/model/menu/impl/ClanWarTargetSelectMenu
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 3 fake.kt
                        kotlin/jvm/internal/FakeKt
                        + 4 _Sequences.kt
                        kotlin/sequences/SequencesKt___SequencesKt
                        *L
                        1#1,197:1
                        1557#2:198
                        1628#2,3:199
                        1#3:202
                        1272#4,3:203
                        618#4:206
                        *S KotlinDebug
                        *F
                        + 1 ClanWarTargetSelectMenu.kt
                        ru/elementcraft/clans/model/menu/impl/ClanWarTargetSelectMenu
                        *L
                        145#1:198
                        145#1:199,3
                        114#1:203,3
                        123#1:206
                        *E
                        """ })
public final class ClanWarTargetSelectMenu extends ElementClansMenu
{
    @NotNull
    private final ConfigurationProvider<MenusConfiguration> menus;
    @NotNull
    private final ConfigurationProvider<MessagesConfiguration> messages;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final ConfigurationProvider<Configuration> globalConfig;
    @NotNull
    private final ConfigurationProvider<WarTargetSelectMenuConfiguration> warTargetSelectMenuConfiguration;
    @NotNull
    private final DataService dataService;
    @NotNull
    private final Provider<ClanController> clanController;
    @NotNull
    private final NamelessPluginPage root;
    
    @Inject
    public ClanWarTargetSelectMenu(@NotNull final ConfigurationProvider<MenusConfiguration> menus, @NotNull final ConfigurationProvider<MessagesConfiguration> messages, @NotNull final Plugin plugin, @NotNull final ConfigurationProvider<Configuration> globalConfig, @NotNull final ConfigurationProvider<WarTargetSelectMenuConfiguration> warTargetSelectMenuConfiguration, @NotNull final DataService dataService, @NotNull final Provider<ClanController> clanController, @NotNull final Provider<MenuService> menuService, @NotNull final ViewService viewService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ConfigurationProvider<MenusConfiguration> menusConfiguration, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)menus, "menus");
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)globalConfig, "globalConfig");
        Intrinsics.checkNotNullParameter((Object)warTargetSelectMenuConfiguration, "warTargetSelectMenuConfiguration");
        Intrinsics.checkNotNullParameter((Object)dataService, "dataService");
        Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
        Intrinsics.checkNotNullParameter((Object)menuService, "menuService");
        Intrinsics.checkNotNullParameter((Object)viewService, "viewService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)menusConfiguration, "menusConfiguration");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        super(viewService, configurationProvider, menuService, menusConfiguration, logger);
        this.menus = menus;
        this.messages = messages;
        this.plugin = plugin;
        this.globalConfig = globalConfig;
        this.warTargetSelectMenuConfiguration = warTargetSelectMenuConfiguration;
        this.dataService = dataService;
        this.clanController = clanController;
        this.root = new NamelessPluginPage(this.plugin);
    }
    
    @NotNull
    public final NamelessPluginPage getRoot() {
        return this.root;
    }
    
    @Override
    public void reload() {
        final MenuTemplate $this$reload_u24lambda_u2417 = ((WarTargetSelectMenuConfiguration)this.warTargetSelectMenuConfiguration.get()).getTemplate();
        final int n = 0;
        final ElementClansMenu elementClansMenu = this;
        final TemplatePage setPagedIconsIngredients = $this$reload_u24lambda_u2417.registerMenu(this.plugin, (PluginPage)this.root, new TagResolver[0]).setIngredient('<', (ElementBuilder)new ScrollIconBuilder().setName("clans").setScrollType(ScrollType.PREVIOUSLY).setScrollVisibleUpdate(ClanWarTargetSelectMenu::reload$lambda$17$lambda$0).setScrollHideUpdate(ClanWarTargetSelectMenu::reload$lambda$17$lambda$1).setUpdateDelay(ClanWarTargetSelectMenu::reload$lambda$17$lambda$2)).setIngredient('>', (ElementBuilder)new ScrollIconBuilder().setName("clans").setScrollType(ScrollType.NEXT).setScrollVisibleUpdate(ClanWarTargetSelectMenu::reload$lambda$17$lambda$3).setScrollHideUpdate(ClanWarTargetSelectMenu::reload$lambda$17$lambda$4).setUpdateDelay(ClanWarTargetSelectMenu::reload$lambda$17$lambda$5)).setPagedIconsIngredients("clans", '1', '2', (PagedElementBuilder)new AsyncPagedIconsBuilder().setExecutorService(((MenuService)this.getMenuService().get()).getIconUpdateExecutorService()).setAsyncIconResetHandler(ClanWarTargetSelectMenu::reload$lambda$17$lambda$6).setLoadingPagedIcons(new PagedIconsBuilder().setUpdateDelay((Delayable)new InfinityUpdateDelay())).setLoadedPagedIcons(new PagedIconsBuilder().setUpdateDelay((Delayable)new InfinityUpdateDelay()).setPagedItemsUpdate(ClanWarTargetSelectMenu::reload$lambda$17$lambda$14)));
        Intrinsics.checkNotNullExpressionValue((Object)setPagedIconsIngredients, "setPagedIconsIngredients(...)");
        ElementClansMenu.createStaticButton$default(elementClansMenu, setPagedIconsIngredients, $this$reload_u24lambda_u2417, 'B', null, ClanWarTargetSelectMenu::reload$lambda$17$lambda$16, 4, null);
    }
    
    private final List<IconHandler> createButtons(final MenuTemplate menuTemplate, final Collection<ClanDataSnapshot> clans) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Ljava/lang/Iterable;
        //     4: astore_3        /* $this$map$iv */
        //     5: iconst_0       
        //     6: istore          $i$f$map
        //     8: aload_3         /* $this$map$iv */
        //     9: astore          5
        //    11: new             Ljava/util/ArrayList;
        //    14: dup            
        //    15: aload_3         /* $this$map$iv */
        //    16: bipush          10
        //    18: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    21: invokespecial   java/util/ArrayList.<init>:(I)V
        //    24: checkcast       Ljava/util/Collection;
        //    27: astore          destination$iv$iv
        //    29: iconst_0       
        //    30: istore          $i$f$mapTo
        //    32: aload           $this$mapTo$iv$iv
        //    34: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    39: astore          8
        //    41: aload           8
        //    43: invokeinterface java/util/Iterator.hasNext:()Z
        //    48: ifeq            93
        //    51: aload           8
        //    53: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    58: astore          item$iv$iv
        //    60: aload           destination$iv$iv
        //    62: aload           item$iv$iv
        //    64: checkcast       Lru/elementcraft/clans/model/ClanDataSnapshot;
        //    67: astore          10
        //    69: astore          12
        //    71: iconst_0       
        //    72: istore          $i$a$-map-ClanWarTargetSelectMenu$createButtons$1
        //    74: aload_0         /* this */
        //    75: aload_1         /* menuTemplate */
        //    76: aload           it
        //    78: invokespecial   ru/elementcraft/clans/model/menu/impl/ClanWarTargetSelectMenu.createButton:(Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Lru/elementcraft/clans/model/ClanDataSnapshot;)Lru/boomearo/menuinv/api/icon/IconHandler;
        //    81: aload           12
        //    83: swap           
        //    84: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    89: pop            
        //    90: goto            41
        //    93: aload           destination$iv$iv
        //    95: checkcast       Ljava/util/List;
        //    98: nop            
        //    99: areturn        
        //    Signature:
        //  (Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Ljava/util/Collection<Lru/elementcraft/clans/model/ClanDataSnapshot;>;)Ljava/util/List<Lru/boomearo/menuinv/api/icon/IconHandler;>;
        //    MethodParameters:
        //  Name          Flags  
        //  ------------  -----
        //  menuTemplate  
        //  clans         
        //    StackMapTable: 00 02 FF 00 29 00 09 07 00 02 07 00 A0 07 01 72 07 01 65 01 07 01 65 07 01 72 01 07 01 78 00 00 33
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
    
    private final IconHandler createButton(final MenuTemplate menuTemplate, final ClanDataSnapshot clan) {
        final IconHandler create = new AsyncIconBuilder().setExecutorService(((MenuService)this.getMenuService().get()).getIconUpdateExecutorService()).setAsyncIconResetHandler(ClanWarTargetSelectMenu::createButton$lambda$19).setLoadedIcon((ElementBuilder)new IconBuilder().setIconUpdate(ClanWarTargetSelectMenu::createButton$lambda$20).setIconClick(ClanWarTargetSelectMenu::createButton$lambda$21).setUpdateDelay((Delayable)new InfinityUpdateDelay())).setLoadingIcon((ElementBuilder)new IconBuilder().setIconUpdate(ClanWarTargetSelectMenu::createButton$lambda$22).setIconClick(ClanWarTargetSelectMenu::createButton$lambda$23).setUpdateDelay((Delayable)new InfinityUpdateDelay())).build().create();
        Intrinsics.checkNotNullExpressionValue((Object)create, "create(...)");
        return create;
    }
    
    private final ItemStack createItem(final MenuTemplate menuTemplate, final ClanDataSnapshot clan, final boolean fetchTexture) {
        final ItemConfiguration value = menuTemplate.getItemTemplates().get('c');
        Intrinsics.checkNotNull((Object)value);
        final ItemConfiguration template = value;
        String texture = null;
        if (fetchTexture) {
            final OfflinePlayer leaderData = clan.getLeaderData();
            String fetchTextureValueFromOfflineUuid;
            if (leaderData != null) {
                final OfflinePlayer it = leaderData;
                final int n = 0;
                final MojangUtil.Companion companion = MojangUtil.Companion;
                final UUID uniqueId = it.getUniqueId();
                Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
                fetchTextureValueFromOfflineUuid = companion.fetchTextureValueFromOfflineUuid(uniqueId);
            }
            else {
                fetchTextureValueFromOfflineUuid = null;
            }
            texture = fetchTextureValueFromOfflineUuid;
        }
        final Material player_HEAD = Material.PLAYER_HEAD;
        final String s = texture;
        final ComponentWrapper wrap = ComponentWrapperKt.wrap((ComponentLike)clan.getDisplayName());
        final Sequence replace = ExtensionsKt.replace(ExtensionsKt.replace(CollectionsKt.asSequence((Iterable)template.getLore()), "%name%", (ComponentLike)clan.getDisplayName()), "%faction%", clan.getFaction().translate((MessagesConfiguration)this.messages.get()));
        final String s2 = "%leader%";
        final OfflinePlayer leaderData2 = clan.getLeaderData();
        String name;
        if (leaderData2 == null || (name = leaderData2.getName()) == null) {
            name = "?";
        }
        final Sequence replace2 = ExtensionsKt.replace(replace, s2, name);
        final String s3 = "%member_count%";
        final Integer membersCount = clan.getMembersCount();
        final Sequence replace3 = ExtensionsKt.replace(ExtensionsKt.replace(ExtensionsKt.replace(ExtensionsKt.replace(replace2, s3, (Number)((membersCount != null) ? membersCount : -1)), "%level%", (Number)((ClanController)this.clanController.get()).getClanLevel(clan.getExperience())), "%experience%", (Number)clan.getExperience()), "%top_exp%", (Number)clan.getExperienceTopPosition());
        final String s4 = "%rating%";
        final Long rating = clan.getRating();
        final Sequence replace4 = ExtensionsKt.replace(replace3, s4, (Number)((rating != null) ? rating : -1L));
        final String s5 = "%top_rating%";
        final Integer ratingTopPosition = clan.getRatingTopPosition();
        return ItemConfiguration.copy$default(template, player_HEAD, 0, wrap, ExtensionsKt.wrap(ExtensionsKt.replace(ExtensionsKt.replace(replace4, s5, (Number)((ratingTopPosition != null) ? ratingTopPosition : -1)), "%creation_date%", ru.elementcraft.commons.universal.ExtensionsKt.format(clan.getCreationDate(), DateTimeFormatters.Companion.getDayMouthYear()))), (Set)null, (Map)null, s, (Short)null, (Map)null, 434, (Object)null).toItem();
    }
    
    private static final ItemStack reload$lambda$17$lambda$0(final ClanWarTargetSelectMenu this$0, final InventoryPage <unused var>, final Player <unused var>, final ScrollType <unused var>, final int currentPage, final int maxPage) {
        return ((MenusConfiguration)this$0.menus.get()).createIconPrevious(currentPage, maxPage);
    }
    
    private static final ItemStack reload$lambda$17$lambda$1(final ClanWarTargetSelectMenu this$0, final InventoryPage <unused var>, final Player <unused var>, final ScrollType <unused var>, final int currentPage, final int maxPage) {
        return ((MenusConfiguration)this$0.menus.get()).createIconPrevious(currentPage, maxPage);
    }
    
    private static final Duration reload$lambda$17$lambda$2(final ClanWarTargetSelectMenu this$0, final InventoryPage <unused var>, final boolean force) {
        if (force) {
            return Duration.ZERO;
        }
        return ((Configuration)this$0.getConfigurationProvider().get()).getGuiNormalUpdateRate();
    }
    
    private static final ItemStack reload$lambda$17$lambda$3(final ClanWarTargetSelectMenu this$0, final InventoryPage <unused var>, final Player <unused var>, final ScrollType <unused var>, final int currentPage, final int maxPage) {
        return ((MenusConfiguration)this$0.menus.get()).createIconNext(currentPage, maxPage);
    }
    
    private static final ItemStack reload$lambda$17$lambda$4(final ClanWarTargetSelectMenu this$0, final InventoryPage <unused var>, final Player <unused var>, final ScrollType <unused var>, final int currentPage, final int maxPage) {
        return ((MenusConfiguration)this$0.menus.get()).createIconNext(currentPage, maxPage);
    }
    
    private static final Duration reload$lambda$17$lambda$5(final ClanWarTargetSelectMenu this$0, final InventoryPage <unused var>, final boolean force) {
        if (force) {
            return Duration.ZERO;
        }
        return ((Configuration)this$0.getConfigurationProvider().get()).getGuiNormalUpdateRate();
    }
    
    private static final boolean reload$lambda$17$lambda$6(final InventoryPage <unused var>, final boolean <unused var>) {
        return false;
    }
    
    private static final boolean reload$lambda$17$lambda$14$lambda$13$lambda$12$lambda$7(final Serializable $callerClanId, final ClanData it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return !Intrinsics.areEqual((Object)it.getId(), (Object)$callerClanId);
    }
    
    private static final boolean reload$lambda$17$lambda$14$lambda$13$lambda$12$lambda$9(final DataService.ReadSession $this_read, final ClanWarTargetSelectMenu this$0, final ClanData clan) {
        Intrinsics.checkNotNullParameter((Object)clan, "clan");
        final Sequence $this$count$iv = $this_read.findOnlineMembers(clan);
        final int $i$f$count = 0;
        int count$iv = 0;
        for (final Object element$iv : $this$count$iv) {
            final Pair it = (Pair)element$iv;
            final int n = 0;
            if (((PlayerData)it.getFirst()).isWarrior() && ++count$iv < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return count$iv >= ((Configuration)this$0.globalConfig.get()).getWars().getMinTeamSize();
    }
    
    private static final ClanDataSnapshot reload$lambda$17$lambda$14$lambda$13$lambda$12$lambda$10(final DataService.ReadSession $this_read, final ClanData it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return $this_read.createSnapshot(it, ClanDataSnapshot.Parameters.FETCH_MEMBERS_COUNT, ClanDataSnapshot.Parameters.FETCH_TOTAL_RATING, ClanDataSnapshot.Parameters.FETCH_LEADER_DATA);
    }
    
    private static final List reload$lambda$17$lambda$14$lambda$13(final Player $player, final ClanWarTargetSelectMenu this$0, final DataService.ReadSession $this$read) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$read"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* $this$read */
        //     8: aload_0         /* $player */
        //     9: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //    14: dup            
        //    15: ldc_w           "getUniqueId(...)"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.player:(Ljava/util/UUID;)Lru/elementcraft/clans/model/entity/PlayerData;
        //    24: invokevirtual   ru/elementcraft/clans/model/entity/PlayerData.getClan:()Lru/elementcraft/clans/model/entity/ClanData;
        //    27: dup            
        //    28: ifnull          44
        //    31: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getId:()Ljava/lang/Integer;
        //    34: dup            
        //    35: ifnull          44
        //    38: checkcast       Ljava/io/Serializable;
        //    41: goto            55
        //    44: pop            
        //    45: new             Ljava/util/ArrayList;
        //    48: dup            
        //    49: invokespecial   java/util/ArrayList.<init>:()V
        //    52: checkcast       Ljava/io/Serializable;
        //    55: astore_3        /* callerClanId */
        //    56: aload_2         /* $this$read */
        //    57: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.clans:()Ljava/util/stream/Stream;
        //    60: checkcast       Ljava/lang/AutoCloseable;
        //    63: astore          4
        //    65: aconst_null    
        //    66: astore          5
        //    68: nop            
        //    69: aload           4
        //    71: checkcast       Ljava/util/stream/Stream;
        //    74: astore          stream
        //    76: iconst_0       
        //    77: istore          $i$a$-use-ClanWarTargetSelectMenu$reload$1$8$clans$1$1
        //    79: aload           stream
        //    81: invokestatic    kotlin/streams/jdk8/StreamsKt.asSequence:(Ljava/util/stream/Stream;)Lkotlin/sequences/Sequence;
        //    84: aload_3         /* callerClanId */
        //    85: invokedynamic   BootstrapMethod #14, invoke:(Ljava/io/Serializable;)Lkotlin/jvm/functions/Function1;
        //    90: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    93: aload_2         /* $this$read */
        //    94: aload_1         /* this$0 */
        //    95: invokedynamic   BootstrapMethod #15, invoke:(Lru/elementcraft/clans/controller/DataService$ReadSession;Lru/elementcraft/clans/model/menu/impl/ClanWarTargetSelectMenu;)Lkotlin/jvm/functions/Function1;
        //   100: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //   103: aload_2         /* $this$read */
        //   104: invokedynamic   BootstrapMethod #16, invoke:(Lru/elementcraft/clans/controller/DataService$ReadSession;)Lkotlin/jvm/functions/Function1;
        //   109: invokestatic    kotlin/sequences/SequencesKt.map:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //   112: astore          8
        //   114: nop            
        //   115: iconst_0       
        //   116: istore          $i$f$sortedByDescending
        //   118: aload           $this$sortedByDescending$iv
        //   120: new             Lru/elementcraft/clans/model/menu/impl/ClanWarTargetSelectMenu$reload$lambda$17$lambda$14$lambda$13$lambda$12$$inlined$sortedByDescending$1;
        //   123: dup            
        //   124: invokespecial   ru/elementcraft/clans/model/menu/impl/ClanWarTargetSelectMenu$reload$lambda$17$lambda$14$lambda$13$lambda$12$$inlined$sortedByDescending$1.<init>:()V
        //   127: checkcast       Ljava/util/Comparator;
        //   130: invokestatic    kotlin/sequences/SequencesKt.sortedWith:(Lkotlin/sequences/Sequence;Ljava/util/Comparator;)Lkotlin/sequences/Sequence;
        //   133: invokestatic    kotlin/sequences/SequencesKt.toList:(Lkotlin/sequences/Sequence;)Ljava/util/List;
        //   136: astore          null
        //   138: aload           4
        //   140: aload           5
        //   142: invokestatic    kotlin/jdk7/AutoCloseableKt.closeFinally:(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
        //   145: aload           6
        //   147: goto            171
        //   150: astore          7
        //   152: aload           7
        //   154: astore          5
        //   156: aload           7
        //   158: athrow         
        //   159: astore          7
        //   161: aload           4
        //   163: aload           5
        //   165: invokestatic    kotlin/jdk7/AutoCloseableKt.closeFinally:(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
        //   168: aload           7
        //   170: athrow         
        //   171: areturn        
        //    MethodParameters:
        //  Name        Flags      
        //  ----------  ---------
        //  $player     SYNTHETIC
        //  this$0      SYNTHETIC
        //  $this$read  
        //    StackMapTable: 00 05 6C 07 02 48 4A 07 03 28 FF 00 5E 00 06 07 03 1D 07 00 02 07 00 48 07 03 28 07 03 2E 05 00 01 07 03 1A FF 00 08 00 06 07 03 1D 07 00 02 07 00 48 07 03 28 07 03 2E 07 03 1A 00 01 07 03 1A FF 00 0B 00 0A 07 03 1D 07 00 02 07 00 48 07 03 28 07 03 2E 05 07 01 88 01 07 02 46 01 00 01 07 01 88
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  68     138    150    159    Ljava/lang/Throwable;
        //  68     138    159    171    Any
        //  150    159    159    171    Any
        //  159    161    159    171    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
        //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
        //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
        //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
        //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
        //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:599)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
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
    
    private static final List reload$lambda$17$lambda$14(final ClanWarTargetSelectMenu this$0, final MenuTemplate $this_run, final InventoryPage <unused var>, final Player player) {
        final List clans = this$0.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends List>)ClanWarTargetSelectMenu::reload$lambda$17$lambda$14$lambda$13);
        return this$0.createButtons($this_run, clans);
    }
    
    private static final Unit reload$lambda$17$lambda$16$lambda$15(final ClanWarTargetSelectMenu this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openMainMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$17$lambda$16(final ClanWarTargetSelectMenu this$0, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)ClanWarTargetSelectMenu::reload$lambda$17$lambda$16$lambda$15);
        return Unit.INSTANCE;
    }
    
    private static final boolean createButton$lambda$19(final InventoryPage <unused var>, final boolean <unused var>) {
        return false;
    }
    
    private static final ItemStack createButton$lambda$20(final ClanWarTargetSelectMenu this$0, final MenuTemplate $menuTemplate, final ClanDataSnapshot $clan, final InventoryPage <unused var>, final Player <unused var>) {
        return this$0.createItem($menuTemplate, $clan, true);
    }
    
    private static final void createButton$lambda$21(final ClanDataSnapshot $clan, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        page.close();
        Intrinsics.checkNotNull((Object)player);
        ExtensionsKt.dispatchCommand((CommandSender)player, "cw " + $clan.getName());
    }
    
    private static final ItemStack createButton$lambda$22(final ClanWarTargetSelectMenu this$0, final MenuTemplate $menuTemplate, final ClanDataSnapshot $clan, final InventoryPage <unused var>, final Player <unused var>) {
        return this$0.createItem($menuTemplate, $clan, false);
    }
    
    private static final void createButton$lambda$23(final ClanDataSnapshot $clan, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        page.close();
        Intrinsics.checkNotNull((Object)player);
        ExtensionsKt.dispatchCommand((CommandSender)player, "cw " + $clan.getName());
    }
}
