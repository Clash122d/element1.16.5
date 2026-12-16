// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.enderchest.command;

import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.commons.__libraries__.litecommands.argument.option.Opt;
import ru.elementcraft.commons.paper.LocalOfflinePlayer;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.enderchest.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.enderchest.service.ChestService;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;

@Singleton
@Route(name = "ec")
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ \u0010	\u001a\u00020
                                                   2\u0006\u0010\u000b\u001a\u00020\f2\u000e\b\u0001\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0010""" }, d2 = { "Lru/elementcraft/enderchest/command/SeeEnderChestCommand;", "", "chestService", "Lru/elementcraft/enderchest/service/ChestService;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/enderchest/configuration/Configuration;", "<init>", "(Lru/elementcraft/enderchest/service/ChestService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "execute", "", "player", "Lorg/bukkit/entity/Player;", "target", "Lru/elementcraft/commons/__libraries__/panda_std/Option;", "Lru/elementcraft/commons/paper/LocalOfflinePlayer;", "element-ender-chest" })
@SourceDebugExtension({ """
                        SMAP
                        SeeEnderChestCommand.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 SeeEnderChestCommand.kt
                        ru/elementcraft/enderchest/command/SeeEnderChestCommand
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,60:1
                        1557#2:61
                        1628#2,3:62
                        295#2,2:65
                        *S KotlinDebug
                        *F
                        + 1 SeeEnderChestCommand.kt
                        ru/elementcraft/enderchest/command/SeeEnderChestCommand
                        *L
                        48#1:61
                        48#1:62,3
                        53#1:65,2
                        *E
                        """ })
public final class SeeEnderChestCommand
{
    @NotNull
    private final ChestService chestService;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Inject
    public SeeEnderChestCommand(@NotNull final ChestService chestService, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)chestService, "chestService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.chestService = chestService;
        this.configurationProvider = configurationProvider;
    }
    
    @Execute
    @Async
    @Permission({ "ElementEnderChest.my" })
    public final void execute(@NotNull final Player player, @Opt @NotNull final Option<LocalOfflinePlayer> target) {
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
        //    12: aload_1         /* player */
        //    13: ldc             "ElementEnderChest.see"
        //    15: invokeinterface org/bukkit/entity/Player.hasPermission:(Ljava/lang/String;)Z
        //    20: ifne            35
        //    23: aload_0         /* this */
        //    24: getfield        ru/elementcraft/enderchest/command/SeeEnderChestCommand.chestService:Lru/elementcraft/enderchest/service/ChestService;
        //    27: aload_1         /* player */
        //    28: aconst_null    
        //    29: iconst_2       
        //    30: aconst_null    
        //    31: invokestatic    ru/elementcraft/enderchest/service/ChestService.load$default:(Lru/elementcraft/enderchest/service/ChestService;Lorg/bukkit/entity/Player;Lorg/bukkit/Location;ILjava/lang/Object;)V
        //    34: return         
        //    35: aload_2         /* target */
        //    36: invokevirtual   ru/elementcraft/commons/__libraries__/panda_std/Option.orNull:()Ljava/lang/Object;
        //    39: checkcast       Lru/elementcraft/commons/paper/LocalOfflinePlayer;
        //    42: dup            
        //    43: ifnonnull       81
        //    46: pop            
        //    47: aload_0         /* this */
        //    48: checkcast       Lru/elementcraft/enderchest/command/SeeEnderChestCommand;
        //    51: astore          $this$execute_u24lambda_u240
        //    53: iconst_0       
        //    54: istore          $i$a$-run-SeeEnderChestCommand$execute$localOfflinePlayer$1
        //    56: aload           $this$execute_u24lambda_u240
        //    58: getfield        ru/elementcraft/enderchest/command/SeeEnderChestCommand.chestService:Lru/elementcraft/enderchest/service/ChestService;
        //    61: aload_1         /* player */
        //    62: aload_1         /* player */
        //    63: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //    68: dup            
        //    69: ldc             "getName(...)"
        //    71: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    74: aconst_null    
        //    75: iconst_4       
        //    76: aconst_null    
        //    77: invokestatic    ru/elementcraft/enderchest/service/ChestService.load$default:(Lru/elementcraft/enderchest/service/ChestService;Lorg/bukkit/entity/Player;Ljava/lang/String;Lorg/bukkit/Location;ILjava/lang/Object;)V
        //    80: return         
        //    81: astore_3        /* localOfflinePlayer */
        //    82: aload_3         /* localOfflinePlayer */
        //    83: invokevirtual   ru/elementcraft/commons/paper/LocalOfflinePlayer.getName:()Ljava/lang/String;
        //    86: ifnonnull       113
        //    89: aload_0         /* this */
        //    90: getfield        ru/elementcraft/enderchest/command/SeeEnderChestCommand.chestService:Lru/elementcraft/enderchest/service/ChestService;
        //    93: aload_1         /* player */
        //    94: aload_1         /* player */
        //    95: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   100: dup            
        //   101: ldc             "getName(...)"
        //   103: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   106: aconst_null    
        //   107: iconst_4       
        //   108: aconst_null    
        //   109: invokestatic    ru/elementcraft/enderchest/service/ChestService.load$default:(Lru/elementcraft/enderchest/service/ChestService;Lorg/bukkit/entity/Player;Ljava/lang/String;Lorg/bukkit/Location;ILjava/lang/Object;)V
        //   112: return         
        //   113: invokestatic    org/bukkit/Bukkit.getOnlinePlayers:()Ljava/util/Collection;
        //   116: dup            
        //   117: ldc             "getOnlinePlayers(...)"
        //   119: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   122: checkcast       Ljava/lang/Iterable;
        //   125: astore          $this$map$iv
        //   127: iconst_0       
        //   128: istore          $i$f$map
        //   130: aload           $this$map$iv
        //   132: astore          6
        //   134: new             Ljava/util/ArrayList;
        //   137: dup            
        //   138: aload           $this$map$iv
        //   140: bipush          10
        //   142: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   145: invokespecial   java/util/ArrayList.<init>:(I)V
        //   148: checkcast       Ljava/util/Collection;
        //   151: astore          destination$iv$iv
        //   153: iconst_0       
        //   154: istore          $i$f$mapTo
        //   156: aload           $this$mapTo$iv$iv
        //   158: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   163: astore          9
        //   165: aload           9
        //   167: invokeinterface java/util/Iterator.hasNext:()Z
        //   172: ifeq            236
        //   175: aload           9
        //   177: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   182: astore          item$iv$iv
        //   184: aload           destination$iv$iv
        //   186: aload           item$iv$iv
        //   188: checkcast       Lorg/bukkit/entity/Player;
        //   191: astore          11
        //   193: astore          13
        //   195: iconst_0       
        //   196: istore          $i$a$-map-SeeEnderChestCommand$execute$1
        //   198: aload           it
        //   200: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   205: dup            
        //   206: ldc             "getName(...)"
        //   208: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   211: getstatic       java/util/Locale.ROOT:Ljava/util/Locale;
        //   214: invokevirtual   java/lang/String.toLowerCase:(Ljava/util/Locale;)Ljava/lang/String;
        //   217: dup            
        //   218: ldc             "toLowerCase(...)"
        //   220: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   223: nop            
        //   224: aload           13
        //   226: swap           
        //   227: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   232: pop            
        //   233: goto            165
        //   236: aload           destination$iv$iv
        //   238: checkcast       Ljava/util/List;
        //   241: nop            
        //   242: aload_3         /* localOfflinePlayer */
        //   243: invokevirtual   ru/elementcraft/commons/paper/LocalOfflinePlayer.getName:()Ljava/lang/String;
        //   246: dup            
        //   247: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   250: getstatic       java/util/Locale.ROOT:Ljava/util/Locale;
        //   253: invokevirtual   java/lang/String.toLowerCase:(Ljava/util/Locale;)Ljava/lang/String;
        //   256: dup            
        //   257: ldc             "toLowerCase(...)"
        //   259: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   262: invokeinterface java/util/List.contains:(Ljava/lang/Object;)Z
        //   267: ifne            295
        //   270: aload_1         /* player */
        //   271: aload_0         /* this */
        //   272: getfield        ru/elementcraft/enderchest/command/SeeEnderChestCommand.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   275: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   280: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //   283: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getMessages:()Lru/elementcraft/enderchest/configuration/Messages;
        //   286: invokevirtual   ru/elementcraft/enderchest/configuration/Messages.getOfflineOpen:()Ljava/lang/String;
        //   289: invokeinterface org/bukkit/entity/Player.sendMessage:(Ljava/lang/String;)V
        //   294: return         
        //   295: invokestatic    org/bukkit/Bukkit.getOnlinePlayers:()Ljava/util/Collection;
        //   298: dup            
        //   299: ldc             "getOnlinePlayers(...)"
        //   301: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   304: checkcast       Ljava/lang/Iterable;
        //   307: astore          $this$firstOrNull$iv
        //   309: iconst_0       
        //   310: istore          $i$f$firstOrNull
        //   312: aload           $this$firstOrNull$iv
        //   314: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   319: astore          8
        //   321: aload           8
        //   323: invokeinterface java/util/Iterator.hasNext:()Z
        //   328: ifeq            406
        //   331: aload           8
        //   333: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   338: astore          element$iv
        //   340: aload           element$iv
        //   342: checkcast       Lorg/bukkit/entity/Player;
        //   345: astore          it
        //   347: iconst_0       
        //   348: istore          $i$a$-firstOrNull-SeeEnderChestCommand$execute$name$1
        //   350: aload           it
        //   352: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   357: dup            
        //   358: ldc             "getName(...)"
        //   360: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   363: getstatic       java/util/Locale.ROOT:Ljava/util/Locale;
        //   366: invokevirtual   java/lang/String.toLowerCase:(Ljava/util/Locale;)Ljava/lang/String;
        //   369: dup            
        //   370: ldc             "toLowerCase(...)"
        //   372: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   375: aload_3         /* localOfflinePlayer */
        //   376: invokevirtual   ru/elementcraft/commons/paper/LocalOfflinePlayer.getName:()Ljava/lang/String;
        //   379: dup            
        //   380: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   383: getstatic       java/util/Locale.ROOT:Ljava/util/Locale;
        //   386: invokevirtual   java/lang/String.toLowerCase:(Ljava/util/Locale;)Ljava/lang/String;
        //   389: dup            
        //   390: ldc             "toLowerCase(...)"
        //   392: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   395: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   398: ifeq            321
        //   401: aload           element$iv
        //   403: goto            407
        //   406: aconst_null    
        //   407: checkcast       Lorg/bukkit/entity/Player;
        //   410: dup            
        //   411: ifnull          422
        //   414: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   419: goto            424
        //   422: pop            
        //   423: aconst_null    
        //   424: astore          name
        //   426: aload_0         /* this */
        //   427: getfield        ru/elementcraft/enderchest/command/SeeEnderChestCommand.chestService:Lru/elementcraft/enderchest/service/ChestService;
        //   430: aload_1         /* player */
        //   431: aload           name
        //   433: dup            
        //   434: ifnonnull       450
        //   437: pop            
        //   438: aload_1         /* player */
        //   439: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   444: dup            
        //   445: ldc             "getName(...)"
        //   447: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   450: aconst_null    
        //   451: iconst_4       
        //   452: aconst_null    
        //   453: invokestatic    ru/elementcraft/enderchest/service/ChestService.load$default:(Lru/elementcraft/enderchest/service/ChestService;Lorg/bukkit/entity/Player;Ljava/lang/String;Lorg/bukkit/Location;ILjava/lang/Object;)V
        //   456: return         
        //    Signature:
        //  (Lorg/bukkit/entity/Player;Lru/elementcraft/commons/__libraries__/panda_std/Option<Lru/elementcraft/commons/paper/LocalOfflinePlayer;>;)V
        //    MethodParameters:
        //  Name    Flags  
        //  ------  -----
        //  player  
        //  target  
        //    StackMapTable: 00 0C 23 6D 07 00 5A FC 00 1F 07 00 5A FF 00 33 00 0A 07 00 02 07 00 48 07 00 54 07 00 5A 07 00 71 01 07 00 71 07 00 7E 01 07 00 84 00 00 FB 00 46 3A FF 00 19 00 0A 07 00 02 07 00 48 07 00 54 07 00 5A 07 00 71 01 07 00 71 01 07 00 84 07 00 04 00 00 FB 00 54 40 07 00 04 4E 07 00 48 41 07 00 93 FF 00 19 00 0A 07 00 02 07 00 48 07 00 54 07 00 5A 07 00 93 01 07 00 71 01 07 00 84 07 00 04 00 03 07 00 4E 07 00 48 07 00 93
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
}
