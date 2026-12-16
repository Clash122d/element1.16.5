// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.command.argument;

import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.configuration.PaperCommonsConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Server;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import org.bukkit.World;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000<
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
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
                                                   \u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010	J"\u0010
                                                   \u001a\f\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u00030\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0013""" }, d2 = { "Lru/elementcraft/commons/paper/command/argument/WorldArgument;", "Lru/elementcraft/commons/__libraries__/litecommands/argument/simple/OneArgument;", "Lorg/bukkit/World;", "server", "Lorg/bukkit/Server;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration;", "<init>", "(Lorg/bukkit/Server;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "parse", "Lru/elementcraft/commons/__libraries__/panda_std/Result;", "invocation", "Lru/elementcraft/commons/__libraries__/litecommands/command/LiteInvocation;", "argument", "", "suggest", "", "Lru/elementcraft/commons/__libraries__/litecommands/suggestion/Suggestion;", "paper" })
@SourceDebugExtension({ """
                        SMAP
                        WorldArgument.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 WorldArgument.kt
                        ru/elementcraft/commons/paper/command/argument/WorldArgument
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,28:1
                        1557#2:29
                        1628#2,3:30
                        *S KotlinDebug
                        *F
                        + 1 WorldArgument.kt
                        ru/elementcraft/commons/paper/command/argument/WorldArgument
                        *L
                        25#1:29
                        25#1:30,3
                        *E
                        """ })
public final class WorldArgument implements OneArgument<World>
{
    @NotNull
    private final Server server;
    @NotNull
    private final ConfigurationProvider<PaperCommonsConfiguration> configurationProvider;
    
    @Inject
    public WorldArgument(@NotNull final Server server, @NotNull final ConfigurationProvider<PaperCommonsConfiguration> configurationProvider) {
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(configurationProvider, "configurationProvider");
        this.server = server;
        this.configurationProvider = configurationProvider;
    }
    
    @NotNull
    @Override
    public Result<World, ?> parse(@NotNull final LiteInvocation invocation, @NotNull final String argument) {
        Intrinsics.checkNotNullParameter(invocation, "invocation");
        Intrinsics.checkNotNullParameter(argument, "argument");
        final Result<World, ComponentWrapper> result = Option.of(this.server.getWorld(argument)).toResult(this.configurationProvider.get().getCommandHandler().getMessages().getWorldNotExists());
        Intrinsics.checkNotNullExpressionValue(result, "toResult(...)");
        return result;
    }
    
    @NotNull
    @Override
    public List<Suggestion> suggest(@Nullable final LiteInvocation invocation) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/commons/paper/command/argument/WorldArgument.server:Lorg/bukkit/Server;
        //     4: invokeinterface org/bukkit/Server.getWorlds:()Ljava/util/List;
        //     9: dup            
        //    10: ldc             "getWorlds(...)"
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
        //    77: checkcast       Lorg/bukkit/World;
        //    80: astore          9
        //    82: astore          11
        //    84: iconst_0       
        //    85: istore          $i$a$-map-WorldArgument$suggest$1
        //    87: aload           it
        //    89: invokeinterface org/bukkit/World.getName:()Ljava/lang/String;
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
        //    StackMapTable: 00 02 FF 00 36 00 08 07 00 02 07 00 8F 07 00 7C 01 07 00 7C 07 00 89 01 07 00 91 00 00 36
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
