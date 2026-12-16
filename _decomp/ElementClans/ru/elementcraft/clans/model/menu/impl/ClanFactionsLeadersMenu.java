// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.menu.impl;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.Component;
import java.util.Map;
import ru.boomearo.menuinv.api.session.InventorySessionImpl;
import ru.boomearo.menuinv.api.session.InventorySession;
import kotlin.jvm.functions.Function0;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import ru.boomearo.menuinv.api.InventoryPage;
import kotlin.Unit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import ru.elementcraft.clans.model.Faction;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import kotlin.jvm.functions.Function4;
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
                                                   \u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002!"BY\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020	0\b\u0012\u0006\u0010
                                                   \u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0017\u001a\u00020\u0018H\u0016J \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/ClanFactionsLeadersMenu;", "Lru/elementcraft/clans/model/menu/ElementClansMenu;", "menus", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MenusConfiguration;", "plugin", "Lorg/bukkit/plugin/Plugin;", "menuService", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "Lru/elementcraft/clans/view/MenuService;", "viewService", "Lru/elementcraft/clans/view/ViewService;", "configurationProvider", "Lru/elementcraft/clans/configuration/Configuration;", "menusConfiguration", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/plugin/Plugin;Ljakarta/inject/Provider;Lru/elementcraft/clans/view/ViewService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/slf4j/Logger;)V", "root", "Lru/elementcraft/commons/paper/NamelessPluginPage;", "getRoot", "()Lru/elementcraft/commons/paper/NamelessPluginPage;", "reload", "", "createFactionLeaderButton", "Lorg/bukkit/inventory/ItemStack;", "itemTemplate", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "faction", "Lru/elementcraft/clans/model/Faction;", "session", "Lru/elementcraft/clans/model/menu/impl/ClanFactionsLeadersMenu$Session;", "Session", "FactionData", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        ClanFactionsLeadersMenu.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ClanFactionsLeadersMenu.kt
                        ru/elementcraft/clans/model/menu/impl/ClanFactionsLeadersMenu
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,107:1
                        1557#2:108
                        1628#2,3:109
                        *S KotlinDebug
                        *F
                        + 1 ClanFactionsLeadersMenu.kt
                        ru/elementcraft/clans/model/menu/impl/ClanFactionsLeadersMenu
                        *L
                        88#1:108
                        88#1:109,3
                        *E
                        """ })
public final class ClanFactionsLeadersMenu extends ElementClansMenu
{
    @NotNull
    private final ConfigurationProvider<MenusConfiguration> menus;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final NamelessPluginPage root;
    
    @Inject
    public ClanFactionsLeadersMenu(@NotNull final ConfigurationProvider<MenusConfiguration> menus, @NotNull final Plugin plugin, @NotNull final Provider<MenuService> menuService, @NotNull final ViewService viewService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ConfigurationProvider<MenusConfiguration> menusConfiguration, @NotNull final Logger logger) {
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
        final MenuTemplate $this$reload_u24lambda_u246 = ((MenusConfiguration)this.menus.get()).getFactionLeaders();
        final int n = 0;
        ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, $this$reload_u24lambda_u246.registerMenu(this.plugin, (PluginPage)this.root, new TagResolver[0]), $this$reload_u24lambda_u246, '<', null, ClanFactionsLeadersMenu::reload$lambda$6$lambda$1, 4, null), $this$reload_u24lambda_u246, 'W', ClanFactionsLeadersMenu::reload$lambda$6$lambda$2, null, 8, null), $this$reload_u24lambda_u246, 'E', ClanFactionsLeadersMenu::reload$lambda$6$lambda$3, null, 8, null), $this$reload_u24lambda_u246, 'A', ClanFactionsLeadersMenu::reload$lambda$6$lambda$4, null, 8, null), $this$reload_u24lambda_u246, 'F', ClanFactionsLeadersMenu::reload$lambda$6$lambda$5, null, 8, null);
    }
    
    private final ItemStack createFactionLeaderButton(final ItemConfiguration itemTemplate, final Faction faction, final Session session) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   ru/elementcraft/clans/model/menu/impl/ClanFactionsLeadersMenu$Session.getFactionsData:()Ljava/util/Map;
        //     4: aload_2         /* faction */
        //     5: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    10: checkcast       Lru/elementcraft/clans/model/menu/impl/ClanFactionsLeadersMenu$FactionData;
        //    13: astore          data
        //    15: aload_1         /* itemTemplate */
        //    16: aconst_null    
        //    17: iconst_0       
        //    18: aconst_null    
        //    19: aload_1         /* itemTemplate */
        //    20: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.getLore:()Ljava/util/List;
        //    23: checkcast       Ljava/lang/Iterable;
        //    26: astore          5
        //    28: astore          17
        //    30: istore          16
        //    32: astore          15
        //    34: astore          14
        //    36: iconst_0       
        //    37: istore          $i$f$map
        //    39: aload           $this$map$iv
        //    41: astore          7
        //    43: new             Ljava/util/ArrayList;
        //    46: dup            
        //    47: aload           $this$map$iv
        //    49: bipush          10
        //    51: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    54: invokespecial   java/util/ArrayList.<init>:(I)V
        //    57: checkcast       Ljava/util/Collection;
        //    60: astore          destination$iv$iv
        //    62: iconst_0       
        //    63: istore          $i$f$mapTo
        //    65: aload           $this$mapTo$iv$iv
        //    67: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    72: astore          10
        //    74: aload           10
        //    76: invokeinterface java/util/Iterator.hasNext:()Z
        //    81: ifeq            249
        //    84: aload           10
        //    86: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    91: astore          item$iv$iv
        //    93: aload           destination$iv$iv
        //    95: aload           item$iv$iv
        //    97: checkcast       Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   100: astore          12
        //   102: astore          18
        //   104: iconst_0       
        //   105: istore          $i$a$-map-ClanFactionsLeadersMenu$createFactionLeaderButton$1
        //   107: aload           it
        //   109: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   112: ldc             "%clan_name%"
        //   114: aload           data
        //   116: dup            
        //   117: ifnull          127
        //   120: invokevirtual   ru/elementcraft/clans/model/menu/impl/ClanFactionsLeadersMenu$FactionData.getLeaderClanName:()Lnet/kyori/adventure/text/Component;
        //   123: dup            
        //   124: ifnonnull       140
        //   127: pop            
        //   128: ldc             "?"
        //   130: iconst_0       
        //   131: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   134: aconst_null    
        //   135: iconst_2       
        //   136: aconst_null    
        //   137: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   140: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   143: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/ComponentLike;
        //   146: ldc             "%exp%"
        //   148: aload           data
        //   150: dup            
        //   151: ifnull          168
        //   154: invokevirtual   ru/elementcraft/clans/model/menu/impl/ClanFactionsLeadersMenu$FactionData.getLeaderClanExp:()Ljava/lang/Integer;
        //   157: dup            
        //   158: ifnull          168
        //   161: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //   164: dup            
        //   165: ifnonnull       171
        //   168: pop            
        //   169: ldc             "?"
        //   171: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   174: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   177: ldc_w           "%clan_leader%"
        //   180: aload           data
        //   182: dup            
        //   183: ifnull          193
        //   186: invokevirtual   ru/elementcraft/clans/model/menu/impl/ClanFactionsLeadersMenu$FactionData.getLeaderClanLeadersName:()Ljava/lang/String;
        //   189: dup            
        //   190: ifnonnull       196
        //   193: pop            
        //   194: ldc             "?"
        //   196: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   199: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   202: ldc_w           "%lvl%"
        //   205: aload           data
        //   207: dup            
        //   208: ifnull          225
        //   211: invokevirtual   ru/elementcraft/clans/model/menu/impl/ClanFactionsLeadersMenu$FactionData.getLevel:()Ljava/lang/Integer;
        //   214: dup            
        //   215: ifnull          225
        //   218: invokevirtual   java/lang/Integer.toString:()Ljava/lang/String;
        //   221: dup            
        //   222: ifnonnull       228
        //   225: pop            
        //   226: ldc             "?"
        //   228: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   231: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   234: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapperKt.wrap:(Lnet/kyori/adventure/text/ComponentLike;)Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   237: aload           18
        //   239: swap           
        //   240: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   245: pop            
        //   246: goto            74
        //   249: aload           destination$iv$iv
        //   251: checkcast       Ljava/util/List;
        //   254: nop            
        //   255: astore          18
        //   257: aload           14
        //   259: aload           15
        //   261: iload           16
        //   263: aload           17
        //   265: aload           18
        //   267: aconst_null    
        //   268: aconst_null    
        //   269: aconst_null    
        //   270: aconst_null    
        //   271: aconst_null    
        //   272: sipush          503
        //   275: aconst_null    
        //   276: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.copy$default:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lorg/bukkit/Material;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Short;Ljava/util/Map;ILjava/lang/Object;)Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   279: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.toItem:()Lorg/bukkit/inventory/ItemStack;
        //   282: areturn        
        //    MethodParameters:
        //  Name          Flags  
        //  ------------  -----
        //  itemTemplate  
        //  faction       
        //  session       
        //    StackMapTable: 00 0A FF 00 4A 00 12 07 00 02 07 00 B6 07 00 CF 07 00 3B 07 00 39 07 00 BC 01 07 00 BC 07 00 C9 01 07 00 D1 00 00 00 07 00 B6 05 01 05 00 00 FF 00 34 00 13 07 00 02 07 00 B6 07 00 CF 07 00 3B 07 00 39 07 00 BC 01 07 00 BC 07 00 C9 01 07 00 D1 07 00 E4 07 00 DA 01 07 00 B6 05 01 05 07 00 C9 00 03 07 00 DC 07 00 E6 07 00 E4 FF 00 0C 00 13 07 00 02 07 00 B6 07 00 CF 07 00 3B 07 00 39 07 00 BC 01 07 00 BC 07 00 C9 01 07 00 D1 07 00 E4 07 00 DA 01 07 00 B6 05 01 05 07 00 C9 00 03 07 00 DC 07 00 E6 07 00 F0 FF 00 1B 00 13 07 00 02 07 00 B6 07 00 CF 07 00 3B 07 00 39 07 00 BC 01 07 00 BC 07 00 C9 01 07 00 D1 07 00 E4 07 00 DA 01 07 00 B6 05 01 05 07 00 C9 00 03 07 00 DC 07 00 E6 07 00 E4 FF 00 02 00 13 07 00 02 07 00 B6 07 00 CF 07 00 3B 07 00 39 07 00 BC 01 07 00 BC 07 00 C9 01 07 00 D1 07 00 E4 07 00 DA 01 07 00 B6 05 01 05 07 00 C9 00 03 07 00 DC 07 00 E6 07 00 E6 FF 00 15 00 13 07 00 02 07 00 B6 07 00 CF 07 00 3B 07 00 39 07 00 BC 01 07 00 BC 07 00 C9 01 07 00 D1 07 00 E4 07 00 DA 01 07 00 B6 05 01 05 07 00 C9 00 03 07 00 DC 07 00 E6 07 00 E4 FF 00 02 00 13 07 00 02 07 00 B6 07 00 CF 07 00 3B 07 00 39 07 00 BC 01 07 00 BC 07 00 C9 01 07 00 D1 07 00 E4 07 00 DA 01 07 00 B6 05 01 05 07 00 C9 00 03 07 00 DC 07 00 E6 07 00 E6 FF 00 1C 00 13 07 00 02 07 00 B6 07 00 CF 07 00 3B 07 00 39 07 00 BC 01 07 00 BC 07 00 C9 01 07 00 D1 07 00 E4 07 00 DA 01 07 00 B6 05 01 05 07 00 C9 00 03 07 00 DC 07 00 E6 07 00 E4 FF 00 02 00 13 07 00 02 07 00 B6 07 00 CF 07 00 3B 07 00 39 07 00 BC 01 07 00 BC 07 00 C9 01 07 00 D1 07 00 E4 07 00 DA 01 07 00 B6 05 01 05 07 00 C9 00 03 07 00 DC 07 00 E6 07 00 E6 FF 00 14 00 12 07 00 02 07 00 B6 07 00 CF 07 00 3B 07 00 39 07 00 BC 01 07 00 BC 07 00 C9 01 07 00 D1 00 00 00 07 00 B6 05 01 05 00 00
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
    
    private static final Unit reload$lambda$6$lambda$1$lambda$0(final ClanFactionsLeadersMenu this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openMainMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$6$lambda$1(final ClanFactionsLeadersMenu this$0, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)ClanFactionsLeadersMenu::reload$lambda$6$lambda$1$lambda$0);
        return Unit.INSTANCE;
    }
    
    private static final ItemStack reload$lambda$6$lambda$2(final ClanFactionsLeadersMenu this$0, final ItemConfiguration item, final InventoryPage page, final Player <unused var>) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        final Faction water = Faction.WATER;
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.ClanFactionsLeadersMenu.Session");
        return this$0.createFactionLeaderButton(item, water, (Session)session);
    }
    
    private static final ItemStack reload$lambda$6$lambda$3(final ClanFactionsLeadersMenu this$0, final ItemConfiguration item, final InventoryPage page, final Player <unused var>) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        final Faction earth = Faction.EARTH;
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.ClanFactionsLeadersMenu.Session");
        return this$0.createFactionLeaderButton(item, earth, (Session)session);
    }
    
    private static final ItemStack reload$lambda$6$lambda$4(final ClanFactionsLeadersMenu this$0, final ItemConfiguration item, final InventoryPage page, final Player <unused var>) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        final Faction air = Faction.AIR;
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.ClanFactionsLeadersMenu.Session");
        return this$0.createFactionLeaderButton(item, air, (Session)session);
    }
    
    private static final ItemStack reload$lambda$6$lambda$5(final ClanFactionsLeadersMenu this$0, final ItemConfiguration item, final InventoryPage page, final Player <unused var>) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        final Faction fire = Faction.FIRE;
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.ClanFactionsLeadersMenu.Session");
        return this$0.createFactionLeaderButton(item, fire, (Session)session);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u001a
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010$
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\b\u0010	¨\u0006
                                                       """ }, d2 = { "Lru/elementcraft/clans/model/menu/impl/ClanFactionsLeadersMenu$Session;", "Lru/boomearo/menuinv/api/session/InventorySessionImpl;", "factionsData", "", "Lru/elementcraft/clans/model/Faction;", "Lru/elementcraft/clans/model/menu/impl/ClanFactionsLeadersMenu$FactionData;", "<init>", "(Ljava/util/Map;)V", "getFactionsData", "()Ljava/util/Map;", "element-clans" })
    public static final class Session extends InventorySessionImpl
    {
        @NotNull
        private final Map<Faction, FactionData> factionsData;
        
        public Session(@NotNull final Map<Faction, FactionData> factionsData) {
            Intrinsics.checkNotNullParameter((Object)factionsData, "factionsData");
            this.factionsData = factionsData;
        }
        
        @NotNull
        public final Map<Faction, FactionData> getFactionsData() {
            return this.factionsData;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000&
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u0012
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b	\u0010
                                                       J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003¢\u0006\u0002\u0010\u000eJ>\u0010\u0017\u001a\u00020\u00002
                                                       \b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032
                                                       \b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052
                                                       \b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072
                                                       \b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001c\u001a\u00020\u0005H\u00d6\u0001J	\u0010\u001d\u001a\u00020\u0007H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006
                                                       
                                                       \u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006
                                                       
                                                       \u0002\u0010\u000f\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u001e""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/ClanFactionsLeadersMenu$FactionData;", "", "leaderClanName", "Lnet/kyori/adventure/text/Component;", "leaderClanExp", "", "leaderClanLeadersName", "", "level", "<init>", "(Lnet/kyori/adventure/text/Component;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V", "getLeaderClanName", "()Lnet/kyori/adventure/text/Component;", "getLeaderClanExp", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLeaderClanLeadersName", "()Ljava/lang/String;", "getLevel", "component1", "component2", "component3", "component4", "copy", "(Lnet/kyori/adventure/text/Component;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)Lru/elementcraft/clans/model/menu/impl/ClanFactionsLeadersMenu$FactionData;", "equals", "", "other", "hashCode", "toString", "element-clans" })
    public static final class FactionData
    {
        @Nullable
        private final Component leaderClanName;
        @Nullable
        private final Integer leaderClanExp;
        @Nullable
        private final String leaderClanLeadersName;
        @Nullable
        private final Integer level;
        
        public FactionData(@Nullable final Component leaderClanName, @Nullable final Integer leaderClanExp, @Nullable final String leaderClanLeadersName, @Nullable final Integer level) {
            this.leaderClanName = leaderClanName;
            this.leaderClanExp = leaderClanExp;
            this.leaderClanLeadersName = leaderClanLeadersName;
            this.level = level;
        }
        
        @Nullable
        public final Component getLeaderClanName() {
            return this.leaderClanName;
        }
        
        @Nullable
        public final Integer getLeaderClanExp() {
            return this.leaderClanExp;
        }
        
        @Nullable
        public final String getLeaderClanLeadersName() {
            return this.leaderClanLeadersName;
        }
        
        @Nullable
        public final Integer getLevel() {
            return this.level;
        }
        
        @Nullable
        public final Component component1() {
            return this.leaderClanName;
        }
        
        @Nullable
        public final Integer component2() {
            return this.leaderClanExp;
        }
        
        @Nullable
        public final String component3() {
            return this.leaderClanLeadersName;
        }
        
        @Nullable
        public final Integer component4() {
            return this.level;
        }
        
        @NotNull
        public final FactionData copy(@Nullable final Component leaderClanName, @Nullable final Integer leaderClanExp, @Nullable final String leaderClanLeadersName, @Nullable final Integer level) {
            return new FactionData(leaderClanName, leaderClanExp, leaderClanLeadersName, level);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "FactionData(leaderClanName=" + this.leaderClanName + ", leaderClanExp=" + this.leaderClanExp + ", leaderClanLeadersName=" + this.leaderClanLeadersName + ", level=" + this.level;
        }
        
        @Override
        public int hashCode() {
            int result = (this.leaderClanName == null) ? 0 : this.leaderClanName.hashCode();
            result = result * 31 + ((this.leaderClanExp == null) ? 0 : this.leaderClanExp.hashCode());
            result = result * 31 + ((this.leaderClanLeadersName == null) ? 0 : this.leaderClanLeadersName.hashCode());
            result = result * 31 + ((this.level == null) ? 0 : this.level.hashCode());
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FactionData)) {
                return false;
            }
            final FactionData factionData = (FactionData)other;
            return Intrinsics.areEqual((Object)this.leaderClanName, (Object)factionData.leaderClanName) && Intrinsics.areEqual((Object)this.leaderClanExp, (Object)factionData.leaderClanExp) && Intrinsics.areEqual((Object)this.leaderClanLeadersName, (Object)factionData.leaderClanLeadersName) && Intrinsics.areEqual((Object)this.level, (Object)factionData.level);
        }
    }
}
