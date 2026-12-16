// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.command.argument;

import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Server;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.paper.LocalOfflinePlayer;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010!
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J"\u0010\u0007\u001a\f\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u00030\b2\u0006\u0010	\u001a\u00020
                                                   2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010	\u001a\u0004\u0018\u00010
                                                   H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0010""" }, d2 = { "Lru/elementcraft/commons/paper/command/argument/LocalOfflinePlayerArgument;", "Lru/elementcraft/commons/__libraries__/litecommands/argument/simple/OneArgument;", "Lru/elementcraft/commons/paper/LocalOfflinePlayer;", "server", "Lorg/bukkit/Server;", "<init>", "(Lorg/bukkit/Server;)V", "parse", "Lru/elementcraft/commons/__libraries__/panda_std/Result;", "invocation", "Lru/elementcraft/commons/__libraries__/litecommands/command/LiteInvocation;", "argument", "", "suggest", "", "Lru/elementcraft/commons/__libraries__/litecommands/suggestion/Suggestion;", "paper" })
@SourceDebugExtension({ """
                        SMAP
                        LocalOfflinePlayerArgument.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 LocalOfflinePlayerArgument.kt
                        ru/elementcraft/commons/paper/command/argument/LocalOfflinePlayerArgument
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,23:1
                        1557#2:24
                        1628#2,3:25
                        *S KotlinDebug
                        *F
                        + 1 LocalOfflinePlayerArgument.kt
                        ru/elementcraft/commons/paper/command/argument/LocalOfflinePlayerArgument
                        *L
                        18#1:24
                        18#1:25,3
                        *E
                        """ })
public final class LocalOfflinePlayerArgument implements OneArgument<LocalOfflinePlayer>
{
    @NotNull
    private final Server server;
    
    @Inject
    public LocalOfflinePlayerArgument(@NotNull final Server server) {
        Intrinsics.checkNotNullParameter(server, "server");
        this.server = server;
    }
    
    @NotNull
    @Override
    public Result<LocalOfflinePlayer, ?> parse(@NotNull final LiteInvocation invocation, @NotNull final String argument) {
        Intrinsics.checkNotNullParameter(invocation, "invocation");
        Intrinsics.checkNotNullParameter(argument, "argument");
        final Result<LocalOfflinePlayer, Object> ok = Result.ok(new LocalOfflinePlayer(this.server, argument));
        Intrinsics.checkNotNullExpressionValue(ok, "ok(...)");
        return ok;
    }
    
    @NotNull
    @Override
    public List<Suggestion> suggest(@Nullable final LiteInvocation invocation) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/commons/paper/command/argument/LocalOfflinePlayerArgument.server:Lorg/bukkit/Server;
        //     4: invokeinterface org/bukkit/Server.getOnlinePlayers:()Ljava/util/Collection;
        //     9: dup            
        //    10: ldc             "getOnlinePlayers(...)"
        //    12: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    15: checkcast       Ljava/lang/Iterable;
        //    18: astore_2        /* $this$map$iv */
        //    19: iconst_0       
        //    20: istore_3        /* $i$f$map */
        //    21: aload_2         /* $this$map$iv */
        //    22: astore          4
        //    24: new             Ljava/util/ArrayList;
        //    27: dup            
        //    28: aload_2         /* $this$map$iv */
        //    29: bipush          10
        //    31: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    34: invokespecial   java/util/ArrayList.<init>:(I)V
        //    37: checkcast       Ljava/util/Collection;
        //    40: astore          destination$iv$iv
        //    42: iconst_0       
        //    43: istore          $i$f$mapTo
        //    45: aload           $this$mapTo$iv$iv
        //    47: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    52: astore          7
        //    54: aload           7
        //    56: invokeinterface java/util/Iterator.hasNext:()Z
        //    61: ifeq            109
        //    64: aload           7
        //    66: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    71: astore          item$iv$iv
        //    73: aload           destination$iv$iv
        //    75: aload           item$iv$iv
        //    77: checkcast       Lorg/bukkit/entity/Player;
        //    80: astore          9
        //    82: astore          11
        //    84: iconst_0       
        //    85: istore          $i$a$-map-LocalOfflinePlayerArgument$suggest$1
        //    87: aload           it
        //    89: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //    94: invokestatic    ru/elementcraft/commons/__libraries__/litecommands/suggestion/Suggestion.of:(Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/litecommands/suggestion/Suggestion;
        //    97: aload           11
        //    99: swap           
        //   100: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   105: pop            
        //   106: goto            54
        //   109: aload           destination$iv$iv
        //   111: checkcast       Ljava/util/List;
        //   114: nop            
        //   115: checkcast       Ljava/util/Collection;
        //   118: invokestatic    kotlin/collections/CollectionsKt.toMutableList:(Ljava/util/Collection;)Ljava/util/List;
        //   121: areturn        
        //    Signature:
        //  (Lru/elementcraft/commons/__libraries__/litecommands/command/LiteInvocation;)Ljava/util/List<Lru/elementcraft/commons/__libraries__/litecommands/suggestion/Suggestion;>;
        //    MethodParameters:
        //  Name        Flags  
        //  ----------  -----
        //  invocation  
        //    StackMapTable: 00 02 FF 00 36 00 08 07 00 02 07 00 6A 07 00 57 01 07 00 57 07 00 64 01 07 00 6C 00 00 36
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
