// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.command.argument;

import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.BlockingSuggestionProvider;
import xyz.jpenilla.announcerplus.command.Commander;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J$\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u0010\u001a\u00020\fH\u0016¨\u0006\u0011" }, d2 = { "Lxyz/jpenilla/announcerplus/command/argument/WorldPlayersParser;", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/parser/ArgumentParser;", "Lxyz/jpenilla/announcerplus/command/Commander;", "Lxyz/jpenilla/announcerplus/command/argument/WorldPlayers;", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/suggestion/BlockingSuggestionProvider$Strings;", "<init>", "()V", "parse", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/parser/ArgumentParseResult;", "context", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext;", "inputQueue", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandInput;", "stringSuggestions", "", "", "input", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nWorldPlayersParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorldPlayersParser.kt\nxyz/jpenilla/announcerplus/command/argument/WorldPlayersParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1368#2:65\n1454#2,5:66\n1557#2:71\n1628#2,3:72\n*S KotlinDebug\n*F\n+ 1 WorldPlayersParser.kt\nxyz/jpenilla/announcerplus/command/argument/WorldPlayersParser\n*L\n50#1:65\n50#1:66,5\n62#1:71\n62#1:72,3\n*E\n" })
public final class WorldPlayersParser implements ArgumentParser<Commander, WorldPlayers>, BlockingSuggestionProvider.Strings<Commander>
{
    @NotNull
    @Override
    public ArgumentParseResult<WorldPlayers> parse(@NotNull final CommandContext<Commander> context, @NotNull final CommandInput inputQueue) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "context"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* inputQueue */
        //     7: ldc             "inputQueue"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* inputQueue */
        //    13: invokeinterface xyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandInput.readString:()Ljava/lang/String;
        //    18: dup            
        //    19: ldc             "readString(...)"
        //    21: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    24: astore_3        /* input */
        //    25: aload_3         /* input */
        //    26: ldc             "all"
        //    28: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    31: ifeq            167
        //    34: invokestatic    org/bukkit/Bukkit.getWorlds:()Ljava/util/List;
        //    37: dup            
        //    38: ldc             "getWorlds(...)"
        //    40: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    43: checkcast       Ljava/lang/Iterable;
        //    46: astore          $this$flatMap$iv
        //    48: iconst_0       
        //    49: istore          $i$f$flatMap
        //    51: aload           $this$flatMap$iv
        //    53: astore          7
        //    55: new             Ljava/util/ArrayList;
        //    58: dup            
        //    59: invokespecial   java/util/ArrayList.<init>:()V
        //    62: checkcast       Ljava/util/Collection;
        //    65: astore          destination$iv$iv
        //    67: iconst_0       
        //    68: istore          $i$f$flatMapTo
        //    70: aload           $this$flatMapTo$iv$iv
        //    72: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    77: astore          10
        //    79: aload           10
        //    81: invokeinterface java/util/Iterator.hasNext:()Z
        //    86: ifeq            137
        //    89: aload           10
        //    91: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    96: astore          element$iv$iv
        //    98: aload           element$iv$iv
        //   100: checkcast       Lorg/bukkit/World;
        //   103: astore          it
        //   105: iconst_0       
        //   106: istore          $i$a$-flatMap-WorldPlayersParser$parse$1
        //   108: aload           it
        //   110: invokeinterface org/bukkit/World.getPlayers:()Ljava/util/List;
        //   115: dup            
        //   116: ldc             "getPlayers(...)"
        //   118: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   121: checkcast       Ljava/lang/Iterable;
        //   124: astore          list$iv$iv
        //   126: aload           destination$iv$iv
        //   128: aload           list$iv$iv
        //   130: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   133: pop            
        //   134: goto            79
        //   137: aload           destination$iv$iv
        //   139: checkcast       Ljava/util/List;
        //   142: nop            
        //   143: checkcast       Ljava/util/Collection;
        //   146: astore          14
        //   148: new             Lxyz/jpenilla/announcerplus/command/argument/WorldPlayers;
        //   151: dup            
        //   152: aload           14
        //   154: invokespecial   xyz/jpenilla/announcerplus/command/argument/WorldPlayers.<init>:(Ljava/util/Collection;)V
        //   157: invokestatic    xyz/jpenilla/announcerplus/lib/org/incendo/cloud/parser/ArgumentParseResult.success:(Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/parser/ArgumentParseResult;
        //   160: dup            
        //   161: ldc             "success(...)"
        //   163: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   166: areturn        
        //   167: aload_3         /* input */
        //   168: invokestatic    org/bukkit/Bukkit.getWorld:(Ljava/lang/String;)Lorg/bukkit/World;
        //   171: dup            
        //   172: ifnonnull       211
        //   175: pop            
        //   176: new             Ljava/lang/StringBuilder;
        //   179: dup            
        //   180: invokespecial   java/lang/StringBuilder.<init>:()V
        //   183: ldc             "No such world: "
        //   185: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   188: aload_3         /* input */
        //   189: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   192: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   195: invokestatic    xyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component.text:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/TextComponent;
        //   198: dup            
        //   199: ldc             "text(...)"
        //   201: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   204: checkcast       Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/ComponentLike;
        //   207: invokestatic    xyz/jpenilla/announcerplus/util/FunctionsKt.failure:(Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/ComponentLike;)Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/parser/ArgumentParseResult;
        //   210: areturn        
        //   211: astore          world
        //   213: new             Lxyz/jpenilla/announcerplus/command/argument/WorldPlayers;
        //   216: dup            
        //   217: aload           world
        //   219: invokeinterface org/bukkit/World.getPlayers:()Ljava/util/List;
        //   224: dup            
        //   225: ldc             "getPlayers(...)"
        //   227: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   230: checkcast       Ljava/lang/Iterable;
        //   233: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   236: checkcast       Ljava/util/Collection;
        //   239: invokespecial   xyz/jpenilla/announcerplus/command/argument/WorldPlayers.<init>:(Ljava/util/Collection;)V
        //   242: invokestatic    xyz/jpenilla/announcerplus/lib/org/incendo/cloud/parser/ArgumentParseResult.success:(Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/parser/ArgumentParseResult;
        //   245: dup            
        //   246: ldc             "success(...)"
        //   248: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   251: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext<Lxyz/jpenilla/announcerplus/command/Commander;>;Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandInput;)Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/parser/ArgumentParseResult<Lxyz/jpenilla/announcerplus/command/argument/WorldPlayers;>;
        //    StackMapTable: 00 04 FF 00 4F 00 0B 07 00 02 07 00 60 07 00 3C 07 00 62 00 07 00 55 01 07 00 55 07 00 5A 01 07 00 64 00 00 39 FF 00 1D 00 04 07 00 02 07 00 60 07 00 3C 07 00 62 00 00 6B 07 00 6E
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public List<String> stringSuggestions(@NotNull final CommandContext<Commander> context, @NotNull final CommandInput input) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "context"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* input */
        //     7: ldc             "input"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: invokestatic    org/bukkit/Bukkit.getWorlds:()Ljava/util/List;
        //    15: dup            
        //    16: ldc             "getWorlds(...)"
        //    18: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: checkcast       Ljava/lang/Iterable;
        //    24: astore_3        /* $this$map$iv */
        //    25: iconst_0       
        //    26: istore          $i$f$map
        //    28: aload_3         /* $this$map$iv */
        //    29: astore          5
        //    31: new             Ljava/util/ArrayList;
        //    34: dup            
        //    35: aload_3         /* $this$map$iv */
        //    36: bipush          10
        //    38: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    41: invokespecial   java/util/ArrayList.<init>:(I)V
        //    44: checkcast       Ljava/util/Collection;
        //    47: astore          destination$iv$iv
        //    49: iconst_0       
        //    50: istore          $i$f$mapTo
        //    52: aload           $this$mapTo$iv$iv
        //    54: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    59: astore          8
        //    61: aload           8
        //    63: invokeinterface java/util/Iterator.hasNext:()Z
        //    68: ifeq            113
        //    71: aload           8
        //    73: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    78: astore          item$iv$iv
        //    80: aload           destination$iv$iv
        //    82: aload           item$iv$iv
        //    84: checkcast       Lorg/bukkit/World;
        //    87: astore          10
        //    89: astore          12
        //    91: iconst_0       
        //    92: istore          $i$a$-map-WorldPlayersParser$stringSuggestions$1
        //    94: aload           it
        //    96: invokeinterface org/bukkit/World.getName:()Ljava/lang/String;
        //   101: aload           12
        //   103: swap           
        //   104: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   109: pop            
        //   110: goto            61
        //   113: aload           destination$iv$iv
        //   115: checkcast       Ljava/util/List;
        //   118: nop            
        //   119: checkcast       Ljava/util/Collection;
        //   122: ldc             "all"
        //   124: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;
        //   127: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext<Lxyz/jpenilla/announcerplus/command/Commander;>;Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandInput;)Ljava/util/List<Ljava/lang/String;>;
        //    StackMapTable: 00 02 FF 00 3D 00 09 07 00 02 07 00 60 07 00 3C 07 00 55 01 07 00 55 07 00 5A 01 07 00 64 00 00 33
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
