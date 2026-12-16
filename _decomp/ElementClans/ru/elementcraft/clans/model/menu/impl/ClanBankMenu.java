// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.menu.impl;

import java.util.Collection;
import ru.boomearo.menuinv.api.session.InventorySessionImpl;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.bukkit.command.CommandSender;
import ru.boomearo.menuinv.api.session.InventorySession;
import kotlin.jvm.functions.Function0;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import ru.boomearo.menuinv.api.InventoryPage;
import kotlin.Unit;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import ru.elementcraft.commons.universal.DateTimeFormatters;
import net.kyori.adventure.text.minimessage.tag.resolver.Formatter;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.clans.model.BankTransaction;
import org.bukkit.inventory.ItemStack;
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
import ru.elementcraft.clans.controller.TextInputService;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.configuration.MenusConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.clans.model.menu.ElementClansMenu;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000v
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
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001(Bo\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010	\u001a\b\u0012\u0004\u0012\u00020\u000b0
                                                   \u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020"H\u0002J\u0018\u0010#\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020"H\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/ClanBankMenu;", "Lru/elementcraft/clans/model/menu/ElementClansMenu;", "menus", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MenusConfiguration;", "messages", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "plugin", "Lorg/bukkit/plugin/Plugin;", "menuService", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "Lru/elementcraft/clans/view/MenuService;", "textInputService", "Lru/elementcraft/clans/controller/TextInputService;", "viewService", "Lru/elementcraft/clans/view/ViewService;", "configurationProvider", "Lru/elementcraft/clans/configuration/Configuration;", "menusConfiguration", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/plugin/Plugin;Ljakarta/inject/Provider;Lru/elementcraft/clans/controller/TextInputService;Lru/elementcraft/clans/view/ViewService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/slf4j/Logger;)V", "root", "Lru/elementcraft/commons/paper/NamelessPluginPage;", "getRoot", "()Lru/elementcraft/commons/paper/NamelessPluginPage;", "reload", "", "createStateButton", "Lorg/bukkit/inventory/ItemStack;", "template", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "session", "Lru/elementcraft/clans/model/menu/impl/ClanBankMenu$Session;", "createTransactionHistoryButton", "formatTransaction", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "transaction", "Lru/elementcraft/clans/model/BankTransaction;", "Session", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        ClanBankMenu.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ClanBankMenu.kt
                        ru/elementcraft/clans/model/menu/impl/ClanBankMenu
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 3 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,136:1
                        1557#2:137
                        1628#2,3:138
                        1062#2:141
                        1557#2:143
                        1628#2,3:144
                        1#3:142
                        *S KotlinDebug
                        *F
                        + 1 ClanBankMenu.kt
                        ru/elementcraft/clans/model/menu/impl/ClanBankMenu
                        *L
                        97#1:137
                        97#1:138,3
                        107#1:141
                        110#1:143
                        110#1:144,3
                        *E
                        """ })
public final class ClanBankMenu extends ElementClansMenu
{
    @NotNull
    private final ConfigurationProvider<MenusConfiguration> menus;
    @NotNull
    private final ConfigurationProvider<MessagesConfiguration> messages;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final TextInputService textInputService;
    @NotNull
    private final NamelessPluginPage root;
    
    @Inject
    public ClanBankMenu(@NotNull final ConfigurationProvider<MenusConfiguration> menus, @NotNull final ConfigurationProvider<MessagesConfiguration> messages, @NotNull final Plugin plugin, @NotNull final Provider<MenuService> menuService, @NotNull final TextInputService textInputService, @NotNull final ViewService viewService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ConfigurationProvider<MenusConfiguration> menusConfiguration, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)menus, "menus");
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)menuService, "menuService");
        Intrinsics.checkNotNullParameter((Object)textInputService, "textInputService");
        Intrinsics.checkNotNullParameter((Object)viewService, "viewService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)menusConfiguration, "menusConfiguration");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        super(viewService, configurationProvider, menuService, menusConfiguration, logger);
        this.menus = menus;
        this.messages = messages;
        this.plugin = plugin;
        this.textInputService = textInputService;
        this.root = new NamelessPluginPage(this.plugin);
    }
    
    @NotNull
    public final NamelessPluginPage getRoot() {
        return this.root;
    }
    
    @Override
    public void reload() {
        final MenusConfiguration.ClanBankMenuConfiguration config = ((MenusConfiguration)this.menus.get()).getClanBank();
        final MenuTemplate $this$reload_u24lambda_u2412 = config.getTemplate();
        final int n = 0;
        ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, $this$reload_u24lambda_u2412.registerMenu(this.plugin, (PluginPage)this.root, new TagResolver[0]), $this$reload_u24lambda_u2412, '<', null, ClanBankMenu::reload$lambda$12$lambda$1, 4, null), $this$reload_u24lambda_u2412, 'S', ClanBankMenu::reload$lambda$12$lambda$2, null, 8, null), $this$reload_u24lambda_u2412, 'T', ClanBankMenu::reload$lambda$12$lambda$3, null, 8, null), $this$reload_u24lambda_u2412, 'W', null, ClanBankMenu::reload$lambda$12$lambda$7, 4, null), $this$reload_u24lambda_u2412, 'D', null, ClanBankMenu::reload$lambda$12$lambda$11, 4, null);
    }
    
    private final ItemStack createStateButton(final ItemConfiguration template, final Session session) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   ru/elementcraft/clans/model/menu/impl/ClanBankMenu$Session.getBalance:()J
        //     4: lstore_3        /* balance */
        //     5: aload_2         /* session */
        //     6: invokevirtual   ru/elementcraft/clans/model/menu/impl/ClanBankMenu$Session.getLimit:()J
        //     9: lstore          limit
        //    11: lload_3         /* balance */
        //    12: l2d            
        //    13: lload           limit
        //    15: l2d            
        //    16: ddiv           
        //    17: ldc2_w          100.0
        //    20: dmul           
        //    21: d2i            
        //    22: istore          fillPercent
        //    24: aload_1         /* template */
        //    25: aconst_null    
        //    26: iconst_0       
        //    27: aconst_null    
        //    28: aload_1         /* template */
        //    29: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.getLore:()Ljava/util/List;
        //    32: checkcast       Ljava/lang/Iterable;
        //    35: astore          8
        //    37: astore          20
        //    39: istore          19
        //    41: astore          18
        //    43: astore          17
        //    45: iconst_0       
        //    46: istore          $i$f$map
        //    48: aload           $this$map$iv
        //    50: astore          10
        //    52: new             Ljava/util/ArrayList;
        //    55: dup            
        //    56: aload           $this$map$iv
        //    58: bipush          10
        //    60: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    63: invokespecial   java/util/ArrayList.<init>:(I)V
        //    66: checkcast       Ljava/util/Collection;
        //    69: astore          destination$iv$iv
        //    71: iconst_0       
        //    72: istore          $i$f$mapTo
        //    74: aload           $this$mapTo$iv$iv
        //    76: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    81: astore          13
        //    83: aload           13
        //    85: invokeinterface java/util/Iterator.hasNext:()Z
        //    90: ifeq            188
        //    93: aload           13
        //    95: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   100: astore          item$iv$iv
        //   102: aload           destination$iv$iv
        //   104: aload           item$iv$iv
        //   106: checkcast       Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   109: astore          15
        //   111: astore          21
        //   113: iconst_0       
        //   114: istore          $i$a$-map-ClanBankMenu$createStateButton$1
        //   116: aload           it
        //   118: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   121: ldc             "%balance%"
        //   123: lload_3         /* balance */
        //   124: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   127: checkcast       Ljava/lang/Number;
        //   130: invokestatic    ru/elementcraft/commons/universal/ExtensionsKt.format:(Ljava/lang/Number;)Ljava/lang/String;
        //   133: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   136: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   139: ldc_w           "%limit%"
        //   142: lload           limit
        //   144: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   147: checkcast       Ljava/lang/Number;
        //   150: invokestatic    ru/elementcraft/commons/universal/ExtensionsKt.format:(Ljava/lang/Number;)Ljava/lang/String;
        //   153: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   156: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   159: ldc_w           "%fill_percent%"
        //   162: iload           fillPercent
        //   164: invokestatic    java/lang/String.valueOf:(I)Ljava/lang/String;
        //   167: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   170: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   173: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapperKt.wrap:(Lnet/kyori/adventure/text/ComponentLike;)Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   176: aload           21
        //   178: swap           
        //   179: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   184: pop            
        //   185: goto            83
        //   188: aload           destination$iv$iv
        //   190: checkcast       Ljava/util/List;
        //   193: nop            
        //   194: astore          21
        //   196: aload           17
        //   198: aload           18
        //   200: iload           19
        //   202: aload           20
        //   204: aload           21
        //   206: aconst_null    
        //   207: aconst_null    
        //   208: aconst_null    
        //   209: aconst_null    
        //   210: aconst_null    
        //   211: sipush          503
        //   214: aconst_null    
        //   215: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.copy$default:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lorg/bukkit/Material;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Short;Ljava/util/Map;ILjava/lang/Object;)Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   218: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.toItem:()Lorg/bukkit/inventory/ItemStack;
        //   221: areturn        
        //    MethodParameters:
        //  Name      Flags  
        //  --------  -----
        //  template  
        //  session   
        //    StackMapTable: 00 02 FF 00 53 00 13 07 00 02 07 00 D2 07 00 49 04 04 01 07 00 D8 01 07 00 D8 07 00 E5 01 07 00 EB 00 00 00 07 00 D2 05 01 05 00 00 FB 00 68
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
    
    private final ItemStack createTransactionHistoryButton(final ItemConfiguration template, final Session session) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   ru/elementcraft/clans/model/menu/impl/ClanBankMenu$Session.getTransactions:()Ljava/util/Collection;
        //     4: checkcast       Ljava/lang/Iterable;
        //     7: astore          $this$sortedByDescending$iv
        //     9: iconst_0       
        //    10: istore          $i$f$sortedByDescending
        //    12: aload           $this$sortedByDescending$iv
        //    14: new             Lru/elementcraft/clans/model/menu/impl/ClanBankMenu$createTransactionHistoryButton$$inlined$sortedByDescending$1;
        //    17: dup            
        //    18: invokespecial   ru/elementcraft/clans/model/menu/impl/ClanBankMenu$createTransactionHistoryButton$$inlined$sortedByDescending$1.<init>:()V
        //    21: checkcast       Ljava/util/Comparator;
        //    24: invokestatic    kotlin/collections/CollectionsKt.sortedWith:(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;
        //    27: astore_3        /* transactions */
        //    28: aload_1         /* template */
        //    29: aconst_null    
        //    30: iconst_0       
        //    31: aconst_null    
        //    32: aload_1         /* template */
        //    33: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.getLore:()Ljava/util/List;
        //    36: checkcast       Ljava/util/Collection;
        //    39: invokestatic    kotlin/collections/CollectionsKt.toMutableList:(Ljava/util/Collection;)Ljava/util/List;
        //    42: astore          4
        //    44: aload           4
        //    46: astore          5
        //    48: astore          21
        //    50: istore          20
        //    52: astore          19
        //    54: astore          18
        //    56: iconst_0       
        //    57: istore          $i$a$-apply-ClanBankMenu$createTransactionHistoryButton$1
        //    59: aload           $this$createTransactionHistoryButton_u24lambda_u2416
        //    61: aload_3         /* transactions */
        //    62: checkcast       Ljava/lang/Iterable;
        //    65: astore          7
        //    67: astore          8
        //    69: iconst_0       
        //    70: istore          $i$f$map
        //    72: aload           $this$map$iv
        //    74: astore          10
        //    76: new             Ljava/util/ArrayList;
        //    79: dup            
        //    80: aload           $this$map$iv
        //    82: bipush          10
        //    84: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    87: invokespecial   java/util/ArrayList.<init>:(I)V
        //    90: checkcast       Ljava/util/Collection;
        //    93: astore          destination$iv$iv
        //    95: iconst_0       
        //    96: istore          $i$f$mapTo
        //    98: aload           $this$mapTo$iv$iv
        //   100: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   105: astore          13
        //   107: aload           13
        //   109: invokeinterface java/util/Iterator.hasNext:()Z
        //   114: ifeq            158
        //   117: aload           13
        //   119: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   124: astore          item$iv$iv
        //   126: aload           destination$iv$iv
        //   128: aload           item$iv$iv
        //   130: checkcast       Lru/elementcraft/clans/model/BankTransaction;
        //   133: astore          15
        //   135: astore          16
        //   137: iconst_0       
        //   138: istore          $i$a$-map-ClanBankMenu$createTransactionHistoryButton$1$1
        //   140: aload_0         /* this */
        //   141: aload           it
        //   143: invokespecial   ru/elementcraft/clans/model/menu/impl/ClanBankMenu.formatTransaction:(Lru/elementcraft/clans/model/BankTransaction;)Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   146: aload           16
        //   148: swap           
        //   149: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   154: pop            
        //   155: goto            107
        //   158: aload           destination$iv$iv
        //   160: checkcast       Ljava/util/List;
        //   163: nop            
        //   164: aload           8
        //   166: swap           
        //   167: checkcast       Ljava/util/Collection;
        //   170: invokeinterface java/util/List.addAll:(Ljava/util/Collection;)Z
        //   175: pop            
        //   176: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   179: astore          22
        //   181: aload           18
        //   183: aload           19
        //   185: iload           20
        //   187: aload           21
        //   189: aload           4
        //   191: aconst_null    
        //   192: aconst_null    
        //   193: aconst_null    
        //   194: aconst_null    
        //   195: aconst_null    
        //   196: sipush          503
        //   199: aconst_null    
        //   200: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.copy$default:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lorg/bukkit/Material;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Short;Ljava/util/Map;ILjava/lang/Object;)Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   203: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.toItem:()Lorg/bukkit/inventory/ItemStack;
        //   206: areturn        
        //    MethodParameters:
        //  Name      Flags  
        //  --------  -----
        //  template  
        //  session   
        //    StackMapTable: 00 02 FF 00 6B 00 16 07 00 02 07 00 D2 07 00 49 07 01 21 07 01 21 07 01 21 01 07 00 D8 07 01 21 01 07 00 D8 07 00 E5 01 07 00 EB 00 00 00 00 07 00 D2 05 01 05 00 00 32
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
    
    private final ComponentWrapper formatTransaction(final BankTransaction transaction) {
        final String format = (transaction.amountDelta() > 0L) ? ((MenusConfiguration)this.menus.get()).getClanBank().getPlusTransactionLineFormat() : ((MenusConfiguration)this.menus.get()).getClanBank().getMinusTransactionLineFormat();
        final ComponentWrapper componentWrapper = ((MessagesConfiguration)this.messages.get()).getRoles().get(transaction.role());
        final ComponentLike role = (ComponentLike)((componentWrapper != null) ? componentWrapper : ((ComponentLike)ExtensionsKt.parseMiniMessage$default(transaction.role().name(), new TagResolver[0], (MiniMessage)null, 2, (Object)null)));
        return ComponentWrapperKt.wrap((ComponentLike)ExtensionsKt.parseMiniMessage$default(format, new TagResolver[] { (TagResolver)Placeholder.component("role", role), (TagResolver)Placeholder.unparsed("player", transaction.issuerNickname()), Formatter.number("abs_value", (Number)Math.abs(transaction.amountDelta())), (TagResolver)Placeholder.unparsed("date", ru.elementcraft.commons.universal.ExtensionsKt.format(transaction.date(), DateTimeFormatters.Companion.getYearMouthDayHourMinuteSecond())) }, (MiniMessage)null, 2, (Object)null));
    }
    
    private static final Unit reload$lambda$12$lambda$1$lambda$0(final ClanBankMenu this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openMainMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$12$lambda$1(final ClanBankMenu this$0, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)ClanBankMenu::reload$lambda$12$lambda$1$lambda$0);
        return Unit.INSTANCE;
    }
    
    private static final ItemStack reload$lambda$12$lambda$2(final ClanBankMenu this$0, final ItemConfiguration item, final InventoryPage page, final Player <unused var>) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.ClanBankMenu.Session");
        return this$0.createStateButton(item, (Session)session);
    }
    
    private static final ItemStack reload$lambda$12$lambda$3(final ClanBankMenu this$0, final ItemConfiguration item, final InventoryPage page, final Player <unused var>) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.ClanBankMenu.Session");
        return this$0.createTransactionHistoryButton(item, (Session)session);
    }
    
    private static final Unit reload$lambda$12$lambda$7$lambda$6$lambda$5(final Player $player, final long $amount) {
        ExtensionsKt.dispatchCommand((CommandSender)$player, "c withdraw " + $amount);
        return Unit.INSTANCE;
    }
    
    private static final boolean reload$lambda$12$lambda$7$lambda$6(final Player $player, final String text) {
        Intrinsics.checkNotNullParameter((Object)text, "text");
        final Long longOrNull = StringsKt.toLongOrNull(text);
        if (longOrNull != null) {
            final Long n = longOrNull;
            final long number = n.longValue();
            final int n2 = 0;
            final Long n3 = (number > 0L) ? n : null;
            if (n3 != null) {
                final long amount = n3;
                ExtensionsKt.runSync(ClanBankMenu::reload$lambda$12$lambda$7$lambda$6$lambda$5);
                return true;
            }
        }
        return false;
    }
    
    private static final Unit reload$lambda$12$lambda$7(final ClanBankMenu this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        page.close(true);
        this$0.textInputService.requestInput(player, ((MessagesConfiguration)this$0.messages.get()).getWithdrawAmountInput(), (Function1<? super String, Boolean>)ClanBankMenu::reload$lambda$12$lambda$7$lambda$6);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$12$lambda$11$lambda$10$lambda$9(final Player $player, final long $amount) {
        ExtensionsKt.dispatchCommand((CommandSender)$player, "c deposit " + $amount);
        return Unit.INSTANCE;
    }
    
    private static final boolean reload$lambda$12$lambda$11$lambda$10(final Player $player, final String text) {
        Intrinsics.checkNotNullParameter((Object)text, "text");
        final Long longOrNull = StringsKt.toLongOrNull(text);
        if (longOrNull != null) {
            final Long n = longOrNull;
            final long number = n.longValue();
            final int n2 = 0;
            final Long n3 = (number > 0L) ? n : null;
            if (n3 != null) {
                final long amount = n3;
                ExtensionsKt.runSync(ClanBankMenu::reload$lambda$12$lambda$11$lambda$10$lambda$9);
                return true;
            }
        }
        return false;
    }
    
    private static final Unit reload$lambda$12$lambda$11(final ClanBankMenu this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        page.close(true);
        this$0.textInputService.requestInput(player, ((MessagesConfiguration)this$0.messages.get()).getDepositAmountInput(), (Function1<? super String, Boolean>)ClanBankMenu::reload$lambda$12$lambda$11$lambda$10);
        return Unit.INSTANCE;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u001c
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u001e
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010	
                                                       \u0002\b	\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010	R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b
                                                       \u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b
                                                       \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000e\u0010¨\u0006\u000f""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/ClanBankMenu$Session;", "Lru/boomearo/menuinv/api/session/InventorySessionImpl;", "transactions", "", "Lru/elementcraft/clans/model/BankTransaction;", "balance", "", "limit", "<init>", "(Ljava/util/Collection;JJ)V", "getTransactions", "()Ljava/util/Collection;", "getBalance", "()J", "getLimit", "element-clans" })
    public static final class Session extends InventorySessionImpl
    {
        @NotNull
        private final Collection<BankTransaction> transactions;
        private final long balance;
        private final long limit;
        
        public Session(@NotNull final Collection<BankTransaction> transactions, final long balance, final long limit) {
            Intrinsics.checkNotNullParameter((Object)transactions, "transactions");
            this.transactions = transactions;
            this.balance = balance;
            this.limit = limit;
        }
        
        @NotNull
        public final Collection<BankTransaction> getTransactions() {
            return this.transactions;
        }
        
        public final long getBalance() {
            return this.balance;
        }
        
        public final long getLimit() {
            return this.limit;
        }
    }
}
