// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.commands;

import ru.elementcraft.elementtestdonate.repository.entity.TestDonateEntity;
import ru.elementcraft.elementtestdonate.repository.TestDonateRepository;
import ru.elementcraft.elementtestdonate.ElementTestDonate;
import java.util.UUID;
import java.util.Iterator;
import net.luckperms.api.node.Node;
import java.util.ArrayList;
import net.luckperms.api.node.types.InheritanceNode;
import java.util.List;
import net.luckperms.api.model.user.User;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import ru.elementcraft.wgaddons.repository.TransferRepository;
import ru.elementcraft.wgaddons.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import net.luckperms.api.LuckPerms;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "kurator.transfer" })
@Route(name = "transfer")
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000V
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010"
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010 
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b	\u0010
                                                   J$\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\r2\b\b\u0001\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u001d""" }, d2 = { "Lru/elementcraft/wgaddons/commands/TransferCommand;", "", "luckperms", "Lnet/luckperms/api/LuckPerms;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/wgaddons/configuration/Configuration;", "transferRepository", "Lru/elementcraft/wgaddons/repository/TransferRepository;", "<init>", "(Lnet/luckperms/api/LuckPerms;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/wgaddons/repository/TransferRepository;)V", "tempPermissionsToTransfer", "", "", "onCommand", "", "firstName", "secondName", "sender", "Lorg/bukkit/command/CommandSender;", "getInheritedGroups", "", "Lnet/luckperms/api/node/types/InheritanceNode;", "user", "Lnet/luckperms/api/model/user/User;", "isOnTestDonate", "", "uuid", "Ljava/util/UUID;", "element-wg-addons" })
@SourceDebugExtension({ """
                        SMAP
                        TransferCommand.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 TransferCommand.kt
                        ru/elementcraft/wgaddons/commands/TransferCommand
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,183:1
                        808#2,11:184
                        774#2:195
                        865#2,2:196
                        1863#2,2:198
                        *S KotlinDebug
                        *F
                        + 1 TransferCommand.kt
                        ru/elementcraft/wgaddons/commands/TransferCommand
                        *L
                        101#1:184,11
                        102#1:195
                        102#1:196,2
                        103#1:198,2
                        *E
                        """ })
public final class TransferCommand
{
    @NotNull
    private final LuckPerms luckperms;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final TransferRepository transferRepository;
    @NotNull
    private final Set<String> tempPermissionsToTransfer;
    
    @Inject
    public TransferCommand(@NotNull final LuckPerms luckperms, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final TransferRepository transferRepository) {
        Intrinsics.checkNotNullParameter((Object)luckperms, "luckperms");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)transferRepository, "transferRepository");
        this.luckperms = luckperms;
        this.configurationProvider = configurationProvider;
        this.transferRepository = transferRepository;
        this.tempPermissionsToTransfer = SetsKt.setOf((Object[])new String[] { "30d.buydonate.water", "90d.buydonate.water", "30d.buydonate.chi", "90d.buydonate.chi", "30d.buydonate.earth", "90d.buydonate.earth", "30d.buydonate.air", "90d.buydonate.air", "30d.buydonate.lava", "90d.buydonate.lava", "30d.buydonate.lfire", "90d.buydonate.lfire", "30d.buydonate.blood", "90d.buydonate.blood", "30d.buydonate.avatar", "90d.buydonate.avatar", "30d.buydonate.sdux", "90d.buydonate.sdux", "30d.buydonate.ddux", "90d.buydonate.ddux", "30d.buydonate.great", "90d.buydonate.great", "30d.buydonate.theruler", "90d.buydonate.theruler" });
    }
    
    @Execute
    @Async
    public final void onCommand(@Arg @NotNull final String firstName, @Arg @NotNull final String secondName, @NotNull final CommandSender sender) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "firstName"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* secondName */
        //     7: ldc             "secondName"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* sender */
        //    13: ldc             "sender"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: getstatic       ru/elementcraft/commons/universal/util/UUIDUtils.Companion:Lru/elementcraft/commons/universal/util/UUIDUtils$Companion;
        //    21: aload_1         /* firstName */
        //    22: invokevirtual   ru/elementcraft/commons/universal/util/UUIDUtils$Companion.getOfflineUUIDByPlayerName:(Ljava/lang/String;)Ljava/util/UUID;
        //    25: astore          firstUser
        //    27: aload_0         /* this */
        //    28: getfield        ru/elementcraft/wgaddons/commands/TransferCommand.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //    31: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //    36: checkcast       Lru/elementcraft/wgaddons/configuration/Configuration;
        //    39: invokevirtual   ru/elementcraft/wgaddons/configuration/Configuration.getPersonalTransfer:()Lru/elementcraft/wgaddons/configuration/PersonalTransfer;
        //    42: astore          personalTransfer
        //    44: aload_0         /* this */
        //    45: getfield        ru/elementcraft/wgaddons/commands/TransferCommand.transferRepository:Lru/elementcraft/wgaddons/repository/TransferRepository;
        //    48: aload           firstUser
        //    50: invokevirtual   ru/elementcraft/wgaddons/repository/TransferRepository.isPlayerExistsInBanManager:(Ljava/util/UUID;)Z
        //    53: ifne            77
        //    56: aload_3         /* sender */
        //    57: aload           personalTransfer
        //    59: invokevirtual   ru/elementcraft/wgaddons/configuration/PersonalTransfer.getPlayerNotExists:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //    62: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //    65: ldc             "%name%"
        //    67: aload_1         /* firstName */
        //    68: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //    71: invokeinterface org/bukkit/command/CommandSender.sendMessage:(Lnet/kyori/adventure/text/Component;)V
        //    76: return         
        //    77: getstatic       ru/elementcraft/commons/universal/util/UUIDUtils.Companion:Lru/elementcraft/commons/universal/util/UUIDUtils$Companion;
        //    80: aload_2         /* secondName */
        //    81: invokevirtual   ru/elementcraft/commons/universal/util/UUIDUtils$Companion.getOfflineUUIDByPlayerName:(Ljava/lang/String;)Ljava/util/UUID;
        //    84: astore          secondUser
        //    86: aload_0         /* this */
        //    87: getfield        ru/elementcraft/wgaddons/commands/TransferCommand.transferRepository:Lru/elementcraft/wgaddons/repository/TransferRepository;
        //    90: aload           secondUser
        //    92: invokevirtual   ru/elementcraft/wgaddons/repository/TransferRepository.isPlayerExistsInBanManager:(Ljava/util/UUID;)Z
        //    95: ifne            119
        //    98: aload_3         /* sender */
        //    99: aload           personalTransfer
        //   101: invokevirtual   ru/elementcraft/wgaddons/configuration/PersonalTransfer.getPlayerNotExists:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   104: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   107: ldc             "%name%"
        //   109: aload_2         /* secondName */
        //   110: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   113: invokeinterface org/bukkit/command/CommandSender.sendMessage:(Lnet/kyori/adventure/text/Component;)V
        //   118: return         
        //   119: aload_0         /* this */
        //   120: aload           firstUser
        //   122: invokespecial   ru/elementcraft/wgaddons/commands/TransferCommand.isOnTestDonate:(Ljava/util/UUID;)Z
        //   125: ifeq            149
        //   128: aload_3         /* sender */
        //   129: aload           personalTransfer
        //   131: invokevirtual   ru/elementcraft/wgaddons/configuration/PersonalTransfer.getOnDonateTest:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   134: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   137: ldc             "%name%"
        //   139: aload_1         /* firstName */
        //   140: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   143: invokeinterface org/bukkit/command/CommandSender.sendMessage:(Lnet/kyori/adventure/text/Component;)V
        //   148: return         
        //   149: aload_0         /* this */
        //   150: aload           secondUser
        //   152: invokespecial   ru/elementcraft/wgaddons/commands/TransferCommand.isOnTestDonate:(Ljava/util/UUID;)Z
        //   155: ifeq            179
        //   158: aload_3         /* sender */
        //   159: aload           personalTransfer
        //   161: invokevirtual   ru/elementcraft/wgaddons/configuration/PersonalTransfer.getOnDonateTest:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   164: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   167: ldc             "%name%"
        //   169: aload_2         /* secondName */
        //   170: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   173: invokeinterface org/bukkit/command/CommandSender.sendMessage:(Lnet/kyori/adventure/text/Component;)V
        //   178: return         
        //   179: aload_0         /* this */
        //   180: getfield        ru/elementcraft/wgaddons/commands/TransferCommand.transferRepository:Lru/elementcraft/wgaddons/repository/TransferRepository;
        //   183: aload           firstUser
        //   185: invokevirtual   ru/elementcraft/wgaddons/repository/TransferRepository.isBannedByBanManager:(Ljava/util/UUID;)Z
        //   188: ifeq            212
        //   191: aload_3         /* sender */
        //   192: aload           personalTransfer
        //   194: invokevirtual   ru/elementcraft/wgaddons/configuration/PersonalTransfer.getBanned:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   197: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   200: ldc             "%name%"
        //   202: aload_1         /* firstName */
        //   203: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   206: invokeinterface org/bukkit/command/CommandSender.sendMessage:(Lnet/kyori/adventure/text/Component;)V
        //   211: return         
        //   212: aload_0         /* this */
        //   213: getfield        ru/elementcraft/wgaddons/commands/TransferCommand.transferRepository:Lru/elementcraft/wgaddons/repository/TransferRepository;
        //   216: aload           firstUser
        //   218: invokevirtual   ru/elementcraft/wgaddons/repository/TransferRepository.isMutedByBanManager:(Ljava/util/UUID;)Z
        //   221: ifeq            245
        //   224: aload_3         /* sender */
        //   225: aload           personalTransfer
        //   227: invokevirtual   ru/elementcraft/wgaddons/configuration/PersonalTransfer.getMuted:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   230: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   233: ldc             "%name%"
        //   235: aload_1         /* firstName */
        //   236: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   239: invokeinterface org/bukkit/command/CommandSender.sendMessage:(Lnet/kyori/adventure/text/Component;)V
        //   244: return         
        //   245: aload_0         /* this */
        //   246: getfield        ru/elementcraft/wgaddons/commands/TransferCommand.luckperms:Lnet/luckperms/api/LuckPerms;
        //   249: invokeinterface net/luckperms/api/LuckPerms.getUserManager:()Lnet/luckperms/api/model/user/UserManager;
        //   254: dup            
        //   255: ldc             "getUserManager(...)"
        //   257: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   260: aload           firstUser
        //   262: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.getOrLoadUser:(Lnet/luckperms/api/model/user/UserManager;Ljava/util/UUID;)Lnet/luckperms/api/model/user/User;
        //   265: astore          lpFirstUser
        //   267: aload_0         /* this */
        //   268: getfield        ru/elementcraft/wgaddons/commands/TransferCommand.luckperms:Lnet/luckperms/api/LuckPerms;
        //   271: invokeinterface net/luckperms/api/LuckPerms.getUserManager:()Lnet/luckperms/api/model/user/UserManager;
        //   276: dup            
        //   277: ldc             "getUserManager(...)"
        //   279: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   282: aload           secondUser
        //   284: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.getOrLoadUser:(Lnet/luckperms/api/model/user/UserManager;Ljava/util/UUID;)Lnet/luckperms/api/model/user/User;
        //   287: astore          lpSecondUser
        //   289: aload           lpFirstUser
        //   291: invokeinterface net/luckperms/api/model/user/User.getNodes:()Ljava/util/Collection;
        //   296: dup            
        //   297: ldc             "getNodes(...)"
        //   299: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   302: checkcast       Ljava/lang/Iterable;
        //   305: astore          $this$filterIsInstance$iv
        //   307: iconst_0       
        //   308: istore          $i$f$filterIsInstance
        //   310: aload           $this$filterIsInstance$iv
        //   312: astore          11
        //   314: new             Ljava/util/ArrayList;
        //   317: dup            
        //   318: invokespecial   java/util/ArrayList.<init>:()V
        //   321: checkcast       Ljava/util/Collection;
        //   324: astore          destination$iv$iv
        //   326: iconst_0       
        //   327: istore          $i$f$filterIsInstanceTo
        //   329: aload           $this$filterIsInstanceTo$iv$iv
        //   331: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   336: astore          14
        //   338: aload           14
        //   340: invokeinterface java/util/Iterator.hasNext:()Z
        //   345: ifeq            378
        //   348: aload           14
        //   350: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   355: astore          element$iv$iv
        //   357: aload           element$iv$iv
        //   359: instanceof      Lnet/luckperms/api/node/types/PermissionNode;
        //   362: ifeq            338
        //   365: aload           destination$iv$iv
        //   367: aload           element$iv$iv
        //   369: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   374: pop            
        //   375: goto            338
        //   378: aload           destination$iv$iv
        //   380: checkcast       Ljava/util/List;
        //   383: nop            
        //   384: checkcast       Ljava/lang/Iterable;
        //   387: astore          9
        //   389: nop            
        //   390: iconst_0       
        //   391: istore          $i$f$filter
        //   393: aload           $this$filter$iv
        //   395: astore          11
        //   397: new             Ljava/util/ArrayList;
        //   400: dup            
        //   401: invokespecial   java/util/ArrayList.<init>:()V
        //   404: checkcast       Ljava/util/Collection;
        //   407: astore          destination$iv$iv
        //   409: iconst_0       
        //   410: istore          $i$f$filterTo
        //   412: aload           $this$filterTo$iv$iv
        //   414: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   419: astore          14
        //   421: aload           14
        //   423: invokeinterface java/util/Iterator.hasNext:()Z
        //   428: ifeq            482
        //   431: aload           14
        //   433: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   438: astore          element$iv$iv
        //   440: aload           element$iv$iv
        //   442: checkcast       Lnet/luckperms/api/node/types/PermissionNode;
        //   445: astore          it
        //   447: iconst_0       
        //   448: istore          $i$a$-filter-TransferCommand$onCommand$1
        //   450: aload_0         /* this */
        //   451: getfield        ru/elementcraft/wgaddons/commands/TransferCommand.tempPermissionsToTransfer:Ljava/util/Set;
        //   454: aload           it
        //   456: invokeinterface net/luckperms/api/node/types/PermissionNode.getPermission:()Ljava/lang/String;
        //   461: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
        //   466: ifeq            421
        //   469: aload           destination$iv$iv
        //   471: aload           element$iv$iv
        //   473: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   478: pop            
        //   479: goto            421
        //   482: aload           destination$iv$iv
        //   484: checkcast       Ljava/util/List;
        //   487: nop            
        //   488: checkcast       Ljava/lang/Iterable;
        //   491: astore          9
        //   493: nop            
        //   494: iconst_0       
        //   495: istore          $i$f$forEach
        //   497: aload           $this$forEach$iv
        //   499: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   504: astore          11
        //   506: aload           11
        //   508: invokeinterface java/util/Iterator.hasNext:()Z
        //   513: ifeq            576
        //   516: aload           11
        //   518: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   523: astore          element$iv
        //   525: aload           element$iv
        //   527: checkcast       Lnet/luckperms/api/node/types/PermissionNode;
        //   530: astore          permissionNode
        //   532: iconst_0       
        //   533: istore          $i$a$-forEach-TransferCommand$onCommand$2
        //   535: aload           lpSecondUser
        //   537: invokeinterface net/luckperms/api/model/user/User.data:()Lnet/luckperms/api/model/data/NodeMap;
        //   542: aload           permissionNode
        //   544: checkcast       Lnet/luckperms/api/node/Node;
        //   547: invokeinterface net/luckperms/api/model/data/NodeMap.add:(Lnet/luckperms/api/node/Node;)Lnet/luckperms/api/model/data/DataMutateResult;
        //   552: pop            
        //   553: aload           lpFirstUser
        //   555: invokeinterface net/luckperms/api/model/user/User.data:()Lnet/luckperms/api/model/data/NodeMap;
        //   560: aload           permissionNode
        //   562: checkcast       Lnet/luckperms/api/node/Node;
        //   565: invokeinterface net/luckperms/api/model/data/NodeMap.remove:(Lnet/luckperms/api/node/Node;)Lnet/luckperms/api/model/data/DataMutateResult;
        //   570: pop            
        //   571: nop            
        //   572: nop            
        //   573: goto            506
        //   576: nop            
        //   577: aconst_null    
        //   578: astore          primaryGroupExpiry
        //   580: aload_0         /* this */
        //   581: aload           lpFirstUser
        //   583: invokespecial   ru/elementcraft/wgaddons/commands/TransferCommand.getInheritedGroups:(Lnet/luckperms/api/model/user/User;)Ljava/util/List;
        //   586: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   591: astore          10
        //   593: aload           10
        //   595: invokeinterface java/util/Iterator.hasNext:()Z
        //   600: ifeq            695
        //   603: aload           10
        //   605: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   610: checkcast       Lnet/luckperms/api/node/types/InheritanceNode;
        //   613: astore          inheritanceNode
        //   615: aload           inheritanceNode
        //   617: invokeinterface net/luckperms/api/node/types/InheritanceNode.getGroupName:()Ljava/lang/String;
        //   622: aload           lpFirstUser
        //   624: invokeinterface net/luckperms/api/model/user/User.getPrimaryGroup:()Ljava/lang/String;
        //   629: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   632: ifeq            654
        //   635: aload           inheritanceNode
        //   637: invokeinterface net/luckperms/api/node/types/InheritanceNode.hasExpiry:()Z
        //   642: ifeq            654
        //   645: aload           inheritanceNode
        //   647: invokeinterface net/luckperms/api/node/types/InheritanceNode.getExpiry:()Ljava/time/Instant;
        //   652: astore          primaryGroupExpiry
        //   654: aload           personalTransfer
        //   656: invokevirtual   ru/elementcraft/wgaddons/configuration/PersonalTransfer.getIgnoredGroups:()Ljava/util/List;
        //   659: aload           inheritanceNode
        //   661: invokeinterface net/luckperms/api/node/types/InheritanceNode.getGroupName:()Ljava/lang/String;
        //   666: invokeinterface java/util/List.contains:(Ljava/lang/Object;)Z
        //   671: ifeq            593
        //   674: aload           lpFirstUser
        //   676: invokeinterface net/luckperms/api/model/user/User.data:()Lnet/luckperms/api/model/data/NodeMap;
        //   681: aload           inheritanceNode
        //   683: checkcast       Lnet/luckperms/api/node/Node;
        //   686: invokeinterface net/luckperms/api/model/data/NodeMap.remove:(Lnet/luckperms/api/node/Node;)Lnet/luckperms/api/model/data/DataMutateResult;
        //   691: pop            
        //   692: goto            593
        //   695: aload           lpFirstUser
        //   697: invokeinterface net/luckperms/api/model/user/User.getPrimaryGroup:()Ljava/lang/String;
        //   702: dup            
        //   703: ldc_w           "getPrimaryGroup(...)"
        //   706: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   709: astore          firstGroup
        //   711: aload           firstGroup
        //   713: invokestatic    net/luckperms/api/node/types/InheritanceNode.builder:(Ljava/lang/String;)Lnet/luckperms/api/node/types/InheritanceNode$Builder;
        //   716: dup            
        //   717: ldc_w           "builder(...)"
        //   720: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   723: astore          groupBuilder
        //   725: aload           primaryGroupExpiry
        //   727: ifnull          743
        //   730: aload           groupBuilder
        //   732: aload           primaryGroupExpiry
        //   734: checkcast       Ljava/time/temporal/TemporalAccessor;
        //   737: invokeinterface net/luckperms/api/node/types/InheritanceNode$Builder.expiry:(Ljava/time/temporal/TemporalAccessor;)Lnet/luckperms/api/node/NodeBuilder;
        //   742: pop            
        //   743: aload           lpSecondUser
        //   745: invokeinterface net/luckperms/api/model/user/User.data:()Lnet/luckperms/api/model/data/NodeMap;
        //   750: aload           groupBuilder
        //   752: invokeinterface net/luckperms/api/node/types/InheritanceNode$Builder.build:()Lnet/luckperms/api/node/ScopedNode;
        //   757: checkcast       Lnet/luckperms/api/node/Node;
        //   760: invokeinterface net/luckperms/api/model/data/NodeMap.add:(Lnet/luckperms/api/node/Node;)Lnet/luckperms/api/model/data/DataMutateResult;
        //   765: pop            
        //   766: aload_0         /* this */
        //   767: aload           lpFirstUser
        //   769: invokespecial   ru/elementcraft/wgaddons/commands/TransferCommand.getInheritedGroups:(Lnet/luckperms/api/model/user/User;)Ljava/util/List;
        //   772: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   777: astore          12
        //   779: aload           12
        //   781: invokeinterface java/util/Iterator.hasNext:()Z
        //   786: ifeq            853
        //   789: aload           12
        //   791: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   796: checkcast       Lnet/luckperms/api/node/types/InheritanceNode;
        //   799: astore          inheritanceNode
        //   801: aload           inheritanceNode
        //   803: invokeinterface net/luckperms/api/node/types/InheritanceNode.getGroupName:()Ljava/lang/String;
        //   808: dup            
        //   809: ldc_w           "getGroupName(...)"
        //   812: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   815: astore          groupName
        //   817: aload           groupName
        //   819: ldc_w           "default"
        //   822: iconst_1       
        //   823: invokestatic    kotlin/text/StringsKt.equals:(Ljava/lang/String;Ljava/lang/String;Z)Z
        //   826: ifeq            832
        //   829: goto            779
        //   832: aload           lpFirstUser
        //   834: invokeinterface net/luckperms/api/model/user/User.data:()Lnet/luckperms/api/model/data/NodeMap;
        //   839: aload           inheritanceNode
        //   841: checkcast       Lnet/luckperms/api/node/Node;
        //   844: invokeinterface net/luckperms/api/model/data/NodeMap.remove:(Lnet/luckperms/api/node/Node;)Lnet/luckperms/api/model/data/DataMutateResult;
        //   849: pop            
        //   850: goto            779
        //   853: aload_0         /* this */
        //   854: getfield        ru/elementcraft/wgaddons/commands/TransferCommand.luckperms:Lnet/luckperms/api/LuckPerms;
        //   857: invokeinterface net/luckperms/api/LuckPerms.getUserManager:()Lnet/luckperms/api/model/user/UserManager;
        //   862: aload           lpFirstUser
        //   864: invokeinterface net/luckperms/api/model/user/UserManager.saveUser:(Lnet/luckperms/api/model/user/User;)Ljava/util/concurrent/CompletableFuture;
        //   869: pop            
        //   870: aload_0         /* this */
        //   871: getfield        ru/elementcraft/wgaddons/commands/TransferCommand.luckperms:Lnet/luckperms/api/LuckPerms;
        //   874: invokeinterface net/luckperms/api/LuckPerms.getUserManager:()Lnet/luckperms/api/model/user/UserManager;
        //   879: aload           lpSecondUser
        //   881: invokeinterface net/luckperms/api/model/user/UserManager.saveUser:(Lnet/luckperms/api/model/user/User;)Ljava/util/concurrent/CompletableFuture;
        //   886: pop            
        //   887: invokestatic    org/black_ixx/playerpoints/PlayerPoints.getInstance:()Lorg/black_ixx/playerpoints/PlayerPoints;
        //   890: invokevirtual   org/black_ixx/playerpoints/PlayerPoints.getAPI:()Lorg/black_ixx/playerpoints/PlayerPointsAPI;
        //   893: astore          playerPointsAPI
        //   895: aload           playerPointsAPI
        //   897: aload           firstUser
        //   899: invokevirtual   org/black_ixx/playerpoints/PlayerPointsAPI.look:(Ljava/util/UUID;)I
        //   902: istore          firstPoints
        //   904: aload           playerPointsAPI
        //   906: aload           secondUser
        //   908: iload           firstPoints
        //   910: invokevirtual   org/black_ixx/playerpoints/PlayerPointsAPI.give:(Ljava/util/UUID;I)Z
        //   913: pop            
        //   914: aload           playerPointsAPI
        //   916: aload           firstUser
        //   918: iconst_0       
        //   919: invokevirtual   org/black_ixx/playerpoints/PlayerPointsAPI.set:(Ljava/util/UUID;I)Z
        //   922: pop            
        //   923: aload           firstUser
        //   925: invokestatic    com/projectkorra/projectkorra/BendingPlayer.getBendingPlayer:(Ljava/util/UUID;)Lcom/projectkorra/projectkorra/BendingPlayer;
        //   928: astore          bPlayer
        //   930: aload           bPlayer
        //   932: ifnull          973
        //   935: aload           bPlayer
        //   937: invokevirtual   com/projectkorra/projectkorra/BendingPlayer.getToggledPassiveAbilities:()Ljava/util/Map;
        //   940: invokeinterface java/util/Map.clear:()V
        //   945: aload           bPlayer
        //   947: invokevirtual   com/projectkorra/projectkorra/BendingPlayer.clearElements:()V
        //   950: aload           bPlayer
        //   952: invokevirtual   com/projectkorra/projectkorra/BendingPlayer.clearAbilities:()V
        //   955: aload           bPlayer
        //   957: invokevirtual   com/projectkorra/projectkorra/BendingPlayer.setAbilities:()V
        //   960: aload           bPlayer
        //   962: invokestatic    com/projectkorra/projectkorra/GeneralMethods.saveElements:(Lcom/projectkorra/projectkorra/BendingPlayer;)V
        //   965: aload           bPlayer
        //   967: invokestatic    com/projectkorra/projectkorra/GeneralMethods.saveSubElements:(Lcom/projectkorra/projectkorra/BendingPlayer;)V
        //   970: goto            989
        //   973: aload           firstUser
        //   975: ldc_w           ""
        //   978: invokestatic    com/projectkorra/projectkorra/GeneralMethods.saveElements:(Ljava/util/UUID;Ljava/lang/String;)V
        //   981: aload           firstUser
        //   983: ldc_w           ""
        //   986: invokestatic    com/projectkorra/projectkorra/GeneralMethods.saveSubElements:(Ljava/util/UUID;Ljava/lang/String;)V
        //   989: aload_3         /* sender */
        //   990: aload           personalTransfer
        //   992: invokevirtual   ru/elementcraft/wgaddons/configuration/PersonalTransfer.getSuccessfully:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   995: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   998: ldc_w           "%first%"
        //  1001: aload_1         /* firstName */
        //  1002: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //  1005: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //  1008: ldc_w           "%second%"
        //  1011: aload_2         /* secondName */
        //  1012: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //  1015: invokeinterface org/bukkit/command/CommandSender.sendMessage:(Lnet/kyori/adventure/text/Component;)V
        //  1020: return         
        //    MethodParameters:
        //  Name        Flags  
        //  ----------  -----
        //  firstName   
        //  secondName  
        //  sender      
        //    StackMapTable: 00 15 FD 00 4D 07 00 C6 07 00 B0 FC 00 29 07 00 C6 1D 1D 20 20 FF 00 5C 00 0F 07 00 02 07 00 55 07 00 55 07 00 C0 07 00 C6 07 00 B0 07 00 C6 07 00 EA 07 00 EA 07 00 F2 01 07 00 F2 07 00 F7 01 07 00 FD 00 00 27 2A 3C FF 00 17 00 0D 07 00 02 07 00 55 07 00 55 07 00 C0 07 00 C6 07 00 B0 07 00 C6 07 00 EA 07 00 EA 07 00 F2 01 07 00 FD 07 00 04 00 00 FB 00 45 FF 00 10 00 0D 07 00 02 07 00 55 07 00 55 07 00 C0 07 00 C6 07 00 B0 07 00 C6 07 00 EA 07 00 EA 07 01 29 07 00 FD 07 00 04 07 00 04 00 00 FF 00 3C 00 0D 07 00 02 07 00 55 07 00 55 07 00 C0 07 00 C6 07 00 B0 07 00 C6 07 00 EA 07 00 EA 07 01 29 07 00 FD 07 00 35 07 00 04 00 00 FF 00 28 00 0D 07 00 02 07 00 55 07 00 55 07 00 C0 07 00 C6 07 00 B0 07 00 C6 07 00 EA 07 00 EA 07 01 29 07 00 FD 07 00 04 07 00 04 00 00 FF 00 2F 00 0D 07 00 02 07 00 55 07 00 55 07 00 C0 07 00 C6 07 00 B0 07 00 C6 07 00 EA 07 00 EA 07 01 29 07 00 55 07 00 33 07 00 04 00 00 FF 00 23 00 0D 07 00 02 07 00 55 07 00 55 07 00 C0 07 00 C6 07 00 B0 07 00 C6 07 00 EA 07 00 EA 07 01 29 07 00 55 07 00 33 07 00 FD 00 00 FD 00 34 07 00 35 07 00 55 F9 00 14 FF 00 77 00 0F 07 00 02 07 00 55 07 00 55 07 00 C0 07 00 C6 07 00 B0 07 00 C6 07 00 EA 07 00 EA 07 01 29 07 00 55 07 00 33 07 01 6D 01 07 01 7A 00 00 0F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final List<InheritanceNode> getInheritedGroups(final User user) {
        final ArrayList tmp = new ArrayList();
        for (final Node node : user.getNodes()) {
            if (node instanceof InheritanceNode) {
                tmp.add(node);
            }
        }
        return tmp;
    }
    
    private final boolean isOnTestDonate(final UUID uuid) {
        final TestDonateRepository elementTestDonateRepository = ElementTestDonate.getInstance().getTestDonateRepository();
        final TestDonateEntity testDonateEntity = elementTestDonateRepository.getTestDonateEntityByUUID(uuid);
        return testDonateEntity != null && testDonateEntity.getUntilTime() != null;
    }
}
