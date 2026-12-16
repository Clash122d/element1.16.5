// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.grant.commands;

import org.bukkit.entity.HumanEntity;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import ru.elementcraft.grant.events.GrantGiveEvent;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.menu.SGMenu;
import org.bukkit.event.inventory.InventoryClickEvent;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Map;
import java.util.List;
import kotlin.jvm.functions.Function1;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.Material;
import ru.elementcraft.commons.paper.ItemBuilder;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.buttons.SGButton;
import ru.elementcraft.grant.repository.entity.GivenElementModern;
import java.util.Collection;
import ru.elementcraft.grant.ElementWrapper;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.grant.service.ElementService;
import org.bukkit.plugin.Plugin;
import org.bukkit.Server;
import ru.elementcraft.grant.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.grant.repository.GrantRepository;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.SpiGUI;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;

@Route(name = "element")
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000`
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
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
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u001e
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0001\u0010\u0015\u001a\u00020\u0014H\u0007J.\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006 """ }, d2 = { "Lru/elementcraft/grant/commands/ElementCommand;", "", "spiGUI", "Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/SpiGUI;", "grantRepository", "Lru/elementcraft/grant/repository/GrantRepository;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/grant/configuration/Configuration;", "server", "Lorg/bukkit/Server;", "plugin", "Lorg/bukkit/plugin/Plugin;", "elementService", "Lru/elementcraft/grant/service/ElementService;", "<init>", "(Lcom/samjakob/spigui/SpiGUI;Lru/elementcraft/grant/repository/GrantRepository;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/Server;Lorg/bukkit/plugin/Plugin;Lru/elementcraft/grant/service/ElementService;)V", "onCommand", "", "player", "Lorg/bukkit/entity/Player;", "target", "createElementButton", "Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton;", "buttonConfig", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "element", "Lru/elementcraft/grant/ElementWrapper;", "givenElements", "", "Lru/elementcraft/grant/repository/entity/GivenElementModern;", "targetPlayer", "element-grant" })
@SourceDebugExtension({ """
                        SMAP
                        ElementCommand.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ElementCommand.kt
                        ru/elementcraft/grant/commands/ElementCommand
                        + 2 _Arrays.kt
                        kotlin/collections/ArraysKt___ArraysKt
                        + 3 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 4 ItemBuilder.kt
                        ru/elementcraft/commons/paper/ItemBuilder$Companion
                        + 5 SessionEnvironment.kt
                        ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment
                        *L
                        1#1,132:1
                        18810#2,2:133
                        774#3:135
                        865#3,2:136
                        1863#3,2:138
                        39#4:140
                        39#4:141
                        39#4:142
                        63#5:143
                        *S KotlinDebug
                        *F
                        + 1 ElementCommand.kt
                        ru/elementcraft/grant/commands/ElementCommand
                        *L
                        52#1:133,2
                        71#1:135
                        71#1:136,2
                        72#1:138,2
                        90#1:140
                        93#1:141
                        116#1:142
                        60#1:143
                        *E
                        """ })
public final class ElementCommand
{
    @NotNull
    private final SpiGUI spiGUI;
    @NotNull
    private final GrantRepository grantRepository;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final Server server;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final ElementService elementService;
    
    @Inject
    public ElementCommand(@NotNull final SpiGUI spiGUI, @NotNull final GrantRepository grantRepository, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Server server, @NotNull final Plugin plugin, @NotNull final ElementService elementService) {
        Intrinsics.checkNotNullParameter((Object)spiGUI, "spiGUI");
        Intrinsics.checkNotNullParameter((Object)grantRepository, "grantRepository");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)elementService, "elementService");
        this.spiGUI = spiGUI;
        this.grantRepository = grantRepository;
        this.configurationProvider = configurationProvider;
        this.server = server;
        this.plugin = plugin;
        this.elementService = elementService;
    }
    
    @Async
    @Execute(route = "grant")
    @Permission({ "ElementGrant.grant" })
    public final void onCommand(@NotNull final Player player, @Arg @NotNull final Player target) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "player"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* target */
        //     7: ldc             "target"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: getfield        ru/elementcraft/grant/commands/ElementCommand.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //    16: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //    21: checkcast       Lru/elementcraft/grant/configuration/Configuration;
        //    24: astore_3        /* config */
        //    25: aload_2         /* target */
        //    26: invokestatic    com/projectkorra/projectkorra/BendingPlayer.getBendingPlayer:(Lorg/bukkit/entity/Player;)Lcom/projectkorra/projectkorra/BendingPlayer;
        //    29: astore          targetBendingPlayer
        //    31: aload           targetBendingPlayer
        //    33: ifnull          110
        //    36: invokestatic    com/projectkorra/projectkorra/Element.getElements:()[Lcom/projectkorra/projectkorra/Element;
        //    39: dup            
        //    40: ldc             "getElements(...)"
        //    42: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    45: checkcast       [Ljava/lang/Object;
        //    48: astore          $this$none$iv
        //    50: iconst_0       
        //    51: istore          $i$f$none
        //    53: iconst_0       
        //    54: istore          7
        //    56: aload           $this$none$iv
        //    58: arraylength    
        //    59: istore          8
        //    61: iload           7
        //    63: iload           8
        //    65: if_icmpge       106
        //    68: aload           $this$none$iv
        //    70: iload           7
        //    72: aaload         
        //    73: astore          element$iv
        //    75: aload           element$iv
        //    77: checkcast       Lcom/projectkorra/projectkorra/Element;
        //    80: astore          it
        //    82: iconst_0       
        //    83: istore          $i$a$-none-ElementCommand$onCommand$1
        //    85: aload           targetBendingPlayer
        //    87: aload           it
        //    89: iconst_0       
        //    90: invokevirtual   com/projectkorra/projectkorra/BendingPlayer.hasElement:(Lcom/projectkorra/projectkorra/Element;Z)Z
        //    93: ifeq            100
        //    96: iconst_0       
        //    97: goto            107
        //   100: iinc            7, 1
        //   103: goto            61
        //   106: iconst_1       
        //   107: ifeq            124
        //   110: aload_1         /* player */
        //   111: aload_3         /* config */
        //   112: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getMessagePlayerDoesNotHaveAnyElement:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   115: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   118: invokeinterface org/bukkit/entity/Player.sendMessage:(Lnet/kyori/adventure/text/ComponentLike;)V
        //   123: return         
        //   124: aload_0         /* this */
        //   125: getfield        ru/elementcraft/grant/commands/ElementCommand.grantRepository:Lru/elementcraft/grant/repository/GrantRepository;
        //   128: aload_1         /* player */
        //   129: invokedynamic   BootstrapMethod #0, invoke:(Lorg/bukkit/entity/Player;)Lkotlin/jvm/functions/Function1;
        //   134: invokevirtual   ru/elementcraft/grant/repository/GrantRepository.openSession:(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
        //   137: checkcast       Ljava/util/List;
        //   140: astore          givenElements
        //   142: invokestatic    net/kyori/adventure/text/serializer/legacy/LegacyComponentSerializer.legacySection:()Lnet/kyori/adventure/text/serializer/legacy/LegacyComponentSerializer;
        //   145: aload_3         /* config */
        //   146: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getGui:()Lru/elementcraft/grant/configuration/GrantElementGuiConfiguration;
        //   149: invokevirtual   ru/elementcraft/grant/configuration/GrantElementGuiConfiguration.getTitle:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   152: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   155: ldc             "{player}"
        //   157: aload_2         /* target */
        //   158: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   163: dup            
        //   164: ldc             "getName(...)"
        //   166: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   169: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   172: invokeinterface net/kyori/adventure/text/Component.asComponent:()Lnet/kyori/adventure/text/Component;
        //   177: invokeinterface net/kyori/adventure/text/serializer/legacy/LegacyComponentSerializer.serialize:(Lnet/kyori/adventure/text/Component;)Ljava/lang/String;
        //   182: astore          7
        //   184: aload           7
        //   186: ldc             "serialize(...)"
        //   188: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   191: aload           7
        //   193: astore          title
        //   195: new             Ljava/util/ArrayList;
        //   198: dup            
        //   199: invokespecial   java/util/ArrayList.<init>:()V
        //   202: checkcast       Ljava/util/List;
        //   205: astore          infoLore
        //   207: aload           givenElements
        //   209: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   212: aload           givenElements
        //   214: checkcast       Ljava/lang/Iterable;
        //   217: astore          8
        //   219: nop            
        //   220: iconst_0       
        //   221: istore          $i$f$filter
        //   223: aload           $this$filter$iv
        //   225: astore          10
        //   227: new             Ljava/util/ArrayList;
        //   230: dup            
        //   231: invokespecial   java/util/ArrayList.<init>:()V
        //   234: checkcast       Ljava/util/Collection;
        //   237: astore          destination$iv$iv
        //   239: iconst_0       
        //   240: istore          $i$f$filterTo
        //   242: aload           $this$filterTo$iv$iv
        //   244: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   249: astore          13
        //   251: aload           13
        //   253: invokeinterface java/util/Iterator.hasNext:()Z
        //   258: ifeq            309
        //   261: aload           13
        //   263: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   268: astore          element$iv$iv
        //   270: aload           element$iv$iv
        //   272: checkcast       Lru/elementcraft/grant/repository/entity/GivenElementModern;
        //   275: astore          it
        //   277: iconst_0       
        //   278: istore          $i$a$-filter-ElementCommand$onCommand$2
        //   280: aload           it
        //   282: invokevirtual   ru/elementcraft/grant/repository/entity/GivenElementModern.getExpired:()Z
        //   285: ifne            292
        //   288: iconst_1       
        //   289: goto            293
        //   292: iconst_0       
        //   293: ifeq            251
        //   296: aload           destination$iv$iv
        //   298: aload           element$iv$iv
        //   300: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   305: pop            
        //   306: goto            251
        //   309: aload           destination$iv$iv
        //   311: checkcast       Ljava/util/List;
        //   314: nop            
        //   315: checkcast       Ljava/lang/Iterable;
        //   318: astore          8
        //   320: nop            
        //   321: iconst_0       
        //   322: istore          $i$f$forEach
        //   324: aload           $this$forEach$iv
        //   326: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   331: astore          10
        //   333: aload           10
        //   335: invokeinterface java/util/Iterator.hasNext:()Z
        //   340: ifeq            496
        //   343: aload           10
        //   345: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   350: astore          element$iv
        //   352: aload           element$iv
        //   354: checkcast       Lru/elementcraft/grant/repository/entity/GivenElementModern;
        //   357: astore          it
        //   359: iconst_0       
        //   360: istore          $i$a$-forEach-ElementCommand$onCommand$3
        //   362: aload_0         /* this */
        //   363: getfield        ru/elementcraft/grant/commands/ElementCommand.server:Lorg/bukkit/Server;
        //   366: aload           it
        //   368: invokevirtual   ru/elementcraft/grant/repository/entity/GivenElementModern.getTo:()Ljava/util/UUID;
        //   371: dup            
        //   372: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   375: invokeinterface org/bukkit/Server.getOfflinePlayer:(Ljava/util/UUID;)Lorg/bukkit/OfflinePlayer;
        //   380: invokeinterface org/bukkit/OfflinePlayer.getName:()Ljava/lang/String;
        //   385: astore          playerName
        //   387: aload_3         /* config */
        //   388: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getElementTranslations:()Ljava/util/Map;
        //   391: aload           it
        //   393: invokevirtual   ru/elementcraft/grant/repository/entity/GivenElementModern.getElement:()Lru/elementcraft/grant/ElementWrapper;
        //   396: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   401: checkcast       Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   404: dup            
        //   405: ifnull          424
        //   408: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper.getComponent:()Lnet/kyori/adventure/text/Component;
        //   411: dup            
        //   412: ifnull          424
        //   415: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   418: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.legacy:(Lnet/kyori/adventure/text/ComponentLike;)Ljava/lang/String;
        //   421: goto            426
        //   424: pop            
        //   425: aconst_null    
        //   426: astore          element
        //   428: aload           it
        //   430: invokevirtual   ru/elementcraft/grant/repository/entity/GivenElementModern.remainingTime:()Ljava/time/Duration;
        //   433: getstatic       java/time/temporal/ChronoUnit.SECONDS:Ljava/time/temporal/ChronoUnit;
        //   436: iconst_0       
        //   437: iconst_2       
        //   438: aconst_null    
        //   439: invokestatic    ru/elementcraft/commons/universal/ExtensionsKt.truncate$default:(Ljava/time/Duration;Ljava/time/temporal/ChronoUnit;ZILjava/lang/Object;)Ljava/time/Duration;
        //   442: invokestatic    ru/elementcraft/commons/__libraries__/io/github/blackbaroness/durationserializer/DurationFormats.mediumLengthRussian:()Lru/elementcraft/commons/__libraries__/io/github/blackbaroness/durationserializer/format/DurationFormat;
        //   445: dup            
        //   446: ldc_w           "mediumLengthRussian(...)"
        //   449: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   452: invokestatic    ru/elementcraft/commons/universal/ExtensionsKt.format:(Ljava/time/Duration;Lru/elementcraft/commons/__libraries__/io/github/blackbaroness/durationserializer/format/DurationFormat;)Ljava/lang/String;
        //   455: astore          duration
        //   457: aload           infoLore
        //   459: getstatic       org/bukkit/ChatColor.WHITE:Lorg/bukkit/ChatColor;
        //   462: aload           infoLore
        //   464: invokeinterface java/util/List.size:()I
        //   469: iconst_1       
        //   470: iadd           
        //   471: aload           playerName
        //   473: aload           element
        //   475: getstatic       org/bukkit/ChatColor.GRAY:Lorg/bukkit/ChatColor;
        //   478: aload           duration
        //   480: invokedynamic   BootstrapMethod #1, makeConcatWithConstants:(Lorg/bukkit/ChatColor;ILjava/lang/String;Ljava/lang/String;Lorg/bukkit/ChatColor;Ljava/lang/String;)Ljava/lang/String;
        //   485: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   490: pop            
        //   491: nop            
        //   492: nop            
        //   493: goto            333
        //   496: nop            
        //   497: aload           infoLore
        //   499: invokeinterface java/util/List.size:()I
        //   504: aload_0         /* this */
        //   505: getfield        ru/elementcraft/grant/commands/ElementCommand.elementService:Lru/elementcraft/grant/service/ElementService;
        //   508: aload_1         /* player */
        //   509: invokevirtual   ru/elementcraft/grant/service/ElementService.getMaxElementPlayerCanGive:(Lorg/bukkit/entity/Player;)I
        //   512: if_icmpge       543
        //   515: aload           infoLore
        //   517: getstatic       org/bukkit/ChatColor.WHITE:Lorg/bukkit/ChatColor;
        //   520: aload           infoLore
        //   522: invokeinterface java/util/List.size:()I
        //   527: iconst_1       
        //   528: iadd           
        //   529: invokedynamic   BootstrapMethod #2, makeConcatWithConstants:(Lorg/bukkit/ChatColor;I)Ljava/lang/String;
        //   534: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   539: pop            
        //   540: goto            497
        //   543: aload_0         /* this */
        //   544: aload_3         /* config */
        //   545: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getGui:()Lru/elementcraft/grant/configuration/GrantElementGuiConfiguration;
        //   548: invokevirtual   ru/elementcraft/grant/configuration/GrantElementGuiConfiguration.getWaterButton:()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   551: getstatic       ru/elementcraft/grant/ElementWrapper.WATER:Lru/elementcraft/grant/ElementWrapper;
        //   554: aload           givenElements
        //   556: checkcast       Ljava/util/Collection;
        //   559: aload_2         /* target */
        //   560: invokespecial   ru/elementcraft/grant/commands/ElementCommand.createElementButton:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/grant/ElementWrapper;Ljava/util/Collection;Lorg/bukkit/entity/Player;)Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton;
        //   563: astore          waterButton
        //   565: aload_0         /* this */
        //   566: aload_3         /* config */
        //   567: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getGui:()Lru/elementcraft/grant/configuration/GrantElementGuiConfiguration;
        //   570: invokevirtual   ru/elementcraft/grant/configuration/GrantElementGuiConfiguration.getEarthButton:()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   573: getstatic       ru/elementcraft/grant/ElementWrapper.EARTH:Lru/elementcraft/grant/ElementWrapper;
        //   576: aload           givenElements
        //   578: checkcast       Ljava/util/Collection;
        //   581: aload_2         /* target */
        //   582: invokespecial   ru/elementcraft/grant/commands/ElementCommand.createElementButton:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/grant/ElementWrapper;Ljava/util/Collection;Lorg/bukkit/entity/Player;)Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton;
        //   585: astore          earthButton
        //   587: aload_0         /* this */
        //   588: aload_3         /* config */
        //   589: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getGui:()Lru/elementcraft/grant/configuration/GrantElementGuiConfiguration;
        //   592: invokevirtual   ru/elementcraft/grant/configuration/GrantElementGuiConfiguration.getAirButton:()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   595: getstatic       ru/elementcraft/grant/ElementWrapper.AIR:Lru/elementcraft/grant/ElementWrapper;
        //   598: aload           givenElements
        //   600: checkcast       Ljava/util/Collection;
        //   603: aload_2         /* target */
        //   604: invokespecial   ru/elementcraft/grant/commands/ElementCommand.createElementButton:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/grant/ElementWrapper;Ljava/util/Collection;Lorg/bukkit/entity/Player;)Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton;
        //   607: astore          airButton
        //   609: aload_0         /* this */
        //   610: aload_3         /* config */
        //   611: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getGui:()Lru/elementcraft/grant/configuration/GrantElementGuiConfiguration;
        //   614: invokevirtual   ru/elementcraft/grant/configuration/GrantElementGuiConfiguration.getFireButton:()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   617: getstatic       ru/elementcraft/grant/ElementWrapper.FIRE:Lru/elementcraft/grant/ElementWrapper;
        //   620: aload           givenElements
        //   622: checkcast       Ljava/util/Collection;
        //   625: aload_2         /* target */
        //   626: invokespecial   ru/elementcraft/grant/commands/ElementCommand.createElementButton:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/grant/ElementWrapper;Ljava/util/Collection;Lorg/bukkit/entity/Player;)Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton;
        //   629: astore          fireButton
        //   631: getstatic       ru/elementcraft/commons/paper/ItemBuilder.Companion:Lru/elementcraft/commons/paper/ItemBuilder$Companion;
        //   634: astore          this_$iv
        //   636: iconst_0       
        //   637: istore          $i$f$build
        //   639: new             Lru/elementcraft/commons/paper/ItemBuilder;
        //   642: dup            
        //   643: aconst_null    
        //   644: iconst_0       
        //   645: aconst_null    
        //   646: aconst_null    
        //   647: aconst_null    
        //   648: aconst_null    
        //   649: aconst_null    
        //   650: aconst_null    
        //   651: aconst_null    
        //   652: aconst_null    
        //   653: sipush          1023
        //   656: aconst_null    
        //   657: invokespecial   ru/elementcraft/commons/paper/ItemBuilder.<init>:(Lorg/bukkit/Material;ILnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/Short;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Collection;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   660: astore          15
        //   662: aload           15
        //   664: astore          $this$onCommand_u24lambda_u244
        //   666: iconst_0       
        //   667: istore          $i$a$-build-ElementCommand$onCommand$exitButton$1
        //   669: aload           $this$onCommand_u24lambda_u244
        //   671: aload_3         /* config */
        //   672: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getGui:()Lru/elementcraft/grant/configuration/GrantElementGuiConfiguration;
        //   675: invokevirtual   ru/elementcraft/grant/configuration/GrantElementGuiConfiguration.getExitButton:()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   678: invokevirtual   ru/elementcraft/commons/paper/ItemBuilder.import:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;)V
        //   681: aload           15
        //   683: invokevirtual   ru/elementcraft/commons/paper/ItemBuilder.build:()Lorg/bukkit/inventory/ItemStack;
        //   686: astore          19
        //   688: new             Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton;
        //   691: dup            
        //   692: aload           19
        //   694: invokespecial   ru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton.<init>:(Lorg/bukkit/inventory/ItemStack;)V
        //   697: aload_0         /* this */
        //   698: aload_1         /* player */
        //   699: invokedynamic   BootstrapMethod #3, onClick:(Lru/elementcraft/grant/commands/ElementCommand;Lorg/bukkit/entity/Player;)Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButtonListener;
        //   704: invokevirtual   ru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton.withListener:(Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButtonListener;)Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton;
        //   707: astore          exitButton
        //   709: getstatic       ru/elementcraft/commons/paper/ItemBuilder.Companion:Lru/elementcraft/commons/paper/ItemBuilder$Companion;
        //   712: astore          this_$iv
        //   714: iconst_0       
        //   715: istore          $i$f$build
        //   717: new             Lru/elementcraft/commons/paper/ItemBuilder;
        //   720: dup            
        //   721: aconst_null    
        //   722: iconst_0       
        //   723: aconst_null    
        //   724: aconst_null    
        //   725: aconst_null    
        //   726: aconst_null    
        //   727: aconst_null    
        //   728: aconst_null    
        //   729: aconst_null    
        //   730: aconst_null    
        //   731: sipush          1023
        //   734: aconst_null    
        //   735: invokespecial   ru/elementcraft/commons/paper/ItemBuilder.<init>:(Lorg/bukkit/Material;ILnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/Short;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Collection;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   738: astore          16
        //   740: aload           16
        //   742: astore          $this$onCommand_u24lambda_u247
        //   744: iconst_0       
        //   745: istore          $i$a$-build-ElementCommand$onCommand$infoButton$1
        //   747: aload           $this$onCommand_u24lambda_u247
        //   749: aload_3         /* config */
        //   750: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getGui:()Lru/elementcraft/grant/configuration/GrantElementGuiConfiguration;
        //   753: invokevirtual   ru/elementcraft/grant/configuration/GrantElementGuiConfiguration.getInfoButton:()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   756: invokevirtual   ru/elementcraft/commons/paper/ItemBuilder.import:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;)V
        //   759: aload           $this$onCommand_u24lambda_u247
        //   761: aload           infoLore
        //   763: invokevirtual   ru/elementcraft/commons/paper/ItemBuilder.lore:(Ljava/util/List;)V
        //   766: aload           16
        //   768: invokevirtual   ru/elementcraft/commons/paper/ItemBuilder.build:()Lorg/bukkit/inventory/ItemStack;
        //   771: astore          20
        //   773: new             Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton;
        //   776: dup            
        //   777: aload           20
        //   779: invokespecial   ru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton.<init>:(Lorg/bukkit/inventory/ItemStack;)V
        //   782: astore          infoButton
        //   784: aload_0         /* this */
        //   785: getfield        ru/elementcraft/grant/commands/ElementCommand.server:Lorg/bukkit/Server;
        //   788: invokeinterface org/bukkit/Server.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //   793: aload_0         /* this */
        //   794: getfield        ru/elementcraft/grant/commands/ElementCommand.plugin:Lorg/bukkit/plugin/Plugin;
        //   797: aload_0         /* this */
        //   798: aload           title
        //   800: aload           waterButton
        //   802: aload           earthButton
        //   804: aload           airButton
        //   806: aload           fireButton
        //   808: aload           exitButton
        //   810: aload           infoButton
        //   812: aload_1         /* player */
        //   813: invokedynamic   BootstrapMethod #4, run:(Lru/elementcraft/grant/commands/ElementCommand;Ljava/lang/String;Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton;Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton;Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton;Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton;Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton;Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton;Lorg/bukkit/entity/Player;)Ljava/lang/Runnable;
        //   818: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //   823: pop            
        //   824: return         
        //    MethodParameters:
        //  Name    Flags  
        //  ------  -----
        //  player  
        //  target  
        //    StackMapTable: 00 10 FF 00 3D 00 09 07 00 02 07 00 81 07 00 81 07 00 6C 07 00 6E 07 00 7F 01 01 01 00 00 FE 00 26 07 00 04 07 00 74 01 F8 00 05 40 01 FF 00 02 00 05 07 00 02 07 00 81 07 00 81 07 00 6C 07 00 6E 00 00 FF 00 0D 00 09 07 00 02 07 00 81 07 00 81 07 00 6C 07 00 6E 07 00 7F 01 01 01 00 00 FF 00 7E 00 0E 07 00 02 07 00 81 07 00 81 07 00 6C 07 00 6E 07 00 AB 07 00 E5 07 00 AB 07 00 DD 01 07 00 DD 07 00 DF 01 07 00 E7 00 00 FE 00 28 07 00 04 07 00 F0 01 40 01 F8 00 0F FF 00 17 00 0C 07 00 02 07 00 81 07 00 81 07 00 6C 07 00 6E 07 00 AB 07 00 E5 07 00 AB 07 00 DD 01 07 00 E7 07 00 04 00 00 FF 00 5A 00 0F 07 00 02 07 00 81 07 00 81 07 00 6C 07 00 6E 07 00 AB 07 00 E5 07 00 AB 07 00 DD 01 07 00 E7 07 00 04 07 00 F0 01 07 00 E5 00 01 07 00 04 41 07 00 E5 F8 00 45 00 2D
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
    
    private final SGButton createElementButton(final ItemConfiguration buttonConfig, final ElementWrapper element, final Collection<? extends GivenElementModern> givenElements, final Player targetPlayer) {
        final ItemBuilder.Companion this_$iv = ItemBuilder.Companion;
        final int $i$f$build = 0;
        final ItemBuilder $this$createElementButton_u24lambda_u249 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
        final int n = 0;
        $this$createElementButton_u24lambda_u249.import(buttonConfig);
        final SGButton withListener = new SGButton($this$createElementButton_u24lambda_u249.build()).withListener(ElementCommand::createElementButton$lambda$11);
        Intrinsics.checkNotNullExpressionValue((Object)withListener, "withListener(...)");
        return withListener;
    }
    
    private static final List onCommand$lambda$1(final Player $player, final SessionEnvironment $this$openSession) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$openSession"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_1         /* $this$openSession */
        //     8: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.getSession:()Lru/elementcraft/commons/__libraries__/org/hibernate/Session;
        //    11: iconst_1       
        //    12: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/Session.setDefaultReadOnly:(Z)V
        //    17: aload_1         /* $this$openSession */
        //    18: astore_2       
        //    19: ldc_w           "FROM GivenElementModern WHERE from = :from"
        //    22: astore_3        /* hql$iv */
        //    23: iconst_0       
        //    24: istore          $i$f$createSelectionQuery
        //    26: aload_2         /* this_$iv */
        //    27: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.getSession:()Lru/elementcraft/commons/__libraries__/org/hibernate/Session;
        //    30: aload_3         /* hql$iv */
        //    31: ldc             Lru/elementcraft/grant/repository/entity/GivenElementModern;.class
        //    33: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/Session.createSelectionQuery:(Ljava/lang/String;Ljava/lang/Class;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //    38: dup            
        //    39: ldc_w           "createSelectionQuery(...)"
        //    42: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    45: ldc_w           "from"
        //    48: aload_0         /* $player */
        //    49: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //    54: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.setParameter:(Ljava/lang/String;Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //    59: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.getResultList:()Ljava/util/List;
        //    64: areturn        
        //    MethodParameters:
        //  Name               Flags      
        //  -----------------  ---------
        //  $player            SYNTHETIC
        //  $this$openSession  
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
    
    private static final void onCommand$lambda$6$lambda$5(final Player $player) {
        $player.closeInventory();
    }
    
    private static final void onCommand$lambda$6(final ElementCommand this$0, final Player $player, final InventoryClickEvent it) {
        this$0.server.getScheduler().runTask(this$0.plugin, ElementCommand::onCommand$lambda$6$lambda$5);
    }
    
    private static final void onCommand$lambda$8(final ElementCommand this$0, final String $title, final SGButton $waterButton, final SGButton $earthButton, final SGButton $airButton, final SGButton $fireButton, final SGButton $exitButton, final SGButton $infoButton, final Player $player) {
        final SGMenu menu = this$0.spiGUI.create($title, 4);
        menu.setAutomaticPaginationEnabled(false);
        menu.setBlockDefaultInteractions(true);
        menu.setButton(10, $waterButton);
        menu.setButton(12, $earthButton);
        menu.setButton(14, $airButton);
        menu.setButton(16, $fireButton);
        menu.setButton(27, $exitButton);
        menu.setButton(31, $infoButton);
        $player.openInventory(menu.getInventory());
    }
    
    private static final void createElementButton$lambda$11$lambda$10(final Player $player) {
        $player.closeInventory();
    }
    
    private static final void createElementButton$lambda$11(final ElementCommand this$0, final Player $targetPlayer, final Collection $givenElements, final ElementWrapper $element, final InventoryClickEvent event) {
        final HumanEntity whoClicked = event.getWhoClicked();
        Intrinsics.checkNotNull((Object)whoClicked, "null cannot be cast to non-null type org.bukkit.entity.Player");
        final Player player = (Player)whoClicked;
        final GrantGiveEvent grantGiveEvent = new GrantGiveEvent(player);
        Bukkit.getPluginManager().callEvent((Event)grantGiveEvent);
        if (grantGiveEvent.isCancelled()) {
            return;
        }
        this$0.server.getScheduler().runTask(this$0.plugin, ElementCommand::createElementButton$lambda$11$lambda$10);
        this$0.elementService.giveElement(player, $targetPlayer, $givenElements, $element);
    }
}
