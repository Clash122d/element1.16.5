// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.warps.commands;

import java.util.List;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.warps.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.warps.repository.WarpRepository;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;

@Route(name = "warpmylist", aliases = { "mywarplist", "warplistmy" })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000(
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010	\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b
                                                   \u0010\u000b¨\u0006\u0010""" }, d2 = { "Lru/elementcraft/warps/commands/WarpMyListCommand;", "", "warpRepository", "Lru/elementcraft/warps/repository/WarpRepository;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/warps/configuration/Configuration;", "<init>", "(Lru/elementcraft/warps/repository/WarpRepository;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "config", "getConfig", "()Lru/elementcraft/warps/configuration/Configuration;", "onCommand", "", "sender", "Lorg/bukkit/entity/Player;", "element-warps" })
@SourceDebugExtension({ """
                        SMAP
                        WarpMyListCommand.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 WarpMyListCommand.kt
                        ru/elementcraft/warps/commands/WarpMyListCommand
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 3 SessionEnvironment.kt
                        ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment
                        *L
                        1#1,55:1
                        1567#2:56
                        1598#2,4:57
                        63#3:61
                        *S KotlinDebug
                        *F
                        + 1 WarpMyListCommand.kt
                        ru/elementcraft/warps/commands/WarpMyListCommand
                        *L
                        44#1:56
                        44#1:57,4
                        33#1:61
                        *E
                        """ })
public final class WarpMyListCommand
{
    @NotNull
    private final WarpRepository warpRepository;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Inject
    public WarpMyListCommand(@NotNull final WarpRepository warpRepository, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)warpRepository, "warpRepository");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.warpRepository = warpRepository;
        this.configurationProvider = configurationProvider;
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    @Async
    @Execute
    public final void onCommand(@NotNull final Player sender) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "sender"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        ru/elementcraft/warps/commands/WarpMyListCommand.warpRepository:Lru/elementcraft/warps/repository/WarpRepository;
        //    10: aload_1         /* sender */
        //    11: invokedynamic   BootstrapMethod #0, invoke:(Lorg/bukkit/entity/Player;)Lkotlin/jvm/functions/Function1;
        //    16: invokevirtual   ru/elementcraft/warps/repository/WarpRepository.openSession:(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
        //    19: checkcast       Ljava/util/List;
        //    22: astore_2        /* warps */
        //    23: new             Ljava/util/ArrayList;
        //    26: dup            
        //    27: invokespecial   java/util/ArrayList.<init>:()V
        //    30: checkcast       Ljava/util/List;
        //    33: astore_3        /* result */
        //    34: aload_3         /* result */
        //    35: aload_0         /* this */
        //    36: invokespecial   ru/elementcraft/warps/commands/WarpMyListCommand.getConfig:()Lru/elementcraft/warps/configuration/Configuration;
        //    39: invokevirtual   ru/elementcraft/warps/configuration/Configuration.getMessageWarpMyListHeader:()Ljava/lang/String;
        //    42: iconst_1       
        //    43: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //    46: astore          4
        //    48: aload           4
        //    50: iconst_0       
        //    51: ldc             "count"
        //    53: aload_2         /* warps */
        //    54: invokeinterface java/util/List.size:()I
        //    59: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    62: checkcast       Ljava/lang/Number;
        //    65: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Formatter.number:(Ljava/lang/String;Ljava/lang/Number;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //    68: aastore        
        //    69: aload           4
        //    71: aconst_null    
        //    72: iconst_2       
        //    73: aconst_null    
        //    74: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //    77: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //    82: pop            
        //    83: aload_2         /* warps */
        //    84: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    87: aload_2         /* warps */
        //    88: checkcast       Ljava/lang/Iterable;
        //    91: astore          $this$mapIndexed$iv
        //    93: iconst_0       
        //    94: istore          $i$f$mapIndexed
        //    96: aload           $this$mapIndexed$iv
        //    98: astore          6
        //   100: new             Ljava/util/ArrayList;
        //   103: dup            
        //   104: aload           $this$mapIndexed$iv
        //   106: bipush          10
        //   108: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   111: invokespecial   java/util/ArrayList.<init>:(I)V
        //   114: checkcast       Ljava/util/Collection;
        //   117: astore          destination$iv$iv
        //   119: iconst_0       
        //   120: istore          $i$f$mapIndexedTo
        //   122: iconst_0       
        //   123: istore          index$iv$iv
        //   125: aload           $this$mapIndexedTo$iv$iv
        //   127: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   132: astore          10
        //   134: aload           10
        //   136: invokeinterface java/util/Iterator.hasNext:()Z
        //   141: ifeq            257
        //   144: aload           10
        //   146: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   151: astore          item$iv$iv
        //   153: aload           destination$iv$iv
        //   155: iload           index$iv$iv
        //   157: iinc            index$iv$iv, 1
        //   160: istore          12
        //   162: iload           12
        //   164: ifge            170
        //   167: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   170: iload           12
        //   172: aload           item$iv$iv
        //   174: checkcast       Lru/elementcraft/warps/repository/entity/WarpData;
        //   177: astore          13
        //   179: istore          14
        //   181: astore          17
        //   183: iconst_0       
        //   184: istore          $i$a$-mapIndexed-WarpMyListCommand$onCommand$1
        //   186: aload_0         /* this */
        //   187: invokespecial   ru/elementcraft/warps/commands/WarpMyListCommand.getConfig:()Lru/elementcraft/warps/configuration/Configuration;
        //   190: invokevirtual   ru/elementcraft/warps/configuration/Configuration.getMessageWarpMyListContent:()Ljava/lang/String;
        //   193: iconst_2       
        //   194: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   197: astore          16
        //   199: aload           16
        //   201: iconst_0       
        //   202: ldc             "index"
        //   204: iload           index
        //   206: iconst_1       
        //   207: iadd           
        //   208: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   211: checkcast       Ljava/lang/Number;
        //   214: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Formatter.number:(Ljava/lang/String;Ljava/lang/Number;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   217: aastore        
        //   218: aload           16
        //   220: iconst_1       
        //   221: ldc             "name"
        //   223: aload           warp
        //   225: invokevirtual   ru/elementcraft/warps/repository/entity/WarpData.getName:()Ljava/lang/String;
        //   228: dup            
        //   229: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   232: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   235: aastore        
        //   236: aload           16
        //   238: aconst_null    
        //   239: iconst_2       
        //   240: aconst_null    
        //   241: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   244: nop            
        //   245: aload           17
        //   247: swap           
        //   248: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   253: pop            
        //   254: goto            134
        //   257: aload           destination$iv$iv
        //   259: checkcast       Ljava/util/List;
        //   262: nop            
        //   263: checkcast       Ljava/lang/Iterable;
        //   266: aload_3         /* result */
        //   267: checkcast       Ljava/util/Collection;
        //   270: invokestatic    kotlin/collections/CollectionsKt.toCollection:(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/Collection;
        //   273: pop            
        //   274: aload_1         /* sender */
        //   275: invokestatic    net/kyori/adventure/text/JoinConfiguration.newlines:()Lnet/kyori/adventure/text/JoinConfiguration;
        //   278: aload_3         /* result */
        //   279: checkcast       Ljava/lang/Iterable;
        //   282: invokestatic    net/kyori/adventure/text/Component.join:(Lnet/kyori/adventure/text/JoinConfiguration;Ljava/lang/Iterable;)Lnet/kyori/adventure/text/Component;
        //   285: invokeinterface org/bukkit/entity/Player.sendMessage:(Lnet/kyori/adventure/text/Component;)V
        //   290: return         
        //    MethodParameters:
        //  Name    Flags  
        //  ------  -----
        //  sender  
        //    StackMapTable: 00 03 FF 00 86 00 0B 07 00 02 07 00 A8 07 00 6A 07 00 6A 07 00 97 01 07 00 97 07 00 A2 01 01 07 00 AA 00 00 FF 00 23 00 0D 07 00 02 07 00 A8 07 00 6A 07 00 6A 07 00 97 01 07 00 97 07 00 A2 01 01 07 00 AA 07 00 04 01 00 01 07 00 A2 F9 00 56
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
    
    private static final List onCommand$lambda$0(final Player $sender, final SessionEnvironment $this$openSession) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$openSession"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* $this$openSession */
        //     7: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.getSession:()Lru/elementcraft/commons/__libraries__/org/hibernate/Session;
        //    10: iconst_1       
        //    11: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/Session.setDefaultReadOnly:(Z)V
        //    16: aload_1         /* $this$openSession */
        //    17: astore_2       
        //    18: ldc             "FROM WarpData entity WHERE entity.ownerPlayerUuid = :uuid"
        //    20: astore_3        /* hql$iv */
        //    21: iconst_0       
        //    22: istore          $i$f$createSelectionQuery
        //    24: aload_2         /* this_$iv */
        //    25: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.getSession:()Lru/elementcraft/commons/__libraries__/org/hibernate/Session;
        //    28: aload_3         /* hql$iv */
        //    29: ldc             Lru/elementcraft/warps/repository/entity/WarpData;.class
        //    31: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/Session.createSelectionQuery:(Ljava/lang/String;Ljava/lang/Class;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //    36: dup            
        //    37: ldc_w           "createSelectionQuery(...)"
        //    40: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    43: ldc_w           "uuid"
        //    46: aload_0         /* $sender */
        //    47: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //    52: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.setParameter:(Ljava/lang/String;Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //    57: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.getResultList:()Ljava/util/List;
        //    62: areturn        
        //    MethodParameters:
        //  Name               Flags      
        //  -----------------  ---------
        //  $sender            SYNTHETIC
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
}
