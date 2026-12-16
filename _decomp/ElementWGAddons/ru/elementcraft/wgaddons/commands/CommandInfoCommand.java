// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.commands;

import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;

@Route(name = "commandinfo")
@Permission({ "wave.commandinfo" })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001e
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B	\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020	H\u0007¨\u0006
                                                   """ }, d2 = { "Lru/elementcraft/wgaddons/commands/CommandInfoCommand;", "", "<init>", "()V", "execute", "", "sender", "Lorg/bukkit/command/CommandSender;", "cmd", "", "element-wg-addons" })
@SourceDebugExtension({ """
                        SMAP
                        CommandInfoCommand.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 CommandInfoCommand.kt
                        ru/elementcraft/wgaddons/commands/CommandInfoCommand
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,51:1
                        1#2:52
                        *E
                        """ })
public final class CommandInfoCommand
{
    @Inject
    public CommandInfoCommand() {
    }
    
    @Execute
    public final void execute(@NotNull final CommandSender sender, @Arg @NotNull final String cmd) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "sender"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* cmd */
        //     7: ldc             "cmd"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* cmd */
        //    13: astore_3        /* cmdName */
        //    14: invokestatic    org/bukkit/Bukkit.getCommandMap:()Lorg/bukkit/command/CommandMap;
        //    17: invokeinterface org/bukkit/command/CommandMap.getKnownCommands:()Ljava/util/Map;
        //    22: aload_3         /* cmdName */
        //    23: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    28: checkcast       Lorg/bukkit/command/Command;
        //    31: dup            
        //    32: ifnonnull       58
        //    35: pop            
        //    36: aload_0         /* this */
        //    37: checkcast       Lru/elementcraft/wgaddons/commands/CommandInfoCommand;
        //    40: astore          $this$execute_u24lambda_u240
        //    42: iconst_0       
        //    43: istore          $i$a$-run-CommandInfoCommand$execute$command$1
        //    45: aload_1         /* sender */
        //    46: aload_3         /* cmdName */
        //    47: invokedynamic   BootstrapMethod #0, makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
        //    52: invokeinterface org/bukkit/command/CommandSender.sendMessage:(Ljava/lang/String;)V
        //    57: return         
        //    58: astore          command
        //    60: aload_1         /* sender */
        //    61: new             Ljava/lang/StringBuilder;
        //    64: dup            
        //    65: invokespecial   java/lang/StringBuilder.<init>:()V
        //    68: astore          5
        //    70: aload           5
        //    72: astore          6
        //    74: astore          12
        //    76: iconst_0       
        //    77: istore          $i$a$-buildString-CommandInfoCommand$execute$1
        //    79: aload           $this$execute_u24lambda_u2410
        //    81: aload           command
        //    83: invokevirtual   org/bukkit/command/Command.getName:()Ljava/lang/String;
        //    86: invokedynamic   BootstrapMethod #1, makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
        //    91: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    94: pop            
        //    95: aload           command
        //    97: invokevirtual   org/bukkit/command/Command.getPermission:()Ljava/lang/String;
        //   100: dup            
        //   101: ifnull          166
        //   104: astore          8
        //   106: aload           8
        //   108: astore          it
        //   110: iconst_0       
        //   111: istore          $i$a$-takeIf-CommandInfoCommand$execute$1$1
        //   113: aload           it
        //   115: checkcast       Ljava/lang/CharSequence;
        //   118: invokeinterface java/lang/CharSequence.length:()I
        //   123: ifle            130
        //   126: iconst_1       
        //   127: goto            131
        //   130: iconst_0       
        //   131: nop            
        //   132: ifeq            140
        //   135: aload           8
        //   137: goto            141
        //   140: aconst_null    
        //   141: dup            
        //   142: ifnull          166
        //   145: astore          it
        //   147: iconst_0       
        //   148: istore          $i$a$-let-CommandInfoCommand$execute$1$2
        //   150: aload           $this$execute_u24lambda_u2410
        //   152: aload           it
        //   154: invokedynamic   BootstrapMethod #2, makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
        //   159: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   162: pop            
        //   163: goto            168
        //   166: pop            
        //   167: nop            
        //   168: aload           command
        //   170: invokevirtual   org/bukkit/command/Command.getAliases:()Ljava/util/List;
        //   173: astore          11
        //   175: aload           11
        //   177: astore          it
        //   179: iconst_0       
        //   180: istore          $i$a$-takeIf-CommandInfoCommand$execute$1$3
        //   182: aload           it
        //   184: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   187: aload           it
        //   189: checkcast       Ljava/util/Collection;
        //   192: invokeinterface java/util/Collection.isEmpty:()Z
        //   197: ifne            204
        //   200: iconst_1       
        //   201: goto            205
        //   204: iconst_0       
        //   205: nop            
        //   206: ifeq            214
        //   209: aload           11
        //   211: goto            215
        //   214: aconst_null    
        //   215: dup            
        //   216: ifnull          255
        //   219: astore          aliases
        //   221: iconst_0       
        //   222: istore          $i$a$-let-CommandInfoCommand$execute$1$4
        //   224: aload           $this$execute_u24lambda_u2410
        //   226: aload           aliases
        //   228: checkcast       Ljava/lang/Iterable;
        //   231: aconst_null    
        //   232: aconst_null    
        //   233: aconst_null    
        //   234: iconst_0       
        //   235: aconst_null    
        //   236: aconst_null    
        //   237: bipush          63
        //   239: aconst_null    
        //   240: invokestatic    kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   243: invokedynamic   BootstrapMethod #3, makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
        //   248: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   251: pop            
        //   252: goto            257
        //   255: pop            
        //   256: nop            
        //   257: aload           command
        //   259: invokevirtual   org/bukkit/command/Command.getUsage:()Ljava/lang/String;
        //   262: astore          11
        //   264: aload           11
        //   266: astore          it
        //   268: iconst_0       
        //   269: istore          $i$a$-takeIf-CommandInfoCommand$execute$1$5
        //   271: aload           it
        //   273: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   276: aload           it
        //   278: checkcast       Ljava/lang/CharSequence;
        //   281: invokeinterface java/lang/CharSequence.length:()I
        //   286: ifle            293
        //   289: iconst_1       
        //   290: goto            294
        //   293: iconst_0       
        //   294: nop            
        //   295: ifeq            303
        //   298: aload           11
        //   300: goto            304
        //   303: aconst_null    
        //   304: dup            
        //   305: ifnull          329
        //   308: astore          it
        //   310: iconst_0       
        //   311: istore          $i$a$-let-CommandInfoCommand$execute$1$6
        //   313: aload           $this$execute_u24lambda_u2410
        //   315: aload           it
        //   317: invokedynamic   BootstrapMethod #4, makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
        //   322: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   325: pop            
        //   326: goto            331
        //   329: pop            
        //   330: nop            
        //   331: aload           command
        //   333: invokevirtual   org/bukkit/command/Command.getDescription:()Ljava/lang/String;
        //   336: astore          11
        //   338: aload           11
        //   340: astore          it
        //   342: iconst_0       
        //   343: istore          $i$a$-takeIf-CommandInfoCommand$execute$1$7
        //   345: aload           it
        //   347: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   350: aload           it
        //   352: checkcast       Ljava/lang/CharSequence;
        //   355: invokeinterface java/lang/CharSequence.length:()I
        //   360: ifle            367
        //   363: iconst_1       
        //   364: goto            368
        //   367: iconst_0       
        //   368: nop            
        //   369: ifeq            377
        //   372: aload           11
        //   374: goto            378
        //   377: aconst_null    
        //   378: dup            
        //   379: ifnull          403
        //   382: astore          it
        //   384: iconst_0       
        //   385: istore          $i$a$-let-CommandInfoCommand$execute$1$8
        //   387: aload           $this$execute_u24lambda_u2410
        //   389: aload           it
        //   391: invokedynamic   BootstrapMethod #5, makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
        //   396: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   399: pop            
        //   400: goto            405
        //   403: pop            
        //   404: nop            
        //   405: aload           $this$execute_u24lambda_u2410
        //   407: aload           command
        //   409: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   412: invokevirtual   java/lang/Class.getName:()Ljava/lang/String;
        //   415: invokedynamic   BootstrapMethod #6, makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
        //   420: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   423: pop            
        //   424: aload           command
        //   426: instanceof      Lorg/bukkit/command/PluginCommand;
        //   429: ifeq            440
        //   432: aload           command
        //   434: checkcast       Lorg/bukkit/command/PluginCommand;
        //   437: goto            441
        //   440: aconst_null    
        //   441: dup            
        //   442: ifnull          480
        //   445: invokevirtual   org/bukkit/command/PluginCommand.getExecutor:()Lorg/bukkit/command/CommandExecutor;
        //   448: dup            
        //   449: ifnull          480
        //   452: astore          executor
        //   454: iconst_0       
        //   455: istore          $i$a$-let-CommandInfoCommand$execute$1$9
        //   457: aload           $this$execute_u24lambda_u2410
        //   459: aload           executor
        //   461: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   464: invokevirtual   java/lang/Class.getName:()Ljava/lang/String;
        //   467: invokedynamic   BootstrapMethod #7, makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
        //   472: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   475: pop            
        //   476: nop            
        //   477: goto            482
        //   480: pop            
        //   481: nop            
        //   482: nop            
        //   483: aload           12
        //   485: aload           5
        //   487: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   490: invokeinterface org/bukkit/command/CommandSender.sendMessage:(Ljava/lang/String;)V
        //   495: return         
        //    MethodParameters:
        //  Name    Flags  
        //  ------  -----
        //  sender  
        //  cmd     
        //    StackMapTable: 00 1D FF 00 3A 00 04 07 00 02 07 00 53 07 00 59 07 00 59 00 01 07 00 45 FF 00 47 00 0D 07 00 02 07 00 53 07 00 59 07 00 59 07 00 45 07 00 5B 07 00 5B 01 07 00 59 07 00 59 01 00 07 00 53 00 00 40 01 08 40 07 00 59 FF 00 18 00 0D 07 00 02 07 00 53 07 00 59 07 00 59 07 00 45 07 00 5B 07 00 5B 01 00 00 00 00 07 00 53 00 01 07 00 59 01 FF 00 23 00 0D 07 00 02 07 00 53 07 00 59 07 00 59 07 00 45 07 00 5B 07 00 5B 01 07 00 83 01 00 07 00 83 07 00 53 00 00 40 01 08 40 07 00 83 67 07 00 83 01 FF 00 23 00 0D 07 00 02 07 00 53 07 00 59 07 00 59 07 00 45 07 00 5B 07 00 5B 01 07 00 59 01 00 07 00 59 07 00 53 00 00 40 01 08 40 07 00 59 58 07 00 59 01 23 40 01 08 40 07 00 59 58 07 00 59 01 22 40 07 00 A6 66 07 00 04 FF 00 01 00 0D 07 00 02 07 00 53 07 00 59 07 00 59 07 00 45 07 00 5B 07 00 5B 01 07 00 59 00 00 07 00 59 07 00 53 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
